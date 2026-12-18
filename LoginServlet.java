package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    // Change this to YOUR register number
    private static final String REG_NO = "721225ADDA40";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String error = null;
        boolean ok = false;

        if (username == null || username.trim().isEmpty() || password == null) {
            error = "Please enter username and password.";
        } else {
            try {
                ok = new UserDAO().login(username.trim(), password);
                if (!ok) {
                    error = "Invalid username or password. Please try again.";
                }
            } catch (RuntimeException e) {
                e.printStackTrace();
                error = "Database error. Check the Console for details.";
            }
        }

        if (ok) {
            HttpSession session = request.getSession();
            session.setAttribute("username", username.trim());
            response.sendRedirect("WelcomeServlet");
            return;
        }

        // Failure: show the error ABOVE the login form
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Login</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef2f6}");
        out.println(".card{max-width:480px;margin:30px auto;background:#fff;padding:20px;border-radius:8px}");
        out.println("h2{color:#1f4e79}");
        out.println("label{display:block;font-weight:bold;margin-top:12px;font-size:14px}");
        out.println("input[type=text],input[type=password]{width:100%;padding:8px;box-sizing:border-box}");
        out.println("button{margin-top:16px;background:#1f4e79;color:#fff;border:0;padding:10px 20px;border-radius:4px}");
        out.println(".err{color:#c00000;font-weight:bold}");
        out.println(".footer{margin-top:15px;font-size:12px;color:#666;border-top:1px solid #ddd;padding-top:8px}");
        out.println("</style></head><body><div class='card'>");
        out.println("<h2>Login</h2>");
        out.println("<p class='err'>" + error + "</p>");
        out.println("<form action='LoginServlet' method='post'>");
        out.println("<label for='username'>Username</label>");
        out.println("<input type='text' id='username' name='username' required>");
        out.println("<label for='password'>Password</label>");
        out.println("<input type='password' id='password' name='password' required>");
        out.println("<button type='submit'>Login</button>");
        out.println("</form>");
        out.println("<p>New user? <a href='signup.html'>Sign up</a></p>");
        out.println("<div class='footer'>Student: " + REG_NO
                + " | Server time: " + new Date() + "</div>");
        out.println("</div></body></html>");
    }
}