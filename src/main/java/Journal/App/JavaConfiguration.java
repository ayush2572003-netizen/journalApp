package Journal.App;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfiguration {
    @Bean
    Employee getEmployee() {
        System.out.println("Employee Object Initialize");
      return  new Employee();
    }
}
