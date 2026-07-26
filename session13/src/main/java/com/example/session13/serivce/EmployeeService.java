package com.example.session13.serivce;

import com.example.session13.dto.request.EmployeeCreateDTO;
import com.example.session13.entity.Employee;
import com.example.session13.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final CloudinaryService cloudinaryService;

    public Employee create(EmployeeCreateDTO dto) {

        if(employeeRepository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Email đã tồn tại");
        }

        String imageUrl =
                cloudinaryService.upload(dto.getAvatarFile());

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .avatarUrl(imageUrl)
                .build();

        return employeeRepository.save(employee);

    }

}
