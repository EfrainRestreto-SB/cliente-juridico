package com.personajuridica.rpg.web.controller;

import com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto;
import com.personajuridica.rpg.infrastructure.mapper.PersonaJuridicaRpgMapperSimple;
import javax.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para el procesamiento de personas jurídicas RPG
 * Expone endpoints para convertir datos de persona jurídica a formato de trama
 */
@RestController
@RequestMapping("/api/persona-juridica")
@Validated
public class PersonaJuridicaController {

    /**
     * Procesa una solicitud de persona jurídica y retorna la trama RPG generada
     * @param dto Datos de la persona jurídica a procesar
     * @return Trama RPG en formato String
     */
    @PostMapping("/process")
    public ResponseEntity<String> createPersonaJuridica(@Valid @RequestBody DatosPersonaJuridicaDto dto) {
        System.out.println("🎯 DEBUG: Entrando al controlador - PersonaJuridicaController.createPersonaJuridica()");
        
        try {
            System.out.println("🎯 DEBUG: Antes de llamar al mapper simple");
            String trama = PersonaJuridicaRpgMapperSimple.map(dto);
            System.out.println("🎯 DEBUG: Después de procesar - Longitud trama: " + trama.length());
            return ResponseEntity.ok(trama);
        } catch (Exception e) {
            System.out.println("🎯 DEBUG: Error en controlador: " + e.getMessage());
            return ResponseEntity.badRequest().body("Error procesando persona jurídica: " + e.getMessage());
        }
    }

    /**
     * Endpoint de salud para verificar que el servicio está funcionando
     * @return Estado del servicio
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Persona Juridica Service is running");
    }
}
