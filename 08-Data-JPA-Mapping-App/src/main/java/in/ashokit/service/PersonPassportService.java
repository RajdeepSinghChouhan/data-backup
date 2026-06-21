package in.ashokit.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Passport;
import in.ashokit.entity.Person;
import in.ashokit.repository.PersonRepository;

@Service
public class PersonPassportService {
	@Autowired
	private PersonRepository personRepo;
	
	public void savePersonWithPassword()
	{
		Passport passport = new Passport();
		passport.setPassportNum("K8HkHK6");
		passport.setIssuedDate(LocalDate.now());
		passport.setExpDate(LocalDate.now().plusYears(10));
		
		Person person = new Person();
		person.setName("John");
		person.setDob(LocalDate.now().minusYears(20));
		person.setGender("Male");
		
		//association Mapping
		person.setPassport(passport);
		passport.setPerson(person);
		
		//saving data
		personRepo.save(person);
	}
	public void getPerson(Integer id)
	{
		Optional<Person> byId = personRepo.findById(id);
		System.out.println(byId.get().getName());
	}
}
