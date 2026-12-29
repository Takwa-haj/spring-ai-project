package com.medihospital.tools;

import com.medihospital.tools.entity.*;
import com.medihospital.tools.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpToolsServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpToolsServerApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(DepartmentRepository departments, BedRepository beds) {
        return args -> {
            if (departments.count() > 0) return;
            String[] names = {"Cardiology", "Pediatrics", "Surgery"};
            int[] occupied = {6, 3, 5};   // synthetic data, 8 beds each
            for (int i = 0; i < names.length; i++) {
                Department d = departments.save(Department.builder()
                        .name(names[i]).location("Floor " + (i + 1)).build());
                for (int n = 1; n <= 8; n++) {
                    beds.save(Bed.builder().number(names[i].charAt(0) + "-" + n)
                            .status(n <= occupied[i] ? "OCCUPIED" : "AVAILABLE")
                            .department(d).build());
                }
            }
        };
    }
}
