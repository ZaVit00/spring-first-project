package com.finconsgroup.spring_first_project.mapper;

import com.finconsgroup.spring_first_project.dto.request.BookRequestDto;
import com.finconsgroup.spring_first_project.dto.response.BookResponseDto;
import com.finconsgroup.spring_first_project.model.Book;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookMapper {

    /**
     * Maps a create/update request DTO into a Book entity.
     * Note: the id is not provided by the client in this DTO.
     */

    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);

    Book toEntity(BookRequestDto dto);

    /**
     * Maps a Book entity into a response DTO to be returned by the API.
     */
    BookResponseDto toResponseDto(Book entity);

    /**
     * Updates an existing entity with the non-null values from the DTO.
     * Useful for PATCH-like behavior (optional).
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(BookRequestDto dto, @MappingTarget Book entity);


}