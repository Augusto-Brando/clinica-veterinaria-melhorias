package clinicaveterinaria;

public class AtendimentoBuilder {
    private Tutor tutor;
    private Animal animal;
    private IServicoCobranca servico;

    public AtendimentoBuilder comTutor(Tutor tutor) {
        this.tutor = tutor;
        return this;
    }

    public AtendimentoBuilder comAnimal(Animal animal) {
        this.animal = animal;
        return this;
    }

    public AtendimentoBuilder comServico(IServicoCobranca servico) {
        this.servico = servico;
        return this;
    }

    public Atendimento build() {
        if (tutor == null) {
            throw new IllegalArgumentException("Atendimento precisa de um tutor");
        }
        if (animal == null) {
            throw new IllegalArgumentException("Atendimento precisa de um animal");
        }
        if (servico == null) {
            throw new IllegalArgumentException("Atendimento precisa de um servico");
        }
        return new Atendimento(tutor, animal, servico);
    }
}