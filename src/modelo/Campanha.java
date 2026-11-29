package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.math.RoundingMode;

import excecao.CampanhaCanceladaException;
import excecao.CampanhaEncerradaException;
import excecao.CampanhaException;
import excecao.CampanhaException.Motivo;

public class Campanha {

    private final String id;
    private final Donatario criador;
    private List<Doacao> doacoes;
    private String titulo;
    private String motivo;
    private CampanhaStatus status;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorMonetarioArrecadado;
    private final BigDecimal metaMonetaria;
    private final int metaItens;

    public Campanha(String id, String titulo, String motivo, Donatario criador, LocalDate dataInicio, LocalDate dataFim, int metaItens, BigDecimal metaMonetaria){

        if (titulo == null || titulo.isBlank() || motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Não deixe o motivo ou o título vazios.");
        }

        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início.");
        }

        if(metaItens <= 0)
            throw new IllegalArgumentException("A meta de itens deve ser > 0!");

        if(metaMonetaria.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("A meta monetaria deve ser > 0");

        this.id = id;
        this.titulo = titulo;
        this.motivo = motivo;
        this.criador = criador;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        doacoes = new ArrayList<>();
        valorMonetarioArrecadado = BigDecimal.ZERO;
        this.metaItens = metaItens;
        this.metaMonetaria = metaMonetaria;
        status = CampanhaStatus.PLANEJADA;

    }

    public void setTitulo(String titulo) {
        if(titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("O titulo não pode ser nulo ou vazio!");
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setMotivo(String motivo) {
        if(motivo == null || motivo.isBlank())
            throw new IllegalArgumentException("A descrição não pode ser nula ou vazia!");
        this.motivo = motivo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void iniciar(){
        if(status == CampanhaStatus.PLANEJADA){
            status = CampanhaStatus.ATIVA;
        }
        else{

            if(status == CampanhaStatus.ATIVA){
                throw new IllegalStateException("A campanha já está ativa!");
            }
            else if(status == CampanhaStatus.INATIVA){
                throw new CampanhaException(this.titulo, Motivo.ENCERRADA);
            }
            else{
                throw new CampanhaException(this.titulo, Motivo.CANCELADA);
            }

        }
    }

    public void encerrar(){
        if(status != CampanhaStatus.INATIVA)
            status = CampanhaStatus.INATIVA;
        else
            throw new IllegalStateException("A campanha já está inativa no momento!");
    }

    public void cancelar(){
        if(status == CampanhaStatus.PLANEJADA || status == CampanhaStatus.ATIVA){
            status = CampanhaStatus.CANCELADA;
        }
        else{
            if(status == CampanhaStatus.INATIVA)
                throw new CampanhaException(this.titulo, Motivo.ENCERRADA);
            else
                throw new CampanhaCanceladaException("A campanha já foi cancelada!");
        }
    }

    public CampanhaStatus getStatus() {
        return status;
    }

    public Donatario getCriador() {
        return criador;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        if(dataInicio.isAfter(dataFim))
            throw new IllegalArgumentException("A data de inicio deve ser anterior à data de encerramento!");

        if(status == CampanhaStatus.INATIVA)
            throw new CampanhaEncerradaException("A campanha já foi encerrada, não foi possivel setar a data de inicio!");

        if(status == CampanhaStatus.CANCELADA)
            throw new CampanhaCanceladaException("A campanha foi cancelada, não foi possivel setar a data de inicio!");

        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        if(dataFim.isBefore(dataInicio))
            throw new IllegalArgumentException("A data de encerramento deve ser posterior a data de inicio!");

        if(status == CampanhaStatus.INATIVA)
            throw new CampanhaEncerradaException("A campanha já foi encerrada, não foi possivel setar a data de encerramento!");

        if(status == CampanhaStatus.CANCELADA)
            throw new CampanhaCanceladaException("A campanha foi cancelada, não foi possivel setar a data de encerramento!");

        this.dataFim = dataFim;
    }

    public String getId() {
        return id;
    }

    public int getMetaItens() {
        return metaItens;
    }

    public void addDoacao(Doacao doacao){

        if(status == CampanhaStatus.INATIVA || status == CampanhaStatus.CANCELADA){
            throw new CampanhaEncerradaException("Esta campanha já foi encerrada, não foi possível adicionar a doação!");
        }

        if(doacao == null){
            throw new IllegalArgumentException("Doação invalida!");
        }

        doacoes.add(doacao);

        if(doacao.getTipo() == TipoDoacao.MONETARIA){
            DoacaoMonetaria dm = (DoacaoMonetaria) doacao;
            valorMonetarioArrecadado = valorMonetarioArrecadado.add(BigDecimal.valueOf(dm.valorDoacao()));
        }

    }

    public boolean isAtiva(){
        LocalDate hoje = LocalDate.now();

        return !hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim) && status == CampanhaStatus.ATIVA;
    }

    public List<Doacao> listarDoacoesMonetarias(){
        return doacoes.stream().filter(doacao -> doacao.getTipo() == TipoDoacao.MONETARIA).toList();
    }

    public List<Doacao> listarDoacoesItens(){
        return doacoes.stream().filter(doacao -> doacao.getTipo() == TipoDoacao.ITEM).toList();
    }

    public BigDecimal calcularValorArrecadado(){
        return valorMonetarioArrecadado;
    }

    //calcula a porcentagem do progresso da doação monetaria
    public BigDecimal calcularProgressoMonetario() {
        return calcularValorArrecadado()
                .multiply(BigDecimal.valueOf(100))
                .divide(metaMonetaria, 2, RoundingMode.HALF_UP);
    }

    //calcula a porcentagem do progresso da doação de itens
    public double calcularProgressoItens(){
        return (double) listarDoacoesItens().size()/ (double) metaItens * 100;
    }

}
