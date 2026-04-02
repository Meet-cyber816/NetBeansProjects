<%-- 
    Document   : number
    Created on : Feb 19, 2026, 9:33:03 AM
    Author     : meetpanchal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>< 
* Connection #0 to host 127.0.0.1 left intact
{"token":"eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtZWV0IiwiZXhwIjoxNzcxNDgyMTk5fQ.8oo1XlVAqn1zAbD6Xx5A1mirEXq0mQIgc2jxk8DO7Gg"}⏎                    ➜  ~ curl -X GET http://127.0.0.1:3300/protected -H "Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtZWV0IiwiZXhwIjoxNzcxNDgyMTk5fQ.8oo1XlVAqn1zAbD6Xx5A1mirEXq0mQIgc2jxk8DO7Gg"  -v
Note: Unnecessary use of -X or --request, GET is already inferred.
*   Trying 127.0.0.1:3300...
* Connected to 127.0.0.1 (127.0.0.1) port 3300
* using HTTP/1.x
> GET /protected HTTP/1.1
> Host: 127.0.0.1:3300
> User-Agent: curl/8.15.0
> Accept: */*
> Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtZWV0IiwiZXhwIjoxNzcxNDgyMTk5fQ.8oo1XlVAqn1zAbD6Xx5A1mirEXq0mQIgc2jxk8DO7Gg
> 
* Request completely sent off
< HTTP/1.1 200 OK
< content-type: text/plain; charset=utf-8
< content-length: 36
< date: Thu, 19 Feb 2026 06:13:41 GMT
< 
* Connection #0 to host 127.0.0.1 left intact
Welcome meet, you are authenticated!⏎                                                                                                                       ➜  ~ 

        <form method="post" action="example.jsp"> 
            Enter a number:
            <input type="number" name="num">
            <input type="submit" value="Send">
        </form>
 
    </body>
</html>
