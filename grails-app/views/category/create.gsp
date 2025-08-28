<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.21
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>${category?.id ? 'Edit' : 'Create'} Category</title></head>
<body>
<h2>${category?.id ? 'Edit' : 'Create'} Category</h2>

<g:form action="${category?.id ? 'update' : 'save'}" method="POST">
    <g:if test="${category?.id}">
        <input type="hidden" name="id" value="${category.id}"/>
    </g:if>

    <label>Name:</label>
    <g:textField name="name" value="${category?.name}"/><br/>

    <label>Slug:</label>
    <g:textField name="slug" value="${category?.slug}"/><br/>

    <label>Description:</label>
    <g:textArea name="description" value="${category?.description}" rows="4"/><br/>

    <g:submitButton name="save" value="${category?.id ? 'Update' : 'Save'}"/>
</g:form>

<g:link action="index">← Back to List</g:link>
</body>
</html>



