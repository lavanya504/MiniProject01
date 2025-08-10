<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"/>
<div class="container mt-4">

  <c:choose>
    <c:when test="${!empty empList}">
      <h1 class="text-center text-danger">Employee Report</h1>

      <table class="table table-bordered table-striped table-hover">
        <thead class="table-danger">
          <tr>
            <th>Emp No</th>
            <th>Emp Name</th>
            <th>Job</th>
            <th>Salary</th>
            <th>Dept No</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="emp" items="${empList}">
            <tr class="text-primary">
              <td>${emp.empno}</td>
              <td>${emp.ename}</td>
              <td>${emp.job}</td>
              <td>${emp.sal}</td>
              <td>${emp.deptno}</td>
              <td>
                <a href="emp_edit?no=${emp.empno}">
                  <img src="images/edit.png" width="30px" height="30px">
                </a>
                <a href="emp_delete?no=${emp.empno}" onclick="return confirm('Do you want to delete the employee')">
                  <img src="images/delete.png" width="30px" height="30px">
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>

      <div class="text-center mt-3">
        <c:if test="${empsData.hasPrevious()}">
          <a class="btn btn-outline-primary btn-sm" href="report?page=${empsData.getPageable().getPageNumber()-1}">Previous</a>
        </c:if>
        <c:if test="${!empsData.isFirst()}">
          <a class="btn btn-outline-primary btn-sm" href="report?page=0">First</a>
        </c:if>

        <c:forEach var="i" begin="1" end="${empsData.getTotalPages()}">
          <a class="btn btn-outline-secondary btn-sm" href="report?page=${i-1}">${i}</a>
        </c:forEach>

        <c:if test="${empsData.hasNext()}">
          <a class="btn btn-outline-primary btn-sm" href="report?page=${empsData.getPageable().getPageNumber()+1}">Next</a>
        </c:if>
        <c:if test="${!empsData.isLast()}">
          <a class="btn btn-outline-primary btn-sm" href="report?page=${empsData.getTotalPages()-1}">Last</a>
        </c:if>
      </div>

    </c:when>

    <c:otherwise>
      <h1 class="text-center text-danger">Records Not Found</h1>
    </c:otherwise>
  </c:choose>

  <c:if test="${!empty resultMsg}">
    <h3 class="text-success text-center mt-3">${resultMsg}</h3>
  </c:if>
<c:if test="${!empty resultMsg}">
    <h4 style="color: green;">${resultMsg}</h4>
</c:if>

  <hr class="my-4">

  <div class="text-center">
    <a href="emp_add" class="btn btn-success me-2">
      <img src="images/Untitled.jpg" width="30px" height="30px"> Add Employee
    </a>
    <a href="./" class="btn btn-primary">
      <img src="images/home.jpg" width="30px" height="40px"> Home
    </a>
  </div>
</div>
