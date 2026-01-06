package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.persistence.UserDao;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.persistence.PersistenceException;
import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@RunWith(MockitoJUnitRunner.class)
public class UserServiceTest{

    @Mock
    private UserDao userDao;

    @Mock
    private VerificationTokenService verificationTokenService;

    @Mock
    private EmailService emailService;

    @Mock
    private VacationService vacationService;

    @Mock
    private EnterpriseService enterpriseService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    // User
    private final static long USER_ID = 1L;
    private final static String USERNAME = "new user";
    private final static String EMAIL = "new user email";
    private final static String ENCODED_PASSWORD = "abcdefg";
    private final static LocalDate BIRTHDAY = LocalDate.of(2002, 4, 29);
    private final static int VACATION_DAYS_LEFT = 20;
    private final static int ROLE_EMPLOYEE = UserRole.EMPLOYEE.getCode();
    private final static int ROLE_HR = UserRole.EMPLOYEE.getCode();
    private final static String LANGUAGE_TAG = "en";
    private final static UserArea USER_AREA_EMPLOYEE = UserArea.FRONT_END;
    private final static UserArea USER_AREA_HR = UserArea.HR;
    private final static Image IMAGE = Mockito.mock(Image.class);

    // Updated User
    private final static String UPDATED_EMAIL = "updated user email";
    private final static String UPDATED_ENCODED_PASSWORD = "hijklmno";
    private final static String UPDATED_LANGUAGE_TAG = "es";
    private final static String UPDATED_BIO = "updated bio";
    private final static String UPDATED_TITLE = "updated title";

    // Vacation
    private final static Long VACATION_ID = 1L;
    private final static LocalDate FROM_DATE = LocalDate.of(1990, 5, 15);
    private final static LocalDate TO_DATE = LocalDate.of(1990, 5, 20);
    private final static VacationState VACATION_STATE_ACCEPTED = VacationState.ACCEPTED;
    private final static VacationState VACATION_STATE_REJECTED = VacationState.REJECTED;
    private final static VacationState VACATION_STATE_PENDING = VacationState.PENDING;

    // Enterprise
    private final static long ENTERPRISE_ID = 1L;
    private final static String ENTERPRISE_VALUES = "values";
    private final static String ENTERPRISE_MISSION = "mission";

    // Verification Token
    public final static String VERIFICATION_TOKEN = "verification token";

    private static final String LONG_STRING = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"+
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    @Test
    public void testCreateUserEmployee(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);
        User mockUser = new User(
                USER_ID,
                enterprise,
                USERNAME,
                EMAIL,
                ENCODED_PASSWORD,
                VACATION_DAYS_LEFT,
                UserState.ACTIVE.getCode(),
                ROLE_EMPLOYEE,
                true,
                IMAGE,
                BIRTHDAY,
                null,
                null,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE);

