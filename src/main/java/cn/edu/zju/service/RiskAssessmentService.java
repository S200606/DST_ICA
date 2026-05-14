package cn.edu.zju.service;

import cn.edu.zju.bean.DrugLabel;
import cn.edu.zju.bean.RiskAssessment;
import cn.edu.zju.dao.DrugLabelDao;
import cn.edu.zju.dao.RiskAssessmentDao;

public class RiskAssessmentService {

    private final DrugLabelDao drugLabelDao = new DrugLabelDao();
    private final RiskAssessmentDao riskAssessmentDao = new RiskAssessmentDao();
    private final RiskRuleEngine riskRuleEngine = new RiskRuleEngine();

    public RiskAssessment assess(String sampleId, String drugLabelId, String geneName) {
        if (sampleId == null || sampleId.trim().isEmpty()) {
            throw new IllegalArgumentException("Sample ID cannot be empty.");
        }

        if (drugLabelId == null || drugLabelId.trim().isEmpty()) {
            throw new IllegalArgumentException("Drug Label ID cannot be empty.");
        }

        if (geneName == null || geneName.trim().isEmpty()) {
            throw new IllegalArgumentException("Gene name cannot be empty.");
        }

        DrugLabel drugLabel = drugLabelDao.findById(drugLabelId);

        if (drugLabel == null) {
            throw new IllegalArgumentException("No drug label record was found for ID: " + drugLabelId);
        }

        String drugName = drugLabel.getName();
        String evidence = buildEvidenceText(drugLabel);

        String riskLevel = riskRuleEngine.assessRiskLevel(evidence);
        String advice = riskRuleEngine.buildAdvice(riskLevel);
        String rationale = riskRuleEngine.buildRationale(geneName, drugName, riskLevel);

        RiskAssessment riskAssessment = new RiskAssessment();

        riskAssessment.setSampleId(sampleId);
        riskAssessment.setDrugLabelId(drugLabelId);
        riskAssessment.setDrugName(drugName);
        riskAssessment.setGeneName(geneName);
        riskAssessment.setRiskLevel(riskLevel);
        riskAssessment.setAdvice(advice);
        riskAssessment.setRationale(rationale);
        riskAssessment.setEvidence(evidence);
        riskAssessment.setRuleVersion("v1.0");

        riskAssessmentDao.save(riskAssessment);

        return riskAssessment;
    }

    private String buildEvidenceText(DrugLabel drugLabel) {
        StringBuilder evidence = new StringBuilder();

        appendIfNotEmpty(evidence, "Summary", drugLabel.getSummaryMarkdown());
        appendIfNotEmpty(evidence, "Text", drugLabel.getTextMarkdown());
        appendIfNotEmpty(evidence, "Prescribing", drugLabel.getPrescribingMarkdown());
        appendIfNotEmpty(evidence, "Source", drugLabel.getSource());
        appendIfNotEmpty(evidence, "Raw", drugLabel.getRaw());

        if (evidence.length() == 0) {
            return "No detailed drug-label evidence was available for this record.";
        }

        return evidence.toString();
    }

    private void appendIfNotEmpty(StringBuilder builder, String label, String value) {
        if (value != null && !value.trim().isEmpty()) {
            builder.append(label)
                    .append(": ")
                    .append(value.trim())
                    .append("\n\n");
        }
    }
}