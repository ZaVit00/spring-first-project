package com.finconsgroup.spring_first_project.dto.request;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequestDto {

    private String name;

    private Double cost;

    private String author;
}
