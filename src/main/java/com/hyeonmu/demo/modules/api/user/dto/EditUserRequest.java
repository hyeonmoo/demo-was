package com.hyeonmu.demo.modules.api.user.dto;

import jakarta.validation.constraints.NotBlank;

public record EditUserRequest(
  @NotBlank String uid,
  @NotBlank String email,
  @NotBlank String password,
  @NotBlank String nickname,
  String name,
  @NotBlank String language,
  @NotBlank String timezone
) {
}
