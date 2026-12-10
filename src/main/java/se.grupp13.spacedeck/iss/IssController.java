package se.grupp13.spacedeck.iss;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.grupp13.spacedeck.iss.model.IssPosition;

@RestController
@RequestMapping("/api/iss")
public class IssController {

    private final IssService issService;

    public IssController(IssService issService) {
        this.issService = issService;
    }

    @GetMapping
    public IssPosition getPosition() {
        return issService.getCurrentPosition();
    }
}