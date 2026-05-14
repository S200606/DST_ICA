package cn.edu.zju.dao;

import cn.edu.zju.bean.RiskAssessment;
import cn.edu.zju.dbutils.DBUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RiskAssessmentDao extends BaseDao {

    private static final Logger log = LoggerFactory.getLogger(RiskAssessmentDao.class);

    public boolean save(RiskAssessment riskAssessment) {
        final boolean[] success = {false};

        DBUtils.execSQL(connection -> {
            String sql = "INSERT INTO risk_assessment " +
                    "(sample_id, drug_label_id, drug_name, gene_name, risk_level, advice, rationale, evidence, rule_version) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, riskAssessment.getSampleId());
                preparedStatement.setString(2, riskAssessment.getDrugLabelId());
                preparedStatement.setString(3, riskAssessment.getDrugName());
                preparedStatement.setString(4, riskAssessment.getGeneName());
                preparedStatement.setString(5, riskAssessment.getRiskLevel());
                preparedStatement.setString(6, riskAssessment.getAdvice());
                preparedStatement.setString(7, riskAssessment.getRationale());
                preparedStatement.setString(8, riskAssessment.getEvidence());
                preparedStatement.setString(9, riskAssessment.getRuleVersion());

                int rows = preparedStatement.executeUpdate();
                success[0] = rows > 0;

                preparedStatement.close();
            } catch (SQLException e) {
                log.info("Failed to save risk assessment", e);
            }
        });

        return success[0];
    }

    public RiskAssessment findById(int id) {
        final RiskAssessment[] result = {null};

        DBUtils.execSQL(connection -> {
            String sql = "SELECT * FROM risk_assessment WHERE id = ?";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setInt(1, id);

                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    result[0] = mapResultSetToRiskAssessment(resultSet);
                }

                resultSet.close();
                preparedStatement.close();
            } catch (SQLException e) {
                log.info("Failed to find risk assessment by id", e);
            }
        });

        return result[0];
    }

    public List<RiskAssessment> findBySampleId(String sampleId) {
        List<RiskAssessment> riskAssessments = new ArrayList<>();

        DBUtils.execSQL(connection -> {
            String sql = "SELECT * FROM risk_assessment WHERE sample_id = ? ORDER BY created_at DESC";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, sampleId);

                ResultSet resultSet = preparedStatement.executeQuery();

                while (resultSet.next()) {
                    riskAssessments.add(mapResultSetToRiskAssessment(resultSet));
                }

                resultSet.close();
                preparedStatement.close();
            } catch (SQLException e) {
                log.info("Failed to find risk assessments by sample id", e);
            }
        });

        return riskAssessments;
    }

    public List<RiskAssessment> findAll() {
        List<RiskAssessment> riskAssessments = new ArrayList<>();

        DBUtils.execSQL(connection -> {
            String sql = "SELECT * FROM risk_assessment ORDER BY created_at DESC";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery();

                while (resultSet.next()) {
                    riskAssessments.add(mapResultSetToRiskAssessment(resultSet));
                }

                resultSet.close();
                preparedStatement.close();
            } catch (SQLException e) {
                log.info("Failed to find all risk assessments", e);
            }
        });

        return riskAssessments;
    }

    private RiskAssessment mapResultSetToRiskAssessment(ResultSet resultSet) throws SQLException {
        RiskAssessment riskAssessment = new RiskAssessment();

        riskAssessment.setId(resultSet.getInt("id"));
        riskAssessment.setSampleId(resultSet.getString("sampleId"));
        riskAssessment.setDrugLabelId(resultSet.getString("drugLabelId"));
        riskAssessment.setDrugName(resultSet.getString("drug_name"));
        riskAssessment.setGeneName(resultSet.getString("gene_name"));
        riskAssessment.setRiskLevel(resultSet.getString("risk_level"));
        riskAssessment.setAdvice(resultSet.getString("advice"));
        riskAssessment.setRationale(resultSet.getString("rationale"));
        riskAssessment.setEvidence(resultSet.getString("evidence"));
        riskAssessment.setRuleVersion(resultSet.getString("rule_version"));
        riskAssessment.setCreatedAt(resultSet.getTimestamp("created_at"));

        return riskAssessment;
    }
}