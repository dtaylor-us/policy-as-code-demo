package us.dtaylor.docsapi.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import us.dtaylor.docsapi.exception.NotFoundException;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.repository.DocRepository;

import java.util.List;

@Service
@Transactional
public class DocService {

    private final DocRepository docRepository;

    public DocService(DocRepository docRepository) {
        this.docRepository = docRepository;
    }

    public Doc getDocById(String id) {
        return docRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Doc not found: " + id));
    }

    public Doc createDoc(Doc doc) {
        return docRepository.save(doc);
    }

    public Doc updateDoc(String id, Doc doc) {
        if (!docRepository.existsById(id)) {
            throw new NotFoundException("Doc not found: " + id);
        }
        doc.setId(id);
        return docRepository.save(doc);
    }

    public void deleteDoc(String id) {
        if (!docRepository.existsById(id)) {
            throw new NotFoundException("Doc not found: " + id);
        }
        docRepository.deleteById(id);
    }

    public List<Doc> getAllDocs() {
        return docRepository.findAll();
    }

    public List<Doc> getDocsByOwnerId(String ownerId) {
        return docRepository.findByOwnerId(ownerId);
    }

    public List<Doc> getDocsByDepartment(String department) {
        return docRepository.findByDepartment(department);
    }
}

