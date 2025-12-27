package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api")
public class GrievanceController {

    @Autowired
    private GrievanceService service;

    @PostMapping("/grievances")
    public ResponseEntity<?> add(@RequestBody(required = false) Grievance g) {
        if (g == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(service.add(g), HttpStatus.CREATED);
    }

    @GetMapping("/grievances")
    public ResponseEntity<?> getAll() {
        List<Grievance> list = service.getAll();
        if (list.isEmpty()) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/grievances/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Grievance g = service.getById(id);
        if (g == null)
            return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(g, HttpStatus.OK);
    }

    @PutMapping("/grievances/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Grievance g) {
        return new ResponseEntity<>(service.update(id, g), HttpStatus.OK);
    }

    @DeleteMapping("/grievances/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
