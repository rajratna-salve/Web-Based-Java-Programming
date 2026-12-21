<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<body>
		<%-- Populating a pErson bean and putting it into SESSION scope --%>
		<jsp:useBean 
		id="currentPerson"
		class ="example.beans.Person"
		scope="session"/>
		
		<%--Setting values for all properties of the bean --%>
		<jsp:setProperty property="*" name="currentPerson"/>
		
		<%--Generating the response --%>
		
		<h2>Person Created.</h2>
		<h2>TO view details, please
		 <a href="showPerson.jsp"> Click here.</a></h2>
	</body>
</html>