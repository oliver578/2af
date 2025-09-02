package com.emplois_2af.emplois.application.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomPageRequest {
    private int page;
    private int size;
    private String query;
    private String location;
    private String sortField;
    private String sortDirection;

    public String getQuery() {
        return query != null ? query : "";
    }
}
