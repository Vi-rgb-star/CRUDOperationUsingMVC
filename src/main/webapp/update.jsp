<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Update Movie</h1>
<form action="update" method="post">

<input type="number" name="id" placeholder="Enter Movie id"><br></br>
<input type="text" name="name" placeholder="Enter Movie name"><br><br>
<input type="text" name="actor" placeholder="Enter actor name"><br><br>
<input type="text" name="actress" placeholder="Enter actress name"><br><br>
<button type="submit">Update Movie</button>
</form>
</body>
</html>