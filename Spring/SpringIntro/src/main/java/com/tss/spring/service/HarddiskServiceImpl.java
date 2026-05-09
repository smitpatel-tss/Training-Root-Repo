package com.tss.spring.service;

import com.tss.spring.model.Harddisk;
import org.springframework.stereotype.Service;

@Service
public class HarddiskServiceImpl implements HarddiskService {

    private Harddisk harddisk;

    public HarddiskServiceImpl(Harddisk harddisk){
        this.harddisk=harddisk;
    }

    @Override
    public Harddisk getHardDisk() {
        return harddisk;
    }
}
