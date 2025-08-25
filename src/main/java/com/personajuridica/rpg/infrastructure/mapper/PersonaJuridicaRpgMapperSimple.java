package com.personajuridica.rpg.infrastructure.mapper;

import com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto;

/**
 * Mapper simplificado para convertir DatosPersonaJuridicaDto a formato de trama RPG
 */
public class PersonaJuridicaRpgMapperSimple {
    
    public static String map(DatosPersonaJuridicaDto dto) {
        if (dto == null || dto.getDatosPersonaJuridica() == null) {
            throw new IllegalArgumentException("DatosPersonaJuridicaDto y datos anidados no pueden ser null");
        }
        
        var datos = dto.getDatosPersonaJuridica();
        StringBuilder trama = new StringBuilder();
        
        trama.append("=== TRAMA RPG PERSONA JURIDICA ===\n");
        
        // Datos generales
        if (datos.getDatosGeneralesPJ() != null) {
            var general = datos.getDatosGeneralesPJ();
            trama.append(String.format("RAZON SOCIAL: %s\n", 
                safeString(general.getNombreRazonSocialPJ())));
            trama.append(String.format("TIPO ENTIDAD: %s\n", 
                safeString(general.getTipoEntidadPJ())));
            trama.append(String.format("IDENTIFICACION: %s - %s\n", 
                safeString(general.getTipoIdentificacionPJ()),
                safeString(general.getNumeroIdentificacionPJ())));
        }
        
        // Datos del representante legal
        if (datos.getDatosRepresentanteLegalPJ() != null) {
            var repLegal = datos.getDatosRepresentanteLegalPJ();
            trama.append(String.format("REP LEGAL: %s %s\n", 
                safeString(repLegal.getPrimerNombreRepresentanteLegalPJ()),
                safeString(repLegal.getPrimerApellidoRepresentanteLegalPJ())));
            trama.append(String.format("DOC REP LEGAL: %s - %s\n", 
                safeString(repLegal.getTipoIdentificacionRepresentanteLegalPJ()),
                safeString(repLegal.getNumeroIdentificacionRepresentanteLegalPJ())));
        }
        
        // Datos financieros
        if (datos.getDatosFinancierosPJ() != null) {
            var financieros = datos.getDatosFinancierosPJ();
            trama.append(String.format("ACTIVIDAD ECONOMICA: %s\n", 
                safeString(financieros.getCodigoActividadEconomicaPJ())));
            trama.append(String.format("INGRESOS MENSUALES: %s\n", 
                safeString(financieros.getIngresoMensualPJ())));
            trama.append(String.format("TOTAL ACTIVOS: %s\n", 
                safeString(financieros.getTotalActivosPJ())));
        }
        
        // Datos de accionistas
        if (datos.getDatosAccionistasPJ() != null && 
            datos.getDatosAccionistasPJ().getListaAccionistasPJ() != null) {
            var accionistas = datos.getDatosAccionistasPJ().getListaAccionistasPJ();
            trama.append(String.format("ACCIONISTAS: %d registros\n", accionistas.size()));
            for (var accionista : accionistas) {
                trama.append(String.format("  - %s %s (%s%%)\n",
                    safeString(accionista.getPrimerNombreAccionistaPJ()),
                    safeString(accionista.getPrimerApellidoAccionistaPJ()),
                    safeString(accionista.getPorcentajeParticipacionAccionistaPJ())));
            }
        }
        
        // Datos exclusivos del banco
        if (datos.getDatosExclusivosBancoPJ() != null) {
            var exclusivos = datos.getDatosExclusivosBancoPJ();
            trama.append(String.format("OFICIAL: %s\n", 
                safeString(exclusivos.getCodigoOficialPJ())));
            trama.append(String.format("OFICINA: %s\n", 
                safeString(exclusivos.getOficinaPJ())));
            trama.append(String.format("SEGMENTO: %s\n", 
                safeString(exclusivos.getSegmentoPJ())));
        }
        
        trama.append("=== FIN TRAMA RPG ===");
        
        return trama.toString();
    }
    
    private static String safeString(String value) {
        return value != null ? value : "";
    }
}
