package com.hyeonmu.demo.modules.domain.user;

import com.hyeonmu.demo.support.domain.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;

import java.time.ZoneId;
import java.util.Locale;

@Entity
@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SQLDelete(sql = "update user set deleted_at = current_timestamp where uid = ?")
@Table(name = "user")
public class User extends BaseEntity {
  
  @Column(name = "email", nullable = false, unique = true)
  private String email;
  
  @Column(name = "password", nullable = false)
  private String password;
  
  @Column(name = "nickname", nullable = false, unique = true, length = 50)
  private String nickname;
  
  @Column(name = "name", length = 50)
  private String name;
  
  @Column(name = "language", nullable = false, length = 10)
  private String language;
  
  @Column(name = "timezone", nullable = false, length = 50)
  private String timezone;
  
  /**
   * language 필드 문자열을 Locale 객체로 변환하여 반환합니다.
   */
  @Transient
  public Locale getLocale() {
    return this.language == null ? Locale.getDefault() : Locale.forLanguageTag(this.language);
  }
  
  /**
   * timezone 필드 문자열을 ZoneId 객체로 변환하여 반환합니다.
   */
  @Transient
  public ZoneId getZoneId() {
    return this.timezone == null ? ZoneId.systemDefault() : ZoneId.of(this.timezone);
  }
}
