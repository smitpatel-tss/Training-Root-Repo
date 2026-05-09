package com.techlabs.employeeapp.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class ChangeDeptReq {

    private Long departmentId;
    private Long employeeId;
}
