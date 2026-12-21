<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>

<html>

	<body>
	
		<%
			String personName = request.getParameter("name");
		String greetingValue = request.getParameter("greeting");
		%>
		
		<h2>Hey <%= personName %>, <%= greetingValue %></h2>
		
	</body>
	
</html>