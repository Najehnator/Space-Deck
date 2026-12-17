package se.grupp13.spacedeck.iss;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import se.grupp13.spacedeck.iss.model.ISSPosition;

import java.net.URI;
@Service
public class HämtaISS {

    public ISSPosition getISS(){

        RestClient client = RestClient.create();

        ISSPosition issPosition = client.get()
                .uri(URI.create("https://api.wheretheiss.at/v1/satellites/25544"))
                .retrieve()
                .body(ISSPosition.class);
        return issPosition;

    }
}
