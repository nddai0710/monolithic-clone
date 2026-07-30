package vn.daijava.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@Builder
@JsonPropertyOrder({"status", "message", "data"}) // Ép thứ tự
@JsonInclude(JsonInclude.Include.NON_NULL) // Ẩn field null
public class ApiResponse implements Serializable {
    private int status;
    private String message;
    private transient Object data;
}
