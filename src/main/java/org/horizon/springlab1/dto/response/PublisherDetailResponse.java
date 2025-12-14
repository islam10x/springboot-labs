package org.horizon.springlab1.dto.response;

import lombok.Data;
import java.util.List;

@Data
public class PublisherDetailResponse {
    private int id;
    private String name;
    private String address;

    private List<BookResponse> books;
}
