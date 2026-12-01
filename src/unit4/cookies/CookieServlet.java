package unit4.cookies;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cookie-demo")
public class CookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String COOKIE_NAME = "preferredTheme";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String themeParam = request.getParameter("theme");

        if ("delete".equals(action)) {
            Cookie delCookie = new Cookie(COOKIE_NAME, "");
            delCookie.setMaxAge(0);
            response.addCookie(delCookie);
            response.sendRedirect("cookie-demo");
            return;
        }

        if (themeParam != null && !themeParam.isEmpty()) {
            Cookie prefCookie = new Cookie(COOKIE_NAME, themeParam);
            prefCookie.setMaxAge(60 * 60 * 24); // 1 day
            prefCookie.setHttpOnly(true);
            response.addCookie(prefCookie);
            response.sendRedirect("cookie-demo");
            return;
        }

        String currentTheme = "light";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (COOKIE_NAME.equals(c.getName())) {
                    currentTheme = c.getValue();
                }
            }
        }

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<h2>Cookie Preference Demo</h2>");
            out.println("<p>Current Theme Cookie: <strong>" + currentTheme + "</strong></p>");
            out.println("<a href='cookie-demo?theme=light'>Set Light</a> | ");
            out.println("<a href='cookie-demo?theme=dark'>Set Dark</a> | ");
            out.println("<a href='cookie-demo?action=delete'>Delete Cookie</a>");
        }
    }
}
