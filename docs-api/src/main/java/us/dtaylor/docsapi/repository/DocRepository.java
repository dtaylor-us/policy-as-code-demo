package us.dtaylor.docsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import us.dtaylor.docsapi.model.Doc;

import java.util.List;

@Repository
public interface DocRepository extends JpaRepository<Doc, String> {
    List<Doc> findByOwnerId(String ownerId);
    List<Doc> findByDepartment(String department);
}

