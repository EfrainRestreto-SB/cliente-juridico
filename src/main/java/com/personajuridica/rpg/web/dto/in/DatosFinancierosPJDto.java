package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class DatosFinancierosPJDto {
    private String codigoClasificacionPJ;
    private String codigoActividadEconomicaPJ;
    private String codigoCINUPJ;
    private String clasificacionCINUPJ;
    private String codigoCIIUPJ;
    private String codigoMonedaPJ;
    private String tasaCambioPJ;
    private LocalDate fechaCorteInformacionFinancieraPJ;
    private String ingresoMensualPJ;
    private String ingresoMensualDolaresPJ;
    private String otrosIngresosMensualPJ;
    private String otrosIngresosMensualDolaresPJ;
    private String totalIngresosMensualPJ;
    private String totalIngresosMensualDolaresPJ;
    private String totalGastosMensualPJ;
    private String totalGastosMensualDolaresPJ;
    private String utilidadNetaPJ;
    private String utilidadNetaDolaresPJ;
    private String totalActivosPJ;
    private String totalActivosDolaresPJ;
    private String totalPasivosPJ;
    private String totalPasivosDolaresPJ;
    private String patrimonioNetoPJ;
    private String patrimonioNetoDolaresPJ;
    private String descripcionOtrosIngresosPJ;
    private String codigoTamanoEmpresaPJ;
    private String codigoOrigenFondosPJ;
    private String codigoPaisOrigenFondosPJ;
    private String codigoPaisDestinoFondosPJ;
    private String codigoIndustriaPJ;
    private String codigoGrupoEconomicoPJ;
    private String poseeOperacionesInternacionalesPJ;
    private String estimadoMensualOperacionesInternacionalesPJ;
    private List<OperacionInternacionalDto> listaOperacionesInternacionalesPJ;
    private String poseeProductosExteriorPJ;
    private List<ProductoExteriorDto> listaProductosExteriorPJ;
}

@Data
class OperacionInternacionalDto {
    private String codigoPaisOperacionInternacionalPJ;
    private String tipoOperacionInternacionalPJ;
}

@Data
class ProductoExteriorDto {
    private String tipoProductoExteriorPJ;
    private String entidadProductoExteriorPJ;
    private String codigoPaisProductoExteriorPJ;
    private String codigoMonedaProductoExteriorPJ;
}
