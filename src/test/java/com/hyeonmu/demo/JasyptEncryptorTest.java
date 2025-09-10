package com.hyeonmu.demo;

import com.hyeonmu.demo.support.util.encryptor.JasyptEncryptor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class JasyptEncryptorTest {
  
  @Test
  @DisplayName("Jasypt 암/복호화 테스트")
  void jasyptEncrypt() {
    String secretKey = "hyeonmoodemo";
    JasyptEncryptor jasypt = new JasyptEncryptor(secretKey);
    String plainText = "jdbc:mysql://localhost:3306/demo?serverTimezone=UTC";
    String encryptedText = jasypt.encrypt(plainText);
    System.out.println("암호화 된 값 : " + encryptedText);
    String decryptedText = jasypt.decrypt(encryptedText);
    System.out.println("복호화 된 값 : " + decryptedText);
    System.out.println("**************************************************");
    plainText = "demouser";
    encryptedText = jasypt.encrypt(plainText);
    System.out.println("암호화 된 값 : " + encryptedText);
    decryptedText = jasypt.decrypt(encryptedText);
    System.out.println("복호화 된 값 : " + decryptedText);
    System.out.println("**************************************************");
    plainText = "demo!user@2025#";
    encryptedText = jasypt.encrypt(plainText);
    System.out.println("암호화 된 값 : " + encryptedText);
    decryptedText = jasypt.decrypt(encryptedText);
    System.out.println("복호화 된 값 : " + decryptedText);
  }
  
}
