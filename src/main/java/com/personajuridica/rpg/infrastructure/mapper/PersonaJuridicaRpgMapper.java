package com.personajuridica.rpg.infrastructure.mapper;

import com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto;
import com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaWrapperDto;
import com.personajuridica.rpg.web.dto.in.DatosGeneralesPJDto;
import com.personajuridica.rpg.web.dto.in.DatosRepresentanteLegalPJDto;
import com.personajuridica.rpg.web.dto.in.DatosFinancierosPJDto;
import com.personajuridica.rpg.web.dto.in.DatosRegulatoriosPJDto;
import com.personajuridica.rpg.web.dto.in.DatosAccionistasPJDto;
import com.personajuridica.rpg.web.dto.in.DatosDirectivaPJDto;
import com.personajuridica.rpg.web.dto.in.DatosControlantesPJDto;
import com.personajuridica.rpg.web.dto.in.DatosReferenciasBancariasPJDto;
import com.personajuridica.rpg.web.dto.in.DatosReferenciasComercialesPJDto;
import com.personajuridica.rpg.web.dto.in.DatosExclusivosBancoPJDto;
import com.personajuridica.rpg.web.dto.in.ReferenciaBancariaPJDto;
import com.personajuridica.rpg.web.dto.in.ReferenciaComercialPJDto;
import com.personajuridica.rpg.web.dto.in.AccionistaPJDto;
import com.personajuridica.rpg.web.dto.in.DirectivoPJDto;
import com.personajuridica.rpg.web.dto.in.ControlantePJDto;

/**
 * Mapper para convertir DatosPersonaJuridicaDto a formato de trama RPG
 * Genera una trama que incluye todos los datos de la persona jurídica
 * con formato de posiciones fijas para sistemas legacy
 */
public class PersonaJuridicaRpgMapper {
    
    public static String map(DatosPersonaJuridicaDto dto) {
        if (dto == null || dto.getDatosPersonaJuridica() == null) {
            throw new IllegalArgumentException("DatosPersonaJuridicaDto y datos anidados no pueden ser null");
        }
        
        var datos = dto.getDatosPersonaJuridica();
        StringBuilder trama = new StringBuilder();
        
        // Datos generales de la persona jurídica
        if (datos.getDatosGeneralesPJ() != null) {
            trama.append(mapDatosGenerales(datos.getDatosGeneralesPJ()));
        }
        
        // Datos del representante legal
        if (datos.getDatosRepresentanteLegalPJ() != null) {
            trama.append(mapDatosRepresentanteLegal(datos.getDatosRepresentanteLegalPJ()));
        }
        
        // Datos financieros
        if (datos.getDatosFinancierosPJ() != null) {
            trama.append(mapDatosFinancieros(datos.getDatosFinancierosPJ()));
        }
        
        // Datos regulatorios
        if (datos.getDatosRegulatoriosPJ() != null) {
            trama.append(mapDatosRegulatorios(datos.getDatosRegulatoriosPJ()));
        }
        
        // Datos de accionistas
        if (datos.getDatosAccionistasPJ() != null) {
            trama.append(mapDatosAccionistas(datos.getDatosAccionistasPJ()));
        }
        
        // Datos de directiva
        if (datos.getDatosDirectivaPJ() != null) {
            trama.append(mapDatosDirectiva(datos.getDatosDirectivaPJ()));
        }
        
        // Datos de controlantes
        if (datos.getDatosControlantesPJ() != null) {
            trama.append(mapDatosControlantes(datos.getDatosControlantesPJ()));
        }
        
        // Referencias bancarias
        if (datos.getDatosReferenciasBancariasPJ() != null) {
            trama.append(mapReferenciasBancarias(datos.getDatosReferenciasBancariasPJ()));
        }
        
        // Referencias comerciales
        if (datos.getDatosReferenciasComercialesPJ() != null) {
            trama.append(mapReferenciasComercialesales(datos.getDatosReferenciasComercialesPJ()));
        }
        
        // Datos exclusivos del banco
        if (datos.getDatosExclusivosBancoPJ() != null) {
            trama.append(mapDatosExclusivosBanco(datos.getDatosExclusivosBancoPJ()));
        }
        
        return trama.toString();
    }
    
