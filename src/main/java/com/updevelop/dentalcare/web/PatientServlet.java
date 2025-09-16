package com.updevelop.dentalcare.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/patients", "/patients/new"})
public class PatientServlet extends HttpServlet {

  @SuppressWarnings("unchecked")
  private List<PatientBean> store(HttpServletRequest req){
    var app = req.getServletContext();
    var list = (List<PatientBean>) app.getAttribute("patients_store");
    if (list == null) { list = new ArrayList<>(); app.setAttribute("patients_store", list); }
    return list;
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    if ("/patients/new".equals(req.getServletPath())) {
      req.getRequestDispatcher("/WEB-INF/jsp/patient-form.jsp").forward(req, resp);
    } else {
      req.setAttribute("patients", store(req));
      req.getRequestDispatcher("/WEB-INF/jsp/patient-list.jsp").forward(req, resp);
    }
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    var document = req.getParameter("document");
    var fullName = req.getParameter("fullName");
    var phone    = req.getParameter("phone");
    var email    = req.getParameter("email");
    store(req).add(new PatientBean(document, fullName, phone, email));
    resp.sendRedirect(req.getContextPath() + "/patients"); // PRG
  }
}
