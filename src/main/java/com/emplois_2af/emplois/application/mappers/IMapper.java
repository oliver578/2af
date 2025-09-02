package com.emplois_2af.emplois.application.mappers;

public interface IMapper<U, V> {
    V toDto(U u);

    U fromDto(V dto);
}
