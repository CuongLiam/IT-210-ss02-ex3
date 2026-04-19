package com.example.bt3;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/orders")
public class OrderController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, jakarta.servlet.ServletException {

        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        List<Map<String, Object>> list = new ArrayList<>();
        list.add(create("DH01","Laptop",15000000,new Date()));
        list.add(create("DH02","Chuột",300000,new Date()));
        list.add(create("DH03","Bàn phím",800000,new Date()));

        req.setAttribute("orders", list);

        synchronized (getServletContext()) {
            Integer c = (Integer) getServletContext().getAttribute("totalViewCount");
            if (c == null) c = 0;
            c++;
            getServletContext().setAttribute("totalViewCount", c);
        }

        req.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(req, resp);
    }

    private Map<String,Object> create(String id,String name,int price,Date d){
        Map<String,Object> m=new HashMap<>();
        m.put("id",id);
        m.put("name",name);
        m.put("price",price);
        m.put("date",d);
        return m;
    }
}