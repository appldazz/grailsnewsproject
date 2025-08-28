<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 04/08/25
  Time: 16.47
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Published Articles</title>
</head>
<body>

<h1>Published News Articles</h1>

<table border="1" cellpadding="5">
    <thead>
    <tr>
        <th>Title</th>
        <th>Category</th>
        <th>Publish Date</th>
        <th>Status</th>
    </tr>
    </thead>
    <tbody>
    <g:each in="${newsArticleList}" var="article">
        <tr>
            <td><g:link action="show" id="${article.id}">${article.title}</g:link></td>
            <td>${article.category?.name}</td>
            <td><g:formatDate date="${article.publishDate}" format="yyyy-MM-dd"/></td>
            <td>${article.status}</td>
        </tr>
    </g:each>
    </tbody>
</table>

</body>
</html>
