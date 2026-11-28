package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("North entrance meeting point","Station services","Entrance route","Reported","POINT-17",LocalDate.now().plusDays(2),"Start from the entrance on the published access map.",4));
  repo.insert("2",new DeskRecord.Input("Platform hall sign placement","Access reviewer","Signage","Walking route","POINT-18",LocalDate.now().plusDays(6),"Compare sign wording at two entrances and at the customer desk.",6));
  repo.insert("3",new DeskRecord.Input("Transfer route via west lift","Transfer liaison","Transfer route","Checked","POINT-19",LocalDate.now().plusDays(10),"Walked the west lift route and confirmed signage at every turn.",5));
  repo.insert("4",new DeskRecord.Input("Street entrance to desk","Station services","Entrance route","Reported","POINT-21",LocalDate.now().plusDays(14),"Check whether the doors and threshold match the route description.",3));
  repo.insert("5",new DeskRecord.Input("Ticket hall assistance sign","Access reviewer","Signage","Walking route","POINT-22",LocalDate.now().plusDays(18),"Confirm the sign is readable from the ticket hall entry.",7));
  repo.insert("6",new DeskRecord.Input("Station interchange route","Transfer liaison","Transfer route","Checked","POINT-23",LocalDate.now().plusDays(22),"Walked the transfer path and confirmed the final meeting point sign.",6));
  }};
 }
}
