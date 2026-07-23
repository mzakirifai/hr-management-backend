package co.id.dao;

import co.id.model.Performance;
import java.util.List;

public interface PerformanceDAO {
    public List<Performance> getAllPerformances();
    public List<Performance> getPerformanceByEmployee(String employeeName);
    public List<Performance> getPerformances(int page, int size);
    public int countPerformances();
    public Performance getById(int id);
    public void saveOrUpdate(Performance performance);
    public void delete(int id);
}
