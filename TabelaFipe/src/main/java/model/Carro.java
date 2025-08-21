package model;

import java.time.LocalDate;

public class Carro {
    private Integer codigo;
    private String marca;
    private String modelo;
    private LocalDate ano;

    public Carro(Integer codigo, DadosAno dadosAno){
        this.codigo = codigo;
        try {
            this.ano = LocalDate.parse(dadosAno.ano());
        } catch (Exception e) {
            this.ano = null;
        }
        
    }
}
