package miniprojectbe

import grails.testing.gorm.DomainUnitTest
import spock.lang.Specification

class NewsArticleSpec extends Specification implements DomainUnitTest<NewsArticle> {

     void "test domain constraints"() {
        when:
        NewsArticle domain = new NewsArticle()
        //TODO: Set domain props here

        then:
        domain.validate()
     }
}
