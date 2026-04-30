package com.agh.api.api_usuarios.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class UsuarioDTO {
    private Integer id;
    private String nombre;
    private String email;
}