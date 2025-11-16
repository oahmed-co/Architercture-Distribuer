package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Client;

public class DaoImpl implements IDao {

	@Override
	public void addClient(Client c) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root","");
			PreparedStatement ps = conn.prepareStatement("insert into client (nom,prenom,age) values (?,?,?)");
			ps.setString(1, c.getNom());
			ps.setString(2, c.getPrenom());
			ps.setInt(3, c.getAge());
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}

	@Override
	public void updateClient(Client c) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root","");
			PreparedStatement ps = conn.prepareStatement("update client set nom=?, prenom=?, age=? where id=?");
			ps.setString(1, c.getNom());
			ps.setString(2, c.getPrenom());
			ps.setInt(3, c.getAge());
			ps.setInt(4, c.getId());
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}

	@Override
	public void deleteClient(int id) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root","");
			PreparedStatement ps = conn.prepareStatement("Delete from client where id = ?");
			ps.setInt(1, id);
			
			ps.executeUpdate();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}

	@Override
	public Client getClientById(int id) {
		Client c = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root","");
			PreparedStatement ps = conn.prepareStatement("select * from client where id=?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
	            c = new Client();
	            c.setId(rs.getInt("id"));
	            c.setNom(rs.getString("nom"));
	            c.setPrenom(rs.getString("prenom"));
	            c.setAge(rs.getInt("age"));
	        }
		}catch(Exception e) {
			e.getStackTrace();
		}
		return c;
	}

	@Override
	public List<Client> getClients() {
		List<Client> ListClient = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root",""); 
			PreparedStatement ps = conn.prepareStatement("select * from client");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Client c = new Client();
				c.setId(rs.getInt("id"));
	            c.setNom(rs.getString("nom"));
	            c.setPrenom(rs.getString("prenom"));
	            c.setAge(rs.getInt("age"));
				ListClient.add(c);
			};
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ListClient;
	}

	@Override
	public List<Client> getClientByName(String name) {
		List<Client> SeachList = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/clients_db","root","");
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM client WHERE nom LIKE ?");
			ps.setString(1, "%"+name+"%");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Client c = new Client();
				c.setId(rs.getInt("id"));
	            c.setNom(rs.getString("nom"));
	            c.setPrenom(rs.getString("prenom"));
	            c.setAge(rs.getInt("age"));
	            SeachList.add(c);
			};
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return SeachList;
	}
	
}
