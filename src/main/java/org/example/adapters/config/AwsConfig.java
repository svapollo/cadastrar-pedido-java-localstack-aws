package org.example.adapters.config;

import io.github.cdimascio.dotenv.Dotenv;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;

import java.net.URI;

public class AwsConfig {

    private static final Dotenv dotenv = Dotenv.load();

    public static DynamoDbClient dynamoDbClient() {
        return DynamoDbClient.builder()
                .endpointOverride(getEndpoint())
                .region(getRegion())
                .credentialsProvider(getCredentialsProvider())
                .build();
    }

    public static SqsClient sqsClient() {
        return SqsClient.builder()
                .endpointOverride(getEndpoint())
                .region(getRegion())
                .credentialsProvider(getCredentialsProvider())
                .build();
    }

    private static URI getEndpoint() {
        String endpoint = dotenv.get("AWS_ENDPOINT");
        return endpoint != null ? URI.create(endpoint) : null;
    }

    private static Region getRegion() {
        String region = dotenv.get("AWS_REGION");
        return region != null ? Region.of(region) : Region.SA_EAST_1;
    }

    private static StaticCredentialsProvider getCredentialsProvider() {
        String accessKey = dotenv.get("AWS_ACCESS_KEY_ID");
        String secretKey = dotenv.get("AWS_SECRET_ACCESS_KEY");

        if (accessKey != null && secretKey != null) {
            return StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey));
        }

        return StaticCredentialsProvider.create(AwsBasicCredentials.create("test", "test"));
    }
}