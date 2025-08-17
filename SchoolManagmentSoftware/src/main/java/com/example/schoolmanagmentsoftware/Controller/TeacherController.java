package com.example.schoolmanagmentsoftware.Controller;

import com.example.schoolmanagmentsoftware.Api.ApiResponse;
import com.example.schoolmanagmentsoftware.Model.Teacher;
import com.example.schoolmanagmentsoftware.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/TEACHER")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping("/GET")
    public ResponseEntity<?> getTeachers(){
        return ResponseEntity.ok().body(teacherService.getTeachers());
    }

    @PostMapping("/ADD")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher){
        teacherService.addTeacher(teacher);
        return ResponseEntity.ok().body(new ApiResponse("Teacher added successfully"));
    }
    @PutMapping("/UPDATE/{id}")
    public ResponseEntity<?> updateTeacher(@RequestBody @Valid Teacher teacher,@PathVariable Integer id){
        teacherService.updateTeacher(id,teacher);
        return ResponseEntity.ok().body(new ApiResponse("Teacher updated successfully"));
    }
    @DeleteMapping("/DELETE/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok().body(new ApiResponse("Teacher deleted successfully"));
    }

}
