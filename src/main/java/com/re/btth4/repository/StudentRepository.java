package com.re.btth4.repository;

import com.re.btth4.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class StudentRepository {

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idCounter.getAndIncrement());
        }
        students.put(student.getId(), student);
        return student;
    }

    public List<Student> findAll() {
        return students.values().stream().collect(Collectors.toList());
    }

    public Student findById(Long id) {
        return students.get(id);
    }

    public Student update(Long id, Student student) {
        student.setId(id);
        students.put(id, student);
        return student;
    }

    public void deleteById(Long id) {
        students.remove(id);
    }

    public boolean existsById(Long id) {
        return students.containsKey(id);
    }
}
