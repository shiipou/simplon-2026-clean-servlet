package fr.simplon.presentation.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import fr.simplon.application.usecase.GetGreetingUseCase;
import fr.simplon.infrastructure.config.ServiceLocator;

import java.io.IOException;

/** Servlet qui affiche un message de bienvenue. */
@WebServlet(urlPatterns = {""})
public class HelloServlet extends HttpServlet {

    private GetGreetingUseCase getGreetingUseCase;

    @Override
    public void init() throws ServletException {
        super.init();
        this.getGreetingUseCase = ServiceLocator.getInstance().getGetGreetingUseCase();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        String username = null;

        if (session != null) {
            username = (String) session.getAttribute("username");
        }

        String greeting = getGreetingUseCase.execute(username);

        req.setAttribute("greeting", greeting);
        req.setAttribute("username", username);
        req.getRequestDispatcher("/WEB-INF/views/hello.jsp").forward(req, resp);
    }
}
