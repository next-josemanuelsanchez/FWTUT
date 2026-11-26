package es.iam.fwtut.bta.dominio.monitor;

import java.util.List;

/**
 * La clase Checks.
 *
 * @author INDRA
 */
public class Checks {
    
    /** El atributo monitor. */
    private List<CheckDTO> controles;

    /**
     * Obtiene checks.
     *
     * @return checks
     */
    public List<CheckDTO> getChecks() {
        return controles;
    }

    /**
     * Establece checks.
     *
     * @param checks nuevo checks
     */
    public void setChecks(List<CheckDTO> controles) {
        this.controles = controles;
    }

}
