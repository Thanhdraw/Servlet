<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<c:choose>
		<c:when test="${not empty error}">
			<h3 style="color: red;">${error}</h3>
		</c:when>
		<c:otherwise>
			<h3>${a}${op}${b}= ${result}</h3>
		</c:otherwise>
	</c:choose>
	<br>
	<a href="congtru.jsp">Quay lại</a>
</body>
</html>