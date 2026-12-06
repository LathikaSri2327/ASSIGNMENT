package com.apiplatform.dto.request;

import com.apiplatform.enums.ApiStatus;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateApiRequest {

    @Size(max = 100, message = "API name must not exceed 100 characters")
    private String name;

    private String description;

    @Size(max = 500, message = "Base URL must not exceed 500 characters")
    private String baseUrl;

    private ApiStatus status;
}
