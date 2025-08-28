package miniprojectbe

class Category {

    String name
    String slug
    String description

    static hasMany = [articles: NewsArticle]

    static constraints = {
        name blank: false, unique: true, matches: /[a-z0-0-}]+/
        description nullable: true
        slug blank: false, unique: true
    }


    def beforeInsert() {
        if (!slug && name) {
            slug = name.toLowerCase().replaceAll(/\s+/, '-')
        }
    }

    def beforeUpdate() {
        if (!slug && name) {
            slug = name.toLowerCase().replaceAll(/\s+/, '-')
        }
    }

    String toString() {
        name
    }
}