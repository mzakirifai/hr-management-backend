package co.id.dao;

import co.id.model.Contract;
import java.util.List;

public interface ContractDAO {
    public List<Contract> getAllContracts();
    public List<Contract> getBy(String keyword);
    public List<Contract> getContracts(int page, int size);
    public int countContracts();
    public Contract getById(int id);
    public void saveOrUpdate(Contract contract);
    public void delete(int id);
}
