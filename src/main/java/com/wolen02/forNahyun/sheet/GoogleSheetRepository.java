package com.wolen02.forNahyun.sheet;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.wolen02.forNahyun.test.GoogleAuthService;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GoogleSheetRepository implements SheetRepository{

    //    GET https://sheets.googleapis.com/v4/spreadsheets/{spreadsheetId}
    private String SPREADSHEET_ID = "14xZIiiU-dUh1ALs6PiVvwMebnABC-EvNmUwLr0Di_hw";
    private String SHEET_RANGE = "강사DB!A1:S603";

    private Sheets sheetsService;

    @Override
    public List<List<Object>> findAll(Credential credential) throws Exception {

        if(sheetsService == null){
            sheetsService = new Sheets.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    GsonFactory.getDefaultInstance(),
                    credential)
                    .setApplicationName("forNahyun") // 앱 이름 아무거나 적으셔도 됩니다.
                    .build();
        }

        ValueRange response = sheetsService.spreadsheets().values()
                .get(SPREADSHEET_ID, SHEET_RANGE)
                .execute();

        return response.getValues();
    }

//    public int getSize() throws Exception {
//
//        ValueRange response = sheetsService.spreadsheets().values()
//                .get(SPREADSHEET_ID, SHEET_RANGE)
//                .execute();
//
//        // 1. 응답 꾸러미에서 진짜 데이터(values) 리스트만 쏙 꺼냅니다.
//        List<List<Object>> values = response.getValues();
//
//        // 2. 만약 시트가 텅 비어있으면 0을 반환하고, 데이터가 있으면 줄(row) 수를 반환합니다.
//        if (values == null || values.isEmpty()) {
//            return 0;
//        } else {
//            return values.get(1).size(); // 이것이 진짜 데이터의 개수입니다!
//        }
//    }
}
