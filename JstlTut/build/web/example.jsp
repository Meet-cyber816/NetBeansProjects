<%-- 
    Document   : example
    Created on : Feb 19, 2026, 9:26:44 AM
    Author     : meetpanchal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    
   <c:set var="number" value="${param.num+0}"/>    
        <c:if test="${number%2==0}">
            <c:out value="Even"/>
        </c:if>
        <br>
        <c:forEach var="i" begin="1" end="${number}">
            <c:forEach var="j" begin="1" end="${i}">
                <c:out value="${j}"/>
            </c:forEach>    <br>
        </c:forEach>
    

