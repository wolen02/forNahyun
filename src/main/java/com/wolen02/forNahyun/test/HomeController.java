package com.wolen02.forNahyun.test;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final GoogleSheetsService googleSheetsService;

    public HomeController(GoogleSheetsService googleSheetsService) {
        this.googleSheetsService = googleSheetsService;
    }

    @GetMapping("/home")
    public String homeController(Model model) {
        try {
            // 1. 서비스에서 데이터를 가져옵니다.
            List<List<Object>> sheetData = googleSheetsService.getSheetData();

            // 2. "sheetData"라는 이름표를 붙여서 타임리프(HTML)로 데이터를 보냅니다.
            model.addAttribute("sheetData", sheetData);

            // 3. resources/templates 폴더 안의 "sheet.html" 파일을 화면에 띄웁니다!
            return "sheet";

        } catch (Exception e) {
            e.printStackTrace();
            return "error"; // 에러가 나면 error.html을 띄웁니다.
        }
    }

}
