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
    <h2>Khảo sát sở thích</h2>
    <form action="SurveyServlet" method="post">
        <label for="name">Tên của bạn:</label><br>
        <input type="text" name="name" id="name" placeholder="Nhập tên" required><br><br>

        <label>Sở thích:</label><br>
        <input type="checkbox" name="hobby" value="Game"> Game<br>
        <input type="checkbox" name="hobby" value="Music"> Music<br>
        <input type="checkbox" name="hobby" value="Sport"> Sport<br><br>

        <button type="submit">Gửi khảo sát</button>
    </form>
</div>
</body>
</html>