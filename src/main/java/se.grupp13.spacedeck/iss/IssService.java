package se.grupp13.spacedeck.iss;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import se.grupp13.spacedeck.iss.model.IssPosition;

@Service
public class IssService {

    private final RestClient restClient;

    public IssService(@Qualifier("issRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public IssPosition getCurrentPosition(){
        return restClient.get()
                .uri("/satellites/25544")
                .retrieve()
                .body(IssPosition.class);
    }
}