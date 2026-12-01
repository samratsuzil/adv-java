package unit4.coreapi;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(
    urlPatterns = "/config-demo",
    initParams = { @WebInitParam(name = "instructor", value = "Dr. Sharma") }
)
public class ContextConfigServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private String instructorName;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.instructorName = config.getInitParameter("instructor");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ServletContext context = getServletContext();
        String appTitle = context.getInitParameter("appTitle"); // From web.xml <context-param>

        if ("true".equals(request.getParameter("forward"))) {
            request.setAttribute("forwardedBy", "ContextConfigServlet");
            RequestDispatcher rd = request.getRequestDispatcher("/hello");
            rd.forward(request, response);
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h2>ServletConfig & ServletContext Demo</h2>");
            out.println("<p>Servlet Init Param (instructor): " + instructorName + "</p>");
            out.println("<p>Context Param (appTitle): " + (appTitle != null ? appTitle : "Not set") + "</p>");
            out.println("<p>Server Info: " + context.getServerInfo() + "</p>");
        }
    }
}
