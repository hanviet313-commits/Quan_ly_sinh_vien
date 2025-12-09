/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ChangePasswordServlet")
public class ChangePasswordServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("LoginView.jsp");
            return;
        }

        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Mật khẩu mới không khớp!");
            request.getRequestDispatcher("ChangePassword.jsp").forward(request, response);
            return;
        }

        if (!userDAO.validateUser(user.getUsername(), currentPassword)) {
            request.setAttribute("errorMessage", "Mật khẩu hiện tại không đúng!");
            request.getRequestDispatcher("ChangePassword.jsp").forward(request, response);
            return;
        }

        boolean isUpdated = userDAO.updatePassword(user.getId(), newPassword);
        if (isUpdated) {
            request.setAttribute("successMessage", "Đổi mật khẩu thành công!");
            request.getRequestDispatcher("ChangePassword.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Đã xảy ra lỗi. Vui lòng thử lại!");
            request.getRequestDispatcher("ChangePassword.jsp").forward(request, response);
        }
    }
}
