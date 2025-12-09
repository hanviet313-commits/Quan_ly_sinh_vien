/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.NotificationDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Notification;
import model.User;

/**
 *
 * @author tranh
 */
@WebServlet("/notifications")
public class NotificationServlet extends HttpServlet {
    
    private final NotificationDAO notificationDAO = new NotificationDAO();

 @Override
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    response.setContentType("text/html;charset=UTF-8");
    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");
    String action = request.getParameter("action");
    String role = user.getRole(); // Vai trò của người dùng: STUDENT, TEACHER

    if ("list".equals(action)) {
        List<Notification> notifications = notificationDAO.getAllNotifications();
        // Gửi danh sách thông báo tới JSP
        request.setAttribute("notifications", notifications);
        request.getRequestDispatcher("/notifications.jsp").forward(request, response);
    }  else if ("edit".equals(action)) {
        // Lấy thông báo cần sửa
        int id = Integer.parseInt(request.getParameter("id"));
        Notification notification = notificationDAO.getNotificationById(id);
        request.setAttribute("notification", notification);
        request.getRequestDispatcher("/editNotification.jsp").forward(request, response);
}        else if ("delete".equals(action)) {
        // Xóa thông báo
        int id = Integer.parseInt(request.getParameter("id"));
        notificationDAO.deleteNotification(id);
        response.sendRedirect("notifications?action=list");
        
    } else if ("view".equals(action)) {
    List<Notification> notifications;

    if ("student".equals(role)) {
        notifications = notificationDAO.getNotificationsByTargetGroup("STUDENT");
        // Điều hướng đến ViewNotifications1.jsp cho sinh viên
        request.setAttribute("notifications", notifications);
        request.getRequestDispatcher("/ViewNotifications1.jsp").forward(request, response);
    } else if ("teacher".equals(role)) {
        notifications = notificationDAO.getNotificationsByTargetGroup("TEACHER");
        // Điều hướng đến ViewNotifications.jsp cho giảng viên
        request.setAttribute("notifications", notifications);
        request.getRequestDispatcher("/ViewNotifications.jsp").forward(request, response);
    } else {
        // Mặc định hiển thị tất cả thông báo cho vai trò không xác định
        notifications = notificationDAO.getNotificationsByTargetGroup("ALL");
        request.setAttribute("notifications", notifications);
        request.getRequestDispatcher("/ViewNotifications.jsp").forward(request, response);
    }
}

}


@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    request.setCharacterEncoding("UTF-8");
    response.setContentType("text/html;charset=UTF-8");
    String action = request.getParameter("action");
    

    if ("update".equals(action)) {
        // Cập nhật thông báo
        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String targetGroup = request.getParameter("target_group");

        Notification notification = new Notification(id, title, content, targetGroup, null, 0);
        notificationDAO.updateNotification(notification);
        response.sendRedirect("notifications?action=list");

    } else {
        // Thêm mới thông báo
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String targetGroup = request.getParameter("target_group");
        int createdBy = 3; // ID người tạo

        Notification notification = new Notification(title, content, targetGroup, createdBy);
        notificationDAO.addNotification(notification);
        response.sendRedirect("notifications?action=list");
    }
}
}
