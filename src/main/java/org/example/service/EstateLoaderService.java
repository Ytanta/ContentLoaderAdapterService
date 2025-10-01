package org.example.service;


import com.alibaba.excel.EasyExcel;
import lombok.RequiredArgsConstructor;
import org.example.dto.EstateDto;
import org.example.dto.EstateExcelRowDto;
import org.example.parser.EstateExcelListener;
import org.example.parser.ExcelEstateParser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class EstateLoaderService {

    private final ExcelEstateParser parser;
    private final KafkaTemplate<String, EstateDto> kafkaTemplate;

    private static final int BATCH_SIZE = 10;

    @Value("${contentloader.topic}")
    private String topic;

    public void loadFile(InputStream inputStream, String source) {
        EasyExcel.read(inputStream, EstateExcelRowDto.class, new EstateExcelListener(kafkaTemplate, source, topic, BATCH_SIZE))
                .sheet()
                .doRead();
    }
}