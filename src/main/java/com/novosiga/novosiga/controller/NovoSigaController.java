package com.novosiga.novosiga.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@RequestMapping("/novosiga")
public class NovoSigaController {
    @GetMapping
    public String index(Model model) {
        return "index";
    }
    
}
