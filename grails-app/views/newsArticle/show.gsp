<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.13
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>${newsArticle.title}</title></head>
<body>
<h2>${newsArticle.title}</h2>
<p><strong>Category:</strong> ${newsArticle.category?.name}</p>
<p><strong>Slug:</strong> ${newsArticle.slug}</p>
<p><strong>Content:</strong> ${newsArticle.content}</p>
<p><strong>Status:</strong> ${newsArticle.status}</p>
<p><strong>Published:</strong> ${newsArticle.publishDate}</p>

<g:link action="edit" id="${newsArticle.id}">Edit</g:link> |
<g:link action="index">Back</g:link>
</body>
</html>
