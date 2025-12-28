<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Máy tính cộng trừ (POST)</h2>
<form action="congtru" method="post">
    <label for="a">Số A:</label>
    <input type="number" name="a" id="a" required><br><br>

    <label for="b">Số B:</label>
    <input type="number" name="b" id="b" required><br><br>

    <label for="op">Phép toán:</label>
    <select name="op" id="op">
        <option value="+">Cộng (+)</option>
        <option value="-">Trừ (-)</option>
    </select><br><br>

    <button type="submit">Tính</button>
</form>
</body>
</html>