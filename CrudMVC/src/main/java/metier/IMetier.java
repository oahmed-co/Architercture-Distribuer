package metier;

import java.util.List;

import model.Client;

public interface IMetier {
	public void ajouter(Client c);
	public void modifier(Client c);
	public void supprimer(int id);
	public Client chercherClientId(int id);
	public List<Client> chercherClients();
	public List<Client> chercherClientNom(String name);
}
