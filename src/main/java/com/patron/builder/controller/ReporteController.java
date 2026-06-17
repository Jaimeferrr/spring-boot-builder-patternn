package com.patron.builder.controller;

import com.patron.builder.dto.ReporteDto;
import com.patron.builder.entity.Reporte;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

    @PostMapping("/crear")
    public ResponseEntity<?> crearReporte(@RequestBody ReporteDto reporte) {
        try {
            Reporte.Builder builder = new Reporte.Builder(reporte.getTitulo(), reporte.getFormato());
            builder.colorCabecera(reporte.getColorCabecera())
                    .incluirGraficos(reporte.isIncluirGraficos())
                    .tipoGrafico(reporte.getTipoGrafico())
                    .columnas(reporte.getColumnas())
                    .pieDePagina(reporte.getPieDePagina());
            Reporte reporteFinal = builder.build();
            return ResponseEntity.ok(reporteFinal);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
