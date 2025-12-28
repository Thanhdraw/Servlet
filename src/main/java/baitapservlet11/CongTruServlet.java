package baitapservlet11;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet(name="congtruServlet", urlPatterns={"/congtru"})
public class CongTruServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Khi truy cập GET, chuyển tới form nhập liệu
        req.getRequestDispatcher("congtru.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String aStr = req.getParameter("a");
        String bStr = req.getParameter("b");
        String op = req.getParameter("op");

        double a = 0, b = 0;
        String error = null;

        // Xử lý nhập liệu
        try {
            a = Double.parseDouble(aStr);
            b = Double.parseDouble(bStr);
        } catch (NumberFormatException e) {
            error = "Vui lòng nhập số hợp lệ!";
        }

        double result = 0;
        if (error == null) {
            if ("+".equals(op)) {
                result = a + b;
            } else if ("-".equals(op)) {
                result = a - b;
            } else {
                error = "Phép toán không hợp lệ!";
            }
        }

        // Gửi dữ liệu sang JSP hiển thị
        req.setAttribute("a", a);
        req.setAttribute("b", b);
        req.setAttribute("op", op);
        req.setAttribute("result", result);
        req.setAttribute("error", error);

        req.getRequestDispatcher("ketqua.jsp").forward(req, resp);
    }
}