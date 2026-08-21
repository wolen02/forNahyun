package com.wolen02.forNahyun.sheet;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.wolen02.forNahyun.test.GoogleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SheetServiceImpl implements SheetService{

    // 구글 인증
    private final GoogleAuthService googleAuthService;

    private SheetRepository sheetRepository;

    @Autowired
    public SheetServiceImpl(GoogleAuthService googleAuthService,SheetRepository sheetRepository) {
        this.googleAuthService = googleAuthService;
        this.sheetRepository = sheetRepository;
    }

    /**
     * @return 리포지토리에서 찾은 모든 행과 열을 출력
     * @throws Exception
     */
    @Override
    public List<List<Object>> getAll() throws Exception {

        Credential credential = googleAuthService.getCredentials();

        return sheetRepository.findAll(credential);
    }


}
