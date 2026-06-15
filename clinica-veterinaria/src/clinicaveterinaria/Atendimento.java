package clinicaveterinaria;

import java.util.Observable;

/**
 * Sistema de Atendimento de Clinica Veterinaria
 *
 * Autores:
 * - Augusto Brando Almeida
 * - Eduardo de Oliveira Ferreira Filho
 */
public class Atendimento extends Observable {
    private Tutor tutor;
    private Animal animal;
    private IServicoCobranca servico;
    private AtendimentoEstado estado;
    private HistoricoAtendimento historico = new HistoricoAtendimento();

    public Atendimento(Tutor tutor, Animal animal, IServicoCobranca servico) {
        this.tutor = tutor;
        this.animal = animal;
        this.servico = servico;
        this.estado = EstadoAgendado.getInstance();
        this.historico.salvar(this.estado);
    }

    public void setEstado(AtendimentoEstado estado) {
        this.estado = estado;
        // guarda no historico toda vez que muda
        this.historico.salvar(this.estado);
        // sempre que muda o estado, avisa os interessados
        setChanged();
        notifyObservers();
    }

    public AtendimentoEstado getEstado() {
        return estado;
    }

    public String getNomeEstado() {
        return estado.getNome();
    }

    public float getValorFinal() {
        return servico.getValor();
    }

    public boolean iniciar() {
        return estado.iniciar(this);
    }

    public boolean finalizar() {
        return estado.finalizar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    // restaura uma situacao anterior do atendimento
    public void restaurarSituacao(int indice) {
        this.estado = this.historico.restaurar(indice);
    }

    public HistoricoAtendimento getHistorico() {
        return historico;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public Animal getAnimal() {
        return animal;
    }
}