<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${ pageContext.request.contextPath }/form/join.do" method="post">
		ID : <input type="text" name="id"><br>
		PASSWORD : <input type="text" name="password"><br>
		NAME : <input type="text" name="name"><br>
		<button type="submit">전송</button>
	</form>
</body>
</html>