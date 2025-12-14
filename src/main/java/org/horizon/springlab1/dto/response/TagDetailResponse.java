package org.horizon.springlab1.dto.response;

import lombok.Data;
import java.util.List;

@Data
public class TagDetailResponse {
    private int id;
    private String name;

    private List<BookResponse> books;
}
