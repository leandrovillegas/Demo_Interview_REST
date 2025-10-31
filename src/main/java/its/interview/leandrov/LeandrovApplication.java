package its.interview.leandrov;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class LeandrovApplication {

  public static void main(String[] args) {
    SpringApplication.run(LeandrovApplication.class, args);

    log.info("""
            
            --------------------------------------------------
            Interview Application of Leandro V. is running!
            --------------------------------------------------
            """);
  }

}
