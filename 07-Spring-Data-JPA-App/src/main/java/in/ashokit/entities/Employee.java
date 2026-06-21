package in.ashokit.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.Data;

@Data
@Entity
public class Employee {
	@Id
//	@GeneratedValue(strategy = GenerationType.UUID)
//	@GeneratedValue(strategy = GenerationType.IDENTITY) for mySql
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_seq")
	@SequenceGenerator(
	    name = "id_seq",
	    sequenceName = "id_seq",    
	    allocationSize = 1
	)
	private Integer id;
	private String name;
	private Double salary;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime dateCreated;
	
	@UpdateTimestamp
	@Column(insertable=false)
	private LocalDateTime lastUpdated;
	
	
	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Double getSalary() {
		return salary;
	}


	public void setSalary(Double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", dateCreated=" + dateCreated
				+ ", lastUpdated=" + lastUpdated + "]";
	}	
}
