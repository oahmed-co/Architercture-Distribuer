<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:useBean id="etudiant" class="ma.estn.Etudiant" scope="request">
		<jsp:setProperty name="etudiant" property="firstName" param="Fname"/>
		<jsp:setProperty name="etudiant" property="lastName" param="Lname"/>
	</jsp:useBean>
	
	<jsp:forward page="/TraitementServlet" />
	
</body>
</html>