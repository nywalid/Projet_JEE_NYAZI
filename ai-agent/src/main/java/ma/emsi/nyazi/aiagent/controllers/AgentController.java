package ma.emsi.nyazi.aiagent.controllers;

import ma.emsi.nyazi.aiagent.agents.AIAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@CrossOrigin("*")
public class AgentController {
    private AIAgent  aiAgent;
    public AgentController(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }


    @GetMapping(value = "/askAgent", produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> askAgent(@RequestParam(defaultValue = "Hello") String query) {
        return aiAgent.onQuery(query);
    }
}
