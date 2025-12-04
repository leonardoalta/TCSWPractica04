/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 *
 * @author leo
 */
@Entity
@Table(name ="departamento")
public class Departamentos {
@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE,
        generator = "departamento_clave_seq")
@SequenceGenerator(name = "departamento_clave_seq",
        sequenceName = "departamento_clave_seq",
        initialValue=1,
        allocationSize = 1)
@Column
private Long clave;
@Column
private String nombre;
@OneToMany(fetch = FetchType.LAZY)
private List<Empleados> empleados ;

    @Override
    public String toString() {
        return this.nombre;
    }

    public List<Empleados> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Empleados> empleados) {
        this.empleados = empleados;
    }
    public Long getClave() {
        return clave;
    }

    public void setClave(Long clave) {
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
}
