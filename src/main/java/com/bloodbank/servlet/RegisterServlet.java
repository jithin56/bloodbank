package com.bloodbank.servlet;
import com.bloodbank.dao.UserDAO; import com.bloodbank.dao.DonorDAO; import com.bloodbank.model.User; import com.bloodbank.model.Donor;
import org.mindrot.jbcrypt.BCrypt;
import javax.servlet.ServletException; import javax.servlet.annotation.WebServlet; import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest; import javax.servlet.http.HttpServletResponse; import java.io.IOException;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username"); String password = req.getParameter("password");
        String fullName = req.getParameter("fullName"); String email = req.getParameter("email"); String role = req.getParameter("role");
        UserDAO userDAO = new UserDAO();
        if (userDAO.findByUsername(username) != null) { req.setAttribute("error", "Username already taken"); req.getRequestDispatcher("register.jsp").forward(req, resp); return; }
        User user = new User(); user.setUsername(username); user.setPasswordHash(BCrypt.hashpw(password, BCrypt.gensalt()));
        user.setFullName(fullName); user.setEmail(email); user.setRole(role); userDAO.save(user);
        if ("donor".equals(role)) {
            Donor donor = new Donor(); donor.setUserId(user.getId()); donor.setBloodGroup(req.getParameter("bloodGroup"));
            donor.setContact(req.getParameter("contact")); donor.setAddress(req.getParameter("address")); donor.setAvailable(true);
            new DonorDAO().save(donor);
        }
        req.setAttribute("message", "Registration successful! Please login."); req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
}
