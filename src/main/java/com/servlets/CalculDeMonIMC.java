package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/CalculDeMonIMC")
public class CalculDeMonIMC extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CalculDeMonIMC() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	//	response.getWriter().append("Served at: ").append(request.getContextPath());
		 int poids =Integer.parseInt( request.getParameter("poids"));
		 double taille = Double.parseDouble(request.getParameter("taille"));
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		 out.println("Votre indice de masse corporelle égale : "+ poids/Math.pow(taille,2));
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}

//pour get : les parametres sont visibles dans l'url ,utilise pour lecture et taille limite'
//pour post : les parametressont invisible ,utilise pour l'envoi de donnees et pas de limite importante'