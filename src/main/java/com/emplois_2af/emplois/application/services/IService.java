package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IService<T> {
    List<T> findByUserId(Long id);

    T findById(Long id);

    T create(T t);

    T update(T t);

    boolean delete(Long id);

    List<T> findAll();

    Page<T> search(CustomPageRequest pageRequest);
}

