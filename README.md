# Gestire utenti con un progetto Servlet e JSP

Progetto di esempio con Servlet e JSP per gestire gli utenti.

- **Creato da**: Michele Mincone 
- **Sito web autore**: https://michelemincone.com
- **GitHub autore**: https://github.com/mikeisadev

## Cosa è incluso in questo progetto
In questo progetto Servlet puoi gestire un semplice database di utenti tramite le query SQL:

- SELECT
- INSERT
- DELETE

Questo tramite richieste HTTP gestite tramite la classe Servlet "GestisciUtenti.java" dentro "src/main/java/com/example/servlet".

Non è inclusa l'operazione HTTP con query al database "UPDATE".

## Requisiti iniziali
Per poter avviare questo progetto è fondamentale avere un database MySQL sul proprio computer.

Puoi ottenere un database MySQL sul tuo computer installando XAMPP (se sei su Windows) o MAMP (se sei su MacOs).

Dopodiché dovrai aggiungere un database chiamato "javatest" con una tabella "utenti" con il seguente schema:

- id (AUTO_INCREMENT con tipo di dato INT)
- name (tipo TEXT)
- surname (tipo TEXT)
- insert_date (tipo DATETIME e valore predefinito current_timestamp(), questo campo è facoltativo)

NOTA: la connessione del database avviene nella classe "DatabaseConnection.java" nel percorso (src/main/java/com/example".

## File da studiare
Approfondisci la struttura delle cartelle presenti dentro "src".

In particolare, studia la struttura dei file JSP e frontent (CSS e cartella "templates") nel percorso:
- "src/main/webapp" (vedi index.jsp e i commenti che illustrano il funzionamento dei vari file)

La classe servlet principale che gestisce tutto:
- "src/main/java/com/example/servlet/GestisciUtenti.java"