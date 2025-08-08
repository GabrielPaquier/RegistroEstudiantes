package org.example.RegistroEstudiantes.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.htmlunit.jetty.websocket.common.Generator;
import org.openxava.annotations.Hidden;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Estudiante {
    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "sysem-uuid", strategy = "uuid")
    private String id;

    @Column(length = 30, nullable = false, name = "nombres")
    private String nombres;

    @Column(length = 30, nullable = false, name = "apellidos")
    private String apellidos;

    @Column(length = 30, nullable = false, name = "carrera")
    private String carrera;

}
