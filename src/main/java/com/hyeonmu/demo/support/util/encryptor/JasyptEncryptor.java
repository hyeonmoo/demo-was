package com.hyeonmu.demo.support.util.encryptor;


import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.iv.RandomIvGenerator;
import org.jasypt.salt.RandomSaltGenerator;

public class JasyptEncryptor {
  
  private final StandardPBEStringEncryptor encryptor;
  
  /** 생성자: 암/복호화 시 사용할 비밀 키를 주입받는다. */
  public JasyptEncryptor(String secretKey) {
    encryptor = new StandardPBEStringEncryptor();
    encryptor.setPassword(secretKey);
    encryptor.setAlgorithm("PBEWITHHMACSHA512ANDAES_256");
    encryptor.setKeyObtentionIterations(1000);
    encryptor.setSaltGenerator(new RandomSaltGenerator());
    encryptor.setIvGenerator(new RandomIvGenerator());
    encryptor.setStringOutputType("base64");
  }
  
  /** 암호화 메서드 */
  public String encrypt(String plainText) {
    return encryptor.encrypt(plainText);
  }
  
  /** 복호화 메서드 */
  public String decrypt(String cipherText) {
    return encryptor.decrypt(cipherText);
  }
  
}
