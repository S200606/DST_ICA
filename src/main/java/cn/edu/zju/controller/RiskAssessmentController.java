package cn.edu.zju.controller;

import cn.edu.zju.bean.RiskAssessment;
import cn.edu.zju.dao.RiskAssessmentDao;
import cn.edu.zju.service.RiskAssessmentService;
import cn.edu.zju.servlet.DispatchServlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class RiskAssessmentController {

    private final RiskAssessmentService riskAssessmentService = new RiskAssessmentService();
    private final RiskAssessmentDao riskAssessmentDao = new RiskAssessmentDao();

    public void register(DispatchServlet.Dispatcher dispatcher) {
        dispatcher.registerGetMapping("/riskAssessment", this::riskAssessmentIndex);
        dispatcher.registerPostMapping("/riskAssessment/run", this::runRiskAssessment);
        dispatcher.registerGetMapping("/riskAssessment/history", this::riskAssessmentHistory);
    }

    public void riskAssessmentIndex(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.getRequestDispatcher("/views/risk_assessment.jsp").forward(request, response);
    }

    public void runRiskAssessment(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String sampleId = request.getParameter("sampleId");
        String drugLabelId = request.getParameter("drugLabelId");
        String geneName = request.getParameter("geneName");

        try {
            RiskAssessment assessment = riskAssessmentService.assess(sampleId, drugLabelId, geneName);

            request.setAttribute("assessment", assessment);
            request.getRequestDispatcher("/views/risk_result.jsp").forward(request, response);

        } catch (IllegalArgumentException e) {
            request.setAttribute("validateError", e.getMessage());
            request.getRequestDispatcher("/views/risk_assessment_error.jsp").forward(request, response);
        }
    }

    public void riskAssessmentHistory(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String sampleId = request.getParameter("sampleId");

        if (sampleId == null || sampleId.trim().isEmpty()) {
            request.setAttribute("validateError", "Sample ID cannot be empty.");
            request.getRequestDispatcher("/views/risk_assessment_error.jsp").forward(request, response);
            return;
        }

        List<RiskAssessment> assessments = riskAssessmentDao.findBySampleId(sampleId);

        request.setAttribute("assessments", assessments);
        request.getRequestDispatcher("/views/risk_history.jsp").forward(request, response);
    }
}