package org.example.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstateExcelRowDto {

    @ExcelProperty("cadastr")
    private String cadastr;

    @ExcelProperty("type")
    private String type;

    @ExcelProperty("square")
    private Double square;

    @ExcelProperty("price")
    private Double price;
}