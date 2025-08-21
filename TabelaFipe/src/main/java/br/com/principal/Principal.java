package br.com.principal;

import java.util.Scanner;

import br.com.desafio.TabelaFipe.service.ConsumoAPI;
import br.com.desafio.TabelaFipe.service.ConverterDados;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/carros/marcas/59/modelos/5940/anos";
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverterDados conversor = new ConverterDados();

    public void exibirMenu() {
        System.out.println("DIgite o nome da seria para busca: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") +
        API_KEY);
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);
        
    }
}
