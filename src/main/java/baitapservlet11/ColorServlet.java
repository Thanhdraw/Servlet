package baitapservlet11;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="ColorServlet", urlPatterns={"/ColorServlet"})
public class ColorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lấy tham số màu
        String color = req.getParameter("color");
        if (color == null || color.trim().isEmpty()) {
            color = "white";  // Mặc định màu trắng
        }

        // Hiển thị HTML với màu nền
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Trang màu</title></head>");
        out.println("<body style='background-color:" + color + "; font-family: Arial; padding: 50px;'>");
        out.println("<h2>Màu nền hiện tại: " + color + "</h2>");
        out.println("<a href='color.jsp'>Chọn màu khác</a>");
        out.println("</body></html>");
    }
}