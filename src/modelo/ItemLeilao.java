package modelo;

import java.math.BigDecimal;

public class ItemLeilao {
    private String nomeItem;
    private String descricao;
    private BigDecimal lanceMinimo;
    private BigDecimal maiorLance;
    private Doador vencedorAtual;

    public ItemLeilao(String nomeItem, String descricao, BigDecimal lanceMinimo) {
        this.nomeItem = nomeItem;
        this.descricao = descricao;
        this.lanceMinimo = lanceMinimo;
        this.maiorLance = BigDecimal.ZERO;
        this.vencedorAtual = null;
    }

    public boolean registrarLance(Doador doador, BigDecimal valorLance) {

        if (vencedorAtual == null) {
            if (valorLance.compareTo(lanceMinimo) >= 0) {
                this.maiorLance = valorLance;
                this.vencedorAtual = doador;
                return true;
            }
            return false;
        }

        // Se já existe um lance, o novo precisa ser estritamente maior (>)
        if (valorLance.compareTo(maiorLance) > 0) {
            this.maiorLance = valorLance;
            this.vencedorAtual = doador;
            return true;
        }
        return false;
    }

    public String getNomeItem() { 
        return nomeItem; 
    }
    public String getDescricao() { 
        return descricao; 
    }
    public BigDecimal getLanceMinimo() { 
        return lanceMinimo; 
    }
    public BigDecimal getMaiorLance() { 
        return maiorLance; 
    }
    public Doador getVencedorAtual() { 
        return vencedorAtual; 
    }
}