package ma.emsi.nyazi.aiagent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class AgentTools {
    @Tool(description = "Get Employee Info (name, salary and seniority)")
    public EmployeeInfo getEmployeeInfo(@ToolParam(description = "the name the employee") String name) {
        return new EmployeeInfo(
                name, 1200, 2
        ) ;
    }
}

record EmployeeInfo(String name, double salary, int seniority){}