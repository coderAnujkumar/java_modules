package example.jdbc;

import java.util.Collection;

public interface DaoInterface<T,ID> {
	Collection<T> getAll();
	T getOne(ID id);
	void create(T t);
	void Update(T t);
	void Delete(ID id);

}
