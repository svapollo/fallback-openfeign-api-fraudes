package org.example.compliance.application;

import org.example.compliance.domain.Company;
import org.example.compliance.domain.CompanyRepository;
import org.example.compliance.domain.CompliancePolicy;
import org.example.compliance.domain.ComplianceScreening;
import org.example.compliance.infrastructure.rest.client.AntiMoneyLaunderingClient;
import org.example.compliance.infrastructure.rest.client.SanctionClient;
import org.springframework.stereotype.Service;

@Service
public class AnalyzeCompanyRiskUseCase {

    private final SanctionClient sanctionClient;
    private final AntiMoneyLaunderingClient antiMoneyLaunderingClient;
    private final CompanyRepository companyRepository;

    public AnalyzeCompanyRiskUseCase(
            SanctionClient sanctionClient,
            AntiMoneyLaunderingClient antiMoneyLaunderingClient,
            CompanyRepository companyRepository
    ) {
        this.sanctionClient = sanctionClient;
        this.antiMoneyLaunderingClient = antiMoneyLaunderingClient;
        this.companyRepository = companyRepository;
    }

    public void execute(Company company){
        var sanctions = sanctionClient.getCompanyRisk(company.getRegistrationNumber());
        var amlProfile = antiMoneyLaunderingClient.screening(company.getRegistrationNumber());

        var screening = new ComplianceScreening(sanctions.toDomain(), amlProfile.toDomain());
        var riskAssessment = CompliancePolicy.evaluate(screening);

        company.applyRiskAssessment(riskAssessment);
        companyRepository.save(company);
    }
}
