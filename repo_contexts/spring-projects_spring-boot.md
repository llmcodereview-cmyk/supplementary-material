# Technical System Context: spring-projects/spring-boot

**Repository URL:** https://github.com/spring-projects/spring-boot
**Primary Language:** Java
**Description:** Spring Boot helps you to create Spring-powered, production-grade applications and services with absolute minimum fuss.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .git-blame-ignore-revs
- .github/
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - dco.yml
  - dependabot.yml
  - scripts/
  - workflows/
- .gitignore
- .idea/
  - .gitignore
  - codeStyles/
  - copyright/
  - icon.svg
  - inspectionProfiles/
  - scopes/
- .sdkmanrc
- CONTRIBUTING.adoc
- LICENSE.txt
- README.adoc
- SUPPORT.adoc
- antora/
  - package-lock.json
  - package.json
- build-plugin/
  - spring-boot-antlib/
  - spring-boot-gradle-plugin/
  - spring-boot-maven-plugin/
- build.gradle
- buildSrc/
  - SpringRepositorySupport.groovy
  - build.gradle
  - config/
  - settings.gradle
  - src/
- buildpack/
  - spring-boot-buildpack-platform/
- cli/
  - spring-boot-cli/
- config/
  - checkstyle/
  - detekt/
  - nohttp/
- configuration-metadata/
  - spring-boot-configuration-metadata-changelog-generator/
  - spring-boot-configuration-metadata/
  - spring-boot-configuration-processor/
- core/
  - spring-boot-autoconfigure-processor/
  - spring-boot-autoconfigure/
  - spring-boot-docker-compose/
  - spring-boot-properties-migrator/
  - spring-boot-test-autoconfigure/
  - spring-boot-test/
  - spring-boot-testcontainers/
  - spring-boot/
- documentation/
  - spring-boot-actuator-docs/
  - spring-boot-docs/
- eclipse/
  - eclipse.properties
  - spring-boot-project.setup
- git/
  - hooks/
- gradle.properties
- gradle/
  - plugins/
  - wrapper/
- gradlew
- gradlew.bat
- integration-test/
  - spring-boot-actuator-integration-tests/
  - spring-boot-configuration-processor-integration-tests/
  - spring-boot-integration-tests/
  - spring-boot-loader-integration-tests/
  - spring-boot-server-integration-tests/
  - spring-boot-sni-integration-tests/
  - spring-boot-test-integration-tests/
- loader/
  - spring-boot-jarmode-tools/
  - spring-boot-loader-tools/
  - spring-boot-loader/
