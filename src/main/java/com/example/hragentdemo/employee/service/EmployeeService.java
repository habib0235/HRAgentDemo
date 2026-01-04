package com.example.hragentdemo.employee.service;

import com.example.hragentdemo.employee.dto.EmployeeCreateDto;
import com.example.hragentdemo.employee.dto.EmployeeDto;
import com.example.hragentdemo.employee.dto.EmployeeUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {
    Page<EmployeeDto> listAll(Pageable pageable);

    EmployeeDto getById(Long id);

    EmployeeDto create(EmployeeCreateDto dto);

    EmployeeDto update(Long id, EmployeeUpdateDto dto);

    void delete(Long id);

}

