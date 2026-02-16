package us.dtaylor.docsapi.repository;

import org.springframework.stereotype.Component;
import us.dtaylor.docsapi.exception.NotFoundException;
import us.dtaylor.docsapi.exception.UnauthorizedException;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.model.User;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DemoData {

    // fake “users” (in real life: JWT claims / Entra ID groups)
    private final Map<String, User> users = Map.of(
            "u-alice", new User("u-alice", List.of("user"), "Planning"),
            "u-bob",   new User("u-bob",   List.of("manager"), "Architecture"),
            "u-admin", new User("u-admin", List.of("admin"), "Security")
    );

    // in-memory docs store so deletes are visible in demo
    private final ConcurrentHashMap<String, Doc> docs = new ConcurrentHashMap<>(Map.of(
            "doc-1", new Doc("doc-1", "Grid Study Notes", "u-alice", "Planning"),
            "doc-2", new Doc("doc-2", "Architecture Standards Draft", "u-bob", "Architecture"),
            "doc-3", new Doc("doc-3", "Ops Runbook", "u-alice", "Operations")
    ));

    public User getUserOrThrow(String userId) {
        var user = users.get(userId);
        if (user == null) throw new UnauthorizedException("Unknown user: " + userId);
        return user;
    }

    public Doc getDocOrThrow(String docId) {
        var doc = docs.get(docId);
        if (doc == null) throw new NotFoundException("Doc not found: " + docId);
        return doc;
    }

    public void deleteDoc(String docId) {
        docs.remove(docId);
    }
}
