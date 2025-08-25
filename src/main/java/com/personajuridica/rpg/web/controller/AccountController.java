package com.personajuridica.rpg.web.controller;

import com.personajuridica.rpg.web.dto.in.DatosPersonaJuridicaDto;
import com.personajuridica.rpg.application.service.AccountService;
import javax.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para el procesamiento de personas jurídicas RPG
 * Expone endpoints para convertir datos de persona jurídica a formato de trama
 */
@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * Procesa una solicitud de persona jurídica y retorna la trama RPG generada
     * @param dto Datos de la persona jurídica a procesar
     * @return Trama RPG en formato String
     */
    @PostMapping("/process")
    public ResponseEntity<String> createAccount(@Valid @RequestBody DatosPersonaJuridicaDto dto) {
        System.out.println("🎯 DEBUG: Entrando al controlador - AccountController.createAccount()");
        try {
            System.out.println("🎯 DEBUG: Antes de llamar a AccountService.process");
            String trama = accountService.process(dto);
            System.out.println("🎯 DEBUG: Después de procesar - Longitud tramas: " + trama.length());
            return ResponseEntity.ok(trama);
        } catch (Exception e) {
            System.out.println("🎯 DEBUG: Error en controlador: " + e.getMessage());
            return ResponseEntity.badRequest().body("Error procesando cuenta: " + e.getMessage());
        }
    }

    /**
     * Endpoint de salud para verificar que el servicio está funcionando
     * @return Estado del servicio
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Cliente Juridico Service is running");
    }
}
