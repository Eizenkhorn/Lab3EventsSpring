package ru.miit.lab3eventsspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ru.miit.lab3eventsspring.component.AppStart;

@SpringBootApplication
public class Lab3EventsSpringApplication {

    private static ConfigurableApplicationContext context;

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Lab3EventsSpringApplication.class);
        app.setBanner((environment, sourceClass, out) -> out.print("\n\n\timitmod\n\n".toUpperCase()));
        context = app.run(args);
        AppStart appStart = context.getBean(AppStart.class);
        appStart.start();
    }

}
