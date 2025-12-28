<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<div class="container">
    <h2>Chọn màu nền trang</h2>
    <form action="ColorServlet" method="get">
        <select name="color">
            <option value="">--Chọn màu--</option>
            <option value="red">Đỏ</option>
            <option value="blue">Xanh</option>
            <option value="green">Lá</option>
        </select><br><br>
        <button type="submit">Đổi màu</button>
    </form>
</div>
</body>
</html>