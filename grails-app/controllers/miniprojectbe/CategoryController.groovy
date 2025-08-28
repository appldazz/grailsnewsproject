package miniprojectbe

class CategoryController {

    CategoryService categoryService

//    def beforeInterceptor = {
//        println "Session user: ${session.loggedInUser}"
//        println "Session role: ${session.userRole}"
//        if (!session.loggedInUser || session.userRole != 'ROLE_ADMIN') {
//            flash.message = "Access denied."
//            redirect(controller: 'login', action: 'auth')
//            return false
//

//        }

//    }

//    static scaffold = Category

    def index() {
        respond categoryService.listAll()
    }

    def show(Long id) {
        def category = categoryService.getById(id)
        if (!category) {
            flash.message = "Category not found"
            redirect(action: "index")
            return
        }
        respond category
    }

    def create() {
        respond new Category()
    }

    def save() {
        def category = categoryService.saveCategory(params)
        if (category.hasErrors()) {
            render(view: 'create', model: [category: category])
        } else {
            redirect(action: 'index')
        }
    }

    def edit(Long id) {
        def category = categoryService.getById(id)
        if (!category) {
            flash.message = "Category not found"
            redirect(action: 'index')
            return
        }
        respond category
    }

    def update(Long id) {
        def category = categoryService.updateCategory(id, params)
        if (!category) {
            flash.message = "Category not found"
            redirect(action: 'index')
            return
        }

        if (category.hasErrors()) {
            render(view: 'edit', model: [category: category])
        } else {
            redirect(action: 'show', id: category.id)
        }
    }

    def delete(Long id) {
        if (categoryService.deleteCategory(id)) {
            flash.message = "Category deleted"
        } else {
            flash.message = "Category not found"
        }
        redirect(action: 'index')
    }

}

