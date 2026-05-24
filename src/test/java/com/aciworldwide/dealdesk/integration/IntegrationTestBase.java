package com.aciworldwide.dealdesk.integration;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.DockerClientFactory;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.utility.DockerImageName;

public abstract class IntegrationTestBase {

    public static final MongoDBContainer mongoDBContainer;

    static {
        MongoDBContainer container = new MongoDBContainer(DockerImageName.parse("mongo:6.0.9"));
        if (DockerClientFactory.instance().isDockerAvailable()) {
            container.start();
            mongoDBContainer = container;
        } else {
            mongoDBContainer = container;
        }
    }

    @DynamicPropertySource
    static void setMongoProperties(DynamicPropertyRegistry registry) {
        if (mongoDBContainer.isRunning()) {
            registry.add("spring.data.mongodb.uri", mongoDBContainer::getReplicaSetUrl);
        }

        registry.add("salesforce.clientId", () -> "dummyClientId");
        registry.add("salesforce.opportunityPricebookId", () -> "dummyOpportunityPricebookId");
        registry.add("salesforce.password", () -> "dummyPassword");
        registry.add("salesforce.username", () -> "dummyUsername");
        registry.add("salesforce.clientSecret", () -> "dummyClientSecret");
        registry.add("salesforce.baseUrl", () -> "https://dummy.salesforce.com");
        registry.add("salesforce.securityToken", () -> "dummySecurityToken");
    }
}
