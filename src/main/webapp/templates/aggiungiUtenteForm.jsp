<%-- Questo è il form per eliminare un utente --%>
<div class="card">
	<h1 class="align-center">Inserisci uno studente</h1>

	<div class="form-constrained">
	
		<%-- Qui inizia il form con i dati per aggiungere un utente, attenzione agli attributi "action" e "method" --%>
		<form action="" method="POST">
	
			<%-- Qui verifico se nella sessione ho il messaggio di successo per l'utente aggiunto --%>
			<c:if test="${not empty sessionScope.success}">
				<p class="success">${sessionScope.success}</p>
				
				<%-- subito dopo pulisco la sessione --%>
				<c:remove var="success" scope="session" />
			</c:if>
			
			<%-- Verifico se ci sono errori di validazione (vedi la servlet per capire da dove deriva l'oggetto "errori") --%>
			<c:if test="${not empty errori}">
				<div>
					<c:forEach var="errore" items="${errori}">
						<p class="error">${errore.value}</p>
					</c:forEach>
				</div>
			</c:if>
		
			<%-- Qui ho i campi del form che invio alla servlet --%>
			<p class="form-row">
				<label>Nome</label>
				<input type="text" name="nome" placeholder="Inserisci il tuo nome">
			</p>
			
			<p class="form-row">
				<label>Cognome</label>
				<input type="text" name="cognome" placeholder="Inserisci il tuo cognome">
			</p>
			
			<button type="submit">Salva utente</button>
		</form>
	</div>
</div>