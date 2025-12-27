package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl
        implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;

    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory grievanceCategory) {
        return grievanceCategoryRepository.save(grievanceCategory);
    }

    @Override
    public List<GrievanceCategory> getAllGrievanceCategory() {
        return grievanceCategoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getGrievanceCategoryById(Long id) {
        return grievanceCategoryRepository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(
            Long id,
            GrievanceCategory grievanceCategory) {

        GrievanceCategory existing =
                grievanceCategoryRepository.findById(id).orElse(null);

        if (existing == null) return null;

        existing.setCategoryName(grievanceCategory.getCategoryName());
        existing.setDescription(grievanceCategory.getDescription());

        return grievanceCategoryRepository.save(existing);
    }

    @Override
    public List<GrievanceCategory> searchGrievanceCategories(String keyword) {
        return grievanceCategoryRepository
                .findByCategoryNameContainingIgnoreCase(keyword);
    }
}
