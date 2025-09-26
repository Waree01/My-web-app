package servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/listOrders")
public class ListOrdersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Map<String, Object>> orders = new ArrayList<>();

        try (Connection con = getConn(); PreparedStatement ps = con.prepareStatement(
                "SELECT id, qty, customer_name, phone, address, pickup_time, created_at FROM takoyaki_order")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("id", rs.getInt("id"));
                    row.put("qty", rs.getInt("qty"));
                    row.put("customer", rs.getString("customer_name"));
                    row.put("phone", rs.getString("phone"));
                    row.put("address", rs.getString("address"));
                    row.put("pickup", rs.getTime("pickup_time"));
                    row.put("time", rs.getTimestamp("created_at"));
                    orders.add(row);
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }

        req.setAttribute("orders", orders);
        req.getRequestDispatcher("/listOrders.jsp").forward(req, resp);
    }

    private Connection getConn() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        // ใน ListOrdersServlet.getConn()
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/takoyaki_db?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Bangkok",
                "root", "p@ssw0rd"
        );

    }
}
