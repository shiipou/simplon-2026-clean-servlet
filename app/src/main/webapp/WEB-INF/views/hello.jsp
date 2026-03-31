<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>HelloWorld App</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>${greeting}</h1>

        <div class="nav">
            <% if (request.getAttribute("username") != null) { %>
                <a href="${pageContext.request.contextPath}/logout" class="logout">Se déconnecter</a>
            <% } else { %>
                <a href="${pageContext.request.contextPath}/login">Se connecter</a>
                <a href="${pageContext.request.contextPath}/register">S'inscrire</a>
            <% } %>
        </div>
    </div>
</body>
</html>
