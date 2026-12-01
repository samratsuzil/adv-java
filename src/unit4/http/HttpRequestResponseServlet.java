package unit4.http;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/http-demo")
public class HttpRequestResponseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if ("true".equals(request.getParameter("redirect"))) {
            response.sendRedirect(request.getContextPath() + "/hello");
            return;
        }

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("X-Handled-By", "HttpRequestResponseServlet");

        String userAgent = request.getHeader("User-Agent");

        try (PrintWriter out = response.getWriter()) {
            out.println("<h2>HTTP Request & Response Handling</h2>");
            out.println("<p><strong>HTTP Method:</strong> " + request.getMethod() + "</p>");
            out.println("<p><strong>User-Agent:</strong> " + userAgent + "</p>");
            out.println("<form method='post' action='http-demo'>");
            out.println("Message: <input type='text' name='msg'>");
            out.println("<button type='submit'>Send POST</button>");
            out.println("</form>");
            out.println("<p><a href='http-demo?redirect=true'>Test Redirect to /hello</a></p>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String msg = request.getParameter("msg");
        if (msg == null || msg.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parameter 'msg' must not be empty.");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h2>POST Received</h2>");
            out.println("<p>Message: " + msg.trim() + "</p>");
            out.println("<a href='http-demo'>Back</a>");
        }
    }
}
