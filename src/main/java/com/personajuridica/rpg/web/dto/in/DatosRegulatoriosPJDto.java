package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.util.List;

@Data
public class DatosRegulatoriosPJDto {
    private DatosRegulatoriosPEPPJDto datosRegulatoriosPEPPJ;
    private DatosRegulatoriosRecursosPublicosPJDto datosRegulatoriosRecursosPublicosPJ;
    private DatosRegulatoriosFATCAPJDto datosRegulatoriosFATCAPJ;
    private DatosRegulatoriosCRSPJDto datosRegulatoriosCRSPJ;
    private DatosRegulatoriosZonaFrancaPJDto datosRegulatoriosZonaFrancaPJ;
}

@Data
class DatosRegulatoriosPEPPJDto {
    private Boolean tieneRelacionPEPPJ;
    private String codigoRelacionPEPPJ;
}

@Data
class DatosRegulatoriosRecursosPublicosPJDto {
    private Boolean manejaRecursosPublicosPJ;
    private Boolean manejaRecursosPublicosCampanasPoliticasPJ;
}

@Data
class DatosRegulatoriosFATCAPJDto {
    private Boolean reportadoFATCAPJ;
    private Boolean tributaFiscalmenteUSAFATCAPJ;
    private String TINFATCAPJ;
    private Boolean vigiladaSuperFACTCAPJ;
    private String GIINFATCAPJ;
}

@Data
class DatosRegulatoriosCRSPJDto {
    private List<CRSDto> listaCRSPJ;
}

@Data
class CRSDto {
    private String codigoPaisCRSPJ;
    private String numeroIdentificacionTributariaCRSPJ;
}

@Data
class DatosRegulatoriosZonaFrancaPJDto {
    private Boolean negocioEnZonaFrancaPJ;
    private List<ZonaFrancaDto> listaNegocioZonaFrancaPJ;
}

@Data
class ZonaFrancaDto {
    private String codigoPaisZonaFrancaPJ;
}
