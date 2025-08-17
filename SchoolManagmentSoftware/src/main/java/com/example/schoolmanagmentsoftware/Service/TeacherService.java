package com.example.schoolmanagmentsoftware.Service;

import com.example.schoolmanagmentsoftware.Api.ApiException;
import com.example.schoolmanagmentsoftware.Model.Teacher;
import com.example.schoolmanagmentsoftware.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher) {
        teacherRepository.save(teacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher t1=teacherRepository.findTeacherById(id);
        if (t1==null) {
            throw new ApiException("Teacher not found");
        }
        teacherRepository.delete(t1);
    }

    public void updateTeacher(Integer id,Teacher teacher) {
        Teacher t1=teacherRepository.findTeacherById(id);
        if (t1==null) {
            throw new ApiException("Teacher not found");
        }
        t1.setName(teacher.getName());
        t1.setAge(teacher.getAge());
        t1.setSalary(teacher.getSalary());
        teacherRepository.save(t1);
    }
}
