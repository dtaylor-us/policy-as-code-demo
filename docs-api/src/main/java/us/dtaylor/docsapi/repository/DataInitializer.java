package us.dtaylor.docsapi.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.model.User;

import java.util.List;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final DocRepository docRepository;

    public DataInitializer(UserRepository userRepository, DocRepository docRepository) {
        this.userRepository = userRepository;
        this.docRepository = docRepository;
    }

    @PostConstruct
    public void initData() {
        // Initialize users
        if (userRepository.count() == 0) {
            userRepository.save(new User("u-alice", List.of("user"), "Planning"));
            userRepository.save(new User("u-bob", List.of("manager"), "Architecture"));
            userRepository.save(new User("u-admin", List.of("admin"), "Security"));
        }

        // Initialize documents
        if (docRepository.count() == 0) {
            docRepository.save(new Doc("doc-1", "Notes", "u-alice", "Planning"));
            docRepository.save(new Doc("doc-2", "Architecture Standards Draft", "u-bob", "Architecture"));
            docRepository.save(new Doc("doc-3", "Ops Runbook", "u-alice", "Operations"));
        }
    }
}

