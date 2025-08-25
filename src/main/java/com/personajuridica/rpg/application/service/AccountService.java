package com.personajuridica.rpg.application.service;

import org.springframework.stereotype.Service;

/**
 * Servicio legacy - DEPRECADO
 * La funcionalidad se ha movido directamente al controlador
 */
@Service
public class AccountService {

    /**
     * Procesa el DTO de persona jurídica y retorna la trama RPG generada
     * @param dto Datos de la persona jurídica a procesar
     * @return Trama RPG en formato String
     */
    public String process(Object dto) {
        if (dto instanceof com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto) {
            return com.personajuridica.rpg.infrastructure.mapper.PersonaJuridicaRpgMapperSimple.map((com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto) dto);
        } else {
            throw new IllegalArgumentException("El parámetro debe ser de tipo DatosPersonaJuridicaDto");
        }
    }
}
