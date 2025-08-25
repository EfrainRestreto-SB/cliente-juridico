package com.personajuridica.rpg.web.dto.in;

import lombok.Data;

@Data
public class ControlantePJDto {
    private String numeroControlantePJ;
    private String codigoTipoControlantePJ;
    private String codigoTipoIdentificacionControlantePJ;
    private String numeroIdentificacionControlantePJ;
    private String primerNombreControlantePJ;
    private String segundoNombreControlantePJ;
    private String primerApellidoControlantePJ;
    private String segundoApellidoControlantePJ;
    private Boolean esRepresentanteLegalOrganizacionInternacionalPJ;
    private Boolean sujetoTributacionFiscalUSAControlantePJ;
    private String codigoPaisNacionalidadControlantePJ;
    private String codigoPaisResidenciaFiscalControlantePJ;
    private Boolean esPEPControlantePJ;
    private String cargoPEPControlantePJ;
    private String TINControlantePJ;
}
