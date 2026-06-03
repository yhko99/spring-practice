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
		btn.addEventListener('click', async function() {
			// 비동기통신 요청
			let response = await fetch('${pageContext.request.contextPath}/ajax/resBody.do')
			if(response.ok) {
				let data = await response.text()
				let msgView = document.querySelector('msgView')
				msgView.innerHTML = data
			} else {
				//alert(response.status)
				throw new Error(response.status)
			}
			}catch(error) {
				alert(error)
			}
		}
			
</script>
</head>
<body>
	<h2>서버에서 받은 메세지</h2>
	<div id="msgView"></div>
	<button>서버에 자료 요청</button>
</body>
</html>