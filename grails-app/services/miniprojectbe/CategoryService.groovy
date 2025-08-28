package miniprojectbe

import grails.gorm.transactions.Transactional

@Transactional
class CategoryService {

    List<Category> listAll() {
        return Category.list(sort: 'name', order: 'asc')
    }

    Category getById(Long id) {
        return Category.get(id)
    }

    Category saveCategory(Map params) {
        def allowedParams = params.subMap(['name', 'slug', 'description'])
        def category = new Category(allowedParams)

        if (!category.validate()) {
            return category
        }

        category.save(flush: true, failOnError: false)
        return category
    }

    Category updateCategory(Long id, Map params) {
        def category = Category.get(id)
        if (!category) return null

        def allowedParams = params.subMap(['name', 'slug', 'description'])
        category.properties = allowedParams
        category.save(flush: true, failOnError: false)
        return category
    }


    boolean deleteCategory(Long id) {
        def category = Category.get(id)
        if (!category) return false

        category.delete(flush: true)
        return true
    }
}


