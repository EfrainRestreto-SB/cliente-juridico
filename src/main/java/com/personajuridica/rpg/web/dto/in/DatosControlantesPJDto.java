package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.util.List;

@Data
public class DatosControlantesPJDto {
    private Boolean esFilialSubsidiariaPJ;
    private Boolean tieneJuntaDirectivaPrincipalSuplentePJ;
    private Boolean tienePresidenteGerenteGeneralPJ;
    private Boolean tieneRepresentanteLegalPJ;
    private List<ControlantePJDto> listaControlantesPJ;
}
