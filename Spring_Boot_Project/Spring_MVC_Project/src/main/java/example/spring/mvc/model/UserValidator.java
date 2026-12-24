package example.spring.mvc.model;

public class UserValidator {
	
	public static boolean isValid(User currentUser) {
		boolean success =false;
		String currentId=currentUser.getUserName();
		String currentPwd=currentUser.getPassword();
		if("admin".equals(currentId)&&"asAdmin".equals(currentPwd)) {
			success=true;
		}
		return success;
	}


}
