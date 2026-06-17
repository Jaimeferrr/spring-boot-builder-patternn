package com.patron.builder.dto;

import java.util.List;

public class ReporteDto {

    private String titulo;
    private String formato;
    private String colorCabecera;
    private boolean incluirGraficos;
    private String tipoGrafico;
    private List<String> columnas;
    private String pieDePagina;

    public String getPieDePagina() {
        return pieDePagina;
    }

    public void setPieDePagina(String pieDePagina) {
        this.pieDePagina = pieDePagina;
    }

    public List<String> getColumnas() {
        return columnas;
    }

    public void setColumnas(List<String> columnas) {
        this.columnas = columnas;
    }

    public String getTipoGrafico() {
        return tipoGrafico;
    }

    public void setTipoGrafico(String tipoGrafico) {
        this.tipoGrafico = tipoGrafico;
    }

    public boolean isIncluirGraficos() {
        return incluirGraficos;
    }

    public void setIncluirGraficos(boolean incluirGraficos) {
        this.incluirGraficos = incluirGraficos;
    }

    public String getColorCabecera() {
        return colorCabecera;
    }

    public void setColorCabecera(String colorCabecera) {
        this.colorCabecera = colorCabecera;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
}
