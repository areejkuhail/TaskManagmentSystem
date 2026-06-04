package com.example.enrollment;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/enroll")
public class EnrollmentController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/{userId}/{courseId}")
    public String enroll(@PathVariable String userId,
                         @PathVariable String courseId) {

        // 1. Get User from User Service
        String user = restTemplate.getForObject(
                "http://localhost:8081/users/" + userId,
                String.class);

        // 2. Get Course from Course Service
        String course = restTemplate.getForObject(
                "http://localhost:8082/courses/" + courseId,
                String.class);

        // 3. Final result
        return "Enrollment Successful 👌\nUser: "
                + user + "\nCourse: " + course;
    }
}