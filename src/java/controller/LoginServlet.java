
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 84372
 */
package controller;

import dao.UserDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy thông tin đăng nhập từ form
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Kiểm tra thông tin người dùng trong cơ sở dữ liệu
        User user = userDAO.getUserByUsernameAndPassword(username, password);

        if (user != null) {
            // Nếu thông tin hợp lệ, lưu user vào session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // Chuyển hướng tới DashboardServlet
            response.sendRedirect("Dashboard");
        } else {
            // Nếu đăng nhập không thành công, quay lại trang login với thông báo lỗi
            request.setAttribute("errorMessage", "Invalid username or password.");
            request.getRequestDispatcher("LoginView.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Chuyển hướng về trang Login nếu người dùng truy cập trực tiếp vào LoginServlet
        response.sendRedirect("LoginView.jsp");
    }
}
