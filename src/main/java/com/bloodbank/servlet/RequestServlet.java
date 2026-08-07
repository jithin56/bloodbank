package com.bloodbank.servlet;
import com.bloodbank.dao.RequestDAO; import com.bloodbank.model.BloodRequest; import com.bloodbank.model.User;
import javax.servlet.ServletException; import javax.servlet.annotation.WebServlet; import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest; import javax.servlet.http.HttpServletResponse; import javax.servlet.http.HttpSession;
import java.io.IOException; import java.time.LocalDateTime; import java.util.List;
@WebServlet("/request")
public class RequestServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(); User user = (User) session.getAttribute("user");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }
        List<BloodRequest> requests = new RequestDAO().findUnfulfilled(); req.setAttribute("requests", requests);
        req.getRequestDispatcher("request.jsp").forward(req, resp);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(); User user = (User) session.getAttribute("user");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }
        BloodRequest br = new BloodRequest(); br.setBloodGroup(req.getParameter("bloodGroup"));
        br.setHospital(req.getParameter("hospital")); br.setCity(req.getParameter("city"));
        br.setUrgency(req.getParameter("urgency")); br.setContact(req.getParameter("contact"));
        br.setPostedBy(user.getId()); br.setPostedDate(LocalDateTime.now().toString()); br.setFulfilled(false);
        new RequestDAO().save(br); resp.sendRedirect("request");
    }
}
