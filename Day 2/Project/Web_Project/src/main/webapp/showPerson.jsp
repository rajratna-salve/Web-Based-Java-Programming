
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <body>

        <%-- Loading the Bean of type Person With ID: currentPerson from SESSION Scope --%>

        <jsp:useBean
            id="currentPerson"
            class="example.beans.Person"
            scope="session"/>

        <%--Fetching values of Bean Properties and showing them --%>

        <h2>Person Details Are.</h2>

        <h2>Name: <jsp:getProperty property="name" name="currentPerson"/></h2>

        <h2>Age: <jsp:getProperty property="age" name="currentPerson"/></h2>

        <h2>Weight: <jsp:getProperty property="weight" name="currentPerson"/></h2>

    </body>
</html>
