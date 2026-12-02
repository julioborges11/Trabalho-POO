package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Leilao extends Eventos {
    private ArrayList<ItemLeilao> itens;
    private ArrayList<Doador> participantes;

    public Leilao(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado) {
        super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa, valorArrecadado);
        this.itens = new ArrayList<>();
        this.participantes = new ArrayList<>();
    } 




    public void adicionarItem(ItemLeilao item) {
        if (getStatusEvento() == StatusEventos.PLANEJADO) {
            itens.add(item);
        } else {
            System.out.println("Só é possível adicionar itens antes do leilão começar.");
        }
    }

    public void cadastrarParticipante(Doador participante) {
        if (getStatusEvento() == StatusEventos.PLANEJADO) {
            participantes.add(participante);
        } else {
            System.out.println("Só é possível adicionar itens antes do leilão começar.");
        }
    }

    public ArrayList<Doador> getParticipantes(){
        return participantes;
    }

    public void darLance(Doador doador, ItemLeilao item, BigDecimal valorLance) {
        if (getStatusEvento() != StatusEventos.ATIVO) {
            System.out.println("O leilão não está em andamento.");
            return;
        }
        if (!getParticipantes().contains(doador)) {
            System.out.println("O doador precisa estar inscrito no leilão para dar lances.");
            return;
        }
        if (!itens.contains(item)) {
            System.out.println("Este item não pertence a este leilão.");
            return;
        }

        boolean aceito = item.registrarLance(doador, valorLance);
        if (aceito) {
            System.out.println("Lance de R$ " + valorLance + " registrado por " + doador.getNome()
                    + " no item " + item.getNomeItem() + ".");
        } else {
            System.out.println("Lance recusado: valor precisa superar o lance mínimo/atual.");
        }
    }


    @Override
    public BigDecimal calcularTotalArrecadado() {
        BigDecimal total = BigDecimal.ZERO;

        for (ItemLeilao item : this.itens) {
            if (item.getVencedorAtual() != null) {
                total = total.add(item.getMaiorLance());
            }
        }
        return total;
    }

    

    @Override
    public void encerrar() {
        super.encerrar();
        
        if (getStatusEvento() == StatusEventos.ENCERRADO) {
            setValorArrecadado(calcularTotalArrecadado());
        }
    }

    public ArrayList<ItemLeilao> getItens() {
        return itens;
    }

    @Override
    protected void executarRegraDeEncerramento() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'executarRegraDeEncerramento'");
    }
}