    private static String mapDatosGenerales(DatosGeneralesPJDto datos) {
        return String.format("%-45s%-10s%-20s%-4s%-15s%-4s%-10s%-100s%-15s%-15s%-35s%-35s%-35s%-1s%-50s%-50s%-30s%-15s%-15s%-5s%-100s%-50s%-4s%-4s%-4s%-4s",
                safeString(datos.getNombreRazonSocialPJ(), 45),
                safeString(datos.getTipoEntidadPJ(), 10),
                safeString(datos.getClaseEntidadPJ(), 20),
                safeString(datos.getTipoIdentificacionPJ(), 4),
                safeString(datos.getNumeroIdentificacionPJ(), 15),
                safeString(datos.getCodigoPaisConstitucionPJ(), 4),
                safeString(datos.getFechaConstitucionPJ(), 10),
                safeString(datos.getPaginaWebPJ(), 100),
                safeString(datos.getTelefonoEntidadCodigoPaisPJ(), 15),
                safeString(datos.getTelefonoEntidadNumeroPJ(), 15),
                safeString(datos.getDireccionEntidad1PJ(), 35),
                safeString(datos.getDireccionEntidad2PJ(), 35),
                safeString(datos.getDireccionEntidad3PJ(), 35),
                safeBooleanString(datos.getEntidadCotizaEnBolsaPJ()),
                safeString(datos.getNombreBolsaPJ(), 50),
                safeString(datos.getNombreContactoPrincipalPJ(), 50),
                safeString(datos.getCargoContactoPrincipalPJ(), 30),
                safeString(datos.getTelefonoFijoContactoPrincipalNumeroPJ(), 15),
                safeString(datos.getTelefonoCelularContactoPrincipalNumeroPJ(), 15),
                safeString(datos.getTelefonoFijoContactoPrincipalExtensionPJ(), 5),
                safeString(datos.getCorreoElectronicoContactoPrincipalPJ(), 100),
                safeString(datos.getTipoSociedadPJ(), 50),
                safeString(datos.getCodigoPaisEntidadPJ(), 4),
                safeString(datos.getCodigoProvinciaEntidadPJ(), 4),
                safeString(datos.getCodigoDistritoEntidadPJ(), 4),
                safeString(datos.getCodigoCorregimientoEntidadPJ(), 4));
    }
    
