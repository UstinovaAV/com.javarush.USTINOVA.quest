<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>
<h1>Тест: Кем Вы хотите стать в IT</h1>
<c:choose>
    <c:when test="${empty playerName}">
        <form method="get">
            <input type="text" name="name" placeholder="Введите Ваше имя" required>
            <button type="submit">Начать тест</button>
        </form>
    </c:when>
    <c:otherwise>
        <p>Игрок: ${playerName}</p>
        <c:choose>
            <c:when test="${not empty result}">
                <h2>Ваш результат: ${result}</h2>
                <form method="post"><button type="submit" name="restart" value="true">Начать заново</button></form>
            </c:when>
            <c:otherwise>
                <c:if test="${not empty question}">
                    <h3>${question.text}</h3>
                    <form method="post">
                        <c:forEach var="answer" items="${answers}">
                            <button type="submit" name="answerId" value="${answer.id}">${answer.text}</button>
                        </c:forEach>
                    </form>
                </c:if>
            </c:otherwise>
        </c:choose>
    </c:otherwise>
</c:choose>
</body>
</html>