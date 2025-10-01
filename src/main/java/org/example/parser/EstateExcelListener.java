package org.example.parser;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.RequiredArgsConstructor;
import org.example.dto.EstateDto;
import org.example.dto.EstateExcelRowDto;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class EstateExcelListener extends AnalysisEventListener<EstateExcelRowDto> {

    private final KafkaTemplate<String, EstateDto> kafkaTemplate;
    private final String source;
    private final String topic;
    private final int batchSize;

    private final List<EstateDto> batch = new ArrayList<>();

    @Override
    public void invoke(EstateExcelRowDto row, AnalysisContext context) {
        if (row.getCadastr() == null || row.getType() == null || row.getSquare() == null || row.getPrice() == null) {
            System.err.println("Skipping invalid row: " + row);
            return;
        }

        EstateDto dto = EstateDto.builder()
                .id(UUID.randomUUID())
                .cadastr(row.getCadastr())
                .type(row.getType())
                .square(row.getSquare())
                .price(row.getPrice())
                .source(source)
                .build();

        batch.add(dto);

        if (batch.size() >= batchSize) {
            sendBatch();
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        if (!batch.isEmpty()) {
            sendBatch();
        }
    }

    private void sendBatch() {
        batch.forEach(dto -> kafkaTemplate.send(topic, dto.getCadastr(), dto));
        System.out.println("Sent batch of " + batch.size() + " estates from " + source);
        batch.clear();
    }
}