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
	        </tr>
	    </thead>
	    <tbody>
			
			<br>
	        <c:forEach var="s" items="${sort}">
	            <tr>
	                <td>${s.id}</td>
	                <td>${s.name}</td>
	                <td>${s.age}</td>
	            </tr>
	        </c:forEach>
	    </tbody>
	</table>
	</body>
	</html>

