package com.medihospital.tools.controller;

import com.medihospital.tools.entity.*;
import com.medihospital.tools.service.IHospitalService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
@AllArgsConstructor
public class HospitalController {

    private final IHospitalService service;

    @GetMapping("/departments")
    public List<Department> departments() { return service.getDepartments(); }

    @GetMapping("/beds")
    public List<Bed> beds() { return service.getBeds(); }

    @PostMapping("/beds")
    public Bed create(@RequestBody Bed bed) { return service.saveBed(bed); }

    @PutMapping("/beds/{id}")
    public Bed update(@PathVariable Long id, @RequestBody Bed bed) { return service.updateBed(id, bed); }

    @DeleteMapping("/beds/{id}")
    public void delete(@PathVariable Long id) { service.deleteBed(id); }
}
