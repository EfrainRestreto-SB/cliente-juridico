package com.personajuridica.rpg.web.dto.in;

import lombok.Data;

@Data
public class DatosPersonaJuridicaWrapperDto {
    private DatosGeneralesPJDto datosGeneralesPJ;
    private DatosRepresentanteLegalPJDto datosRepresentanteLegalPJ;
    private DatosFinancierosPJDto datosFinancierosPJ;
    private DatosRegulatoriosPJDto datosRegulatoriosPJ;
    private DatosAccionistasPJDto datosAccionistasPJ;
    private DatosDirectivaPJDto datosDirectivaPJ;
    private DatosControlantesPJDto datosControlantesPJ;
    private DatosReferenciasBancariasPJDto datosReferenciasBancariasPJ;
    private DatosReferenciasComercialesPJDto datosReferenciasComercialesPJ;
    private DatosExclusivosBancoPJDto datosExclusivosBancoPJ;
}
