package br.com.concessionaria.Concessionaria;

import br.com.concessionaria.Concessionaria.principal.Principal;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ConcessionariaApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ConcessionariaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        
        Principal principal = new Principal();
        principal.exibeMenu();
    }





}
    
    
    
    
    

