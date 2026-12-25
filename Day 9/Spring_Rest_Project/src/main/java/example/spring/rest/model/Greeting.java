package example.spring.rest.model;

public class Greeting {
	
	private Integer id;
	private String from;
	private String to;
	private String message;
	
	public Greeting() {
		// TODO Auto-generated constructor stub
	}
	
	public Greeting(Integer id, String from, String to, String message) {
		super();
		this.id = id;
		this.from = from;
		this.to = to;
		this.message = message;
	}
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getFrom() {
		return from;
	}
	
	public void setFrom(String from) {
		this.from = from;
	}
	
	public String getTo() {
		return to;
	}
	
	public void setTo(String to) {
		this.to = to;
	}
	
	public String getMessage() {
		return message;
	}
	
	public void setMessage(String message) {
		this.message = message;
	}

}
