package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "verification_tokens")
public class VerificationToken {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "verification_tokens_token_id_seq")
    @SequenceGenerator(sequenceName = "verification_tokens_token_id_seq", name="verification_tokens_token_id_seq", allocationSize = 1)
    @Column(name="token_id", nullable = false)
    private Long tokenId;

    @Column(name = "token", nullable = false)
    private String token;

    @Column(name="user_id", nullable = false)
    private Long userId;

    @Column(name="expiry_date", nullable = false)
    private LocalDate expiryDate;

    @Column(name="enterprise_id", nullable = false)
    private Long enterpriseId;

    /*default*/ VerificationToken(){}

    public VerificationToken(String token, Long userId, LocalDate expiryDate, Long enterpriseId){
        this.token=token;
        this.userId =userId;
        this.expiryDate =expiryDate;
        this.enterpriseId =enterpriseId;
    }

    // Getters
    public Long getTokenId(){
        return tokenId;
    }
    public String getToken() {
        return token;
    }
    public Long getUserId() {
        return userId;
    }
    public LocalDate getExpiryDate(){
        return expiryDate;
    }
    public Long getEnterpriseId() {
        return enterpriseId;
    }
    // Setters

    public void setTokenId(Long tokenId) {
        this.tokenId = tokenId;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
