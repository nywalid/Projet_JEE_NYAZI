package ma.emsi.nyazi.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import javax.management.MXBean;
import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee", description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "the employee name") String name){
        return new Employee(name,12300,4);
    }

    @McpTool(description = "Get All Employees")
    public List<Employee> getEmployees(){
        return List.of(new Employee("Hassan",12300,4),
                new Employee("Mohamed",3400,1),
                new Employee("Imane",2300,10));
    }
}
record Employee(String name, double Salary, int seniority){

}
