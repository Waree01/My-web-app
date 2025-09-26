<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.TakoyakiOrder" %>
<%
    TakoyakiOrder order = (TakoyakiOrder) session.getAttribute("order");
%>
<!doctype html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>สรุปออเดอร์</title>
        <style>
            body{
                font-family:system-ui, sans-serif;
                margin:24px
            }
            .label{
                color:#666
            }
            .box{
                border:1px solid #ddd;
                padding:16px;
                border-radius:12px;
                max-width:680px
            }
            .actions a, .actions button{
                margin-right:12px
            }
            pre{
                white-space:pre-wrap
            }
        </style>
    </head>
    <body>

        <% if (order != null) {%>
        <h1>ข้อมูลออเดอร์ที่เพิ่มเข้ามา</h1>
        <div class="box">
            <p><span class="label">จำนวนชิ้น:</span> <%= order.getQty()%></p>
            <p><span class="label">ไส้:</span> <%= order.getFillings()%></p>
            <p><span class="label">ซอส:</span> <%= order.getSauces()%></p>

            <hr>
            <h3>ข้อมูลลูกค้า</h3>
            <p><span class="label">ชื่อ:</span> <%= order.getCustomerName()%></p>
            <p><span class="label">โทร:</span> <%= order.getPhone()%></p>
            <p><span class="label">ที่อยู่:</span> <pre><%= order.getAddress()%></pre></p>
        <p><span class="label">เวลารับของ:</span> <%= order.getPickupTime()%></p>
    </div>

    <div class="actions" style="margin-top:16px">
        <a href="updateOrder.jsp">แก้ไขออเดอร์</a>
        <a href="orderTakoyaki.html">กลับไปเลือกไส้และซอสใหม่</a>

       
        <form action="SaveOrderToMySQLServlet" method="post" accept-charset="UTF-8" style="display:inline">
            <button type="submit">บันทึกลงฐานข้อมูล</button>
        </form>
    </div>
    <% } else { %>
    <p>ไม่พบข้อมูลออเดอร์ในระบบ</p>
    <p><a href="orderTakoyaki.html">กลับไปสั่ง</a></p>
    <% }%>

</body>
</html>