    private static String mapDatosRepresentanteLegal(DatosRepresentanteLegalPJDto datos) {
        return String.format("%-4s%-15s%-10s%-30s%-30s%-30s%-30s%-10s%-4s%-1s%-20s%-4s%-4s%-4s%-4s%-35s%-35s%-35s%-15s%-15s%-15s%-15s%-100s%-10s%-200s%-30s%-4s%-4s%-4s%-4s%-35s%-35s%-35s%-15s%-15s%-5s",
                safeString(datos.getTipoIdentificacionRepresentanteLegalPJ(), 4),
                safeString(datos.getNumeroIdentificacionRepresentanteLegalPJ(), 15),
                safeString(datos.getFechaExpedicionRepresentanteLegalPJ(), 10),
                safeString(datos.getPrimerNombreRepresentanteLegalPJ(), 30),
                safeString(datos.getSegundoNombreRepresentanteLegalPJ(), 30),
                safeString(datos.getPrimerApellidoRepresentanteLegalPJ(), 30),
                safeString(datos.getSegundoApellidoRepresentanteLegalPJ(), 30),
                safeString(datos.getFechaNacimientoRepresentanteLegalPJ(), 10),
                safeString(datos.getCodigoPaisNacimientoRepresentanteLegalPJ(), 4),
                safeString(datos.getSexoRepresentanteLegalPJ(), 1),
                safeString(datos.getEstadoCivilRepresentanteLegalPJ(), 20),
                safeString(datos.getCodigoPaisRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoProvinciaRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoDistritoRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoCorregimientoRepresentanteLegalPJ(), 4),
                safeString(datos.getDireccionRepresentanteLegal1PJ(), 35),
                safeString(datos.getDireccionRepresentanteLegal2PJ(), 35),
                safeString(datos.getDireccionRepresentanteLegal3PJ(), 35),
                safeString(datos.getTelefonoFijoRepresentanteLegalNumeroPJ(), 15),
                safeString(datos.getTelefonoCelularRepresentanteLegalNumeroPJ(), 15),
                safeString(datos.getTelefonoFijoRepresentanteLegalCodigoPaisPJ(), 15),
                safeString(datos.getTelefonoCelularRepresentanteLegalCodigoPaisPJ(), 15),
                safeString(datos.getCorreoElectronicoRepresentanteLegalPJ(), 100),
                safeString(datos.getActividadEconomicaRepresentanteLegalPJ(), 10),
                safeString(datos.getDescripcionActividadEconomicaRepresentanteLegalPJ(), 200),
                safeString(datos.getCargoRepresentanteLegalPJ(), 30),
                safeString(datos.getCodigoPaisTrabajoRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoProvinciaTrabajoRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoDistritoTrabajoRepresentanteLegalPJ(), 4),
                safeString(datos.getCodigoCorregimientoTrabajoRepresentanteLegalPJ(), 4),
                safeString(datos.getDireccionTrabajo1RepresentanteLegalPJ(), 35),
                safeString(datos.getDireccionTrabajo2RepresentanteLegalPJ(), 35),
                safeString(datos.getDireccionTrabajo3RepresentanteLegalPJ(), 35),
                safeString(datos.getTelefonoTrabajoRepresentanteLegalNumeroPJ(), 15),
                safeString(datos.getTelefonoTrabajoRepresentanteLegalCodigoPaisPJ(), 15),
                safeString(datos.getTelefonoTrabajoRepresentanteLegalExtensionPJ(), 5));
    }
    
    private static String mapDatosFinancieros(DatosFinancierosPJDto datos) {
        return String.format("%-10s%-20s%-20s%-20s%-20s%-20s%-20s%-20s%-20s%-10s%-200s%-10s%-200s%-20s%-20s%-10s%-10s",
                safeString(datos.getFechaCorteEstadosFinancierosPJ(), 10),
                safeBigDecimalString(datos.getActivosTotalesEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getPasivosTotalesEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getPatrimonioEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getIngresosOperacionalesEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getIngresosNoOperacionalesEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getIngresosTotalesEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getUtilidadNetaEstadosFinancierosPJ()),
                safeBigDecimalString(datos.getVentasPromedioMensualPJ()),
                safeString(datos.getOrigenRecursosPJ(), 10),
                safeString(datos.getDescripcionOrigenRecursosPJ(), 200),
                safeString(datos.getDestinoRecursosPJ(), 10),
                safeString(datos.getDescripcionDestinoRecursosPJ(), 200),
                safeBigDecimalString(datos.getMontoPromedioMensualIngresosEsperadosPJ()),
                safeBigDecimalString(datos.getMontoPromedioMensualEgresosEsperadosPJ()),
                safeIntegerString(datos.getNumeroOperacionesMensualIngresosEsperadosPJ()),
                safeIntegerString(datos.getNumeroOperacionesMensualEgresosEsperadosPJ()));
    }
    
    private static String mapDatosRegulatorios(DatosRegulatoriosPJDto datos) {
        return String.format("%-10s%-1s%-100s%-1s%-10s%-100s%-50s%-100s%-1s%-100s%-20s%-1s%-50s%-4s",
                safeString(datos.getNivelRiesgoPJ(), 10),
                safeString(datos.getEntidadVinculadaSistemaFinancieroPJ(), 1),
                safeString(datos.getNombreEntidadVinculadaSistemaFinancieroPJ(), 100),
                safeString(datos.getRelacionConPersonaExpuestaPoliticamentePJ(), 1),
                safeString(datos.getCodigoRelacionPersonaExpuestaPoliticamentePJ(), 10),
                safeString(datos.getNombrePersonaExpuestaPoliticamentePJ(), 100),
                safeString(datos.getCargoPersonaExpuestaPoliticamentePJ(), 50),
                safeString(datos.getEntidadPersonaExpuestaPoliticamentePJ(), 100),
                safeString(datos.getRelacionConPersonaLimitesSectorPJ(), 1),
                safeString(datos.getNombrePersonaLimitesSectorPJ(), 100),
                safeString(datos.getParticipacionPersonaLimitesSectorPJ(), 20),
                safeString(datos.getFatcaPJ(), 1),
                safeString(datos.getNumeroIdentificacionTributariaExtranjeroFatcaPJ(), 50),
                safeString(datos.getCodigoPaisFatcaPJ(), 4));
    }
    
