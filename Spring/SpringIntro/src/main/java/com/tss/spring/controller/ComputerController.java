package com.tss.spring.controller;

import com.tss.spring.model.Computer;
import com.tss.spring.service.ComputerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class ComputerController {
    private ComputerService computerService;

    public ComputerController(ComputerService computerService) {
        this.computerService = computerService;
    }
    @GetMapping("/computer")
    Computer getComputer(){
        return computerService.getComputer();
    }
}
