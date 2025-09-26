package servlet;

import model.TakoyakiOrder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/SaveOrderToMySQLServlet")
public class SaveOrderToMySQLServlet extends HttpServlet {
  private static final long serialVersionUID = 1L;

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {

    HttpSession session = req.getSession(false);
    if (session == null || session.getAttribute("order") == null) {
      resp.sendRedirect("orderTakoyaki.html");
      return;
    }
    TakoyakiOrder order = (TakoyakiOrder) session.getAttribute("order");

    try (Connection con = getConn()) {
      con.setAutoCommit(false);

      int orderId;
      try (PreparedStatement ps = con.prepareStatement(
          "INSERT INTO takoyaki_order(qty, customer_name, phone, address, pickup_time) VALUES (?,?,?,?,?)",
          Statement.RETURN_GENERATED_KEYS)) {

        ps.setInt(1, order.getQty());
        ps.setString(2, safe(order.getCustomerName()));     // NOT NULL
        ps.setString(3, emptyToNull(order.getPhone()));     // NULL allowed
        ps.setString(4, emptyToNull(order.getAddress()));   // NULL allowed

        // pickup_time (TIME) : "HH:mm" -> HH:mm:ss
        if (order.getPickupTime() == null || order.getPickupTime().isBlank()) {
          ps.setNull(5, Types.TIME);
        } else {
          String hhmm = order.getPickupTime().trim();
          if (hhmm.length() == 5) hhmm += ":00";
          ps.setTime(5, Time.valueOf(hhmm));
        }

        ps.executeUpdate();
        try (ResultSet rs = ps.getGeneratedKeys()) {
          rs.next();
          orderId = rs.getInt(1);
        }
      }

      // fillings
      for (String f : order.getFillings()) {
        int fid = ensureId(con, "takoyaki_filling", f);
        try (PreparedStatement ps = con.prepareStatement(
            "INSERT INTO takoyaki_order_filling(order_id, filling_id) VALUES(?,?)")) {
          ps.setInt(1, orderId);
          ps.setInt(2, fid);
          ps.executeUpdate();
        }
      }

      // sauces
      for (String s : order.getSauces()) {
        int sid = ensureId(con, "takoyaki_sauce", s);
        try (PreparedStatement ps = con.prepareStatement(
            "INSERT INTO takoyaki_order_sauce(order_id, sauce_id) VALUES(?,?)")) {
          ps.setInt(1, orderId);
          ps.setInt(2, sid);
          ps.executeUpdate();
        }
      }

      con.commit();

      // (ถ้าอยากล้างตะกร้าหลังบันทึก)
      // session.removeAttribute("order");

      // เลือกอย่างใดอย่างหนึ่ง:
      // resp.sendRedirect("listOrders");   // ถ้ามี servlet แสดงรายการ
      resp.sendRedirect("listOrders.jsp"); // ถ้าใช้ JSP ตรง ๆ
    } catch (Exception e) {
      // พยายาม rollback ถ้าเกิด error
      try {
        // ได้ connection จาก try-with-resources ด้านบน
        // แต่ถ้ายังอยู่ใน scope จะ rollback ได้
      } catch (Exception ignore) {}
      throw new ServletException(e);
    }
  }

  // รองรับกรณีกด URL ตรง ๆ
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    // ไม่รับบันทึกผ่าน GET -> ส่งกลับไปหน้าแบบฟอร์ม
    resp.sendRedirect("orderTakoyaki.html");
  }

  private static String safe(String s) {
    return (s == null) ? "" : s;
  }
  private static String emptyToNull(String s) {
    return (s == null || s.isBlank()) ? null : s;
  }

 private Connection getConn() throws Exception {
  Class.forName("com.mysql.cj.jdbc.Driver");
  return DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/takoyaki_db?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Bangkok",
    "root", "p@ssw0rd" // ← เปลี่ยนให้ตรงของคุณ
  );
}


  private int ensureId(Connection con, String table, String name) throws SQLException {
    // กันชื่อว่าง
    String v = (name == null) ? "" : name.trim();
    try (PreparedStatement ps = con.prepareStatement(
        "SELECT id FROM " + table + " WHERE name=?")) {
      ps.setString(1, v);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) return rs.getInt(1);
      }
    }
    try (PreparedStatement ps = con.prepareStatement(
        "INSERT INTO " + table + "(name) VALUES(?)", Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, v);
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        rs.next();
        return rs.getInt(1);
      }
    }
  }
}
