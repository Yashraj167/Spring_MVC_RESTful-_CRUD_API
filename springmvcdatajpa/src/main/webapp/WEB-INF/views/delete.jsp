<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Page Title</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
	<%@include file="student.jsp"%>
	<br>
    <form action = "deletebyid" method = "post">
		Enter the id you want to delete : <input type = "text" name  = "id">
		<input type = "submit">
	</form>
	<br>
</body>
</html>
