package presentation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import metier.MetierImpl;

import java.io.IOException;
import java.util.List;

import dao.DaoImpl;
import model.Client;


@WebServlet("*.do")
public class ControllerPre extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private MetierImpl metier;
	
	@Override
	public void init() throws ServletException {
	    super.init();
	    DaoImpl dao = new DaoImpl();
	    metier = new MetierImpl();
	    metier.setDao(dao);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path = request.getServletPath();
		
		switch (path) {
	    case "/acceuil.do":
	    	List<Client> ListClients = metier.chercherClients();
	    	request.setAttribute("listOfClients", ListClients);
	        request.getRequestDispatcher("/vues/index.jsp").forward(request, response);
	        break;
	    case "/add.do":
	    	//int id = Integer.parseInt(request.getParameter("id"));
	    	String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            int age = Integer.parseInt(request.getParameter("age"));

            Client c = new model.Client();
            //c.setId(id);//auto increment
            c.setNom(nom);
            c.setPrenom(prenom);
            c.setAge(age);

            metier.ajouter(c);
            response.sendRedirect(request.getContextPath() + "/acceuil.do");
	    	break;
	    case "/update.do":
	    	String idStr = request.getParameter("id");
	        //System.out.println("ID reçu: " + idStr); 
	        if (idStr != null && !idStr.trim().isEmpty()) {
	            int idClient = Integer.parseInt(idStr);
	            Client cls = metier.chercherClientId(idClient);
	            //System.out.println("Client trouvé: " + (cls != null ? cls.getNom() : "null")); 
	            request.setAttribute("client", cls);
	            request.getRequestDispatcher("vues/update.jsp").forward(request, response);
	        } else {
	            System.out.println("ID vide ou null");
	            response.sendRedirect(request.getContextPath() + "/acceuil.do");
	        }
	    	
	    	break;
	    	
	    case "/submitUpdate.do":
	        int idToUpdate = Integer.parseInt(request.getParameter("id"));
	        String newNom = request.getParameter("nom");
	        String newPrenom = request.getParameter("prenom");
	        int newAge = Integer.parseInt(request.getParameter("age"));

	        Client cUpdated = new Client();
	        cUpdated.setId(idToUpdate);
	        cUpdated.setNom(newNom);
	        cUpdated.setPrenom(newPrenom);
	        cUpdated.setAge(newAge);

	        metier.modifier(cUpdated);
	        response.sendRedirect(request.getContextPath() + "/acceuil.do");
	        break;
	        
	    case "/delete.do":
	    	int id = Integer.parseInt(request.getParameter("id"));
	    	metier.supprimer(id);
	    	response.sendRedirect(request.getContextPath() + "/acceuil.do");
	    	break;    
	    
	    case "/search.do":
	    	String motsCle = request.getParameter("motsCle");
            List<Client> result = metier.chercherClientNom(motsCle);
            request.setAttribute("listOfClients", result);
            request.getRequestDispatcher("/vues/index.jsp").forward(request, response);
            break;

	    default:
	    	response.sendRedirect("acceuil.do");
            break;
		}

	}

	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
