package com.bloodbank.servlet;
import com.bloodbank.dao.UserDAO; import com.bloodbank.model.User; import org.mindrot.jbcrypt.BCrypt;
import javax.servlet.ServletException; import javax.servlet.annotation.WebServlet; import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest; import javax.servlet.http.HttpServletResponse; import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username"); String password = req.getParameter("password");
        UserDAO dao = new UserDAO(); User user = dao.findByUsername(username);
        if (user != null && BCrypt.checkpw(password, user.getPasswordHash())) {
            HttpSession session = req.getSession(); session.setAttribute("user", user); resp.sendRedirect("dashboard.jsp");
        } else { req.setAttribute("error", "Invalid username or password"); req.getRequestDispatcher("login.jsp").forward(req, resp); }
    }
}