- module/
  - spring-boot-activemq/
  - spring-boot-actuator-autoconfigure/
  - spring-boot-actuator/
  - spring-boot-amqp/
  - spring-boot-artemis/
  - spring-boot-autoconfigure-classic-modules/
  - spring-boot-autoconfigure-classic/
  - spring-boot-batch-data-mongodb/
  - spring-boot-batch-jdbc/
  - spring-boot-batch/
  - spring-boot-cache-test/
  - spring-boot-cache/
  - spring-boot-cassandra/
  - spring-boot-cloudfoundry/
  - spring-boot-couchbase/
  - spring-boot-data-cassandra-test/
  - spring-boot-data-cassandra/
  - spring-boot-data-commons/
  - spring-boot-data-couchbase-test/
  - spring-boot-data-couchbase/
  - spring-boot-data-elasticsearch-test/
  - spring-boot-data-elasticsearch/
  - spring-boot-data-jdbc-test/
  - spring-boot-data-jdbc/
  - spring-boot-data-jpa-test/
  - spring-boot-data-jpa/
  - spring-boot-data-ldap-test/
  - spring-boot-data-ldap/
  - spring-boot-data-mongodb-test/
  - spring-boot-data-mongodb/
  - spring-boot-data-neo4j-test/
  - spring-boot-data-neo4j/
  - spring-boot-data-r2dbc-test/
  - spring-boot-data-r2dbc/
  - spring-boot-data-redis-test/
  - spring-boot-data-redis/
  - spring-boot-data-rest/
  - spring-boot-devtools/
  - spring-boot-elasticsearch/
  - spring-boot-flyway/
  - spring-boot-freemarker/
  - spring-boot-graphql-test/
  - spring-boot-graphql/
  - spring-boot-groovy-templates/
  - spring-boot-grpc-client/
  - spring-boot-grpc-server/
  - spring-boot-grpc-test/
  - spring-boot-gson/
  - spring-boot-h2console/
  - spring-boot-hateoas/
  - spring-boot-hazelcast/
  - spring-boot-health/
  - spring-boot-hibernate/
  - spring-boot-http-client/
  - spring-boot-http-codec/
  - spring-boot-http-converter/
  - spring-boot-integration/
  - spring-boot-jackson/
  - spring-boot-jackson2/
  - spring-boot-jdbc-test/
  - spring-boot-jdbc/
  - spring-boot-jersey/
  - spring-boot-jetty/
  - spring-boot-jms/
  - spring-boot-jooq-test/
  - spring-boot-jooq/
  - spring-boot-jpa-test/
  - spring-boot-jpa/
  - spring-boot-jsonb/
  - spring-boot-kafka/
  - spring-boot-kotlinx-serialization-json/
  - spring-boot-ldap/
  - spring-boot-liquibase/
  - spring-boot-mail/
  - spring-boot-micrometer-metrics-test/
  - spring-boot-micrometer-metrics/
  - spring-boot-micrometer-observation/
  - spring-boot-micrometer-tracing-brave/
  - spring-boot-micrometer-tracing-opentelemetry/
  - spring-boot-micrometer-tracing-test/
  - spring-boot-micrometer-tracing/
  - spring-boot-mongodb/
  - spring-boot-mustache/
  - spring-boot-neo4j/
  - spring-boot-netty/
  - spring-boot-opentelemetry/
  - spring-boot-persistence/
  - spring-boot-pulsar/
  - spring-boot-quartz/
  - spring-boot-r2dbc/
  - spring-boot-reactor-netty/
  - spring-boot-reactor/
  - spring-boot-restclient-test/
  - spring-boot-restclient/
  - spring-boot-restdocs/
  - spring-boot-resttestclient/
  - spring-boot-rsocket-test/
  - spring-boot-rsocket/
  - spring-boot-security-oauth2-authorization-server/
  - spring-boot-security-oauth2-client/
  - spring-boot-security-oauth2-resource-server/
  - spring-boot-security-saml2/
  - spring-boot-security-test/
  - spring-boot-security/
  - spring-boot-sendgrid/
  - spring-boot-servlet/
  - spring-boot-session-data-redis/
  - spring-boot-session-jdbc/
  - spring-boot-session/
  - spring-boot-sql/
  - spring-boot-test-classic-modules/
  - spring-boot-thymeleaf/
  - spring-boot-tomcat/
  - spring-boot-transaction/
  - spring-boot-validation/
  - spring-boot-web-server-test/
  - spring-boot-web-server/
  - spring-boot-webclient-test/
  - spring-boot-webclient/
  - spring-boot-webflux-test/
  - spring-boot-webflux/
  - spring-boot-webmvc-test/
  - spring-boot-webmvc/
  - spring-boot-webservices-test/
  - spring-boot-webservices/
  - spring-boot-websocket/
  - spring-boot-webtestclient/
  - spring-boot-zipkin/
- platform/
  - spring-boot-dependencies/
  - spring-boot-internal-dependencies/
