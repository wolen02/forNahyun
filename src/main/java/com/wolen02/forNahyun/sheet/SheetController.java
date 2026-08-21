package com.wolen02.forNahyun.sheet;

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



}

