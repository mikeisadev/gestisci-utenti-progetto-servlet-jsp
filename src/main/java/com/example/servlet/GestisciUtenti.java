package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.sql.PreparedStatement;

import com.example.DatabaseConnection;

/**
 * Implementazione classe Servlet per gestire gli utenti
 * 
 * NOTA: vedi il decorator @WebServlet? tra parentesi è indicata una stringa vuota (""), questo è stato fatto per gestire
 * tutte le richieste della home page che in questo progetto puntano sul file index.jsp.
 */
@WebServlet("")
public class GestisciUtenti extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
		
    public GestisciUtenti() {
        super();
    }
    	
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { 
    	/**
    	 * Preparo la QUERY SQL per prendere tutti gli utenti nella tabella "utenti" del database "javatest"
    	 */
    	String query = "SELECT * FROM javatest.utenti;";
    	
    	/**
    	 * Inizializzo una lista di mappe per contenere tutti gli utenti.
    	 */
    	List<Map<String, String>> listaUtenti = new ArrayList<>();
    	
    	/**
    	 * Avvio un blocco try/catch.
    	 * 
    	 * NOTA: posso usare le parentesi tonde dopo la parola "try", dentro queste parentesi avvio la connessione al database e avvio la query.
    	 */
    	try (
    			Connection conn = DatabaseConnection.init();
    			Statement stmt = conn.createStatement();
    			ResultSet rs = stmt.executeQuery(query);
    	) {
    		
    		/**
    		 * Dentro questo ciclo while vado a prendere i singoli risultati ottenuti dal database.
    		 * 
    		 * Successivamente creo una Mappa, aggiungo i dati di ogni singolo utente e aggiungo la Mappa alla lista
    		 * che ho avviato prima.
    		 */
    		while (rs.next()) {
    			Map<String, String> utenteSingolo = new HashMap<>();
    			
    			utenteSingolo.put("id", rs.getString("id"));
    			utenteSingolo.put("nome", rs.getString("name"));
    			utenteSingolo.put("cognome", rs.getString("surname"));
    			
    			listaUtenti.add(utenteSingolo);
    		}
 
    		/**
    		 * Aggiungo la lista di utenti all'oggetto "request"
    		 */
    		request.setAttribute("listaUtenti", listaUtenti);
    		
    		/**
    		 * Rispondo al browser sulla pagina index.jsp con gli oggetti request e response con tutti i dati
    		 */
        	request.getRequestDispatcher("index.jsp").forward(request, response);
    		
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    	
    	
    }

    /**
     * Nel metodo doPost gestiamo le richieste POST
     */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		/**
		 * Verifico se la richista POST è per eliminare l'utente.
		 * 
		 * INTERCETTO IL PARAMETRO "AZIONE" E VEDO SE è SU "ELIMINA"
		 */
		if (request.getParameter("azione") != null && request.getParameter("azione").equals("eliminaUtente")) {
			eliminaUtente(request, response);
			
			// IMPORTANTISSIMO AGGIUNGERE IL RETURN.
			return;
		}
		

		// Preparo una mappa "errori" per inserire eventuali errori di validazione per dati mancanti o errati
		Map<String, String> errori = new HashMap<>();
		
		
		// Prendo i dati che sono stati inviati dal browser a questa servlet
		String nome = request.getParameter("nome");
		String cognome = request.getParameter("cognome");
		
	
		// Verifico se nome e cognome sono vuoti, se lo sono aggiungo un errore alla mappa errori.
		if (nome.isEmpty()) {
			errori.put("nome", "Non puoi lasciare il campo 'nome' vuoto.");
		}
		
		if (cognome.isEmpty()) {
			errori.put("cognome", "Non puoi lasciare il campo 'cognome vuoto'");
		}
		
		/**
		 * Verifico se ci sono errori nella mappa.
		 * 
		 * Se ci sono errori, rispondo con il metodo doGet di questa classe.
		 */
		if (errori.size() > 0) {
			request.setAttribute("errori", errori);
			
			doGet(request, response);
			
			return;
		}
		

		// Preparo una query per inserire un utente nella tabella "utenti" del database "javatest"
		String query = "INSERT INTO javatest.utenti (name, surname) VALUES (?, ?);";

		/**
		 * Se non ci sono errori, avvio un blocco try/catch al cui interno avvio la connessione al database e avvio 
		 * un Preparedstament che aumenta la sicurezza delle mie query SQL.
		 */
		try (
				Connection conn = DatabaseConnection.init();	
				PreparedStatement pstmt = conn.prepareStatement(query);
		) {	
			
			// Sostiuisco il primo punto interrogativo con il nome dell'utente.
			pstmt.setString(1, nome);
			

			// Sostiuisco il secondo punto interrogativo con il cognome dell'utente.
			pstmt.setString(2, cognome);
			
			// Avvio la query
			int rowsAffected = pstmt.executeUpdate();
			
			// Verifico se la query è stata eseguita con successo.
			if (rowsAffected > 0) {
				
				request.getSession().setAttribute("success", "Utente aggiunto con successo");
				response.sendRedirect("/");
				
			} else {
				errori.put("dberror", "Utente non aggiunto!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	} 
	
	/**
	 * Metodo privato per gestire l'eliminazione di un utente.
	 * 
	 * @param idUtente
	 */
	private void eliminaUtente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// Prendo l'id utente dall'oggetto request.
		String idUtente = request.getParameter("idUtente");
		
		/**
		 * Preparo la query per eliminare l'utente.
		 * 
		 * Il punto interrogativo (?) vado a sostituirlo dopo.
		 */
		String query = "DELETE FROM javatest.utenti WHERE utenti.id = ?";
		
		
		// Dentro un blocco try/catch avvio la connessione al database e il PreparedStamement
		try (
				Connection conn = DatabaseConnection.init();	
				PreparedStatement pstmt = conn.prepareStatement(query);
		) {
			
			// Sostituisco il primo punto interrogativo con l'ID utente
			pstmt.setString(1, idUtente);
			
	
			// Eseguo la query.
			pstmt.executeUpdate();
			
			// Aggiungo un messaggio di successo nella sessione.
			request.getSession().setAttribute("eliminaUtente", "Utente (ID: " + idUtente + ") eliminato con successo!");
			
	
			// Reindirizzo alla pagina index.jsp (o "/")
			response.sendRedirect("/");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
