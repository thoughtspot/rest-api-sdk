# rest-api-sdk

Java client for ThoughtSpot's [v2 Rest APIs](https://developers.thoughtspot.com/docs/rest-api-v2).

This SDK is compatible with Java 8 and above.

## Consuming

### Maven users

Add this dependency to your project's POM:

```xml
<dependency>
  <groupId>com.thoughtspot</groupId>
  <artifactId>rest-api-sdk</artifactId>
  <version>2.31.0</version>
  <scope>compile</scope>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
  repositories {
    mavenCentral()
  }

  dependencies {
     implementation "com.thoughtspot:rest-api-sdk:2.31.0"
  }
```

## Usage

Below code snippet shows how to create a simple config and use it to call get the user's information:

```java
package org.example;

// Import classes:
import com.thoughtspot.client.ApiClientConfiguration;
import com.thoughtspot.client.ApiException;
import com.thoughtspot.client.api.ThoughtSpotRestApi;
import com.thoughtspot.client.model.GetFullAccessTokenRequest;
import com.thoughtspot.client.model.Token;
import com.thoughtspot.client.model.User;

public class Example {
  private static final String BASE_PATH = *CLUSTER_URL*;  // https://your-cluster-url.thoughtspot.cloud
  private static final String DOWNLOAD_PATH = "."  // path to download files

  public static void main(String[] args) {
    try {
        // Create configuration for the ThoughtSpot API client
        ApiClientConfiguration apiClientConfiguration = new ApiClientConfiguration.Builder()
                .basePath(BASE_PATH)
                .verifyingSsl(false)  // Disable SSL verification for testing purposes
                .readTimeoutMillis(600000)  // Extend read timeout to 10 minutes
                .downloadPath(DOWNLOAD_PATH)  // Defaults to system download path if not specified
                .build();

        // Create an instance of the ThoughtSpot API client
        ThoughtSpotRestApi tsRestApi = new ThoughtSpotRestApi(apiClientConfiguration);

        // Authenticate the user and retrieve the full access token
        GetFullAccessTokenRequest getFullAccessTokenRequest = new GetFullAccessTokenRequest()
                .username(USERNAME)
                .password(PASSWORD);
        Token response = tsRestApi.getFullAccessToken(getFullAccessTokenRequest);

        // Update the API client configuration with the access token
        apiClientConfiguration = apiClientConfiguration.toBuilder()
                .bearerTokenSupplier(response::getToken)  // You can pass your own token supplier here
                .build();

        // Apply the updated configuration to the ThoughtSpot API client
        tsRestApi.applyApiClientConfiguration(apiClientConfiguration);

        // Current user information
        User currentUser = tsRestApi.getCurrentUserInfo();
        System.out.println("Current User: " + currentUser.toJson());

        // Optionally, use .{REQUEST}WithHttpInfo() to get response details
        ApiResponse<User> currentUserResponse = tsRestApi.getCurrentUserInfoWithHttpInfo();
        System.out.println("Current User: " + currentUserResponse.getData().toString());
        System.out.println("Status code: " + currentUserResponse.getStatusCode());
        System.out.println("Response headers: " + currentUserResponse.getHeaders().toString());
    } catch (ApiException e) {
        System.err.println("Exception when calling ThoughtSpot API");
        System.err.println("Status code: " + e.getCode());
        System.err.println("Reason: " + e.getResponseBody());
        System.err.println("Response headers: " + e.getResponseHeaders());
        e.printStackTrace();
    }
  }
}
```

## Selecting an org with an org-scoped token

An org-scoped token (minted with `SPECIFIC_ORGS` or `ALL_MEMBER_ORGS`) can work in
several orgs. Select the org that later calls run in; the client sends it as the
`X-Org-Selector` header on each call.

```java
tsRestApi.getApiClient().selectOrgForScopedToken("Org B");  // org id or name
tsRestApi.searchMetadata(searchMetadataRequest);            // runs in Org B

tsRestApi.getApiClient().resetOrgForScopedToken();          // back to the token's default org
```

- The org must be in the token's org set. Other tokens and cookie sessions ignore the header.
- The selection applies to calls made after it; calls already in flight keep their org.
  To run calls in different orgs at the same time, use one client per org.

## Live Playground

We recommend that you browse through the [api playground](https://try-everywhere.thoughtspot.cloud/v2/#/everywhere/api/rest/playgroundV2_0) before you start constructing your API requests. The playground offers an interactive portal with comprehensive information about the API endpoints, request and response workflows.

## Documentation for API Endpoints

You can find the full documentation for all available API endpoints in the [ThoughtSpotRestApi](docs/ThoughtSpotRestApi.md) file.

## Author

This SDK is developed and maintained by **ThoughtSpot**.

- **Organization Name**: ThoughtSpot
- **GitHub**: [thoughtspot](https://github.com/thoughtspot)
- **Website**: [www.thoughtspot.com](https://www.thoughtspot.com/)
- **Email**: [support@thoughtspot.com](mailto:support@thoughtspot.com)

## Contributors

- [Pallav Pandey](https://github.com/pallavpp)

## License

For full details, please refer to the [license documentation](https://github.com/thoughtspot/rest-api-sdk/blob/release/LICENSE.md).