package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DatosGeneralesPJDto {
    private String nombreRazonSocialPJ;
    private String tipoEntidadPJ;
    private String claseEntidadPJ;
    private String tipoIdentificacionPJ;
    private String numeroIdentificacionPJ;
    private String codigoPaisConstitucionPJ;
    private LocalDate fechaConstitucionPJ;
    private String paginaWebPJ;
    private String telefonoEntidadCodigoPaisPJ;
    private String telefonoEntidadNumeroPJ;
    private String tipoSociedadPJ;
    private String codigoPaisEntidadPJ;
    private String codigoProvinciaEntidadPJ;
    private String codigoDistritoEntidadPJ;
    private String codigoCorregimientoEntidadPJ;
    private String direccionEntidad1PJ;
    private String direccionEntidad2PJ;
    private String direccionEntidad3PJ;
    private Boolean entidadCotizaEnBolsaPJ;
    private String nombreBolsaPJ;
    private String nombreContactoPrincipalPJ;
    private String cargoContactoPrincipalPJ;
    private String telefonoFijoContactoPrincipalCodigoPaisPJ;
    private String telefonoFijoContactoPrincipalNumeroPJ;
    private String telefonoFijoContactoPrincipalExtensionPJ;
    private String telefonoCelularContactoPrincipalCodigoPaisPJ;
    private String telefonoCelularContactoPrincipalNumeroPJ;
    private String correoElectronicoContactoPrincipalPJ;
}