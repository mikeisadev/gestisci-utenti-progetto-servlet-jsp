<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>500 - Errore Server</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; text-align: center; padding: 50px; background: #f5f5f5; }
        .error-container { max-width: 500px; margin: 0 auto; background: white; padding: 40px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #e74c3c; font-size: 4em; margin: 0; }
        p { color: #7f8c8d; }
        a { color: #3498db; text-decoration: none; }
        a:hover { text-decoration: underline; }
        pre { background: #2c3e50; color: #ecf0f1; padding: 15px; border-radius: 5px; text-align: left; overflow-x: auto; font-size: 0.8em; }
    </style>
</head>
<body>
    <div class="error-container">
        <h1>500</h1>
        <h2>Errore interno del server</h2>
        <p>Si e verificato un errore durante l'elaborazione della richiesta.</p>
        <% if (exception != null) { %>
        <pre><%= exception.getMessage() %></pre>
        <% } %>
        <p><a href="/">Torna alla Home</a></p>
    </div>
</body>
</html>
