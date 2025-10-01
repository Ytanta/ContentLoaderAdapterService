package org.example.parser;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.dto.EstateDto;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class ExcelEstateParser {

    public List<EstateDto> parse(InputStream inputStream, String source) throws Exception {
        List<EstateDto> estates = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(inputStream);
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue;

            String cadastr = row.getCell(0).getStringCellValue();
            String type = row.getCell(1).getStringCellValue();
            double square = row.getCell(2).getNumericCellValue();
            double price = row.getCell(3).getNumericCellValue();

            estates.add(EstateDto.builder()
                    .id(UUID.randomUUID())
                    .cadastr(cadastr)
                    .type(type)
                    .square(square)
                    .price(price)
                    .source(source)
                    .build());
        }
        workbook.close();
        return estates;
    }
}
