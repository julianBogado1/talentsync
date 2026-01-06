package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.persistence.UserDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.*;
import java.util.regex.Pattern;
@Transactional
@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final VerificationTokenService vts;
    private final PasswordEncoder passwordEncoder;
    private final EmailService ems;
    private final VacationService vacationService;
    private final EnterpriseService enterpriseService;
    private final Pattern BYCRYPT_PATTERN = Pattern.compile("\\A\\$2a?\\$\\d\\d\\$[./0-9A-Za-z]{53}");
    private final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    @Qualifier("basePath")
    private String basePath;

    @Autowired
    public UserServiceImpl(final UserDao userDao, VerificationTokenService vts, final PasswordEncoder passwordEncoder, EmailService ems, VacationService vacationService, EnterpriseService enterpriseService) {
        this.userDao = userDao;
        this.vts = vts;
        this.passwordEncoder = passwordEncoder;
        this.ems = ems;
        this.vacationService = vacationService;
        this.enterpriseService = enterpriseService;
    }

    // tested
    @Override
    public Optional<User> createUser(long enterpriseId, String username, String email, LocalDate birthday, int vacLeft, int role, String languageTag, UserArea userArea, boolean fromHr){

        Optional<Enterprise> maybeEnterprise = enterpriseService.findById(enterpriseId);
        if(maybeEnterprise.isEmpty()){
            return Optional.empty();
        }


        Optional<User> user = userDao.create(username, email, birthday, passwordEncoder.encode(UUID.randomUUID().toString()), vacLeft, role, languageTag, userArea, enterpriseId);

        if(user.isPresent()){
            // Generate and save user token
            String token = UUID.randomUUID().toString();
            vts.createToken(token, user.get().getUserId(), enterpriseId);

            // Build url
            String verificationUrl = basePath+"set_user?token="+token;

            if (maybeEnterprise.isPresent()) {
                if(!fromHr){
                    ems.sendEnterpriseCreateEmail(Locale.forLanguageTag(user.get().getLanguageTag()), username, email, maybeEnterprise.get().getName());
                    LOGGER.info("Create enterprise email sent to user {}", user.get().getUsername());
                }
                ems.sendJoinEnterpriseEmail(verificationUrl, Locale.forLanguageTag(user.get().getLanguageTag()), username, email, maybeEnterprise.get().getName());
                LOGGER.info("Join enterprise email sent to user {}", user.get().getUsername());
            }

        }
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(final long id){
        return userDao.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllOnVacationUsers(long enterpriseId, int size, int page) {
        return userDao.findAllOnVacationUsers(enterpriseId, size, page);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllUsersFromEnterprise(long enterpriseId, long size, long offset){
        return userDao.findAllUsersFromEnterprise(enterpriseId,size,offset);
    }

    @Override
    @Transactional(readOnly = true)
    public long getUsersOnVacationQuantity(long enterpriseId) {
        return userDao.getUsersOnVacationQuantity(enterpriseId);
    }

    @Deprecated
    @Override
    public void updateUserAuthenticationStatus(long userId, boolean enabled, String token) {
        User user = userDao.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        user.setUserEnabled(enabled);
        //userDao.updateUserAuthenticationStatus(userId, enabled);
        vts.deleteVerificationTokenByToken(token); // Delete token or make token invalid
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getNextBirthday(long enterpriseId) {
        return userDao.getNextBirthday(enterpriseId, LocalDate.now());
    }

    @Override
    public boolean isHR(Collection<GrantedAuthority> authorities) {
        return authorities.stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_HR"));
    }

    // tested
    @Override
    public Optional<User> updateUser(DtoUserUpdate updateUser) {

        String password = updateUser.getPassword();

        if (password != null && !BYCRYPT_PATTERN.matcher(password).matches()) {
            password = passwordEncoder.encode(password);
        }

        Optional<User> userToPersist = userDao.findById(updateUser.getUserId());

        if ( userToPersist.isEmpty() ) {
            LOGGER.error("User to update not found");
            return userToPersist;
        }

        User user = userToPersist.get();

        Optional.ofNullable(updateUser.getVacLeft()).ifPresent(user::setVacLeft);
        Optional.ofNullable(updateUser.getPhoto()).ifPresent(user::setPhoto);
        Optional.ofNullable(updateUser.getBirthday()).ifPresent(user::setBirthday);
        Optional.ofNullable(updateUser.getEnterprise()).ifPresent(user::setEnterprise);
        Optional.ofNullable(updateUser.getTitle()).ifPresent(user::setTitle);
        Optional.ofNullable(updateUser.getBio()).ifPresent(user::setBio);
        Optional.ofNullable(updateUser.getRole()).ifPresent(user::setRole);
        Optional.ofNullable(updateUser.getLanguageTag()).ifPresent(user::setLanguageTag);
        Optional.ofNullable(updateUser.getUserArea()).ifPresent(user::setUserArea);
        Optional.ofNullable(updateUser.getUserState()).ifPresent(user::setUserState);
        Optional.ofNullable(updateUser.getUserEnabled()).ifPresent(user::setUserEnabled);
        Optional.ofNullable(updateUser.getUserEmail()).ifPresent(user::setUserEmail);
        Optional.ofNullable(password).ifPresent(user::setPassword);

        return Optional.ofNullable(user);
    }

    @Override
    public void deleteUser(long id) {
        userDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email){
        return userDao.findByEmail(email);
    }

    // tested
    @Override
    public Optional<User> updateUserVacLeft(User user, Vacation vacation, VacationState vacationState) {
        Optional<User> maybeUser = findById(user.getUserId());
        if ( maybeUser.isEmpty() ) {
            LOGGER.error("User to update not found");
            return Optional.empty();
        }
        User userToUpdate = maybeUser.get();
        vacationService.updateVacationIdState(vacation.getVacationId(), vacationState);

        if(vacationState.equals( VacationState.ACCEPTED)){
            int daysLeft = user.getVacLeft() - vacation.getDurationInDays();
            if ( daysLeft < 0 ) {
                return Optional.empty();
            }
            userToUpdate.setVacLeft(daysLeft);
            ems.sendVacationConfirmationEmail(Locale.forLanguageTag(user.getLanguageTag()), user.getUserEmail());
        }
        else if(vacationState.equals( VacationState.REJECTED)){
            ems.sendVacationRejectionEmail(Locale.forLanguageTag(user.getLanguageTag()), user.getUserEmail());
        }
        return Optional.of(userToUpdate);
    }

    @Override
    public UserRole[] getManagerRoleArray(){
        return new UserRole[]{UserRole.MANAGER};
    }



    @Override
    @Transactional(readOnly = true)
    public List<User> findByUserArea(UserArea userArea, Long enterpriseId, Long teamId, Boolean asc, long pageSize, long pageNumber) {
        return userDao.findByUserArea(userArea, enterpriseId, teamId, asc, pageSize, pageNumber);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findAllTeamMembersByUserAreaTotalSize(UserArea userArea, Long enterpriseId, long teamId) {
        return userDao.findAllTeamMembersByUserAreaTotalSize(userArea, enterpriseId, teamId>=0? teamId : 0);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findAllByEnterpriseAmount(long enterpriseId) {
        return userDao.findAllByEnterpriseAmount(enterpriseId);
    }

    // tested
    @Override
    public Optional<User> enableAndUpdateUser(String token, long userId, String password, String jobTitle, String bio){
        Optional<VerificationToken> verificationToken =  vts.findByToken(token);
        // User verification so that it exists
        Optional<User> maybeUser = userDao.findById(userId);
        if (maybeUser.isEmpty() || verificationToken.isEmpty()) {
            return Optional.empty();
        }

        DtoUserUpdate updateUser = new DtoUserUpdate(
                userId,
                password,
                jobTitle,
                bio
        );

        User user = maybeUser.get();
        vts.deleteVerificationTokenByToken(token); // Delete token or make token invalid
        updateUser.setUserEnabled(true);
        updateUser.setEnterprise(user.getEnterprise());
        return updateUser(updateUser);
    }

    @Transactional
    @Override
    public void createVacation(long userId, LocalDate fromDate, LocalDate toDate) {
        Optional<User> maybeUser = userDao.findById(userId);
        if(maybeUser.isPresent()){
            final User user = maybeUser.get();
            Vacation vacation = new Vacation(user, fromDate, toDate, VacationState.PENDING);
            user.addVacation(vacation);
            ems.sendVacationRequestEmail(Locale.forLanguageTag(user.getLanguageTag()), user.getUserEmail());
        }
    }

    @Override
    public void requestEvaluations(Long enterpriseId) {
        userDao.requestEvaluations(enterpriseId);
    }

    @Override
    public void markEvaluationAsDone(Long userId) {
        userDao.markEvaluationAsDone(userId);
    }

    @Override
    public void cancelEvaluations(long enterpriseId) {
        userDao.cancelEvaluations(enterpriseId);
    }

}
