package com.pixelacademy.spring.projects.repository;

import org.springframework.beans.factory.annotation.Value;

public class TeacherRestController {
    @Value("${teacher.name}")
    private String teacherName;

    @Value("${teacher.subject}")
    private String teacherSubject;

    @Value("${teacher.experience}")
    private String teacherExperience;

    @Value("${teacher.department}")
    private String teacherDepartment;



}
