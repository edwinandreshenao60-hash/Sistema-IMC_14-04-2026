package modelo;

import controlador.Coordinador;

public class Procesos {

    private Coordinador coordinador;

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }

    public double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    public String clasificarIMC(double imc) {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }

    public boolean validarNombre(String valor) {
        try {
            Integer.parseInt(valor.trim());
            return false;
        } catch (Exception e) {
            if (valor.trim().equals("")) {
                return false;
            } else {
                return true;
            }
        }
    }

    public boolean validarNumeroPositivo(String valor) {
        boolean retorno = false;
        try {
            double num = Double.parseDouble(valor);
            if (num > 0) {
                retorno = true;
            } else {
                retorno = false;
            }
        } catch (Exception e) {
            retorno = false;
        }
        return retorno;
    }

    public boolean validarEdad(String valor) {
        boolean retorno = false;
        try {
            int num = Integer.parseInt(valor.trim());
            if (num > 0) {
                retorno = true;
            } else {
                retorno = false;
            }
        } catch (Exception e) {
            retorno = false;
        }
        return retorno;
    }

    public String formatearIMC(double imc) {
        return String.format("%.2f", imc);
    }
}