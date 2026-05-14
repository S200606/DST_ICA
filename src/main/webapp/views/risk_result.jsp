<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ page import="cn.edu.zju.bean.RiskAssessment" %>

<%
  RiskAssessment assessment = (RiskAssessment) request.getAttribute("assessment");
%>

<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <title>Risk Assessment Result</title>

  <link href="<%=request.getContextPath()%>/static/bootstrap/css/bootstrap.css" rel="stylesheet">
  <script src="<%=request.getContextPath()%>/static/jquery/jquery-3.4.1.js"></script>
  <script src="<%=request.getContextPath()%>/static/bootstrap/js/bootstrap.bundle.min.js"></script>
  <link href="<%=request.getContextPath()%>/static/css/app.css" rel="stylesheet">
</head>

<body>

<div class="container-fluid">
  <div class="row">

    <jsp:include page="nav.jsp">
      <jsp:param name="active" value="riskAssessment"/>
    </jsp:include>

    <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">

      <h1 class="mt-4">Risk Assessment Result</h1>
      <hr>

      <% if (assessment != null) { %>

      <div class="card mb-4">
        <div class="card-body">

          <h4 class="card-title">
            Risk Level:
            <% if ("HIGH".equals(assessment.getRiskLevel())) { %>
            <span class="badge badge-danger"><%= assessment.getRiskLevel() %></span>
            <% } else if ("MEDIUM".equals(assessment.getRiskLevel())) { %>
            <span class="badge badge-warning"><%= assessment.getRiskLevel() %></span>
            <% } else { %>
            <span class="badge badge-success"><%= assessment.getRiskLevel() %></span>
            <% } %>
          </h4>

          <hr>

          <p>
            <strong>Sample ID:</strong>
            <%= assessment.getSampleId() %>
          </p>

          <p>
            <strong>Drug Label ID:</strong>
            <%= assessment.getDrugLabelId() %>
          </p>

          <p>
            <strong>Drug Name:</strong>
            <%= assessment.getDrugName() %>
          </p>

          <p>
            <strong>Gene Name:</strong>
            <%= assessment.getGeneName() %>
          </p>

          <hr>

          <h5>Medication Advice</h5>
          <p><%= assessment.getAdvice() %></p>

          <h5>Assessment Rationale</h5>
          <p><%= assessment.getRationale() %></p>

          <h5>Evidence</h5>
          <pre style="white-space: pre-wrap;"><%= assessment.getEvidence() %></pre>

          <hr>

          <p>
            <strong>Rule Version:</strong>
            <%= assessment.getRuleVersion() %>
          </p>

        </div>
      </div>

      <% } else { %>

      <div class="alert alert-danger">
        No assessment result was generated.
      </div>

      <% } %>

      <a class="btn btn-secondary" href="<%=request.getContextPath()%>/riskAssessment">
        Back to Assessment
      </a>

    </main>

  </div>
</div>

</body>
</html>