package us.dtaylor.docsapi.service;

import org.springframework.stereotype.Service;
import us.dtaylor.docsapi.client.OpaClient;
import us.dtaylor.docsapi.dto.OpaDecision;
import us.dtaylor.docsapi.exception.ForbiddenException;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.model.User;

@Service
public class AuthzService {

    private final OpaClient opaClient;

    public AuthzService(OpaClient opaClient) {
        this.opaClient = opaClient;
    }

    public OpaDecision require(User user, String action, Doc doc) {
        var decision = opaClient.authorize(user, action, doc);
        if (!decision.allow()) {
            throw new ForbiddenException(decision.reason());
        }
        return decision;
    }
}