    private static String mapDatosAccionistas(DatosAccionistasPJDto datos) {
        StringBuilder sb = new StringBuilder();
        if (datos.getListaAccionistasPJ() != null) {
            // Número de accionistas
            sb.append(String.format("%03d", datos.getListaAccionistasPJ().size()));
            
            for (AccionistaPJDto accionista : datos.getListaAccionistasPJ()) {
                sb.append(String.format("%-4s%-15s%-100s%-10s%-4s",
                        safeString(accionista.getTipoIdentificacionAccionistaPJ(), 4),
                        safeString(accionista.getNumeroIdentificacionAccionistaPJ(), 15),
                        safeString(accionista.getNombreAccionistaPJ(), 100),
                        safeString(accionista.getPorcentajeParticipacionAccionistaPJ(), 10),
                        safeString(accionista.getCodigoPaisAccionistaPJ(), 4)));
            }
        } else {
            sb.append("000");
        }
        return sb.toString();
    }
    
    private static String mapDatosDirectiva(DatosDirectivaPJDto datos) {
        StringBuilder sb = new StringBuilder();
        if (datos.getListaDirectivosPJ() != null) {
            // Número de directivos
            sb.append(String.format("%03d", datos.getListaDirectivosPJ().size()));
            
            for (DirectivoPJDto directivo : datos.getListaDirectivosPJ()) {
                sb.append(String.format("%-4s%-15s%-100s%-50s%-10s%-15s%-15s%-100s",
                        safeString(directivo.getTipoIdentificacionDirectivoPJ(), 4),
                        safeString(directivo.getNumeroIdentificacionDirectivoPJ(), 15),
                        safeString(directivo.getNombreDirectivoPJ(), 100),
                        safeString(directivo.getCargoDirectivoPJ(), 50),
                        safeString(directivo.getFechaInicioCargoDirectivoPJ(), 10),
                        safeString(directivo.getTelefonoDirectivoCodigoPaisPJ(), 15),
                        safeString(directivo.getTelefonoDirectivoNumeroPJ(), 15),
                        safeString(directivo.getCorreoElectronicoDirectivoPJ(), 100)));
            }
        } else {
            sb.append("000");
        }
        return sb.toString();
    }
    
    private static String mapDatosControlantes(DatosControlantesPJDto datos) {
        StringBuilder sb = new StringBuilder();
        if (datos.getListaControlantesPJ() != null) {
            // Número de controlantes
            sb.append(String.format("%03d", datos.getListaControlantesPJ().size()));
            
            for (ControlantePJDto controlante : datos.getListaControlantesPJ()) {
                sb.append(String.format("%-4s%-15s%-100s%-10s%-20s%-4s",
                        safeString(controlante.getTipoIdentificacionControlantePJ(), 4),
                        safeString(controlante.getNumeroIdentificacionControlantePJ(), 15),
                        safeString(controlante.getNombreControlantePJ(), 100),
                        safeString(controlante.getPorcentajeParticipacionControlantePJ(), 10),
                        safeString(controlante.getTipoControlControlantePJ(), 20),
                        safeString(controlante.getCodigoPaisControlantePJ(), 4)));
            }
        } else {
            sb.append("000");
        }
        return sb.toString();
    }
    
