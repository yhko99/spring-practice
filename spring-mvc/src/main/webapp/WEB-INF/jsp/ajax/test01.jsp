<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	#msgView {
		border: 1px solid red;
		width: 500px;
		height: 200px;
	}
</style>
<script>
	// http://localhost:8080/spring-mvc/ajax/resBody.do 비동기 통신요청	
	document.addEventListener('DOMContentLoaded', function() {
		let btn = document querySelector('button')
		btn.addEventListener('click', function() {
			// 1.비동기통신 요청
			fetch('${pageContext.request.contextPath}/ajax/resBody.do')
			// 2. 서버응답이 완료시
			.then(function(response) {
				return response.text()  	//서버응답을 문자열 변환
				// return response.json()	// 서버응답을 json객체로 변환
			})
			// 3. text() or json() 변환 후 
			.then(function(data) {
				console.log(data)
				let msgView = document.getElementById("msgView")
				msgView.innerHTML += data
			})
			// 2 or 3이 실패시
			.catch(function(error) {
				console.log(error)
				alert('서버 응답 실패...')
			})
		})
	})
</script>
</head>
<body>
	<h2>서버에서 받은 메세지</h2>
	<div id="msgView"></div>
	<button>서버에 자료 요청</button>
</body>
</html>