package com.medihospital.tools.service;

import com.medihospital.tools.entity.*;
import com.medihospital.tools.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@AllArgsConstructor
public class HospitalServiceImpl implements IHospitalService {

    private final DepartmentRepository departmentRepository;
    private final BedRepository bedRepository;

    public List<Department> getDepartments() { return departmentRepository.findAll(); }

    public List<Bed> getBeds() { return bedRepository.findAll(); }

    public Bed saveBed(Bed bed) { return bedRepository.save(bed); }

    public Bed updateBed(Long id, Bed bed) {
        Bed existing = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found: " + id));
        existing.setNumber(bed.getNumber());
        existing.setStatus(bed.getStatus());
        existing.setDepartment(bed.getDepartment());
        return bedRepository.save(existing);
    }

    public void deleteBed(Long id) { bedRepository.deleteById(id); }

    // Computed in Java: the LLM never does the arithmetic
    public List<Map<String, Object>> getOccupancy() {
        List<Bed> beds = bedRepository.findAll();
        return departmentRepository.findAll().stream().map(d -> {
            List<Bed> own = beds.stream()
                    .filter(b -> b.getDepartment().getId().equals(d.getId())).toList();
            long occupied = own.stream().filter(b -> "OCCUPIED".equals(b.getStatus())).count();
            long available = own.stream().filter(b -> "AVAILABLE".equals(b.getStatus())).count();
            long operational = occupied + available;
            double rate = operational == 0 ? 0 : Math.round(1000.0 * occupied / operational) / 10.0;
            return Map.<String, Object>of("department", d.getName(), "occupiedBeds", occupied,
                    "availableBeds", available, "occupancyRatePercent", rate);
        }).toList();
    }
}
