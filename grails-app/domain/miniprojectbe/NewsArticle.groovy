package miniprojectbe

import java.sql.Timestamp

class NewsArticle {
    String title
    String slug
    String content
    Date publishDate
    Category category
    String status

    static constraints = {
        title blank: false
        slug nullable: false, blank: false, unique: true
        content blank: false
        publishDate nullable: true
        status inList: ['draft', 'published']
        category nullable: false
    }

    def beforeInsert() {
        if (!slug && title) {
            slug = title.toLowerCase().replaceAll(/\s+/, '-')
        }
    }

    def beforeUpdate() {
        if (!slug && title) {
            slug = title.toLowerCase().replaceAll(/\s+/, '-')
        }
    }

    String toString() {
        return title
    }

}