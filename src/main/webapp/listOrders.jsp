<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
    <head><meta charset="UTF-8"><title>Orders</title></head>
    <body>
        <h2>Orders</h2>

        <%
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/takoyaki_db?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Bangkok",
                        "root", "p@ssw0rd"
                );

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT id, qty, customer_name, phone, address, created_at FROM takoyaki_order");

                out.println("<table border=1>");
                out.println("<tr><th>ID</th><th>จำนวน</th><th>ลูกค้า</th><th>เบอร์</th><th>ที่อยู่</th><th>เวลา</th></tr>");
                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("id") + "</td>");
                    out.println("<td>" + rs.getInt("qty") + "</td>");
                    out.println("<td>" + rs.getString("customer_name") + "</td>");
                    out.println("<td>" + rs.getString("phone") + "</td>");
                    out.println("<td>" + rs.getString("address") + "</td>");
                    out.println("<td>" + rs.getTimestamp("created_at") + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");

                rs.close();
                st.close();
                con.close();
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }
        %>

        <p><a href="orderTakoyaki.html">กลับไปหน้าแรก</a></p>
    </body>
</html>
