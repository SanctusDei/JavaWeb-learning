package com.sanctusdei.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzQueryParam {

    private String name; // 课程名
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin; // 课程开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end; // 课程截止时间
    private Integer page = 1;
    private Integer pageSize = 10;

}
