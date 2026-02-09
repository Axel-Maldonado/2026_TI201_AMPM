/*
*2026 ITESS-TICS
*Periodo: Enero-Junio
*Asignatura:Programasion orientada a objetos 
Dosente: Francisco Javier Montesillo Puente
*Descripsion : Tema 1.2
*Prueva del entorno del desarrollo 
*Intento de Programador: AMPM 
*Fecha: 09-feb-2026
*/
package tema1ide;
public class Students{
    private String controlNumber;
    private String name;
    private String carear;
    private String gender;

    public Students(String controlNumber, String name, String carear, String gender) {
        this.controlNumber = controlNumber;
        this.name = name;
        this.carear = carear;
        this.gender = gender;
    }


    public String getControlNumber() {
        return controlNumber;
    }

    public void setControlNumber(String controlNumber) {
        this.controlNumber = controlNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCarear() {
        return carear;
    }

    public void setCarear(String carear) {
        this.carear = carear;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Students{" + "controlNumber=" + controlNumber + ", name=" + name + ", carear=" + carear + ", gender=" + gender + '}';
    }
    
} 
