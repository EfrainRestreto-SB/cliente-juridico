package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DatosExclusivosBancoPJDto {
    private String codigoOficialPJ;
    private String idOficialPJ;
    private String codigoOficinaOficialPJ;
    private String codigoVendedorPJ;
    private String idVenderdorPJ;
    private String codigoOficinaVendedorPJ;
    private String codigoReferidorPJ;
    private String idReferidorPJ;
    private String codigoOficinaReferidorPJ;
    private String tipoReferenciaPJ;
    private String nombreReferenciaPJ;
    private Boolean presentaReporteNegativoPJ;
    private String nombreValidadorPJ;
    private LocalDate fechaValidacionPJ;
    private String nivelDeRiesgoPJ;
    private String segmentoPJ;
    private String subSegmentoPJ;
    private String canalVinculacionPJ;
    private String presentaReferenciasNegativasAPCPJ;
    private String codigoCalificacionPJ;
    private String codigoRiesgoPJ;
    private String oficinaPJ;
    private String cedulaVendedorPJ;
    private String codigoOficialDePesosPJ;
    private String regionPJ;
    private String sucursalPJ;
    private String estadoClientePJ;
    private String tipoClientePJ;
    private String nivelConsultaPJ;
    private String codigoGrupoPJ;
}
