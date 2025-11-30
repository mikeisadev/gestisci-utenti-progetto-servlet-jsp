<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Servlet web app per gestire utenti</title>
	
	<link rel="stylesheet" href="/css/index.css">
	<script src="/js/esempio.js"></script>
</head>
<body>
    <div class="container">
    	<%-- Questo è un commento in JSP --%>
    	
    	<%-- Qui importo i due file "aggiungiUtenteForm" e "listaUtentiForm" dalla cartella "templates"--%>
		<%@ include file="templates/aggiungiUtenteForm.jsp" %>
		
		<%@ include file="templates/listaUtentiForm.jsp" %>
    </div>
    
  </body>
</html>
