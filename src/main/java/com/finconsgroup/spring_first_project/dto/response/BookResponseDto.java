package com.finconsgroup.spring_first_project.dto.response;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponseDto {

    private Long id;

    private String name;

    private Double cost;

    private String author;
}