        // for the encoded password
        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenReturn(Optional.of(mockUser));
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);
        Mockito.when(verificationTokenService.createToken(Mockito.anyString(), Mockito.anyLong(), Mockito.anyLong())).thenReturn(Optional.empty());

        Optional<User> user = userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false);

        Assert.assertNotNull(user);
        Assert.assertTrue(user.isPresent());
        Assert.assertEquals(ENTERPRISE_ID, user.get().getEnterprise().getId());
        Assert.assertEquals(EMAIL, user.get().getUserEmail());
        Assert.assertEquals(USERNAME, user.get().getUsername());
        Assert.assertEquals(ENCODED_PASSWORD, user.get().getPassword());
        Assert.assertEquals(BIRTHDAY, user.get().getBirthday());
        Assert.assertEquals(VACATION_DAYS_LEFT, user.get().getVacLeft());
        Assert.assertEquals(ROLE_EMPLOYEE, user.get().getRole());
        Assert.assertEquals(LANGUAGE_TAG, user.get().getLanguageTag());
        Assert.assertEquals(USER_AREA_EMPLOYEE, user.get().getUserArea());
    }

    @Test
    public void testCreateUserHR(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);
        User mockUser = new User(
                USER_ID,
                enterprise,
                USERNAME,
                EMAIL,
                ENCODED_PASSWORD,
                VACATION_DAYS_LEFT,
                UserState.ACTIVE.getCode(),
                ROLE_HR,
                true,
                IMAGE,
                BIRTHDAY,
                null,
                null,
                LANGUAGE_TAG,
                USER_AREA_HR);

        // for the encoded password
        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenReturn(Optional.of(mockUser));
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);
        Mockito.when(verificationTokenService.createToken(Mockito.anyString(), Mockito.anyLong(), Mockito.anyLong())).thenReturn(Optional.empty());

        Optional<User> user = userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_HR,
                LANGUAGE_TAG,
                USER_AREA_HR,
                true);

        Assert.assertNotNull(user);
        Assert.assertTrue(user.isPresent());
        Assert.assertEquals(ENTERPRISE_ID, user.get().getEnterprise().getId());
        Assert.assertEquals(EMAIL, user.get().getUserEmail());
        Assert.assertEquals(USERNAME, user.get().getUsername());
        Assert.assertEquals(ENCODED_PASSWORD, user.get().getPassword());
        Assert.assertEquals(BIRTHDAY, user.get().getBirthday());
        Assert.assertEquals(VACATION_DAYS_LEFT, user.get().getVacLeft());
        Assert.assertEquals(ROLE_HR, user.get().getRole());
        Assert.assertEquals(LANGUAGE_TAG, user.get().getLanguageTag());
        Assert.assertEquals(USER_AREA_HR, user.get().getUserArea());
    }

    @Test
    public void testCreateUserEnterpriseNotFound(){
        Mockito.when(enterpriseService.findById(Mockito.anyLong())).thenReturn(Optional.empty());

        Optional<User> user = userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );

        Assert.assertNotNull(user);
        Assert.assertFalse(user.isPresent());
    }

    @Test
    public void testCreateUserDaoReturnsEmpty(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenReturn(Optional.empty());
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn(ENCODED_PASSWORD);

        Optional<User> user = userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );

        Assert.assertNotNull(user);
        Assert.assertFalse(user.isPresent());
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserRepeatedUsername(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.eq(USERNAME),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserRepeatedEmail(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.eq(EMAIL),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithEmptyUsername(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.isNull(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                null,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithEmptyEmail(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.isNull(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                null,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithEmptyLanguageTag(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.isNull(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                null,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithLongUsername(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.eq(LONG_STRING),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                LONG_STRING,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithLongEmail(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.eq(LONG_STRING),
                Mockito.any(),
                Mockito.anyString(),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(ENCODED_PASSWORD);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                LONG_STRING,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test(expected = PersistenceException.class)
    public void testCreateUserWithLongPassword(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_VALUES, ENTERPRISE_MISSION);

        Mockito.when(userDao.create(
                Mockito.anyString(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.eq(LONG_STRING),
                Mockito.anyInt(),
                Mockito.anyInt(),
                Mockito.anyString(),
                Mockito.any(),
                Mockito.anyLong()
        )).thenThrow(PersistenceException.class);
        Mockito.when(enterpriseService.findById(ENTERPRISE_ID)).thenReturn(Optional.of(enterprise));
        Mockito.when(passwordEncoder.encode(Mockito.any())).thenReturn(LONG_STRING);

        userService.createUser(
                ENTERPRISE_ID,
                USERNAME,
                EMAIL,
                BIRTHDAY,
                VACATION_DAYS_LEFT,
                ROLE_EMPLOYEE,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE,
                false
        );
    }

    @Test
    public void testUpdateUser(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_MISSION, ENTERPRISE_VALUES);
        User oldUser = new User(
                USER_ID,
                enterprise,
                USERNAME,
                EMAIL,
                ENCODED_PASSWORD,
                VACATION_DAYS_LEFT,
                UserState.ACTIVE.getCode(),
                ROLE_EMPLOYEE,
                false,
                IMAGE,
                BIRTHDAY,
                null,
                null,
                LANGUAGE_TAG,
                USER_AREA_EMPLOYEE
        );

        // updated parameters, those who must stay the same are passed as null
        DtoUserUpdate updatedUserReference = new DtoUserUpdate(
                oldUser.getUserId(),
                null,
                null,
                UPDATED_EMAIL,
                UPDATED_ENCODED_PASSWORD,
                null,
                null,
                null,
                true,
                null,
                null,
                UPDATED_TITLE,
                UPDATED_BIO,
                UPDATED_LANGUAGE_TAG,
                null
        );

        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn(UPDATED_ENCODED_PASSWORD);
        Mockito.when(userDao.findById(updatedUserReference.getUserId())).thenReturn(Optional.of(oldUser));

        Optional<User> updatedUser = userService.updateUser(updatedUserReference);

        Assert.assertNotNull(updatedUser);
        Assert.assertTrue(updatedUser.isPresent());
        Assert.assertEquals(USER_ID, updatedUser.get().getUserId());
        Assert.assertEquals(ENTERPRISE_ID, updatedUser.get().getEnterprise().getId());
        Assert.assertEquals(USERNAME, updatedUser.get().getUsername());
        Assert.assertEquals(UPDATED_ENCODED_PASSWORD, updatedUser.get().getPassword());
        Assert.assertEquals(VACATION_DAYS_LEFT, updatedUser.get().getVacLeft());
        Assert.assertEquals(UserState.ACTIVE.getCode(), updatedUser.get().getUserState());
        Assert.assertEquals(ROLE_EMPLOYEE, updatedUser.get().getRole());
        Assert.assertTrue(updatedUser.get().getUserEnabled());
        Assert.assertEquals(IMAGE, updatedUser.get().getPhoto());
        Assert.assertEquals(BIRTHDAY, updatedUser.get().getBirthday());
        Assert.assertEquals(UPDATED_TITLE, updatedUser.get().getTitle());
        Assert.assertEquals(UPDATED_BIO, updatedUser.get().getBio());
        Assert.assertEquals(UPDATED_LANGUAGE_TAG, updatedUser.get().getLanguageTag());
        Assert.assertEquals(USER_AREA_EMPLOYEE, updatedUser.get().getUserArea());

        // check that the old user reference is updated too
        Assert.assertEquals(USER_ID, oldUser.getUserId());
        Assert.assertEquals(ENTERPRISE_ID, oldUser.getEnterprise().getId());
        Assert.assertEquals(USERNAME, oldUser.getUsername());
        Assert.assertEquals(UPDATED_ENCODED_PASSWORD, oldUser.getPassword());
        Assert.assertEquals(VACATION_DAYS_LEFT, oldUser.getVacLeft());
        Assert.assertEquals(UserState.ACTIVE.getCode(), oldUser.getUserState());
        Assert.assertEquals(ROLE_EMPLOYEE, oldUser.getRole());
        Assert.assertTrue(oldUser.getUserEnabled());
        Assert.assertEquals(IMAGE, oldUser.getPhoto());
        Assert.assertEquals(BIRTHDAY, oldUser.getBirthday());
        Assert.assertEquals(UPDATED_TITLE, oldUser.getTitle());
        Assert.assertEquals(UPDATED_BIO, oldUser.getBio());
        Assert.assertEquals(UPDATED_LANGUAGE_TAG, oldUser.getLanguageTag());
        Assert.assertEquals(USER_AREA_EMPLOYEE, oldUser.getUserArea());
    }

    @Test
    public void testUpdateUserNotFound(){
        DtoUserUpdate updatedUserReference = new DtoUserUpdate(
                99L,
                null,
                null,
                UPDATED_EMAIL,
                UPDATED_ENCODED_PASSWORD,
                VACATION_DAYS_LEFT,
                null,
                null,
                true,
                null,
                null,
                UPDATED_TITLE,
                UPDATED_BIO,
                UPDATED_LANGUAGE_TAG,
                null
        );

        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn(UPDATED_ENCODED_PASSWORD);
        Mockito.when(userDao.findById(updatedUserReference.getUserId())).thenReturn(Optional.empty());

        Optional<User> updatedUser = userService.updateUser(updatedUserReference);

        Assert.assertNotNull(updatedUser);
        Assert.assertFalse(updatedUser.isPresent());
    }

    @Test
    public void testUpdateUserVacLeftAcceptedRequest(){
        int initialVacLeft = 20;
        int durationInDays = initialVacLeft - ((int) ChronoUnit.DAYS.between(FROM_DATE, TO_DATE) + 1);
        User oldUser = new User(USER_ID);
        oldUser.setVacLeft(initialVacLeft);
        oldUser.setLanguageTag(LANGUAGE_TAG);

        Vacation vacationRequest = new Vacation(oldUser, FROM_DATE, TO_DATE, VACATION_STATE_PENDING);
        vacationRequest.setVacationId(VACATION_ID);

        Mockito.when(vacationService.updateVacationIdState(vacationRequest.getVacationId(), VACATION_STATE_ACCEPTED))
                .thenAnswer(invocation -> {
                    vacationRequest.setVacationState(VACATION_STATE_ACCEPTED);
                    return Optional.of(vacationRequest);
                });
        Mockito.when(userService.findById(oldUser.getUserId())).thenReturn(Optional.of(oldUser));

        Optional<User> updatedUser = userService.updateUserVacLeft(oldUser, vacationRequest, VACATION_STATE_ACCEPTED);

        Assert.assertNotNull(updatedUser);
        Assert.assertTrue(updatedUser.isPresent());
        Assert.assertEquals(durationInDays, updatedUser.get().getVacLeft());
        Assert.assertEquals(durationInDays, oldUser.getVacLeft());
        Assert.assertEquals(VACATION_STATE_ACCEPTED, vacationRequest.getVacationState());
    }

    @Test
    public void testUpdateUserVacLeftRejectedRequest(){
        int initialVacLeft = 20;
        User oldUser = new User(USER_ID);
        oldUser.setVacLeft(initialVacLeft);
        oldUser.setLanguageTag(LANGUAGE_TAG);

        Vacation vacationRequest = new Vacation(oldUser, FROM_DATE, TO_DATE, VACATION_STATE_PENDING);
        vacationRequest.setVacationId(VACATION_ID);

        Mockito.when(vacationService.updateVacationIdState(vacationRequest.getVacationId(), VACATION_STATE_REJECTED))
                .thenAnswer(invocation -> {
                    vacationRequest.setVacationState(VACATION_STATE_REJECTED);
                    return Optional.of(vacationRequest);
                });
        Mockito.when(userService.findById(oldUser.getUserId())).thenReturn(Optional.of(oldUser));

        Optional<User> updatedUser = userService.updateUserVacLeft(oldUser, vacationRequest, VACATION_STATE_REJECTED);

        Assert.assertNotNull(updatedUser);
        Assert.assertTrue(updatedUser.isPresent());
        Assert.assertEquals(initialVacLeft, updatedUser.get().getVacLeft());
        Assert.assertEquals(initialVacLeft, oldUser.getVacLeft());
        Assert.assertEquals(VACATION_STATE_REJECTED, vacationRequest.getVacationState());
    }

    @Test
    public void testUpdateUserVacLeftUserNotFound(){
        long nonexistentUserID = 99L;
        User user = new User(nonexistentUserID);
        Vacation vacationRequest = new Vacation(user, FROM_DATE, TO_DATE, VACATION_STATE_PENDING);
        vacationRequest.setVacationId(VACATION_ID);

        Mockito.when(userService.findById(nonexistentUserID)).thenReturn(Optional.of(user));

        Optional<User> updatedUser = userService.updateUserVacLeft(user, vacationRequest, VACATION_STATE_ACCEPTED);

        Assert.assertNotNull(updatedUser);
        Assert.assertFalse(updatedUser.isPresent());
    }

    @Test
    public void testUpdateUserVacLeftNoVacLeft(){
        User user = new User(USER_ID);
        user.setVacLeft(1);
        Vacation vacationRequest = new Vacation(user, FROM_DATE, TO_DATE, VACATION_STATE_PENDING);
        vacationRequest.setVacationId(VACATION_ID);

        Mockito.when(userService.findById(user.getUserId())).thenReturn(Optional.of(user));

        Optional<User> updatedUser = userService.updateUserVacLeft(user, vacationRequest, VACATION_STATE_ACCEPTED);

        Assert.assertNotNull(updatedUser);
        Assert.assertFalse(updatedUser.isPresent());
    }

    @Test
    public void testEnableAndUpdateUser(){
        Enterprise enterprise = new Enterprise(ENTERPRISE_ID, ENTERPRISE_MISSION, ENTERPRISE_VALUES);
        VerificationToken verificationToken = new VerificationToken(VERIFICATION_TOKEN, USER_ID, TO_DATE, ENTERPRISE_ID);
        User notEnabledUser = new User(USER_ID);
        notEnabledUser.setEnterprise(enterprise);
        notEnabledUser.setUserEnabled(false);
        notEnabledUser.setPassword(ENCODED_PASSWORD);
        notEnabledUser.setTitle("");
        notEnabledUser.setBio("");

        Mockito.when(verificationTokenService.findByToken(verificationToken.getToken())).thenReturn(Optional.of(verificationToken));
        Mockito.when(userDao.findById(notEnabledUser.getUserId())).thenReturn(Optional.of(notEnabledUser));
        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn(UPDATED_ENCODED_PASSWORD);

        Optional<User> enabledAndUpdatedUser = userService.enableAndUpdateUser(verificationToken.getToken(), notEnabledUser.getUserId(), UPDATED_ENCODED_PASSWORD, UPDATED_TITLE, UPDATED_BIO);

        Assert.assertNotNull(enabledAndUpdatedUser);
        Assert.assertTrue(enabledAndUpdatedUser.isPresent());
        Assert.assertEquals(enterprise, enabledAndUpdatedUser.get().getEnterprise());
        Assert.assertTrue(enabledAndUpdatedUser.get().getUserEnabled());
        Assert.assertEquals(UPDATED_ENCODED_PASSWORD, enabledAndUpdatedUser.get().getPassword());
        Assert.assertEquals(UPDATED_TITLE, enabledAndUpdatedUser.get().getTitle());
        Assert.assertEquals(UPDATED_BIO, enabledAndUpdatedUser.get().getBio());

        // check that notEnabledUser is also updated
        Assert.assertEquals(enterprise, notEnabledUser.getEnterprise());
        Assert.assertTrue(notEnabledUser.getUserEnabled());
        Assert.assertEquals(UPDATED_ENCODED_PASSWORD, notEnabledUser.getPassword());
        Assert.assertEquals(UPDATED_TITLE, notEnabledUser.getTitle());
        Assert.assertEquals(UPDATED_BIO, notEnabledUser.getBio());
    }

    @Test
    public void testEnableAndUpdateUserTokenNotFound(){
        Mockito.when(verificationTokenService.findByToken(Mockito.anyString())).thenReturn(Optional.empty());
        Mockito.when(userDao.findById(USER_ID)).thenReturn(Optional.of(new User(USER_ID)));

        Optional<User> enabledAndUpdatedUser = userService.enableAndUpdateUser("a", USER_ID, "password", "title", "bio");

        Assert.assertNotNull(enabledAndUpdatedUser);
        Assert.assertFalse(enabledAndUpdatedUser.isPresent());
    }

    @Test
    public void testEnableAndUpdateUserNotFound(){
        Mockito.when(verificationTokenService.findByToken(Mockito.anyString())).thenReturn(Optional.of(new VerificationToken("token", USER_ID, LocalDate.now(), ENTERPRISE_ID)));
        Mockito.when(userDao.findById(Mockito.anyLong())).thenReturn(Optional.empty());

        Optional<User> enabledAndUpdatedUser = userService.enableAndUpdateUser("a", 999L, "password", "title", "bio");

        Assert.assertNotNull(enabledAndUpdatedUser);
        Assert.assertFalse(enabledAndUpdatedUser.isPresent());
    }

    @Test
    public void testCreateVacation(){
        User user = new User(USER_ID);
        user.setLanguageTag(LANGUAGE_TAG);

        Mockito.when(userDao.findById(user.getUserId())).thenReturn(Optional.of(user));

        userService.createVacation(user.getUserId(), FROM_DATE, TO_DATE);

        Assert.assertEquals(1, user.getVacationList().size());
    }

}