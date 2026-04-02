<%-- 
    Document   : loginjsp
    Created on : Jan 24, 2026, 6:03:00 PM
    Author     : meetpanchal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h2><center> Login </h2>
                        <form method="post" action="LoginServlet">
                            <br>
                            Username: <input type="text" name="username"> <br>
                            Password: <input type="text" name="password"> <br>
                            <input type="submit">
                        </form>
       </center> 
    </body>
</html>
