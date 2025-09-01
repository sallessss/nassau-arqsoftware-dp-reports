package com.nassau.arq_software_dp;

import com.nassau.arq_software_dp.domain.model.Report;
import com.nassau.arq_software_dp.usecase.GenerateReportUseCase;
import com.nassau.arq_software_dp.usecase.impl.GenerateReportUseCaseImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ArqSoftwareDpApplication {

	public static void main(String[] args) {
		GenerateReportUseCase generateReportUseCase = new GenerateReportUseCaseImpl();

			Report report1 = new Report("Vendas", "Resumo das vendas do primeiro trimestre.");
			Report report2 = new Report("Estoque", "Relatório detalhado do estoque atual.");

			generateReportUseCase.execute(report1, "pdf");

			System.out.println("--------------------------------------------------");

			generateReportUseCase.execute(report2, "excel");
		}

	}

