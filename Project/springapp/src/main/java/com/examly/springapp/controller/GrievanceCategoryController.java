package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService grievanceCategoryService;

    // DAY 10 – ADD
    @PostMapping
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(
            @RequestBody GrievanceCategory grievanceCategory) {

        return new ResponseEntity<>(
                grievanceCategoryService.addGrievanceCategory(grievanceCategory),
                HttpStatus.CREATED);
    }

    // DAY 10 – GET ALL
    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllGrievanceCategory() {
        return new ResponseEntity<>(
                grievanceCategoryService.getAllGrievanceCategory(),
                HttpStatus.OK);
    }

    // DAY 10 – GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryById(
            @PathVariable Long id) {

        return new ResponseEntity<>(
                grievanceCategoryService.getGrievanceCategoryById(id),
                HttpStatus.OK);
    }

    // DAY 10 – UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory grievanceCategory) {

        return new ResponseEntity<>(
                grievanceCategoryService.updateGrievanceCategory(id, grievanceCategory),
                HttpStatus.OK);
    }

    // DAY 11 – SEARCH
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(
            @PathVariable String keyword) {

        return new ResponseEntity<>(
                grievanceCategoryService.searchGrievanceCategories(keyword),
                HttpStatus.OK);
    }
}
