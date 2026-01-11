package ma.emsi.nyazi.bot.agents;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.Arrays;

@Component
public class AIAgent {
    private ChatClient chatClient;
    public AIAgent(ChatClient.Builder builder, ChatMemory chatMemory, ToolCallbackProvider tools) {
        Arrays.stream(tools.getToolCallbacks()).forEach(toolCallback -> {
            System.out.println("----------------------------------");
            System.out.println(toolCallback.getToolDefinition());
            System.out.println("----------------------------------");
        });
        this.chatClient = builder
                .defaultSystem("""
                        vous un assistant qui se charge de repondre aux question de lutilisateur en focntion du contexet fourni.
                        si aucun contexte n'est fourni, repond avec JE NE SAIS PAS 
                        """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(tools)
                .build();

    }

    public String askAgent(Prompt prompt) {
        return chatClient.prompt(prompt)
                .call().content();
    }

}