    private static String mapReferenciasBancarias(DatosReferenciasBancariasPJDto datos) {
        StringBuilder sb = new StringBuilder();
        if (datos.getListaReferenciasBancariasPJ() != null) {
            // Número de referencias bancarias
            sb.append(String.format("%03d", datos.getListaReferenciasBancariasPJ().size()));
            
            for (ReferenciaBancariaPJDto referencia : datos.getListaReferenciasBancariasPJ()) {
                sb.append(String.format("%-100s%-50s%-20s",
                        safeString(referencia.getNombreBancoReferenciaBancariaPJ(), 100),
                        safeString(referencia.getTipoProductoReferenciaBancariaPJ(), 50),
                        safeString(referencia.getTiempoRelacionReferenciaBancariaPJ(), 20)));
            }
        } else {
            sb.append("000");
        }
        return sb.toString();
    }
    
    private static String mapReferenciasComercialesales(DatosReferenciasComercialesPJDto datos) {
        StringBuilder sb = new StringBuilder();
        if (datos.getListaReferenciasComercialesPJ() != null) {
            // Número de referencias comerciales
            sb.append(String.format("%03d", datos.getListaReferenciasComercialesPJ().size()));
            
            for (ReferenciaComercialPJDto referencia : datos.getListaReferenciasComercialesPJ()) {
                sb.append(String.format("%-100s%-35s%-35s%-35s%-15s%-15s%-20s%-50s",
                        safeString(referencia.getEntidadReferenciaComercialPJ(), 100),
                        safeString(referencia.getDireccionReferenciaComercial1PJ(), 35),
                        safeString(referencia.getDireccionReferenciaComercial2PJ(), 35),
                        safeString(referencia.getDireccionReferenciaComercial3PJ(), 35),
                        safeString(referencia.getTelefonoReferenciaComercialCodigoPaisPJ(), 15),
                        safeString(referencia.getTelefonoReferenciaComercialNumeroPJ(), 15),
                        safeString(referencia.getTiempoRelacionReferenciaComercialPJ(), 20),
                        safeString(referencia.getTipoRelacionReferenciaComercialPJ(), 50)));
            }
        } else {
            sb.append("000");
        }
        return sb.toString();
    }
    
    private static String mapDatosExclusivosBanco(DatosExclusivosBancoPJDto datos) {
        return String.format("%-20s%-15s%-20s%-10s%-50s%-50s%-10s%-10s%-10s%-500s%-20s%-200s",
                safeString(datos.getCodigoClientePJ(), 20),
                safeString(datos.getNumeroClientePJ(), 15),
                safeString(datos.getSegmentoClientePJ(), 20),
                safeString(datos.getOficinaPJ(), 10),
                safeString(datos.getFuncionarioComercialPJ(), 50),
                safeString(datos.getFuncionarioOperacionesPJ(), 50),
                safeString(datos.getCodigoActividadEconomicaPJ(), 10),
                safeString(datos.getCodigoSectorEconomicoPJ(), 10),
                safeString(datos.getFechaVinculacionPJ(), 10),
                safeString(datos.getObservacionesPJ(), 500),
                safeString(datos.getEstadoSolicitudPJ(), 20),
                safeString(datos.getMotivoRechazoSolicitudPJ(), 200));
    }
    
    /**
     * Método auxiliar para manejar strings nulos y truncar si exceden el tamaño máximo
     */
    private static String safeString(String value, int maxLength) {
        if (value == null) {
            return String.format("%-" + maxLength + "s", "");
        }
        if (value.length() > maxLength) {
            return value.substring(0, maxLength);
        }
        return String.format("%-" + maxLength + "s", value);
    }
    
    /**
     * Método auxiliar para formatear valores Boolean
     */
    private static String safeBooleanString(Boolean value) {
        if (value == null) {
            return "N";
        }
        return value ? "S" : "N";
    }
    
    /**
     * Método auxiliar para formatear valores BigDecimal
     */
    private static String safeBigDecimalString(java.math.BigDecimal value) {
        if (value == null) {
            return String.format("%-20s", "0.00");
        }
        return String.format("%-20s", value.toString());
    }
    
    /**
     * Método auxiliar para formatear valores Integer
     */
    private static String safeIntegerString(Integer value) {
        if (value == null) {
            return String.format("%-10s", "0");
        }
        return String.format("%-10s", value.toString());
    }
}
