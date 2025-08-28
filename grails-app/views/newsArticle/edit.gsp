<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.12
--%>


<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>${newsArticle?.id ? 'Edit' : 'Create'} Article</title></head>
<body>
<h2>${newsArticle?.id ? 'Edit' : 'Create'} Article</h2>

<g:form action="${newsArticle?.id ? 'update' : 'save'}" method="POST">
    <g:if test="${newsArticle?.id}">
        <input type="hidden" name="id" value="${newsArticle.id}"/>
    </g:if>

    <label>Title:</label><br/>
    <g:textField name="title" value="${newsArticle?.title}"/><br/><br/>

    <label>Slug (optional):</label><br/>
    <g:textField name="slug" value="${newsArticle?.slug}"/><br/><br/>

    <label>Category:</label><br/>
    <g:select name="category.id"
              from="${categories}"
              optionKey="id"
              optionValue="name"
              noSelection="['':'-- Select Category --']"
              value="${newsArticle?.category?.id}"/><br/><br/>

    <label>Content:</label><br/>
    <g:textArea name="content" value="${newsArticle?.content}" rows="8" cols="60"/><br/><br/>

    <label>Status:</label><br/>
    <g:select name="status"
              from="${['draft', 'published']}"
              value="${newsArticle?.status}"/><br/><br/>

    <g:if test="${newsArticle?.id}">
        <!-- EDIT mode: show full datetime with timestamp (read-only) -->
        <label>Published At:</label><br/>
        <input type="text"
               value="${g.formatDate(date: newsArticle?.publishDate, format: 'yyyy-MM-dd HH:mm:ss')}"
               readonly />
        <br/><br/>
    </g:if>

    <g:submitButton name="save" value="${newsArticle?.id ? 'Update' : 'Save'}"/>
</g:form>

<br/>
<g:link action="index">← Back to Article List</g:link>
</body>
</html>



