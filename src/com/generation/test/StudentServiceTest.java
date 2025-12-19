package com.generation.test;

import com.generation.model.Student;
import com.generation.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService studentService;              /*declaration of service to test*/

    @BeforeEach                                         /* annotation : before each test is run, set up instantiate student service*/
    void setUp(){
        studentService = new StudentService();
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001, John Doe is successfully found.")    /*Annotation: display description of the test*/
    void findStudent() {

//        upon finding 001
        Student student = studentService.findStudent("002");

//        Succeed
        assertNotNull(student,"Student 001 is found");
        assertEquals("John Doe", student.getName(), "Name of the student is John Doe.");


    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001, 002, 003 are subscribed to the platform")
    void isSubscribed() {
        assertTrue(studentService.isSubscribed("001"));
        assertTrue(studentService.isSubscribed("002"));
        assertTrue(studentService.isSubscribed("003"));
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 004 is NOT subscribed to the platform.")
    void isNotSubscribed() {
        assertFalse(studentService.isSubscribed("004"));
    }




}