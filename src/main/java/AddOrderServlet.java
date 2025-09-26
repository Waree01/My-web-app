package servlet;

import model.TakoyakiOrder;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@WebServlet(name = "AddOrderServlet", urlPatterns = {"/AddOrderServlet"})
public class AddOrderServlet extends HttpServlet {

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {

    req.setCharacterEncoding("UTF-8");
    resp.setContentType("text/html; charset=UTF-8");

    // --- 1) อ่านพารามิเตอร์จากฟอร์ม ---
    String[] fillingsArr = req.getParameterValues("fillings");
    String[] saucesArr   = req.getParameterValues("sauces");
    String qtyStr        = req.getParameter("qty");

    // ข้อมูลลูกค้า (ต้องมีช่องในฟอร์มชื่อเดียวกัน)
    String customerName  = req.getParameter("customer_name");
    String phone         = req.getParameter("phone");
    String address       = req.getParameter("address");
    String pickupTime    = req.getParameter("pickup_time"); // รูปแบบ HH:mm (อาจเป็น null)

    // --- 2) แปลงค่าและกัน null ---
    int qty = 1;
    try {
      qty = Integer.parseInt(qtyStr);
      if (qty < 1) qty = 1;
    } catch (NumberFormatException ignore) {}

    List<String> fillings = (fillingsArr != null) ? Arrays.asList(fillingsArr) : Collections.emptyList();
    List<String> sauces   = (saucesArr   != null) ? Arrays.asList(saucesArr)   : Collections.emptyList();

    // --- 3) สร้างออเดอร์ และเก็บ session ---
    TakoyakiOrder order = new TakoyakiOrder(
        qty, fillings, sauces,
        customerName, phone, address, pickupTime
    );

    HttpSession session = req.getSession();
    session.setAttribute("order", order);

    // --- 4) ส่งต่อไปหน้า success ---
    RequestDispatcher rd = req.getRequestDispatcher("addOrderSuccess.jsp");
    rd.forward(req, resp);
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    doPost(req, resp);
  }
}
