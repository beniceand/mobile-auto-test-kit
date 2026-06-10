package com.test.parser;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExcelCaseParser {

    public static List<String> readTestCase(String filePath) {
        final List<String> cases = new ArrayList<>();
        EasyExcel.read(filePath, new AnalysisEventListener<Map<Integer, Object>>() {
            @Override
            public void invoke(Map<Integer, Object> rowData, AnalysisContext context) {
                if (rowData != null && !rowData.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int lastIndex = -1;
                    for (Integer key : rowData.keySet()) {
                        if (key > lastIndex) lastIndex = key;
                    }
                    for (int i = 0; i <= lastIndex; i++) {
                        if (i > 0) sb.append("\t");
                        Object value = rowData.get(i);
                        sb.append(value != null ? value.toString() : "");
                    }
                    String line = sb.toString().trim();
                    if (!line.isEmpty()) {
                        cases.add(line);
                    }
                }
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
            }
        }).sheet().doRead();
        return cases;
    }
}