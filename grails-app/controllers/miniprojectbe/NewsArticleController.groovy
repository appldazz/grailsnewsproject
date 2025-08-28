
package miniprojectbe

import grails.gorm.transactions.Transactional
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.sql.Timestamp


class NewsArticleController {
    NewsArticleService newsArticleService
    CategoryService categoryService

    def index() {
        def articles = newsArticleService.listPaginated(params)
        def totalCount = newsArticleService.getTotalCount()
        respond articles, model: [totalCount: totalCount]
    }



    def published() {
        int max = params.int('max') ?: 10
        int offset = params.int('offset') ?: 0
        def articles = newsArticleService.getPublishedPaginated(max, offset)
        respond articles
    }



    def show(Long id) {
        def article = newsArticleService.getById(id)
        if (!article) {
            flash.message = "Article not found"
            redirect(action: 'index')
            return
        }
        respond article
    }



    def create() {
        respond new NewsArticle(), model: [
                categories: categoryService.listAll()
        ]
    }

    def save() {
        try {
            def article = newsArticleService.saveArticle(params)

            if (article.hasErrors()) {
                def categories = categoryService.listAll()
                flash.message = "Failed to create article. Please fix the errors below."
                render view: 'create', model: [newsArticle: article, categories: categories]
                return
            }

            flash.message = "Article successfully created"
            redirect(action: 'show', id: article.id)

        } catch (Exception e) {
            log.error("Error saving article: ${e.message}", e)
            def categories = categoryService.listAll()
            flash.message = "An unexpected error occurred while saving the article."
            render view: 'create', model: [newsArticle: new NewsArticle(params), categories: categories]
        }
    }

    def edit(Long id) {
        def article = newsArticleService.getById(id)
        def categories = Category.list()

        if (!article) {
            flash.message = "Article not found"
            redirect(action: 'index')
            return
        }
        respond article, model: [categories: categories]
    }

    @Transactional
    def update(Long id) {
        def article = newsArticleService.updateArticle(id, params)
        if (!article) {
            flash.message = "Article not found"
            redirect(action: 'index')
            return
        }


//        if (article.hasErrors() || !article.validate()) {
//            def categories = categoryService.listAll()
//            render view: 'edit', model: [newsArticle: article, categories: categories]
//            return
//        }
//

        if (article.hasErrors()) {
            def categories = categoryService.listAll()
            render view: 'edit', model: [newsArticle: article, categories: categories]
            return
        }

        flash.message = "Article successfully updated"
        article.save(flush: true)
        redirect(action: 'show', id: article.id)
    }




    def delete(Long id) {
        if (newsArticleService.deleteArticle(id)) {
            flash.message = "Article deleted successfully"
        } else {
            flash.message = "Article not found"
        }
        redirect(action: 'index')
    }



}



























