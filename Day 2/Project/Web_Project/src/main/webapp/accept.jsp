<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>

	<body>
	
		<%-- 
			Checking the Country of Origin 
			If it is India go to welcome.jsp otherwise redirect to entry.html 
		--%>
		<%
			String countryOfOrigin = request.getParameter("country");
		
			if("India".equals(countryOfOrigin))
			{
			
		%>
				<jsp:forward page="welcome.jsp">
					<jsp:param value="Please Welcome" name="greeting"/>
				
				</jsp:forward>
		<%
			}
			else{
		%>
				<h2>Entered Country is Invalid, try again !!</h2>
				
				<jsp:include page="entry.html"/>
				
		<%
			}
		%>
	</body>
	
</html>