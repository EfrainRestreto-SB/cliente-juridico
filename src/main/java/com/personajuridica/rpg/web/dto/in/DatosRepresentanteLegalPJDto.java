package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class DatosRepresentanteLegalPJDto {
    private String primerNombreRepresentanteLegalPJ;
    private String segundoNombreRepresentanteLegalPJ;
    private String primerApellidoRepresentanteLegalPJ;
    private String segundoApellidoRepresentanteLegalPJ;
    private String tipoIdentificacionRepresentanteLegalPJ;
    private String numeroIdentificacionRepresentanteLegalPJ;
    private String lugarExpedicionIdentificacionRepresentanteLegalPJ;
    private LocalDate fechaExpedicionIdentificacionRepresentanteLegalPJ;
    private LocalDate fechaVencimientoIdentificacionRepresentanteLegalPJ;
    private LocalDate fechaNacimientoRepresentanteLegalPJ;
    private String codigoPaisNacimientoRepresentanteLegalPJ;
    private List<NacionalidadRepresentanteLegalDto> listaNacionalidadesRepresentanteLegalPJ;
    private String telefonoPersonalRepresentanteLegalCodigoPaisPJ;
    private String telefonoPersonalRepresentanteLegalNumeroPJ;
    private String telefonoResidenciaRepresentanteLegalCodigoPaisPJ;
    private String telefonoResidenciaRepresentanteLegalNumeroPJ;
    private String correoElectronicoRepresentanteLegalPJ;
    private String codigoPaisResidenciaRepresentanteLegalPJ;
    private String codigoProvinciaResidenciaRepresentanteLegalPJ;
    private String codigoDistritoResidenciaRepresentanteLegalPJ;
    private String codigoCorregimientoResidenciaRepresentanteLegalPJ;
    private String direccionResidenciaRepresentanteLegal1PJ;
    private String direccionResidenciaRepresentanteLegal2PJ;
    private String direccionResidenciaRepresentanteLegal3PJ;
    private String codigoPaisTrabajoRepresentanteLegalPJ;
    private String codigoProvinciaTrabajoRepresentanteLegalPJ;
    private String codigoDistritoTrabajoRepresentanteLegalPJ;
    private String codigoCorregimientoTrabajoRepresentanteLegalPJ;
    private String direccionTrabajoRepresentanteLegal1PJ;
    private String direccionTrabajoRepresentanteLegal2PJ;
    private String direccionTrabajoRepresentanteLegal3PJ;
}

@Data
class NacionalidadRepresentanteLegalDto {
    private String codigoPaisNacionalidadRepresentanteLegalPJ;
}
