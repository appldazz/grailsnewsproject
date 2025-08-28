<%--
  Created by IntelliJ IDEA.
  User: annisakhairina
  Date: 24/07/25
  Time: 14.12
--%>

<!DOCTYPE html>
<html>
<head>
    <title>Create Article</title>
    <meta name="layout" content="main"/>
</head>
<body>

<div class="container" style="max-width: 800px; margin: auto;">

    <h2>Create News Article</h2>

<!-- Flash message block -->
    <g:if test="${flash.message}">
        <div style="background-color: #dff0d8; border: 1px solid #3c763d; padding: 10px; margin-bottom: 15px;">
            ${flash.message}
        </div>
    </g:if>

<!-- Global error summary -->
    <g:hasErrors bean="${newsArticle}">
        <div class="alert alert-danger">
            <strong>There were problems saving the article:</strong>
            <ul>
                <g:eachError bean="${newsArticle}" var="error">
                    <li><g:message error="${error}" /></li>
                </g:eachError>
            </ul>
        </div>
    </g:hasErrors>

    <g:form controller="newsArticle" action="save" method="POST" enctype="multipart/form-data">

        <!-- Title Field -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'title', 'has-error')}">
            <label for="title">Title</label>
            <g:textField name="title" value="${newsArticle?.title}" class="form-control"/>
            <g:fieldError bean="${newsArticle}" field="title"/>
        </div>

        <!-- Slug Field -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'slug', 'has-error')}">
            <label for="slug">Slug</label>
            <g:textField name="slug" value="${newsArticle?.slug}" class="form-control"/>
            <g:fieldError bean="${newsArticle}" field="slug"/>
        </div>

        <!-- Category Dropdown -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'category', 'has-error')}">
            <label for="category">Category</label>
            <g:select name="category.id" from="${categories}" optionKey="id" optionValue="name"
                      value="${newsArticle?.category?.id}" class="form-control"/>
            <g:fieldError bean="${newsArticle}" field="category"/>
        </div>

        <!-- Image Upload -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'imageUrl', 'has-error')}">
            <label for="imageUrl">Image</label>
            <input type="file" name="imageUrl" class="form-control"/>
            <g:fieldError bean="${newsArticle}" field="imageUrl"/>
        </div>

        <!-- Content -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'content', 'has-error')}">
            <label for="content">Content</label>
            <g:textArea name="content" value="${newsArticle?.content}" class="form-control" rows="8"/>
            <g:fieldError bean="${newsArticle}" field="content"/>
        </div>

        <!-- Status -->
        <div class="form-group ${hasErrors(bean: newsArticle, field: 'status', 'has-error')}">
            <label for="status">Status</label>
            <g:select name="status" from="['draft', 'published']" value="${newsArticle?.status}" class="form-control"/>
            <g:fieldError bean="${newsArticle}" field="status"/>
        </div>

        <!-- Submit Button -->
        <div class="form-group">
            <g:submitButton name="create" value="Create Article" class="btn btn-primary"/>
        </div>

    </g:form>
</div>

</body>
</html>
