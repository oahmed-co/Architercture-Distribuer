package metier;

import java.util.List;

import dao.IDao;
import model.Client;

public class MetierImpl implements IMetier {
	private IDao dao;
	
	public void setDao(IDao dao) {
		this.dao = dao;
	}

	@Override
	public void ajouter(Client c) {
		dao.addClient(c);
	}

	@Override
	public void modifier(Client c) {
		dao.updateClient(c);
	}

	@Override
	public void supprimer(int id) {
		dao.deleteClient(id);
	}

	@Override
	public Client chercherClientId(int id) {
		return dao.getClientById(id);
	}

	@Override
	public List<Client> chercherClients() {
		return dao.getClients();
	}

	@Override
	public List<Client> chercherClientNom(String name) {
		return dao.getClientByName(name);
	}

}
