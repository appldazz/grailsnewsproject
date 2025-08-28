package miniprojectbe

import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

class NewsArticleServiceSpec extends Specification implements ServiceUnitTest<NewsArticleService> {

     void "test something"() {
        expect:
        service.doSomething()
     }
}
