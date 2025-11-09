package com.example.lab5.Controller;

import com.example.lab5.API.ApiResponse;
import com.example.lab5.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
    ArrayList<Student> student = new ArrayList<>();


    @GetMapping("/get")
    public ArrayList<Student> getTasks() {

        return student;
    }

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student students) {
        student.add(students);
        return new ApiResponse("student add successfully") ;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student students) {
        student.set(index, students);
        return new ApiResponse("student updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index) {
        student.remove(index);
        return new ApiResponse("Student deleted successfully") ;
    }

    @GetMapping("/honors/{id}")
    public ApiResponse isHonors(@PathVariable String id) {
        for (Student stud : student) {
            if (stud.getId().equalsIgnoreCase(id)) {
                double gpa = stud.getGPA();
                if (stud.getGPA() >= 4.50) {
                    return new ApiResponse ("the GPA for : " + stud.getName() + " is First class honors : " + stud.getGPA());

                } else if (stud.getGPA() >= 4.25) {
                    return new ApiResponse ("the GPA for : " + stud.getName() + " is Second class honors : " + stud.getGPA());
                } else {
                    return new ApiResponse("the GPA is for : " + stud.getName() + "is : " + stud.getGPA());

                }
            }
        }
        return new ApiResponse("Student not found");
    }

    @GetMapping("/greater")
    public ArrayList<Student> getStudentGreaterThanOthers() {
        ArrayList<Student> greater = new ArrayList<>();
        double totlStud = 0;
        double avgStud = 0;
        for (Student stud : student) {
            totlStud += stud.getGPA();
            avgStud = totlStud / student.toArray().length;
        }
        for (Student stud : student) {
            if (stud.getGPA()>=avgStud){
                greater.add(stud);
            }
        }
        return greater;
    }
}






