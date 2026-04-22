package com.edusys.modules.students.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ImportResponse {
    private int total;
    private int success;
    private int failed;
    private List<String> errors;
}
