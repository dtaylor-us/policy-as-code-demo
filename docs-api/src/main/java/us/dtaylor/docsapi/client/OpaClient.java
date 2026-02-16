package us.dtaylor.docsapi.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import us.dtaylor.docsapi.dto.OpaDecision;
import us.dtaylor.docsapi.dto.OpaResponse;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.model.User;

import java.util.Map;

@Component
public class OpaClient {

    private final WebClient webClient;
    private final String decisionPath;

    public OpaClient(
            @Value("${opa.base-url}") String baseUrl,
            @Value("${opa.decision-path}") String decisionPath
    ) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
        this.decisionPath = decisionPath;
    }

    public OpaDecision authorize(User user, String action, Doc resource) {
        // OPA expects: { "input": { ... } }
        Map<String, Object> payload = Map.of(
                "input", Map.of(
                        "user", user,
                        "action", action,
                        "resource", resource
                )
        );

        var response = webClient.post()
                .uri(decisionPath)
                .bodyValue(payload)
                .retrieve()
                .bodyToMono(OpaResponse.class)
                .block();

        if (response == null || response.result() == null) {
            return new OpaDecision(false, "DENY: no decision from OPA");
        }
        return response.result();
    }
}
