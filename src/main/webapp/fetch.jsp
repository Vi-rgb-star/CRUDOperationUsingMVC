<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="java.util.List" %>
<%@ page import="com.crud.entity.Movie" %>

<%
List<Movie> movies =
(List<Movie>)request.getAttribute("movies");

for(Movie m : movies){
%>

<h1><%= m.getName() %></h1>
<h1><%= m.getActor() %></h1>
<h1><%=m.getActress() %></h1>
<%
}
%>
</body>
</html>