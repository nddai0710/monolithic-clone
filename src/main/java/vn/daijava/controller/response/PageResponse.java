package vn.daijava.controller.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@JsonPropertyOrder({"currentPage", "totalPages", "totalElements", "data"}) // Ép thứ tự
public class PageResponse<T> {
    private int currentPage;
    private int totalPages;
    private long totalElements;
    private List<T> data;
}
