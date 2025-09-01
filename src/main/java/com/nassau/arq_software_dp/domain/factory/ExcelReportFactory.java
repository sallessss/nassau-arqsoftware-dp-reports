package com.nassau.arq_software_dp.domain.factory;

import com.nassau.arq_software_dp.domain.model.Report;

public class ExcelReportFactory implements ReportFactory {

    @Override
    public void generateReport(Report report) {
        System.out.println("EXCEL");
        System.out.println("Titulo: " + report.getTitle());
        System.out.println("Conteudo: " + report.getContent());
        System.out.println("Relatório gerado em formato Excel ✅");
    }
}

