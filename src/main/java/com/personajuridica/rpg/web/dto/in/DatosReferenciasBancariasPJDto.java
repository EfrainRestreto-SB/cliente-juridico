package com.personajuridica.rpg.web.dto.in;

import lombok.Data;
import java.util.List;

@Data
public class DatosReferenciasBancariasPJDto {
    private List<ReferenciaBancariaPJDto> listaReferenciasBancariasPJ;
}