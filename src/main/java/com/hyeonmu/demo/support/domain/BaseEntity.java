package com.hyeonmu.demo.support.domain;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable, LogicalDeletable {
  
  @Serial
  private static final long serialVersionUID = 1L;
  
  private static final int UID_LENGTH = 12;
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column(name = "uid", unique = true, nullable = false, updatable = false, length = UID_LENGTH)
  private String uid;
  
  @CreatedDate
  @Column(name = "created_at", updatable = false, nullable = false)
  private Instant createdAt;
  
  @Column(name = "updated_at", nullable = false)
  private Instant updatedAt;
  
  @Column(name = "deleted_at", updatable = false)
  private Instant deletedAt;
  
  @Override
  public boolean isDeleted() {
    return deletedAt != null;
  }
  
  /**
   * 신규 데이터 생성 시 uid 컬럼에 12자리 NanoId를 생성해 저장해줍니다.
   * */
  @PrePersist
  public void createUid() {
    if (uid == null) {
      uid = NanoIdUtils.randomNanoId(
        NanoIdUtils.DEFAULT_NUMBER_GENERATOR,
        NanoIdUtils.DEFAULT_ALPHABET,
        UID_LENGTH
      );
    }
  }
  
}
