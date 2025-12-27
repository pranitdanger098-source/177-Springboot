package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Grievance;

public interface GrievanceService {

    Grievance add(Grievance grievance);

    List<Grievance> getAll();

    Grievance getById(Long id);

    Grievance update(Long id, Grievance grievance);
}
