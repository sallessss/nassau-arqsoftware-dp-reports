package com.nassau.arq_software_dp.usecase;

import com.nassau.arq_software_dp.domain.model.Report;

public interface GenerateReportUseCase {
    void execute(Report report, String type);
}
