<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
    private String formatRow(int base, int multiplier) {
        return base + " × " + multiplier + " = " + (base * multiplier);
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Example</title>
</head>
<body>
    <%
        String numParam = request.getParameter("n");
        int n = 5;
        if (numParam != null) {
            try {
                n = Integer.parseInt(numParam);
            } catch (NumberFormatException ignored) {
                n = 5;
            }
        }
        session.setAttribute("lastTableNumber", n);
    %>

    <h2>Multiplication Table for <%= n %></h2>
    <ul>
        <% for (int i = 1; i <= 10; i++) { %>
            <li><%= formatRow(n, i) %></li>
        <% } %>
    </ul>

    <p>Session stored <code>lastTableNumber</code>: <strong><%= session.getAttribute("lastTableNumber") %></strong></p>
    <form method="get" action="table.jsp">
        Enter number: <input type="number" name="n" value="<%= n %>">
        <button type="submit">Generate</button>
    </form>
</body>
</html>
