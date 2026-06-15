package clinicaveterinaria;

import java.util.ArrayList;
import java.util.List;

public class HistoricoAtendimento {
    private List<AtendimentoEstado> historico = new ArrayList<AtendimentoEstado>();

    public void salvar(AtendimentoEstado estado) {
        this.historico.add(estado);
    }

    public AtendimentoEstado restaurar(int indice) {
        if (indice < 0 || indice > this.historico.size() - 1) {
            throw new IllegalArgumentException("Indice invalido");
        }
        return this.historico.get(indice);
    }

    public List<AtendimentoEstado> getHistorico() {
        return this.historico;
    }
}