package com.arlys.englishlab.Model;

public class Datos {

    private String nombre;
    private String apellido;
    private String nickname;
    private int edad;
    private String colegio;
    private String sexo;


    public Datos(String nombre, String apellido, String nickname, int edad, String colegio, String sexo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nickname = nickname;
        this.edad = edad;
        this.colegio = colegio;
        this.sexo = sexo;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setColegio(String colegio) {
        this.colegio = colegio;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNickname() {
        return nickname;
    }

    public int getEdad() {
        return edad;
    }

    public String getColegio() {
        return colegio;
    }

    public String getSexo() {
        return sexo;
    }
}
