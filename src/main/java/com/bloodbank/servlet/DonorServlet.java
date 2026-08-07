package com.bloodbank.servlet;
import com.bloodbank.dao.DonorDAO; import com.bloodbank.model.Donor; import com.bloodbank.model.User;
import javax.servlet.ServletException; import javax.servlet.annotation.WebServlet; import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest; import javax.servlet.http.HttpServletResponse; import javax.servlet.http.HttpSession;
import java.io.IOException; import java.util.List;
@WebServlet("/donor")
public class DonorServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(); User user = (User) session.getAttribute("user");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }
        List<Donor> donors = new DonorDAO().findAll(); req.setAttribute("donors", donors);
        req.getRequestDispatcher("donor.jsp").forward(req, resp);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(); User user = (User) session.getAttribute("user");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }
        Donor donor = new Donor(); donor.setUserId(user.getId()); donor.setBloodGroup(req.getParameter("bloodGroup"));
        donor.setContact(req.getParameter("contact")); donor.setAddress(req.getParameter("address")); donor.setAvailable(true);
        new DonorDAO().save(donor); resp.sendRedirect("donor");
    }
}
