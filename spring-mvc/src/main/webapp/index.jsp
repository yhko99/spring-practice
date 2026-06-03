<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <a href="${ pageContext.request.contextPath }/hello/hello.do">hello</a><br>
   <a href="${ pageContext.request.contextPath }/method/method.do">method</a><br>
   <a href="${ pageContext.request.contextPath }/form/joinForm.do">form</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/resBody.do">문자열응답</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/resBody.json">JSON응답</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/resBodyVO.json">JSON VO응답</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/resBodyListVO.json">JSON List VO응답</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/test01.do">Ajax-test01</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/test02.do">Ajax-test01</a><br>
   <a href="${ pageContext.request.contextPath }/ajax/test03.do">Ajax-test01</a><br>
</body>
</html>