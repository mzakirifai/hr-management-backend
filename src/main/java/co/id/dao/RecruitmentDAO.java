package co.id.dao;

import co.id.model.Recruitment;
import java.util.List;

public interface RecruitmentDAO {
    public List<Recruitment> getAllRecruitments();
    public List<Recruitment> getRecruitmentByPosition(String positionName);
    public List<Recruitment> getRecruitments(int page, int size);
    public int countRecruitments();
    public Recruitment getById(int id);
    public void saveOrUpdate(Recruitment recruitment);
    public void delete(int id);
}
