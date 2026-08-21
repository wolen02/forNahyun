package com.wolen02.forNahyun.sheet;

import com.wolen02.forNahyun.test.GoogleAuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class GoogleSheetRepositoryTest {

    @Test
    @DisplayName("스프레드 시트에 있는 데이터 사이즈 정보를 가져올 수 있는지 확인")
    void checkSheetSize() throws Exception {

        GoogleAuthService googleAuthService = new GoogleAuthService();

        GoogleSheetRepository sheetRepository = new GoogleSheetRepository(googleAuthService);

        System.out.println("sheetSize = " + sheetRepository.getSize());

    }

}