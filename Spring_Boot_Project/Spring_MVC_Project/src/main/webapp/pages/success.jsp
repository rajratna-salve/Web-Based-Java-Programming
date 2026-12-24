<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

	<body>
	
		<%
		
			Object currentUser = session.getAttribute("loggedInUser");
		%>
		<h1 style ="color:green" >
			
			Welcome <%=currentUser %>
			Congratulations !!, You are IN :
			
		</h1>
		
	</body>
	
</html>