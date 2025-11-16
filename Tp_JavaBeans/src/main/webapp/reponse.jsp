<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>final page</title>
</head>
<body>
	<h2>Resultat traitement</h2>
	
	<ul>
	<jsp:useBean id="etudiant" type="ma.estn.Etudiant" scope="request" />
    <li>FirstName : <jsp:getProperty name="etudiant" property="firstName" /></li>
    <li>LastName  : <jsp:getProperty name="etudiant" property="lastName" /></li>
    <li>Note   : <jsp:getProperty name="etudiant" property="note" /></li>
  </ul>

  <p>
    <a href="index.jsp">⟵ Retour au formulaire</a>
  </p>
</body>
</html>