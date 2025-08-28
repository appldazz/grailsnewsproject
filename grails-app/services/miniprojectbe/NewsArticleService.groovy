
package miniprojectbe

import grails.gorm.transactions.Transactional

import java.text.ParseException
import java.text.SimpleDateFormat
import java.sql.Timestamp



@Transactional
class NewsArticleService {

    /**
     * Create a slug from the title
     */

    /**
     * Save a new article from params
     *
     */

    /**
     * Get all articles (basic list)

     */


    @Transactional
    NewsArticle saveArticle(Map params) {
        def allowedParams = params.subMap([
                'title', 'slug', 'tags', 'imageUrl',
                'content', 'status', 'seoTitle', 'seoDescription'
        ])

        def article = new NewsArticle(allowedParams)

        // Set the Category explicitly
        if (params['category.id']) {
            article.category = Category.get(params['category.id'] as Long)
        }

        // Generate slug if not provided
        if (!article.slug && article.title) {
            article.slug = generateSlug(article.title)
        }

        // Automatically set publish date when article is created
        article.publishDate = new Date()

        // Save the article
        article.save(flush: true, failOnError: true)

        return article
    }


    /**
     * Update an existing article
     */
    NewsArticle updateArticle(Long id, Map params) {
        def article = NewsArticle.get(id)
        if (!article) return null

        // Explicitly assign only safe fields (exclude publishDate and category)
        def allowedParams = params.subMap([
                'title', 'slug', 'tags', 'imageUrl',
                'content', 'status', 'seoTitle', 'seoDescription'
        ])
        article.properties = allowedParams

        // Ensure correct binding of category
        if (params['category.id']) {
            article.category = Category.get(params['category.id'] as Long)
        }

        // Handle publishDate (String to Timestamp)
        article.publishDate = new Date()

        // Regenerate slug if missing or title has changed
        if (!article.slug && article.title) {
            article.slug = generateSlug(article.title)
        }

        if (article.validate()) {
            article.save(flush: true, failOnError: true)
        }

        return article
    }


    /**
     * Delete an article
     */
    boolean deleteArticle(Long id) {
        def article = NewsArticle.get(id)
        if (!article) return false

        article.delete(flush: true)
        return true
    }

    /**
     * Get a single article by ID
     */
    NewsArticle getById(Long id) {
        NewsArticle.get(id)
    }

    /**
     * Get paginated list of articles
     */

    List<NewsArticle> listPaginated(Map params) {
        int max = Math.min(params.max?.toInteger() ?: 10, 100)
        int offset = params.offset?.toInteger() ?: 0
        return NewsArticle.createCriteria().list([max: max, offset: offset]) {
            order("publishDate", "desc")
        }
    }



    /**
     * Get all published articles
     */
    List<NewsArticle> getPublishedArticles() {
        NewsArticle.findAllByStatus("published", [sort: 'publishDate', order: 'desc'])
    }

    List<NewsArticle> getPublishedPaginated(int max, int offset) {
        return (List<NewsArticle>) NewsArticle.createCriteria().list([max: max, offset: offset]) {
            eq("status", "published")
            order("publishDate", "desc")
        }
    }


    Long getTotalCount() {
        NewsArticle.count()
    }

    private String generateSlug(String title) {
        title?.toLowerCase()
                ?.replaceAll("[^a-z0-9]+", "-")
                ?.replaceAll(/^-|-$/, "")
                ?.replaceAll(/-+/, '-')
    }





}
