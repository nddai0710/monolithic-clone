package vn.daijava.controller.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({"currentPage", "totalPages", "totalElements", "data"}) // Ép thứ tự
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class")
public class PageResponse<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private int currentPage;
    private int totalPages;
    private long totalElements;
    private List<T> data;
}
