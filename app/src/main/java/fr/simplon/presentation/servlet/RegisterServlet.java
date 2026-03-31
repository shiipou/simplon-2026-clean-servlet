package fr.simplon.presentation.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import fr.simplon.application.usecase.RegisterUseCase;
import fr.simplon.infrastructure.config.ServiceLocator;

import java.io.IOException;

/** Servlet qui gère l'enregistrement des nouveaux utilisateurs. */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private RegisterUseCase registerUseCase;

    @Override
    public void init() throws ServletException {
        super.init();
        this.registerUseCase = ServiceLocator.getInstance().getRegisterUseCase();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        boolean success = registerUseCase.execute(username, password);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/login?registered=true");
        } else {
            req.setAttribute("error", "Ce nom d'utilisateur existe déjà");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}
