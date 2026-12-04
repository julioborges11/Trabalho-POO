package gerenciadores;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

public abstract class GerenciadorBase<T> {

    // Atributos compartilhados por todos os gerenciadores
    protected final List<T> registros;
    protected final Class<T> tipoBase;

    protected GerenciadorBase(Class<T> tipoBase) {
        this.tipoBase = Objects.requireNonNull(tipoBase, "O tipo base não pode ser nulo.");
        this.registros = new ArrayList<>();
    }

    // Adiciona validando em tempo de execução via Reflection se o item pertence à superclasse
    protected void adicionarRegistro(T item) {
        Objects.requireNonNull(item, "O registro não pode ser nulo.");
        if (!tipoBase.isInstance(item)) {
            throw new IllegalArgumentException(
                "Tipo inválido. Esperado: " + tipoBase.getSimpleName()
            );
        }
        registros.add(item);
    }

    protected boolean removerRegistro(T item) {
        return registros.remove(item);
    }

    public List<T> listarTodos() {
        return List.copyOf(registros);
    }

    // Generics + Reflection: filtra apenas objetos de uma subclasse específica
    public <S extends T> List<S> listarPorSubclasse(Class<S> subclasse) {
        return registros.stream()
                .filter(subclasse::isInstance)
                .map(subclasse::cast)
                .toList();
    }

    // Generics + Reflection: busca o 1º item da subclasse cujo atributo tem o valor informado
    public <S extends T> Optional<S> buscarPrimeiroPorAtributo(Class<S> subclasse, String nomeCampo, Object valorEsperado) {
        for (T item : registros) {
            if (subclasse.isInstance(item)) {
                Object valorAtual = lerValorCampo(item, nomeCampo);
                if (valoresIguais(valorAtual, valorEsperado)) {
                    return Optional.of(subclasse.cast(item));
                }
            }
        }
        return Optional.empty();
    }

    // Generics + Reflection: verifica se já existe uma instância da subclasse com determinado atributo
    public <S extends T> boolean existeComAtributo(Class<S> subclasse, String nomeCampo, Object valorEsperado) {
        return buscarPrimeiroPorAtributo(subclasse, nomeCampo, valorEsperado).isPresent();
    }

    // Generics + Reflection: permite combinar múltiplas condições na mesma subclasse (ex: título + criador)
    public <S extends T> boolean existe(Class<S> subclasse, Predicate<S> condicao) {
        return registros.stream()
                .filter(subclasse::isInstance)
                .map(subclasse::cast)
                .anyMatch(condicao);
    }

    // Utilitário reaproveitado por Campanhas e Doações para gerar UUID único
    protected String gerarUuidUnico(String nomeCampoId) {
        String id;
        do {
            id = UUID.randomUUID().toString();
        } while (existeComAtributo(tipoBase, nomeCampoId, id));
        return id;
    }

    // Sobe a hierarquia (Subclasse -> Superclasse) para ler atributos privados via Reflection
    private Object lerValorCampo(Object instancia, String nomeCampo) {
        Class<?> classeAtual = instancia.getClass();
        while (classeAtual != null && classeAtual != Object.class) {
            try {
                Field campo = classeAtual.getDeclaredField(nomeCampo);
                campo.setAccessible(true);
                return campo.get(instancia);
            } catch (NoSuchFieldException e) {
                classeAtual = classeAtual.getSuperclass();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Erro ao acessar o campo '" + nomeCampo + "'", e);
            }
        }
        throw new IllegalArgumentException(
            "Campo '" + nomeCampo + "' não encontrado em " + instancia.getClass().getSimpleName()
        );
    }

    private boolean valoresIguais(Object atual, Object esperado) {
        if (atual instanceof String textoAtual && esperado instanceof String textoEsperado) {
            return textoAtual.equalsIgnoreCase(textoEsperado);
        }
        return Objects.equals(atual, esperado);
    }
}