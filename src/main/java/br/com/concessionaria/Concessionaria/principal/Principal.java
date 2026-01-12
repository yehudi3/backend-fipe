package br.com.concessionaria.Concessionaria.principal;

import br.com.concessionaria.Concessionaria.model.Ano;
import br.com.concessionaria.Concessionaria.model.ModelosResponse;
import br.com.concessionaria.Concessionaria.model.Veiculo;
import br.com.concessionaria.Concessionaria.service.ConsumoAPI;
import br.com.concessionaria.Concessionaria.service.ConverteDados;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


public class Principal {
        private static final Logger log = LoggerFactory.getLogger(Principal.class);
        Scanner leitura = new Scanner(System.in);

        private ConsumoAPI consumoApi = new ConsumoAPI();

        private ConverteDados conversor = new ConverteDados();
        private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";

        public void exibeMenu() throws Exception {
            System.out.println("---MENU---");
            System.out.println("Carros");
            System.out.println("Motos");
            System.out.println("Caminhaoes");
            System.out.println("Digite uma das opções para consultar valores: ");

            var opcao = (leitura.nextLine()).toLowerCase();
            var json = consumoApi.obterDados(ENDERECO + opcao +"/marcas");


            Veiculo[] veiculos = conversor.obterDados(json, Veiculo[].class);


            Arrays.stream(veiculos)
                    .forEach(System.out::println);


            System.out.println("Informe o código da marca para consulta: ");
            int codigo = leitura.nextInt();
            leitura.nextLine();
            
            json = consumoApi.obterDados(
                    ENDERECO + opcao +"/marcas/" + codigo + "/modelos");

            ModelosResponse resposta =
                    conversor.obterDados(json, ModelosResponse.class);
            
            
            resposta.getModelos()
                    .forEach(System.out::println);

            System.out.println("Digite um trecho do nome do veiculo para consulta: ");

            String trecho = leitura.nextLine();
            
            List<Veiculo> modelosFiltrados = resposta.getModelos().stream()
                    .filter(m -> m.getNome().toLowerCase().contains(trecho.toLowerCase()))
                    .toList();
            
            modelosFiltrados.forEach(System.out::println);


            System.out.println("Digite o código do modelo para consultar valores: ");
            
            int codigoModelo = leitura.nextInt();
            leitura.nextLine();
            List<Veiculo> modeloEscolhido = resposta.getModelos().stream()
                    .filter(m -> m.getNome().toLowerCase().contains(trecho.toLowerCase()))
                    .filter(m -> m.getCodigo() == codigoModelo)
                    .toList();
            
            json = consumoApi.obterDados(ENDERECO + opcao +"/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos");
            
            Ano[] respostaModelo = 
                    conversor.obterDados(json, Ano[].class);


            for (int i = 0; i <respostaModelo.length ; i++) {
                json = consumoApi.obterDados(ENDERECO + opcao +"/marcas/" + codigo + "/modelos/" + codigoModelo + "/anos/" + respostaModelo[i].getCodigo());
                System.out.println(json);
                
            }
            
        }
}
