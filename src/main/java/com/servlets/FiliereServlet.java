package com.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.beans.FiliereBean;
import com.entities.Filiere;
import com.service.FiliereService;
import com.service.impl.FiliereServiceImpl;

@WebServlet("/filiere/*")
public class FiliereServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String url = request.getRequestURI();
        FiliereBean filiereBean = (FiliereBean) request.getSession().getAttribute("filiereBean");
        FiliereService filiereService = new FiliereServiceImpl();

        if (url.contains("save")) {
            filiereBean.getFiliere().setCode(request.getParameter("code"));
            filiereBean.getFiliere().setLibelle(request.getParameter("libelle"));
            filiereService.saveOrUpdate(filiereBean.getFiliere());
            filiereBean.setFiliere(new Filiere());
            filiereBean.setModifyContext(false);
        }

        if (url.contains("modify")) {
            int id = Integer.parseInt(request.getParameter("id"));
            filiereBean.setFiliere(filiereService.getById(id));
            filiereBean.setModifyContext(true);
        }

        if (url.contains("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            filiereService.delete(filiereService.getById(id));
        }

        response.sendRedirect("../");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
