package co.id.dao;

import co.id.model.Position;
import java.util.List;

/**
 *
 * @author dzikr
 */
public interface PositionDAO {
    public List<Position> getAllPositions();
    public List<Position> getBy(String keyword);
    public List<Position> getPositions(int page, int size);
    public int countPositions();
    public Position getById(int id);
    public void saveOrUpdate(Position position);
    public void delete(int id);
}
