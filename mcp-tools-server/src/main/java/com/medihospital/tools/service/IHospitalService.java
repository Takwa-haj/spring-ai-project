package com.medihospital.tools.service;

import com.medihospital.tools.entity.*;
import java.util.List;
import java.util.Map;

public interface IHospitalService {
    List<Department> getDepartments();
    List<Bed> getBeds();
    Bed saveBed(Bed bed);
    Bed updateBed(Long id, Bed bed);
    void deleteBed(Long id);
    List<Map<String, Object>> getOccupancy();
}
