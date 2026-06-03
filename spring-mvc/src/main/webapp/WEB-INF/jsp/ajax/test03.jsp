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
	document.addEventListener('DOMContentLoaded', function () {
		let btn = document.querySelector('button')
		btn.addEventListener('click', function() {
			let name = document.Inputform.name.value
			let age = document.Inputform.age.value
			alert(`name :${name} age: ${age}`)
		})
	})
	.then(function(response) {
		return response.json()
	})
	.then(function(data) {
		console.log(data)
		let textbox = document.querySelector('#textbox')
		let msg = `이름 : \${data.name}\n나이 : \${data.age}\n`
		textbox.vlaue += msg
		document.Inputform.name.value = ''
		document.Inputform.age.value = ''
	} 
</script>
</head>
<body>
	<form id="form" name="Inputform">
		이름 : <input type = "text" name = "name" /><br>
		나이 : <input type = "text" name = "age"><br>
	</form>

</body>
</html>