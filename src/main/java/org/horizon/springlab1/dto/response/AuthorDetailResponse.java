package org.horizon.springlab1.dto.response;

import lombok.Data;
import java.util.List;

@Data
public class AuthorDetailResponse {
    private int id;
    private String name;
    private String email;

    private List<BookResponse> books;
}
