package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.pojo.Student;
import in.ashokit.repo.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	public void saveStudent()
	{
		Student s = new Student();
		s.setId(102);
		s.setName("Ashok");
		s.setCity("HYD");
		int c = studentRepository.save(s);
		System.out.println("no of rows affected: "+c);
	}
	
	public void getStudentById(Integer id)
	{
		Student student = studentRepository.findById(id);
		System.out.println(student);
	}
	
	public void getAllStudents() {
		List<Student> all = studentRepository.findAll();
		all.forEach(System.out::println);
	}
}
