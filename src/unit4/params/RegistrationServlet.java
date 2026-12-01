package unit4.params;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h2>Student Workshop Registration</h2>");
            out.println("<form method='post' action='register'>");
            out.println("Name: <input type='text' name='studentName' required><br><br>");
            out.println("Topics:<br>");
            out.println("<input type='checkbox' name='topics' value='Servlets'> Servlets<br>");
            out.println("<input type='checkbox' name='topics' value='JSP'> JSP<br>");
            out.println("<input type='checkbox' name='topics' value='JDBC'> JDBC<br><br>");
            out.println("<button type='submit'>Submit</button>");
            out.println("</form></body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("studentName");
        String[] topics = request.getParameterValues("topics");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h2>Registration Summary</h2>");
            out.println("<p><strong>Student:</strong> " + (name != null ? name.trim() : "") + "</p>");
            out.println("<p><strong>Selected Topics:</strong></p><ul>");
            if (topics != null) {
                for (String t : topics) {
                    out.println("<li>" + t + "</li>");
                }
            } else {
                out.println("<li>None selected</li>");
            }
            out.println("</ul><a href='register'>Back to form</a>");
            out.println("</body></html>");
        }
    }
}
