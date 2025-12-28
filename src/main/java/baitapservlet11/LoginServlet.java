package baitapservlet11;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="LoginServlet", urlPatterns={"/LoginServlet"})
public class LoginServlet extends HttpServlet {

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    // Chuyển hướng về trang login
	    resp.sendRedirect("login.jsp");
	}
	
	
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Kiểm tra đăng nhập
        boolean success = "admin".equals(username) && "123".equals(password);

        // Hiển thị kết quả
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Kết quả đăng nhập</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f0f0f0; padding: 50px; }");
        out.println(".container { background-color: #fff; padding: 20px; border-radius: 10px; width: 350px; margin: auto; box-shadow: 0 0 10px #ccc; text-align: center; }");
        out.println(".success { color: green; }");
        out.println(".error { color: red; }");
        out.println("</style></head><body>");
        out.println("<div class='container'>");

        if (success) {
            out.println("<h2 class='success'>Đăng nhập thành công!</h2>");
        } else {
            out.println("<h2 class='error'>Đăng nhập thất bại! Sai username hoặc password.</h2>");
        }

        out.println("<a href='login.jsp'>Quay lại</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}