- settings.gradle
- smoke-test/
  - spring-boot-smoke-test-activemq-embedded/
  - spring-boot-smoke-test-activemq/
  - spring-boot-smoke-test-actuator-custom-security/
  - spring-boot-smoke-test-actuator-extension/
  - spring-boot-smoke-test-actuator-log4j2/
  - spring-boot-smoke-test-actuator-noweb/
  - spring-boot-smoke-test-actuator-ui/
  - spring-boot-smoke-test-actuator/
  - spring-boot-smoke-test-amqp/
  - spring-boot-smoke-test-ant/
  - spring-boot-smoke-test-artemis/
  - spring-boot-smoke-test-aspectj/
  - spring-boot-smoke-test-autoconfigure-classic/
  - spring-boot-smoke-test-batch-data-mongodb/
  - spring-boot-smoke-test-batch-jdbc/
  - spring-boot-smoke-test-batch/
  - spring-boot-smoke-test-bootstrap-registry/
  - spring-boot-smoke-test-cache/
  - spring-boot-smoke-test-config/
  - spring-boot-smoke-test-data-cassandra/
  - spring-boot-smoke-test-data-couchbase/
  - spring-boot-smoke-test-data-elasticsearch/
  - spring-boot-smoke-test-data-jdbc/
  - spring-boot-smoke-test-data-jpa/
  - spring-boot-smoke-test-data-ldap/
  - spring-boot-smoke-test-data-mongodb/
  - spring-boot-smoke-test-data-r2dbc-flyway/
  - spring-boot-smoke-test-data-r2dbc-liquibase/
  - spring-boot-smoke-test-data-r2dbc/
  - spring-boot-smoke-test-data-redis/
  - spring-boot-smoke-test-data-rest/
  - spring-boot-smoke-test-devtools/
  - spring-boot-smoke-test-flyway/
  - spring-boot-smoke-test-graphql/
  - spring-boot-smoke-test-grpc-client-test/
  - spring-boot-smoke-test-grpc-client/
  - spring-boot-smoke-test-grpc-server-netty-shaded/
  - spring-boot-smoke-test-grpc-server-oauth/
  - spring-boot-smoke-test-grpc-server-secure/
  - spring-boot-smoke-test-grpc-server-servlet/
  - spring-boot-smoke-test-grpc-server-test/
  - spring-boot-smoke-test-grpc-server/
  - spring-boot-smoke-test-hateoas/
  - spring-boot-smoke-test-hibernate/
  - spring-boot-smoke-test-integration/
  - spring-boot-smoke-test-jackson2-mixed/
  - spring-boot-smoke-test-jackson2-only/
  - spring-boot-smoke-test-jersey/
  - spring-boot-smoke-test-jetty-jsp/
  - spring-boot-smoke-test-jetty-ssl/
  - spring-boot-smoke-test-jetty/
  - spring-boot-smoke-test-kafka/
  - spring-boot-smoke-test-liquibase/
  - spring-boot-smoke-test-log4j2/
  - spring-boot-smoke-test-logback/
  - spring-boot-smoke-test-oauth2-authorization-server/
  - spring-boot-smoke-test-oauth2-client/
  - spring-boot-smoke-test-oauth2-resource-server/
  - spring-boot-smoke-test-opentelemetry/
  - spring-boot-smoke-test-parent-context/
  - spring-boot-smoke-test-profile/
  - spring-boot-smoke-test-prometheus/
  - spring-boot-smoke-test-property-validation/
  - spring-boot-smoke-test-pulsar/
  - spring-boot-smoke-test-quartz/
  - spring-boot-smoke-test-reactive-oauth2-client/
  - spring-boot-smoke-test-reactive-oauth2-resource-server/
  - spring-boot-smoke-test-restclient/
  - spring-boot-smoke-test-rsocket/
  - spring-boot-smoke-test-saml2-service-provider/
  - spring-boot-smoke-test-secure-jersey/
  - spring-boot-smoke-test-secure-webflux/
  - spring-boot-smoke-test-secure/
  - spring-boot-smoke-test-servlet/
  - spring-boot-smoke-test-session-data-redis-webflux/
  - spring-boot-smoke-test-session-data-redis/
  - spring-boot-smoke-test-session-jdbc/
  - spring-boot-smoke-test-simple/
  - spring-boot-smoke-test-structured-logging-log4j2/
  - spring-boot-smoke-test-structured-logging/
  - spring-boot-smoke-test-test-nomockito/
  - spring-boot-smoke-test-test/
  - spring-boot-smoke-test-testng/
  - spring-boot-smoke-test-tomcat-jsp/
  - spring-boot-smoke-test-tomcat-multi-connectors/
  - spring-boot-smoke-test-tomcat-ssl/
  - spring-boot-smoke-test-tomcat/
  - spring-boot-smoke-test-traditional/
  - spring-boot-smoke-test-war/
  - spring-boot-smoke-test-web-application-type/
  - spring-boot-smoke-test-web-freemarker/
  - spring-boot-smoke-test-web-groovy-templates/
  - spring-boot-smoke-test-web-jsp/
  - spring-boot-smoke-test-web-method-security/
  - spring-boot-smoke-test-web-mustache/
  - spring-boot-smoke-test-web-secure-custom/
  - spring-boot-smoke-test-web-secure-jdbc/
  - spring-boot-smoke-test-web-secure/
  - spring-boot-smoke-test-web-static/
  - spring-boot-smoke-test-web-thymeleaf/
  - spring-boot-smoke-test-webflux-coroutines/
  - spring-boot-smoke-test-webflux/
  - spring-boot-smoke-test-webservices/
  - spring-boot-smoke-test-websocket-jetty/
  - spring-boot-smoke-test-websocket-tomcat/
  - spring-boot-smoke-test-xml/
