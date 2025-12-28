package baitapservlet11;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet(name="HelloServlet", urlPatterns={"/HelloServlet"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lấy tên từ request
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "bạn";  // Nếu không nhập tên
        }

        // Hiển thị kết quả
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Lời chào</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f0f0f0; padding: 50px; }");
        out.println(".container { background-color: #fff; padding: 20px; border-radius: 10px; width: 400px; margin: auto; box-shadow: 0 0 10px #ccc; text-align: center; }");
        out.println("</style></head><body>");
        out.println("<div class='container'>");
        out.println("<h2>Xin chào " + name + "!</h2>");
        out.println("<a href='hello.jsp'>Quay lại</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}