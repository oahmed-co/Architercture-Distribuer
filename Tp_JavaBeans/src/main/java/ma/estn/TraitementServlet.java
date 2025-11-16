package ma.estn;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/TraitementServlet")
public class TraitementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			Etudiant etudiant = (Etudiant) request.getAttribute("etudiant");

		    etudiant = new Etudiant();
		    etudiant.setFirstName(request.getParameter("Fname"));
		    etudiant.setLastName(request.getParameter("Lname"));
		  
			float note = (float) (Math.random() * 20);
			etudiant.setNote(note);
		//etudiant.setMsg("Bienvenue " + etudiant.getFirstName() + " " + etudiant.getLastName());
		
		
		
		request.setAttribute("etudiant", etudiant);
		request.getRequestDispatcher("/reponse.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
