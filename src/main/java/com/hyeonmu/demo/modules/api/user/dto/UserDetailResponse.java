package com.hyeonmu.demo.modules.api.user.dto;

import com.hyeonmu.demo.modules.domain.user.User;
import lombok.NonNull;

import java.time.Instant;

public record UserDetailResponse (
  String uid,
  String email,
  String nickname,
  String name,
  String language,
  String timezone,
  Instant createdAt,
  Instant updatedAt
) {
  
  public UserDetailResponse(@NonNull User user) {
    this(
      user.getUid(),
      user.getEmail(),
      user.getNickname(),
      user.getName(),
      user.getLanguage(),
      user.getTimezone(),
      user.getCreatedAt(),
      user.getUpdatedAt()
    );
  }
  
}
