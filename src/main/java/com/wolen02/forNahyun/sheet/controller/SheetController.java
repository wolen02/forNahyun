package com.wolen02.forNahyun.sheet.controller;

import com.wolen02.forNahyun.drive.DriveQuickstart;
import com.wolen02.forNahyun.sheet.Service.SheetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class SheetController {

    SheetService sheetService;

    public SheetController(SheetService sheetService) {
        this.sheetService = sheetService;
    }

    @GetMapping("spreadSheet")
    public String getSpreadSheet(Model model) throws Exception {

        List<List<Object>> sheetData = sheetService.getAll();

        model.addAttribute("sheetData", sheetData);

        return "sheet";
    }

    @GetMapping("searchFile")
    public String getFiles(){

//        DriveQuickstart driveQuickstart = new DriveQuickstart();

        return "searchFile";
    }

    @GetMapping("resultFiles")
    public String showResultFiles(){

//        DriveQuickstart driveQuickstart = new DriveQuickstart();

        return "resultFiles";
    }

}

