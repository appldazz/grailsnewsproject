<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.22
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>${category.name}</title></head>
<body>
<h2>${category.name}</h2>
<p><strong>Slug:</strong> ${category.slug}</p>
<p><strong>Description:</strong> ${category.description}</p>

<g:link action="edit" id="${category.id}">Edit</g:link> |
<g:link action="index">Back</g:link>
</body>
</html>
