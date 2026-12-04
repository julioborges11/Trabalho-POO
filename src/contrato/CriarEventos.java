
package contrato;


import modelo.Eventos;
import modelo.PartidasEsportivas;
import modelo.Usuario;
import modelo.Leilao;
import modelo.Rifas;
import modelo.Corridas;
import modelo.Festa;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;


public class CriarEventos {
    public Eventos PartidasEsportivas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, 
        LocalDateTime dataFim, String Esporte,  String Causa, BigDecimal valorArrecadado, String time1, String time2, BigDecimal valorIngresso){
        
            return new PartidasEsportivas(Titulo, metaArrecadacao, dataInicio, dataFim, Esporte, 
            Causa, valorArrecadado, time1, time2,  valorIngresso);
    }


    public Eventos Leilao(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado){
        
            return new Leilao(Titulo, metaArrecadacao, dataInicio, dataFim , Causa, valorArrecadado);
    }


    public Eventos Rifas (String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio,
         LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado){
        
            return new Rifas(Titulo, metaArrecadacao, dataInicio, dataFim,
            Causa, valorArrecadado);
    }


    public Eventos Corridas (String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, 
        LocalDateTime dataFim, int qtdCorredores,  String Causa, BigDecimal valorEntrada, BigDecimal valorArrecadado, float Distancia){
        
            return new Corridas(Titulo, metaArrecadacao, dataInicio, 
            dataFim, qtdCorredores, Causa, valorEntrada, valorArrecadado, Distancia);
    }


    public Eventos Festa (String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, 
        int qtdConvidados,  String Causa, BigDecimal valorEntrada, BigDecimal valorArrecadado){
        
            return new Festa(Titulo, metaArrecadacao, dataInicio, dataFim, 
            qtdConvidados, Causa, valorEntrada, valorArrecadado);
    }
}
