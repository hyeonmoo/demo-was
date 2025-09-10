package com.hyeonmu.demo.support.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

@Getter
@MappedSuperclass
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
public abstract class BaseSubjectIncludedEntity extends BaseEntity {

  @CreatedBy
  @Column(name = "created_by", updatable = false, nullable = false)
  private String createdBy;
  
  @LastModifiedBy
  @Column(name = "updated_by", nullable = false)
  private String updatedBy;
  
  @Column(name = "deleted_by", updatable = false)
  private String deletedBy;

}
