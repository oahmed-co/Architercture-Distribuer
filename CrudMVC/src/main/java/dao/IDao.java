package dao;

import java.util.List;

import model.Client;

public interface IDao {
	public void addClient(Client c);
	public void updateClient(Client c);
	public void deleteClient(int id);
	public Client getClientById(int id);
	public List<Client> getClients();
	public List<Client> getClientByName(String name);
}
