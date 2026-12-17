package se.grupp13.spacedeck.iss;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import se.grupp13.spacedeck.iss.model.ISSPosition;

@RestController
public class ISSController {

    private final HämtaISS hämtaISS;

    public ISSController(HämtaISS hämtaISS) {
        this.hämtaISS = hämtaISS;
    }
    @GetMapping("/api/iss")
    public ISSPosition reply() {
        return hämtaISS.getISS();
    }
}
