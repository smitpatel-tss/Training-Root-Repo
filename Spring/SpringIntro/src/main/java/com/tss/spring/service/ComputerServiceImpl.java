package com.tss.spring.service;

import com.tss.spring.model.Computer;
import org.springframework.stereotype.Service;

@Service
public class ComputerServiceImpl implements ComputerService{
    private Computer computer;

    public ComputerServiceImpl(Computer computer) {
        this.computer = computer;
    }

    @Override
    public Computer getComputer() {
        return computer;
    }
}
