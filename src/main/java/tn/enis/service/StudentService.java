package tn.enis.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tn.enis.dto.StudentDto;
import tn.enis.exception.StudentNotFoundException;

@Service
public class StudentService {
	private List<StudentDto> students = new ArrayList<>();

	public StudentService() {
		students.add(new StudentDto(1, "faten"));
		students.add(new StudentDto(2, "nada"));

	}

	public void save(StudentDto studentDto) {
		students.add(studentDto);
		System.out.println(studentDto);

	}

	public List<StudentDto> findAll() {
		return students;

	}

	public void deleteById(Integer id) {
		students.removeIf(obj -> obj.getId().equals(id));

	}
	public void update(StudentDto studentDto) {
		students.set(students.indexOf(studentDto),studentDto);

	}


	public StudentDto findById(Integer id) {

		return students.stream().filter(obj -> obj.getId().equals(id)).findFirst()

				.orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));

	}
}
