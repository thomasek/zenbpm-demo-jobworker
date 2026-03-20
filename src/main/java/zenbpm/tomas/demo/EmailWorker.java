package zenbpm.tomas.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zenbpm.grpc.JobWorker;
import org.zenbpm.grpc.JobContext;
import org.zenbpm.rest.ZenbpmClientService;

@Service
public class EmailWorker {
  @Autowired
  private ZenbpmClientService zenbpm;

  public EmailWorker()
  {

  }

  @JobWorker("example_claimCreate")
  public Map<String, Object> handleJob(JobContext ctx) {
    Map<String,Object> vars = ctx.getVariables();
    String to = (String) vars.get("email");

    // send email ...

    Map<String, Object> result = new HashMap<>();
    result.put("success", true);
    result.put("message", "Email to " + to + " mocked successfully");
    return result;
  }
}