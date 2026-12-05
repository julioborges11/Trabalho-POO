package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.math.RoundingMode;

import excecao.CampanhaCanceladaException;
import excecao.CampanhaEncerradaException;
import excecao.CampanhaException;
import excecao.CampanhaException.Motivo;
import contrato.CriadorCampanha;

public class Campanha {

    private final String id;
    private final CriadorCampanha criador;
    private final List<Doacao> doacoes;
    private String titulo;
    private String motivo;
    private CampanhaStatus status;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorMonetarioArrecadado;
    private BigDecimal metaMonetaria;
    private int metaItens;

    public Campanha(String id, String titulo, String motivo, CriadorCampanha criador, LocalDate dataInicio, LocalDate dataFim, int metaItens, BigDecimal metaMonetaria){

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


    public String getTitulo() {
        return titulo;
    }

    public String getMotivo() {
        return motivo;
    }

    public BigDecimal getMetaMonetaria(){
        return metaMonetaria;
    }

    public List<Doacao> getDoacoes(){
        return List.copyOf(doacoes);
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
        if(status == CampanhaStatus.CANCELADA){
            throw new CampanhaException(titulo, Motivo.CANCELADA);
        }

        if(status == CampanhaStatus.INATIVA){
            throw new CampanhaException(titulo, Motivo.ENCERRADA);
        }

        if(status != CampanhaStatus.ATIVA){
            throw new IllegalStateException("A campanha deve estar ativa para ser encerrada!");
        }

        status = CampanhaStatus.INATIVA;
    }

    public void cancelar(){
        if(status == CampanhaStatus.PLANEJADA || status == CampanhaStatus.ATIVA){
            status = CampanhaStatus.CANCELADA;
        }
        else{
            if(status == CampanhaStatus.INATIVA)
                throw new CampanhaException(this.titulo, Motivo.ENCERRADA);
            else
                throw new CampanhaException(titulo, Motivo.CANCELADA);
        }
    }

    public CampanhaStatus getStatus() {
        return status;
    }

    public CriadorCampanha getCriador() {
        return criador;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        if(dataInicio.isAfter(dataFim))
            throw new IllegalArgumentException("A data de inicio deve ser anterior à data de encerramento!");

        if(status == CampanhaStatus.INATIVA)
            throw new CampanhaException(titulo, Motivo.ENCERRADA);

        if(status == CampanhaStatus.CANCELADA)
            throw new CampanhaException(titulo, Motivo.CANCELADA);

        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        if(dataFim.isBefore(dataInicio))
            throw new IllegalArgumentException("A data de encerramento deve ser posterior a data de inicio!");

        if(status == CampanhaStatus.INATIVA)
            throw new CampanhaException(titulo, Motivo.ENCERRADA);

        if(status == CampanhaStatus.CANCELADA)
            throw new CampanhaException(titulo, Motivo.CANCELADA);

        this.dataFim = dataFim;
    }

    public String getId() {
        return id;
    }

    public int getMetaItens() {
        return metaItens;
    }

    public void addDoacao(Doacao doacao){

        if(doacao == null){
            throw new IllegalArgumentException(
                    "A doação não pode ser nula!");
        }

        if(status == CampanhaStatus.INATIVA){
            throw new CampanhaException(titulo, Motivo.ENCERRADA);
        }

        if(status == CampanhaStatus.CANCELADA){
            throw new CampanhaException(titulo, Motivo.CANCELADA);
        }

        if(!isAtiva()){
            throw new IllegalStateException(
                    "A campanha não está apta a receber doações!");
        }

        if(doacao instanceof DoacaoMonetaria dm){
            valorMonetarioArrecadado = valorMonetarioArrecadado.add(dm.valorDoacao());
        }

        if(doacao instanceof DoacaoItem<?> di && di.getItem() instanceof Dinheiro d){
            valorMonetarioArrecadado = valorMonetarioArrecadado.add(d.getValor());
        }

        doacoes.add(doacao);
    }

    public boolean isAtiva(){
        LocalDate hoje = LocalDate.now();

        return !hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim) && status == CampanhaStatus.ATIVA;
    }

    public List<Doacao> listarDoacoesMonetarias(){
        return doacoes.stream().filter(doacao -> doacao.getTipo() == TipoDoacao.MONETARIA).toList();
    }

    public List<Doacao> listarDoacoesItens(){
        return doacoes.stream().filter(doacao -> doacao instanceof DoacaoItem).toList();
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

    public void editar(String titulo, String motivo, LocalDate dataInicio, LocalDate dataFim, int metaItens, BigDecimal metaMonetaria){

        // validação do estado da campanha

        if(status == CampanhaStatus.INATIVA){
            throw new CampanhaException(this.titulo, Motivo.ENCERRADA);
        }

        if(status == CampanhaStatus.CANCELADA){
            throw new CampanhaException(this.titulo, Motivo.CANCELADA);
        }

        // validação dos atributos

        if(titulo == null || titulo.isBlank() || motivo == null || motivo.isBlank()){

            throw new IllegalArgumentException("O título e o motivo não podem ser vazios!");
        }

        if(dataInicio == null || dataFim == null){
            throw new IllegalArgumentException("Datas inválidas!");
        }

        if(dataFim.isBefore(dataInicio)){
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início!");
        }

        if(metaItens <= 0 || metaMonetaria == null || metaMonetaria.compareTo(BigDecimal.ZERO) <= 0){

            throw new IllegalArgumentException("As metas devem ser maiores que zero!");
        }

        // validações específicas do status

        LocalDate hoje = LocalDate.now();

        if(status == CampanhaStatus.ATIVA){

            if(!dataInicio.isEqual(this.dataInicio)){
                throw new IllegalArgumentException("Não é possível alterar a data de início de uma campanha ativa!");
            }

            if(dataFim.isBefore(hoje)){
                throw new IllegalArgumentException("A data de encerramento deve ser >= hoje!");
            }
        }

        if(status == CampanhaStatus.PLANEJADA && dataInicio.isBefore(hoje)){

            throw new IllegalArgumentException("A data de início deve ser >= hoje!");
        }

        // alteração dos atributos após todas as validações

        this.titulo = titulo;
        this.motivo = motivo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.metaItens = metaItens;
        this.metaMonetaria = metaMonetaria;
    }

}
