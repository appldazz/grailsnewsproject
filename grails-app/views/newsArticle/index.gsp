<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.11
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>All Articles</title></head>
<body>
<h2>Articles</h2>

<table>
    <thead>
    <tr>
        <th>Title</th>
        <th>Category</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <g:each in="${newsArticleList}" var="article">
        <tr>
            <td><g:link action="show" id="${article.id}">${article.title}</g:link></td>
            <td>${article.category?.name}</td>
            <td>${article.status}</td>
            <td>
                <g:link action="show" id="${article.id}">View</g:link> |
                <g:link action="edit" id="${article.id}">Edit</g:link> |
                <g:form action="delete" method="DELETE">
                    <input type="hidden" name="id" value="${article.id}"/>
                    <g:submitButton name="delete" value="Delete"/>
                </g:form>
            </td>
        </tr>
    </g:each>
    </tbody>
</table>

<g:if test="${articleCount > 0}">
    <g:paginate total="${articleCount}" max="${params.max ?: 10}" />
</g:if>

<br>

<g:link action="create">+ New Article</g:link>
</body>
</html>


