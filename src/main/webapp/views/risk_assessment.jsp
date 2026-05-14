<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <title>Medication Risk Assessment</title>

    <link href="<%=request.getContextPath()%>/static/bootstrap/css/bootstrap.css" rel="stylesheet">
    <script src="<%=request.getContextPath()%>/static/jquery/jquery-3.4.1.js"></script>
    <script src="<%=request.getContextPath()%>/static/bootstrap/js/bootstrap.bundle.min.js"></script>
    <link href="<%=request.getContextPath()%>/static/css/app.css" rel="stylesheet">
</head>

<body>

<nav class="navbar navbar-dark fixed-top bg-dark flex-md-nowrap p-0 shadow">
    <a class="navbar-brand col-sm-3 col-md-2 mr-0" href="<%=request.getContextPath()%>/">
        Precision Medicine Matching System
    </a>
</nav>

<div class="container-fluid">
    <div class="row">

        <jsp:include page="nav.jsp">
            <jsp:param name="active" value="riskAssessment"/>
        </jsp:include>

        <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
            <h1 class="mt-4">Medication Risk Assessment</h1>
            <hr>

            <p class="text-muted">
                Enter a sample ID, drug label ID, and gene name to generate a medication risk assessment result.
            </p>

            <form method="post" action="<%=request.getContextPath()%>/riskAssessment/run">

                <div class="form-group">
                    <label for="sampleId">Sample ID</label>
                    <input id="sampleId" type="text" name="sampleId" class="form-control" required>
                </div>

                <div class="form-group">
                    <label for="drugLabelId">Drug Label ID</label>
                    <input id="drugLabelId" type="text" name="drugLabelId" class="form-control" required>
                </div>

                <div class="form-group">
                    <label for="geneName">Gene Name</label>
                    <input id="geneName" type="text" name="geneName" class="form-control" required>
                </div>

                <button type="submit" class="btn btn-primary">
                    Assess Risk
                </button>

            </form>
        </main>

    </div>
</div>

</body>
</html>