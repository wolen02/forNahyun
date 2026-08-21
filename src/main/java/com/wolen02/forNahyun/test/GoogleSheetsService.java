package com.wolen02.forNahyun.test;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoogleSheetsService {

    private final GoogleAuthService googleAuthService;
    private String SPREADSHEET_ID = "14xZIiiU-dUh1ALs6PiVvwMebnABC-EvNmUwLr0Di_hw";
    private String SHEET_RANGE = "강사DB!A1:Z10000";

    // 스프링이 GoogleAuthService를 자동으로 주입해 줍니다.
    public GoogleSheetsService(GoogleAuthService googleAuthService) {
        this.googleAuthService = googleAuthService;
    }

    // 1. 구글 시트 조종기(Sheets 객체)를 만드는 메서드
    private Sheets getSheetsService() throws Exception {
        Credential credential = googleAuthService.getCredentials();

        return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                credential)
                .setApplicationName("forNahyun") // 앱 이름 아무거나 적으셔도 됩니다.
                .build();
    }

    // GoogleSheetsService.java 의 데이터 읽기 메서드를 이렇게 수정합니다.
    public List<List<Object>> getSheetData() throws Exception {
        Sheets sheetsService = getSheetsService();
        String spreadsheetId = SPREADSHEET_ID; // 아까 찾으신 ID를 넣으세요!
        String range = SHEET_RANGE; // 넉넉하게 범위를 잡아줍니다.

        ValueRange response = sheetsService.spreadsheets().values()
                .get(spreadsheetId, range)
                .execute();

        // 이제 텍스트가 아니라, 진짜 데이터 덩어리(List)를 그대로 반환합니다!
        return response.getValues();
    }

}
