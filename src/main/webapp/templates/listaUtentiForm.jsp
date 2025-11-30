<%-- In questo file stampo la lista di tutti gli utenti presenti nel database, in più ho un pulsante per gestire l'eliminazione degli utenti --%>

<div class="card">
	<h1 class="align-center">Lista utenti</h1>
	
	<%-- Qui vedo se nella sessione ho un messaggio di "successo" nell'eliminazione dell'utente --%>
	<c:if test="${not empty sessionScope.eliminaUtente}">
		<p class="success">${sessionScope.eliminaUtente}</p>
		<c:remove var="eliminaUtente" scope="session" />
	</c:if>
	
	<%-- Verifico se non ci sono utenti nella lista "listaUtenti" --%>
	<c:if test="${empty listaUtenti}">
		<p class="align-center mt-20">Al momento non ci sono utenti registrati!</p>
	</c:if>
	
	<%-- Se la lista non è vuota, stampo la lista di utenti in una tabella HTML --%>
	<c:if test="${not empty listaUtenti}">
		<table class="user-listing">
			<thead>
				<tr>
					<th>ID</th>
					<th>Nome</th>
					<th>Cognome</th>
					<th>Azioni</th>
				</tr>
			</thead>
			<tbody>
			
				<%-- Qui uso un ciclo for each jstl sulla listaUtenti e accedo a ogni singola chiave della mappa per stampare i dati degli utenti --%>
				<c:forEach var="utente" items="${listaUtenti}">
					<tr>
						<td>${utente.id}</td>
						<td>${utente.nome}</td>
						<td>${utente.cognome}</td>
						<td>
							<%-- qui aggiungo un form per gestire l'eliminazione dell'utente e uso dei campi "hidden" che riprendo nella servlet --%>
							<%-- per capire se la richiesta è per eliminare un utente --%>
							<form action="" method="POST">
								<input type="hidden" name="idUtente" value="${utente.id}"/>
								<input type="hidden" name="azione" value="eliminaUtente"/>
								
								<input class="primary-btn" type="submit" value="ELIMINA UTENTE"/>
							</form>
						</td>
					</tr>
				</c:forEach>
				
			</tbody>
		</table>

	</c:if>
</div>