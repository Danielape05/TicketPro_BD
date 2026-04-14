package com.ticketpro;

import com.ticketpro.gui.Main;
import com.ticketpro.logic.SistemaEventos;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TicketProApplication {

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");

        ApplicationContext ctx = new SpringApplicationBuilder(TicketProApplication.class)
                .web(WebApplicationType.NONE)
                .run(args);

        SistemaEventos sistema = ctx.getBean(SistemaEventos.class);

        // Comentar temporalmente la creación automática de eventos
        // DataInitializer ya no se ejecutará automáticamente

        Main mainFrame = new Main(sistema);
        mainFrame.iniciar();
    }
}
