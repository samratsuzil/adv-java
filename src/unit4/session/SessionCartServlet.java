package unit4.session;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/cart")
public class SessionCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        session.setMaxInactiveInterval(30 * 60); // 30 minutes

        if ("invalidate".equals(request.getParameter("action"))) {
            session.invalidate();
            response.sendRedirect("cart");
            return;
        }

        Integer visits = (Integer) session.getAttribute("visits");
        visits = (visits == null) ? 1 : visits + 1;
        session.setAttribute("visits", visits);

        List<String> cart = (List<String>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        String item = request.getParameter("add");
        if (item != null && !item.trim().isEmpty()) {
            cart.add(item.trim());
        }

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h2>HttpSession Cart & Visit Tracker</h2>");
            out.println("<p>Session ID: <code>" + session.getId() + "</code></p>");
            out.println("<p>Visits in this session: <strong>" + visits + "</strong></p>");
            out.println("<p>Add item: ");
            out.println("<a href='" + response.encodeURL("cart?add=Book") + "'>+ Book</a> | ");
            out.println("<a href='" + response.encodeURL("cart?add=Pen") + "'>+ Pen</a> | ");
            out.println("<a href='" + response.encodeURL("cart?action=invalidate") + "'>End Session</a></p>");
            out.println("<h3>Items in Cart:</h3><ul>");
            for (String entry : cart) {
                out.println("<li>" + entry + "</li>");
            }
            out.println("</ul>");
        }
    }
}
