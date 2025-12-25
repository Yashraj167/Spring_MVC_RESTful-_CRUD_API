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
	        <c:forEach var="p" items="${p1}">
	            <tr>
	                <td>${p.id}</td>
	                <td>${p.name}</td>
	                <td>${p.age}</td>
	            </tr>
	        </c:forEach>
	    </tbody>
	</table>
	<%@include file="page.jsp"%>
	</body>
	</html>

