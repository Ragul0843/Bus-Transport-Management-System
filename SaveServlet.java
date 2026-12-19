
package com.bus;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        Cookie c = new Cookie("username", username);
        c.setMaxAge(60 * 60 * 24);
        c.setPath(request.getContextPath().isEmpty()
                  ? "/" : request.getContextPath());

        response.addCookie(c);

        out.println("<html><body style='font-family:Arial;background:#eef1f5'>");
        out.println("<div style='background:white;width:400px;margin:50px auto;padding:25px;border-radius:8px'>");
        out.println("<h2>Username Saved Successfully!</h2>");
        out.println("<p>Welcome " + username + "</p>");
        out.println("<a href='WelcomeServlet'>Go to Welcome Page</a>");
        out.println("<hr><small>Student: 43</small>");
        out.println("</div></body></html>");
    }
}
