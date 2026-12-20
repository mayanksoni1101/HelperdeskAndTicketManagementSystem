package in.helperdesk.controller;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class ApiResponse<T> {
	private int status;
	private Instant timestamp;
	private String message;
	private T data;
	private List<T> dataList;
}
