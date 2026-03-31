<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - HelloWorld App</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h2>Connexion</h2>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error">${error}</div>
        <% } %>

        <% if (request.getParameter("registered") != null) { %>
            <div class="success">Inscription réussie ! Connectez-vous.</div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <label for="username">Nom d'utilisateur</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Mot de passe</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Se connecter</button>
        </form>

        <div class="links">
            <a href="${pageContext.request.contextPath}/register">Pas de compte ? S'inscrire</a>
            <br><br>
            <a href="${pageContext.request.contextPath}/">← Retour</a>
        </div>
    </div>
</body>
</html>
