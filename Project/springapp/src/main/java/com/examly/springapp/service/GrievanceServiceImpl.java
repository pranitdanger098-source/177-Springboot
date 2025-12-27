package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance add(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAll() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getById(Long id) {
        return grievanceRepository.findById(id).orElse(null);
    }

    @Override
    public Grievance update(Long id, Grievance grievance) {
        Grievance existing = grievanceRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setTitle(grievance.getTitle());
        existing.setDescription(grievance.getDescription());
        existing.setPriority(grievance.getPriority());
        existing.setComplainant(grievance.getComplainant());
        existing.setGrievanceCategory(grievance.getGrievanceCategory());

        return grievanceRepository.save(existing);
    }
}
