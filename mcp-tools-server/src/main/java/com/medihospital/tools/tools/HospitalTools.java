package com.medihospital.tools.tools;

import com.medihospital.tools.entity.Department;
import com.medihospital.tools.service.IHospitalService;
import lombok.AllArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;

@Component
@AllArgsConstructor
public class HospitalTools {

    private final IHospitalService service;

    @McpTool(name = "getDepartments",
            description = "Lists the hospital departments and their location. Does not give bed figures.")
    public List<Department> getDepartments() { return service.getDepartments(); }

    @McpTool(name = "getBedOccupancy",
            description = "Current occupied beds, available beds and occupancy rate per department, from MySQL. "
                    + "Use for bed numbers. Does not explain definitions or procedures.")
    public List<Map<String, Object>> getBedOccupancy() { return service.getOccupancy(); }
}
