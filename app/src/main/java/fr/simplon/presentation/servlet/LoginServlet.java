package fr.simplon.presentation.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import fr.simplon.application.usecase.LoginUseCase;
import fr.simplon.domain.entity.User;
import fr.simplon.infrastructure.config.ServiceLocator;

import java.io.IOException;
import java.util.Optional;

/** Servlet qui gère l'authentification des utilisateurs. */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private LoginUseCase loginUseCase;

    @Override
    public void init() throws ServletException {
        super.init();
        this.loginUseCase = ServiceLocator.getInstance().getLoginUseCase();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Optional<User> user = loginUseCase.execute(username, password);

        if (user.isPresent()) {
            HttpSession session = req.getSession(true);
            session.setAttribute("username", user.get().getUsername());
            resp.sendRedirect(req.getContextPath() + "/");
        } else {
            req.setAttribute("error", "Identifiants incorrects");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}
