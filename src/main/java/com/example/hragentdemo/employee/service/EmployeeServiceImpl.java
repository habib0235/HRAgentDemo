package com.example.hragentdemo.employee.service;

import com.example.hragentdemo.employee.Employee;
import com.example.hragentdemo.employee.EmployeeRepository;
import com.example.hragentdemo.employee.dto.EmployeeCreateDto;
import com.example.hragentdemo.employee.dto.EmployeeDto;
import com.example.hragentdemo.employee.dto.EmployeeUpdateDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    @Override
    public Page<EmployeeDto> listAll(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDto);
    }

    @Override
    public EmployeeDto getById(Long id) {
        return repository.findById(id).map(this::toDto).orElseThrow(() -> new EntityNotFoundException("Employee not found: " + id));
    }

    @Override
    @Transactional
    public EmployeeDto create(EmployeeCreateDto dto) {
        Optional.ofNullable(dto.getEmail()).ifPresent(email -> repository.findByEmail(email).ifPresent(e -> {
            throw new DataIntegrityViolationException("Email already in use");
        }));

        Employee entity = Employee.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .hireDate(dto.getHireDate())
                .salary(dto.getSalary())
                .build();

        Employee saved = repository.save(entity);
        return toDto(saved);
    }

    @Override
    @Transactional
    public EmployeeDto update(Long id, EmployeeUpdateDto dto) {
        Employee e = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee not found: " + id));

        if (dto.getEmail() != null && !dto.getEmail().equals(e.getEmail())) {
            repository.findByEmail(dto.getEmail()).ifPresent(existing -> {
                throw new DataIntegrityViolationException("Email already in use");
            });
            e.setEmail(dto.getEmail());
        }
        if (dto.getFirstName() != null) e.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) e.setLastName(dto.getLastName());
        if (dto.getHireDate() != null) e.setHireDate(dto.getHireDate());
        if (dto.getSalary() != null) e.setSalary(dto.getSalary());

        Employee saved = repository.save(e);
        return toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Employee e = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee not found: " + id));
        repository.delete(e);
    }

    private EmployeeDto toDto(Employee e) {
        return EmployeeDto.builder()
                .id(e.getId())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .hireDate(e.getHireDate())
                .salary(e.getSalary())
                .build();
    }
}

