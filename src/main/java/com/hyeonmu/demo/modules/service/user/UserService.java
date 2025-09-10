package com.hyeonmu.demo.modules.service.user;

import com.hyeonmu.demo.modules.domain.user.User;
import com.hyeonmu.demo.modules.domain.user.UserRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UserService {
  
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  
  public User join() {
    return null;
  }
  
  public User findByUid(@NonNull String uid) {
    return null;
  }
}
