package com.nassau.arq_software_dp.usecase.impl;

import com.nassau.arq_software_dp.domain.factory.ExcelReportFactory;
import com.nassau.arq_software_dp.domain.factory.PdfReportFactory;
import com.nassau.arq_software_dp.domain.factory.ReportFactory;
import com.nassau.arq_software_dp.domain.model.Report;
import com.nassau.arq_software_dp.usecase.GenerateReportUseCase;

public class GenerateReportUseCaseImpl implements GenerateReportUseCase {

    @Override
    public void execute(Report report, String type) {
        ReportFactory factory;

        switch (type.toLowerCase()) {
            case "pdf":
                factory = new PdfReportFactory();
                break;
            case "excel":
                factory = new ExcelReportFactory();
                break;
            default:
                throw new IllegalArgumentException("Tipo de relatório não suportado: " + type);
        }

        factory.generateReport(report);
    }
}
