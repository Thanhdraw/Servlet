package baitapservlet11;


import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="SurveyServlet", urlPatterns={"/SurveyServlet"})
public class SurveyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Chuyển hướng sang form khảo sát
        req.getRequestDispatcher("survey.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Lấy tên người dùng
        String name = req.getParameter("name");

        // Lấy mảng checkbox
        String[] hobbies = req.getParameterValues("hobby");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Kết quả khảo sát</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f0f0f0; padding: 50px; }");
        out.println(".container { background-color: #fff; padding: 20px; border-radius: 10px; width: 400px; margin: auto; box-shadow: 0 0 10px #ccc; }");
        out.println("</style></head><body>");
        out.println("<div class='container'>");

        out.println("<h2>Xin chào " + name + "!</h2>");
        if (hobbies != null && hobbies.length > 0) {
            out.println("<h3>Sở thích của bạn:</h3><ul>");
            for (String hobby : hobbies) {
                out.println("<li>" + hobby + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<h3>Bạn chưa chọn sở thích nào!</h3>");
        }

        out.println("<a href='survey.jsp'>Quay lại khảo sát</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}