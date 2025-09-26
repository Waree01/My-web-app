<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.TakoyakiOrder,java.util.*" %>
<%
    TakoyakiOrder order = (TakoyakiOrder) session.getAttribute("order");

    String[] ALL_FILLINGS = {"ปลาหมึก", "ชีส", "แฮม", "ปูอัด", "สาหร่าย", "ไส้กรอก"};
    String[] ALL_SAUCES = {"มายองเนส", "โอคอโนมิ", "เทอริยากิ", "น้ำสลัด"};

    Set<String> selectedFillings = new HashSet<>(
            order != null && order.getFillings() != null ? order.getFillings() : Collections.emptyList()
    );
    Set<String> selectedSauces = new HashSet<>(
            order != null && order.getSauces() != null ? order.getSauces() : Collections.emptyList()
    );

    int qty = (order != null ? order.getQty() : 1);

    String cname = (order != null && order.getCustomerName() != null) ? order.getCustomerName().replace("\"", "&quot;") : "";
    String phone = (order != null && order.getPhone() != null) ? order.getPhone().replace("\"", "&quot;") : "";
    String addr = (order != null && order.getAddress() != null) ? order.getAddress().replace("\"", "&quot;") : "";
    String ptime = (order != null && order.getPickupTime() != null) ? order.getPickupTime().replace("\"", "&quot;") : "";
%>
<!doctype html>
<html lang="th">
    <head>
        <meta charset="UTF-8">
        <title>แก้ไขออเดอร์</title>
    </head>
    <body>
        <h1>แก้ไขออเดอร์</h1>

        <form action="AddOrderServlet" method="post" accept-charset="UTF-8">
            <p>
                <label>จำนวน:
                    <input type="number" name="qty" min="1" value="<%= qty%>">
                </label>
            </p>

            <fieldset>
                <legend>เลือกไส้</legend>
                <% for (String f : ALL_FILLINGS) {%>
                <label>
                    <input type="checkbox" name="fillings" value="<%= f%>"
                           <%= selectedFillings.contains(f) ? "checked" : ""%> >
                    <%= f%>
                </label><br>
                <% } %>
            </fieldset>

            <fieldset>
                <legend>เลือกซอส</legend>
                <% for (String s : ALL_SAUCES) {%>
                <label>
                    <input type="checkbox" name="sauces" value="<%= s%>"
                           <%= selectedSauces.contains(s) ? "checked" : ""%> >
                    <%= s%>
                </label><br>
                <% }%>
            </fieldset>

            <input type="hidden" name="customer_name" value="<%= cname %>">
            <input type="hidden" name="phone"         value="<%= phone %>">
            <input type="hidden" name="address"       value="<%= addr %>">
            <input type="hidden" name="pickup_time"   value="<%= ptime %>">

            <p>
                <button type="submit">บันทึกการแก้ไข</button>
            </p>
            <p>
                <a href="orderTakoyaki.html">กลับไปเลือกไส้และซอสใหม่</a>
            </p>
        </form>
    </body>
</html>
