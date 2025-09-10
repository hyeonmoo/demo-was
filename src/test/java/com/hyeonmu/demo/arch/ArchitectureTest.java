package com.hyeonmu.demo.arch;

import com.hyeonmu.demo.support.domain.BaseEntity;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.domain.JavaModifier;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.hibernate.annotations.SQLDelete;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.base.DescribedPredicate.not;
import static com.tngtech.archunit.core.domain.properties.HasModifiers.Predicates.modifier;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

public class ArchitectureTest {
  
  /**
   * 프로젝트의 모든 클래스 임포팅
   * */
  private final JavaClasses javaClasses = new ClassFileImporter()
    .withImportOption(new ImportOption.DoNotIncludeTests()) // 테스트코드 제외
    .importPackages("com.hyeonmu.demo"); // 검사 패키지 지정
  
  @Test
  void allEntityMustHaveSQLDeleteAnnotation() {
    classes()
      .that().areAssignableTo(BaseEntity.class)
      .and(not(modifier(JavaModifier.ABSTRACT)))
      .should().beAnnotatedWith(SQLDelete.class)
      .because("모든 엔티티는 논리적 삭제를 위해 @SQLDelete 어노테이션을 선언해야 합니다.")
      .check(javaClasses);
  }
  
}
