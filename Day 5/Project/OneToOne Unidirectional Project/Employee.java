package example.hibernate.entity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity               //Marks this class as an entity class
@Table(name = "Employee_Master")
public class Employee {
	
	@Id
	@Column(name = "emp_no ")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer empno;
	
	@Column(name = "emp_name ", length = 30)
	private String name;
	
	@Column(name = "emp_sal ")
	private float salary;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pp_no")   // //This is the foreign key column from Employee master reffering to primary key passport
	private Passport passport;
	
	
	public Employee() {
		// TODO Auto-generated constructor stub
		
	}

	public Employee(Integer empno, String name, float salary, Passport passport) {
		super();
		this.empno = empno;
		this.name = name;
		this.salary = salary;
		this.passport = passport;
	}

	public Integer getEmpno() {
		return empno;
	}

	public void setEmpno(Integer empno) {
		this.empno = empno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public Passport getPassport() {
		return passport;
	}

	public void setPassport(Passport passport) {
		this.passport = passport;
	}


}
