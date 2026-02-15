package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.classes.Imc;

/**
 * Servlet implementation class CalculDeMonIMC2
 */
@WebServlet("/CalculDeMonIMC2")
public class CalculDeMonIMC2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CalculDeMonIMC2() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		 int poids =Integer.parseInt( request.getParameter("poids"));
		 double taille = Double.parseDouble(request.getParameter("taille"));
		 response.setContentType("text/html");
		 
		 Imc imcobj=new Imc(taille,poids);
		 double res=imcobj.calcul();
		 
		 response.getWriter().println("<h2>IMC :"+res+"</h2>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
/*reponse du question 5
 * a: dans la methode doGet()
 *b: dans doGet()
 *c: portee locale a la methode
*/