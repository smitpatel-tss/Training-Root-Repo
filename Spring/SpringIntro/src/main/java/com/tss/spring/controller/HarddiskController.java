package com.tss.spring.controller;

import com.tss.spring.model.Harddisk;
import com.tss.spring.service.HarddiskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class HarddiskController {
    private HarddiskService harddiskService;

    public HarddiskController(HarddiskService harddiskService){
        this.harddiskService = harddiskService;
    }
    @GetMapping("/harddisk")
    Harddisk getHarddisk(){
        return harddiskService.getHardDisk();
    }
}
