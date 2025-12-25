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
	<form action = "sortbymethod" method= "post">
		Sort by property (id, name, age): <input type = "text" name = "sortby">	
		Sort by order (asc, desc): <input type = "text" name = "order">	
			 <input type = "submit">	
	</form>
	
	
</body>
</html>