- starter/
  - README.adoc
  - spring-boot-starter-activemq-test/
  - spring-boot-starter-activemq/
  - spring-boot-starter-actuator-test/
  - spring-boot-starter-actuator/
  - spring-boot-starter-amqp-test/
  - spring-boot-starter-amqp/
  - spring-boot-starter-artemis-test/
  - spring-boot-starter-artemis/
  - spring-boot-starter-aspectj-test/
  - spring-boot-starter-aspectj/
  - spring-boot-starter-batch-data-mongodb-test/
  - spring-boot-starter-batch-data-mongodb/
  - spring-boot-starter-batch-jdbc-test/
  - spring-boot-starter-batch-jdbc/
  - spring-boot-starter-batch-test/
  - spring-boot-starter-batch/
  - spring-boot-starter-cache-test/
  - spring-boot-starter-cache/
  - spring-boot-starter-cassandra-test/
  - spring-boot-starter-cassandra/
  - spring-boot-starter-classic/
  - spring-boot-starter-cloudfoundry-test/
  - spring-boot-starter-cloudfoundry/
  - spring-boot-starter-couchbase-test/
  - spring-boot-starter-couchbase/
  - spring-boot-starter-data-cassandra-reactive-test/
  - spring-boot-starter-data-cassandra-reactive/
  - spring-boot-starter-data-cassandra-test/
  - spring-boot-starter-data-cassandra/
  - spring-boot-starter-data-couchbase-reactive-test/
  - spring-boot-starter-data-couchbase-reactive/
  - spring-boot-starter-data-couchbase-test/
  - spring-boot-starter-data-couchbase/
  - spring-boot-starter-data-elasticsearch-test/
  - spring-boot-starter-data-elasticsearch/
  - spring-boot-starter-data-jdbc-test/
  - spring-boot-starter-data-jdbc/
  - spring-boot-starter-data-jpa-test/
  - spring-boot-starter-data-jpa/
  - spring-boot-starter-data-ldap-test/
  - spring-boot-starter-data-ldap/
  - spring-boot-starter-data-mongodb-reactive-test/
  - spring-boot-starter-data-mongodb-reactive/
  - spring-boot-starter-data-mongodb-test/
  - spring-boot-starter-data-mongodb/
  - spring-boot-starter-data-neo4j-test/
  - spring-boot-starter-data-neo4j/
  - spring-boot-starter-data-r2dbc-test/
  - spring-boot-starter-data-r2dbc/
  - spring-boot-starter-data-redis-reactive-test/
  - spring-boot-starter-data-redis-reactive/
  - spring-boot-starter-data-redis-test/
  - spring-boot-starter-data-redis/
  - spring-boot-starter-data-rest-test/
  - spring-boot-starter-data-rest/
  - spring-boot-starter-elasticsearch-test/
  - spring-boot-starter-elasticsearch/
  - spring-boot-starter-flyway-test/
  - spring-boot-starter-flyway/
  - spring-boot-starter-freemarker-test/
  - spring-boot-starter-freemarker/
  - spring-boot-starter-graphql-test/
  - spring-boot-starter-graphql/
  - spring-boot-starter-groovy-templates-test/
  - spring-boot-starter-groovy-templates/
  - spring-boot-starter-grpc-client-test/
  - spring-boot-starter-grpc-client/
  - spring-boot-starter-grpc-server-test/
  - spring-boot-starter-grpc-server/
  - spring-boot-starter-gson-test/
  - spring-boot-starter-gson/
  - spring-boot-starter-hateoas-test/
  - spring-boot-starter-hateoas/
  - spring-boot-starter-hazelcast-test/
  - spring-boot-starter-hazelcast/
  - spring-boot-starter-integration-test/
  - spring-boot-starter-integration/
  - spring-boot-starter-jackson-test/
  - spring-boot-starter-jackson/
  - spring-boot-starter-jdbc-test/
  - spring-boot-starter-jdbc/
  - spring-boot-starter-jersey-test/
  - spring-boot-starter-jersey/
  - spring-boot-starter-jetty-runtime/
  - spring-boot-starter-jetty/
  - spring-boot-starter-jms-test/
  - spring-boot-starter-jms/
  - spring-boot-starter-jooq-test/
  - spring-boot-starter-jooq/
  - spring-boot-starter-json/
  - spring-boot-starter-jsonb-test/
  - spring-boot-starter-jsonb/
  - spring-boot-starter-kafka-test/
  - spring-boot-starter-kafka/
  - spring-boot-starter-kotlinx-serialization-json-test/
  - spring-boot-starter-kotlinx-serialization-json/
  - spring-boot-starter-ldap-test/
  - spring-boot-starter-ldap/
  - spring-boot-starter-liquibase-test/
  - spring-boot-starter-liquibase/
  - spring-boot-starter-log4j2/
  - spring-boot-starter-logback/
  - spring-boot-starter-logging/
  - spring-boot-starter-mail-test/
  - spring-boot-starter-mail/
  - spring-boot-starter-micrometer-metrics-test/
  - spring-boot-starter-micrometer-metrics/
  - spring-boot-starter-mongodb-test/
  - spring-boot-starter-mongodb/
  - spring-boot-starter-mustache-test/
  - spring-boot-starter-mustache/
  - spring-boot-starter-neo4j-test/
  - spring-boot-starter-neo4j/
  - spring-boot-starter-oauth2-authorization-server/
  - spring-boot-starter-oauth2-client/
  - spring-boot-starter-oauth2-resource-server/
  - spring-boot-starter-opentelemetry-test/
  - spring-boot-starter-opentelemetry/
  - spring-boot-starter-parent/
  - spring-boot-starter-pulsar-test/
  - spring-boot-starter-pulsar/
  - spring-boot-starter-quartz-test/
  - spring-boot-starter-quartz/
  - spring-boot-starter-r2dbc-test/
  - spring-boot-starter-r2dbc/
  - spring-boot-starter-reactor-netty/
  - spring-boot-starter-restclient-test/
  - spring-boot-starter-restclient/
  - spring-boot-starter-restdocs/
  - spring-boot-starter-rsocket-test/
  - spring-boot-starter-rsocket/
  - spring-boot-starter-security-oauth2-authorization-server-test/
  - spring-boot-starter-security-oauth2-authorization-server/
  - spring-boot-starter-security-oauth2-client-test/
  - spring-boot-starter-security-oauth2-client/
  - spring-boot-starter-security-oauth2-resource-server-test/
  - spring-boot-starter-security-oauth2-resource-server/
  - spring-boot-starter-security-saml2-test/
  - spring-boot-starter-security-saml2/
  - spring-boot-starter-security-test/
  - spring-boot-starter-security/
  - spring-boot-starter-sendgrid-test/
  - spring-boot-starter-sendgrid/
  - spring-boot-starter-session-data-redis-test/
  - spring-boot-starter-session-data-redis/
  - spring-boot-starter-session-jdbc-test/
  - spring-boot-starter-session-jdbc/
  - spring-boot-starter-test-classic/
  - spring-boot-starter-test/
  - spring-boot-starter-thymeleaf-test/
  - spring-boot-starter-thymeleaf/
  - spring-boot-starter-tomcat-runtime/
  - spring-boot-starter-tomcat/
  - spring-boot-starter-validation-test/
  - spring-boot-starter-validation/
  - spring-boot-starter-web-server-test/
  - spring-boot-starter-web-services/
  - spring-boot-starter-web/
  - spring-boot-starter-webclient-test/
  - spring-boot-starter-webclient/
  - spring-boot-starter-webflux-test/
  - spring-boot-starter-webflux/
  - spring-boot-starter-webmvc-test/
  - spring-boot-starter-webmvc/
  - spring-boot-starter-webservices-test/
  - spring-boot-starter-webservices/
  - spring-boot-starter-websocket-test/
  - spring-boot-starter-websocket/
  - spring-boot-starter-zipkin-test/
  - spring-boot-starter-zipkin/
  - spring-boot-starter/
- system-test/
  - spring-boot-deployment-system-tests/
  - spring-boot-image-system-tests/
- test-support/
  - spring-boot-docker-test-support/
  - spring-boot-gradle-test-support/
  - spring-boot-test-support/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `build.gradle`
```gradle
/*
 * Copyright 2012-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the License);
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

plugins {
	id "base"
}

description = "Spring Boot Build"

defaultTasks 'build'

allprojects {
	group = "org.springframework.boot"
}

subprojects {
	apply plugin: "org.springframework.boot.conventions"

	repositories {
		mavenCentral()
		maven {
			name = "Shibboleth Releases"
			url = "https://build.shibboleth.net/nexus/content/repositories/releases"
			content {
				includeGroup "org.opensaml"
				includeGroup "net.shibboleth"
			}
		}
		spring.mavenRepositories()
	}

	configurations.all {
		resolutionStrategy.cacheChangingModulesFor 0, "minutes"
	}
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*

No specific architecture or contributing docs found.

---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
