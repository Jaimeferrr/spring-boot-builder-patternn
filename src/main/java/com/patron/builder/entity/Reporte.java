package com.patron.builder.entity;

import java.util.List;

public class Reporte {

    private final String titulo;
    private final String formato;
    private final String colorCabecera;
    private final boolean incluirGraficos;
    private final String tipoGrafico;
    private final List<String> columnas;
    private final String pieDePagina;

    @Override
    public String toString() {
        return "Reporte{" +
                "título='" + titulo + '\'' +
                ", formato='" + formato + '\'' +
                ", colorCabecera='" + colorCabecera + '\'' +
                ", incluirGraficos=" + incluirGraficos +
                ", tipoGrafico='" + tipoGrafico + '\'' +
                ", columnas=" + columnas +
                ", pieDePagina='" + pieDePagina + '\'' +
                '}';
    }

    public boolean isIncluirGraficos() {
        return incluirGraficos;
    }

    public String getFormato() {
        return formato;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getColorCabecera() {
        return colorCabecera;
    }

    public String getTipoGrafico() {
        return tipoGrafico;
    }

    public List<String> getColumnas() {
        return columnas;
    }

    public String getPieDePagina() {
        return pieDePagina;
    }

    private Reporte(Builder builder) {
        this.titulo = builder.titulo;
        this.formato = builder.formato;
        this.colorCabecera = builder.colorCabecera;
        this.incluirGraficos = builder.incluirGraficos;
        this.tipoGrafico = builder.tipoGrafico;
        this.columnas = builder.columnas;
        this.pieDePagina = builder.pieDePagina;
    }

    public static class Builder {

        private final String titulo;
        private final String formato;
        private String colorCabecera;
        private boolean incluirGraficos;
        private String tipoGrafico;
        private List<String> columnas;
        private String pieDePagina;

        public Builder(String titulo, String formato) {
            this.titulo = titulo;
            this.formato = formato;
        }

        public Builder colorCabecera(String colorCabecera) {
            this.colorCabecera = colorCabecera;
            return this;
        }
        public Builder incluirGraficos(boolean incluirGraficos) {
            this.incluirGraficos = incluirGraficos;
            return this;
        }

        public Builder tipoGrafico(String tipoGrafico) {
            this.tipoGrafico = tipoGrafico;
            return this;
        }

        public Builder columnas(List<String> columnas) {
            this.columnas = columnas;
            return this;
        }

        public Builder pieDePagina(String pieDePagina) {
            this.pieDePagina = pieDePagina;
            return this;
        }

        public Reporte build() {
            if (titulo == null || titulo.isEmpty() ) {
                throw new IllegalStateException("titulo requerido");
            }
            if (incluirGraficos && (tipoGrafico == null || tipoGrafico.isEmpty())) {
                throw new IllegalStateException("Si el reporte tiene gráficos, tipo grafico requerido");
            }
            return new Reporte(this);
        }


    }
}
