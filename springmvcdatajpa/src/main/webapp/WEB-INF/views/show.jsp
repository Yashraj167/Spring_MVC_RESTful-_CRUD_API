<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
	<%@include file="student.jsp"%>
	<title>Student List</title>
	</head>
	<body>
	<h2>Student records</h2>

	<table border="1">
	    <thead>
	        <tr>
	            <th>ID</th>
	            <th>Name</th>
	            <th>Age</th>
				<th>Update</th>
				<th>Delete</th>
	        </tr>
	    </thead>
	    <tbody>
			
			<br>
	        <c:forEach var="student" items="${students}">
	            <tr>
	                <td>${student.id}</td>
	                <td>${student.name}</td>
	                <td>${student.age}</td>
					<td><a href="update">update</a></td>
					<td><a href="delete">Delete</a></td>
					
	            </tr>
	        </c:forEach>
	    </tbody>
	</table>
	<%@include file="page.jsp"%>
	</body>
	</html>

