package example.hibernate.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity                       //Marks this class as an entity class
@Table(name = "Passport_Master")
public class Passport {
	
	@Id
	@Column(name = "pp_no" , length =10)
	private String passportNo;
	
	@Column(name = "pp_name" , length =30)
	private String  name;
	
	@Column(name = "pp_exp_date" )
	private LocalDate expiryDate;
	
	public Passport() {
		// TODO Auto-generated constructor stub
		
		
	}

	public Passport(String passportNo, String name, LocalDate expiryDate) {
		super();
		this.passportNo = passportNo;
		this.name = name;
		this.expiryDate = expiryDate;
	}


	public String getPassportNo() {
		return passportNo;
	}


	public void setPassportNo(String passportNo) {
		this.passportNo = passportNo;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public LocalDate getExpiryDate() {
		return expiryDate;
	}


	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	@Override
	public String toString() {
		return "Passport [passportNo=" + passportNo + ", name=" + name + ", expiryDate=" + expiryDate + "]";
	}
	

}
