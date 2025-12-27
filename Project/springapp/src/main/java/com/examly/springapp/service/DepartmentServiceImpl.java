package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    @Override
    public Department updateDepartment(Long id, Department updatedDepartment) {
        Department dept = departmentRepository.findById(id).orElse(null);
        if (dept == null) return null;

        dept.setDepartmentName(updatedDepartment.getDepartmentName());
        dept.setContactEmail(updatedDepartment.getContactEmail());
        dept.setContactPhone(updatedDepartment.getContactPhone());

        return departmentRepository.save(dept);
    }

    @Override
    public Page<Department> getDepartmentPage(Pageable pageable) {
        return departmentRepository.findAll(pageable);
    }
}
