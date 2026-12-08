/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.api;

import com.thoughtspot.client.ApiCallback;
import com.thoughtspot.client.ApiClient;
import com.thoughtspot.client.ApiClientConfiguration;
import com.thoughtspot.client.ApiException;
import com.thoughtspot.client.ApiResponse;
import com.thoughtspot.client.Configuration;
import com.thoughtspot.client.Pair;
import com.thoughtspot.client.ProgressRequestBody;
import com.thoughtspot.client.ProgressResponseBody;

import com.google.gson.reflect.TypeToken;

import java.io.IOException;


import com.thoughtspot.client.model.AgentConversation;
import com.thoughtspot.client.model.AgentConversationHistoryResponse;
import com.thoughtspot.client.model.AgentInstructions;
import com.thoughtspot.client.model.Analyst;
import com.thoughtspot.client.model.AnalystDeleteResponse;
import com.thoughtspot.client.model.AnalystSearchResponse;
import com.thoughtspot.client.model.Conversation;
import com.thoughtspot.client.model.ConversationMessageResponse;
import com.thoughtspot.client.model.ConversationShareStatusResponse;
import com.thoughtspot.client.model.CreateAgentConversationRequest;
import com.thoughtspot.client.model.CreateAnalystRequest;
import com.thoughtspot.client.model.CreateConversationRequest;
import com.thoughtspot.client.model.DeleteUsageDataRequest;
import com.thoughtspot.client.model.DeleteUsageDataResponse;
import com.thoughtspot.client.model.ErrorResponse;
import com.thoughtspot.client.model.EurekaDataSourceSuggestionResponse;
import com.thoughtspot.client.model.EurekaDecomposeQueryResponse;
import com.thoughtspot.client.model.EurekaGetNLInstructionsResponse;
import com.thoughtspot.client.model.EurekaGetRelevantQuestionsResponse;
import com.thoughtspot.client.model.EurekaSetNLInstructionsResponse;
import com.thoughtspot.client.model.ExportMemoryRequest;
import com.thoughtspot.client.model.ExportMemoryResponse;
import com.thoughtspot.client.model.ExportOntologyRequest;
import com.thoughtspot.client.model.ExportOntologyResponse;
import com.thoughtspot.client.model.GetDataSourceSuggestionsRequest;
import com.thoughtspot.client.model.GetNLInstructionsRequest;
import com.thoughtspot.client.model.GetRelevantQuestionsRequest;
import com.thoughtspot.client.model.ImportMemoryRequest;
import com.thoughtspot.client.model.ImportMemoryResponse;
import com.thoughtspot.client.model.ImportOntologyRequest;
import com.thoughtspot.client.model.ImportOntologyResponse;
import com.thoughtspot.client.model.LoadAnswerResponse;
import com.thoughtspot.client.model.QueryGetDecomposedQueryRequest;
import com.thoughtspot.client.model.ResponseMessage;
import com.thoughtspot.client.model.SearchAnalystsRequest;
import com.thoughtspot.client.model.SearchUsageDataRequest;
import com.thoughtspot.client.model.SendAgentConversationMessageRequest;
import com.thoughtspot.client.model.SendAgentConversationMessageStreaming200Response;
import com.thoughtspot.client.model.SendAgentConversationMessageStreamingRequest;
import com.thoughtspot.client.model.SendAgentMessageRequest;
import com.thoughtspot.client.model.SendAgentMessageResponse;
import com.thoughtspot.client.model.SendAgentMessageStreamingRequest;
import com.thoughtspot.client.model.SendMessageRequest;
import com.thoughtspot.client.model.SetAgentInstructionsRequest;
import com.thoughtspot.client.model.SetNLInstructionsRequest;
import com.thoughtspot.client.model.ShareAnalystRequest;
import com.thoughtspot.client.model.ShareConversationRequest;
import com.thoughtspot.client.model.SharedConversationResponse;
import com.thoughtspot.client.model.SingleAnswerRequest;
import com.thoughtspot.client.model.StopConversationRequest;
import com.thoughtspot.client.model.UpdateAnalystRequest;
import com.thoughtspot.client.model.UpdateConversationRequest;
import com.thoughtspot.client.model.UpdateUsageDataRequest;
import com.thoughtspot.client.model.UsageDataForUserResponse;
import com.thoughtspot.client.model.UsageDataResponse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.InputStream;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class AiApi {
    private ApiClient localVarApiClient;
    private ApiClientConfiguration localVarApiClientConfiguration;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public AiApi() {
        this(Configuration.getDefaultApiClient());
    }

    public AiApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public AiApi(ApiClientConfiguration apiClientConfiguration) {
        this.localVarApiClientConfiguration = apiClientConfiguration;
        this.localVarApiClient = new ApiClient(apiClientConfiguration);
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClientConfiguration getApiClientConfiguration() {
        return localVarApiClientConfiguration;
    }

    public void applyApiClientConfiguration(ApiClientConfiguration apiClientConfiguration) {
        this.localVarApiClientConfiguration = apiClientConfiguration;
        if (localVarApiClient != null) {
            localVarApiClient.applyApiClientConfiguration(apiClientConfiguration);
        } else {
            localVarApiClient = new ApiClient(apiClientConfiguration);
        }
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for createAgentConversation
     * @param createAgentConversationRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createAgentConversationCall(CreateAgentConversationRequest createAgentConversationRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createAgentConversationRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversation/create";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call createAgentConversationValidateBeforeCall(CreateAgentConversationRequest createAgentConversationRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createAgentConversationRequest' is set
        if (createAgentConversationRequest == null) {
            throw new ApiException("Missing the required parameter 'createAgentConversationRequest' when calling createAgentConversation(Async)");
        }

        return createAgentConversationCall(createAgentConversationRequest, _callback);

    }

    /**
     * 
     *   Version: 26.2.0.cl or later   Creates a new Spotter agent conversation based on the provided context and settings. The endpoint was in Beta from 26.2.0.cl through 26.4.0.cl.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in which creation settings they accept and in how validation errors are reported. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Conversations can carry &#x60;additional_instructions&#x60;, and of &#x60;conversation_settings&#x60; only &#x60;enable_save_chat&#x60; is used.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifiers\&quot;: [\&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;]     }   },   \&quot;additional_instructions\&quot;: \&quot;Answer concisely and always report revenue in thousands.\&quot;,   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it here and on every later request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60;: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60;: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60;: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;400&#x60;. - &#x60;additional_instructions&#x60; *(optional, this version only)*: guidance appended to the agent&#39;s instructions on every message in this conversation. Use it to set a persona, a preferred output format, or domain rules. It cannot be changed after the conversation is created, and it is sent with every message, so keep it short. Not allowed with &#x60;analyst_identifier&#x60;, since the analyst brings its own instructions. - &#x60;conversation_settings&#x60; *(optional)*: only &#x60;enable_save_chat&#x60; applies (default: &#x60;false&#x60;). When &#x60;true&#x60;, the conversation appears in &#x60;getConversationList&#x60; once it has messages. When &#x60;false&#x60;, it is kept out of the list but can still be continued and deleted by its identifier. The other settings are ignored.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation, together with &#x60;spotter_experience_version&#x60; &#x60;V2&#x60;. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;400&#x60;. A data source or analyst that does not exist or that the caller cannot view is reported as a &#x60;400&#x60; that lists those identifiers.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifier\&quot;: \&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;     }   },   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60; *(available from 26.5.0.cl)*: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60; *(available from 26.5.0.cl)*: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60; *(available from 26.10.0.cl)*: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;422&#x60;. - &#x60;conversation_settings&#x60; *(optional)*: controls which Spotter capabilities are enabled for the conversation:   - &#x60;enable_contextual_change_analysis&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_natural_language_answer_generation&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_reasoning&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_save_chat&#x60; (default: &#x60;false&#x60;, *available from 26.5.0.cl*) — enables saving the conversation for later retrieval via conversation history - &#x60;additional_instructions&#x60;: not available in this version; returns a &#x60;400&#x60;.  &gt; **Note for callers on versions 26.2.0.cl – 26.4.0.cl (Beta):** use the lowercase &#x60;data_source&#x60; enum value with the &#x60;guid&#x60; field instead of the above. Example: &#x60;{ \&quot;type\&quot;: \&quot;data_source\&quot;, \&quot;data_source_context\&quot;: { \&quot;guid\&quot;: \&quot;&lt;worksheet-id&gt;\&quot; } }&#x60;.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;422&#x60;, and an &#x60;analyst_identifier&#x60; that does not exist in the caller&#39;s Org returns &#x60;404&#x60;.  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                             | | ---- | --------------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, &#x60;additional_instructions&#x60; is set on &#x60;V1&#x60; or with &#x60;analyst_identifier&#x60;, or, on &#x60;V2&#x60;, the request fails validation. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view permission on the specified metadata object, or has no access to the analyst specified in &#x60;analyst_identifier&#x60;. | | 404  | Not found — on &#x60;V1&#x60;, no analyst with the given &#x60;analyst_identifier&#x60; exists in the caller&#39;s Org.                                                          | | 422  | Unprocessable entity — on &#x60;V1&#x60;, the request fails validation: both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60; were provided, neither was provided, or &#x60;metadata_context&#x60; is malformed (for example, &#x60;DATA_SOURCE&#x60; context without a data source identifier). |  &gt; ###### Note: &gt; &gt; - This endpoint was in Beta from 26.2.0.cl through 26.4.0.cl and is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, &#x60;additional_instructions&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createAgentConversationRequest  (required)
     * @return AgentConversation
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AgentConversation createAgentConversation(CreateAgentConversationRequest createAgentConversationRequest) throws ApiException {
        ApiResponse<AgentConversation> localVarResp = createAgentConversationWithHttpInfo(createAgentConversationRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *   Version: 26.2.0.cl or later   Creates a new Spotter agent conversation based on the provided context and settings. The endpoint was in Beta from 26.2.0.cl through 26.4.0.cl.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in which creation settings they accept and in how validation errors are reported. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Conversations can carry &#x60;additional_instructions&#x60;, and of &#x60;conversation_settings&#x60; only &#x60;enable_save_chat&#x60; is used.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifiers\&quot;: [\&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;]     }   },   \&quot;additional_instructions\&quot;: \&quot;Answer concisely and always report revenue in thousands.\&quot;,   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it here and on every later request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60;: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60;: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60;: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;400&#x60;. - &#x60;additional_instructions&#x60; *(optional, this version only)*: guidance appended to the agent&#39;s instructions on every message in this conversation. Use it to set a persona, a preferred output format, or domain rules. It cannot be changed after the conversation is created, and it is sent with every message, so keep it short. Not allowed with &#x60;analyst_identifier&#x60;, since the analyst brings its own instructions. - &#x60;conversation_settings&#x60; *(optional)*: only &#x60;enable_save_chat&#x60; applies (default: &#x60;false&#x60;). When &#x60;true&#x60;, the conversation appears in &#x60;getConversationList&#x60; once it has messages. When &#x60;false&#x60;, it is kept out of the list but can still be continued and deleted by its identifier. The other settings are ignored.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation, together with &#x60;spotter_experience_version&#x60; &#x60;V2&#x60;. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;400&#x60;. A data source or analyst that does not exist or that the caller cannot view is reported as a &#x60;400&#x60; that lists those identifiers.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifier\&quot;: \&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;     }   },   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60; *(available from 26.5.0.cl)*: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60; *(available from 26.5.0.cl)*: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60; *(available from 26.10.0.cl)*: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;422&#x60;. - &#x60;conversation_settings&#x60; *(optional)*: controls which Spotter capabilities are enabled for the conversation:   - &#x60;enable_contextual_change_analysis&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_natural_language_answer_generation&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_reasoning&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_save_chat&#x60; (default: &#x60;false&#x60;, *available from 26.5.0.cl*) — enables saving the conversation for later retrieval via conversation history - &#x60;additional_instructions&#x60;: not available in this version; returns a &#x60;400&#x60;.  &gt; **Note for callers on versions 26.2.0.cl – 26.4.0.cl (Beta):** use the lowercase &#x60;data_source&#x60; enum value with the &#x60;guid&#x60; field instead of the above. Example: &#x60;{ \&quot;type\&quot;: \&quot;data_source\&quot;, \&quot;data_source_context\&quot;: { \&quot;guid\&quot;: \&quot;&lt;worksheet-id&gt;\&quot; } }&#x60;.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;422&#x60;, and an &#x60;analyst_identifier&#x60; that does not exist in the caller&#39;s Org returns &#x60;404&#x60;.  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                             | | ---- | --------------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, &#x60;additional_instructions&#x60; is set on &#x60;V1&#x60; or with &#x60;analyst_identifier&#x60;, or, on &#x60;V2&#x60;, the request fails validation. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view permission on the specified metadata object, or has no access to the analyst specified in &#x60;analyst_identifier&#x60;. | | 404  | Not found — on &#x60;V1&#x60;, no analyst with the given &#x60;analyst_identifier&#x60; exists in the caller&#39;s Org.                                                          | | 422  | Unprocessable entity — on &#x60;V1&#x60;, the request fails validation: both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60; were provided, neither was provided, or &#x60;metadata_context&#x60; is malformed (for example, &#x60;DATA_SOURCE&#x60; context without a data source identifier). |  &gt; ###### Note: &gt; &gt; - This endpoint was in Beta from 26.2.0.cl through 26.4.0.cl and is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, &#x60;additional_instructions&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createAgentConversationRequest  (required)
     * @return ApiResponse&lt;AgentConversation&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AgentConversation> createAgentConversationWithHttpInfo(CreateAgentConversationRequest createAgentConversationRequest) throws ApiException {
        okhttp3.Call localVarCall = createAgentConversationValidateBeforeCall(createAgentConversationRequest, null);
        Type localVarReturnType = new TypeToken<AgentConversation>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *   Version: 26.2.0.cl or later   Creates a new Spotter agent conversation based on the provided context and settings. The endpoint was in Beta from 26.2.0.cl through 26.4.0.cl.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in which creation settings they accept and in how validation errors are reported. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Conversations can carry &#x60;additional_instructions&#x60;, and of &#x60;conversation_settings&#x60; only &#x60;enable_save_chat&#x60; is used.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifiers\&quot;: [\&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;]     }   },   \&quot;additional_instructions\&quot;: \&quot;Answer concisely and always report revenue in thousands.\&quot;,   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it here and on every later request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60;: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60;: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60;: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;400&#x60;. - &#x60;additional_instructions&#x60; *(optional, this version only)*: guidance appended to the agent&#39;s instructions on every message in this conversation. Use it to set a persona, a preferred output format, or domain rules. It cannot be changed after the conversation is created, and it is sent with every message, so keep it short. Not allowed with &#x60;analyst_identifier&#x60;, since the analyst brings its own instructions. - &#x60;conversation_settings&#x60; *(optional)*: only &#x60;enable_save_chat&#x60; applies (default: &#x60;false&#x60;). When &#x60;true&#x60;, the conversation appears in &#x60;getConversationList&#x60; once it has messages. When &#x60;false&#x60;, it is kept out of the list but can still be continued and deleted by its identifier. The other settings are ignored.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;8401773265129884672\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation, together with &#x60;spotter_experience_version&#x60; &#x60;V2&#x60;. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;400&#x60;. A data source or analyst that does not exist or that the caller cannot view is reported as a &#x60;400&#x60; that lists those identifiers.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/create&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;metadata_context\&quot;: {     \&quot;type\&quot;: \&quot;DATA_SOURCE\&quot;,     \&quot;data_source_context\&quot;: {       \&quot;data_source_identifier\&quot;: \&quot;a1b2c3d4-e5f6-7890-abcd-ef1234567890\&quot;     }   },   \&quot;conversation_settings\&quot;: { \&quot;enable_save_chat\&quot;: true } } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - The conversation context, defined by exactly one of:   - &#x60;metadata_context&#x60;: defines the conversation context by data source. The context type can be one of:     - &#x60;DATA_SOURCE&#x60; *(available from 26.5.0.cl)*: targets a specific data source. Provide &#x60;data_source_identifier&#x60; in &#x60;data_source_context&#x60; for a single data source, or &#x60;data_source_identifiers&#x60; for multi-data-source context. The deprecated &#x60;guid&#x60; field is accepted for backwards compatibility.     - &#x60;AUTO_MODE&#x60; *(available from 26.5.0.cl)*: automatically discovers and selects the most relevant datasets for the user&#39;s queries.   - &#x60;analyst_identifier&#x60; *(available from 26.10.0.cl)*: unique identifier of a Spotter Analyst to start the conversation from. The conversation uses the analyst&#39;s configuration — its data sources, agent instructions, and connectors — so &#x60;metadata_context&#x60; must be omitted. The caller must be the analyst&#39;s author, have the analyst shared with them, or hold admin / Spotter-management privileges.    Passing both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60;, or neither, returns a &#x60;422&#x60;. - &#x60;conversation_settings&#x60; *(optional)*: controls which Spotter capabilities are enabled for the conversation:   - &#x60;enable_contextual_change_analysis&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_natural_language_answer_generation&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_reasoning&#x60; (default: &#x60;true&#x60;, **deprecated from 26.2.0.cl**) — always enabled; setting this to &#x60;false&#x60; has no effect on versions &gt;&#x3D; 26.2.0.cl   - &#x60;enable_save_chat&#x60; (default: &#x60;false&#x60;, *available from 26.5.0.cl*) — enables saving the conversation for later retrieval via conversation history - &#x60;additional_instructions&#x60;: not available in this version; returns a &#x60;400&#x60;.  &gt; **Note for callers on versions 26.2.0.cl – 26.4.0.cl (Beta):** use the lowercase &#x60;data_source&#x60; enum value with the &#x60;guid&#x60; field instead of the above. Example: &#x60;{ \&quot;type\&quot;: \&quot;data_source\&quot;, \&quot;data_source_context\&quot;: { \&quot;guid\&quot;: \&quot;&lt;worksheet-id&gt;\&quot; } }&#x60;.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_id\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;conversation_identifier\&quot;: \&quot;wwHQ5j8O8dQC\&quot;,   \&quot;analyst_id\&quot;: null } &#x60;&#x60;&#x60;  - &#x60;conversation_identifier&#x60;: pass it to &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; to send messages in this conversation. Treat it as an opaque string: store and return it as received rather than parsing or validating its shape. - &#x60;conversation_id&#x60;: the same value, kept for backwards compatibility; use &#x60;conversation_identifier&#x60; for new integrations. - &#x60;analyst_id&#x60;: the analyst&#39;s ID when the conversation is started from an analyst; &#x60;null&#x60; otherwise.  Validation failures return &#x60;422&#x60;, and an &#x60;analyst_identifier&#x60; that does not exist in the caller&#39;s Org returns &#x60;404&#x60;.  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                             | | ---- | --------------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, &#x60;additional_instructions&#x60; is set on &#x60;V1&#x60; or with &#x60;analyst_identifier&#x60;, or, on &#x60;V2&#x60;, the request fails validation. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view permission on the specified metadata object, or has no access to the analyst specified in &#x60;analyst_identifier&#x60;. | | 404  | Not found — on &#x60;V1&#x60;, no analyst with the given &#x60;analyst_identifier&#x60; exists in the caller&#39;s Org.                                                          | | 422  | Unprocessable entity — on &#x60;V1&#x60;, the request fails validation: both &#x60;analyst_identifier&#x60; and &#x60;metadata_context&#x60; were provided, neither was provided, or &#x60;metadata_context&#x60; is malformed (for example, &#x60;DATA_SOURCE&#x60; context without a data source identifier). |  &gt; ###### Note: &gt; &gt; - This endpoint was in Beta from 26.2.0.cl through 26.4.0.cl and is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, &#x60;additional_instructions&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createAgentConversationRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createAgentConversationAsync(CreateAgentConversationRequest createAgentConversationRequest, final ApiCallback<AgentConversation> _callback) throws ApiException {

        okhttp3.Call localVarCall = createAgentConversationValidateBeforeCall(createAgentConversationRequest, _callback);
        Type localVarReturnType = new TypeToken<AgentConversation>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createAnalyst
     * @param createAnalystRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createAnalystCall(CreateAnalystRequest createAnalystRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createAnalystRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/analysts/create";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call createAnalystValidateBeforeCall(CreateAnalystRequest createAnalystRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createAnalystRequest' is set
        if (createAnalystRequest == null) {
            throw new ApiException("Missing the required parameter 'createAnalystRequest' when calling createAnalyst(Async)");
        }

        return createAnalystCall(createAnalystRequest, _callback);

    }

    /**
     * 
     *  Creates a Spotter Analyst: a configured agent with a name, description, at least one data source, and optional agent instructions, MCP connectors, and starter prompts. Analysts created via API use the default icon until one is set in the UI. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;.   Version: 26.10.0.cl or later   Creates a Spotter Analyst: a configured agent with a name, description, data sources, and optional agent instructions, MCP connectors, and starter prompts that your users converse with in Spotter.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;. Use a bearer token for the Org in which the analyst should be created.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior for this analyst. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). The caller must have view access to every referenced source. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors to link to the analyst. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts shown on the analyst landing page, each between 10 and 250 characters. Display order follows list position.  If the request is successful, the response contains the created analyst, including the server-assigned &#x60;id&#x60;. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;), the last-update time as &#x60;updated_time_in_millis&#x60; (epoch milliseconds), and the &#x60;created_by&#x60; and &#x60;updated_by&#x60; users.  #### Error conditions  - &#x60;403&#x60; — missing privileges, or no view access to a referenced data source. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param createAnalystRequest  (required)
     * @return Analyst
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public Analyst createAnalyst(CreateAnalystRequest createAnalystRequest) throws ApiException {
        ApiResponse<Analyst> localVarResp = createAnalystWithHttpInfo(createAnalystRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Creates a Spotter Analyst: a configured agent with a name, description, at least one data source, and optional agent instructions, MCP connectors, and starter prompts. Analysts created via API use the default icon until one is set in the UI. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;.   Version: 26.10.0.cl or later   Creates a Spotter Analyst: a configured agent with a name, description, data sources, and optional agent instructions, MCP connectors, and starter prompts that your users converse with in Spotter.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;. Use a bearer token for the Org in which the analyst should be created.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior for this analyst. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). The caller must have view access to every referenced source. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors to link to the analyst. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts shown on the analyst landing page, each between 10 and 250 characters. Display order follows list position.  If the request is successful, the response contains the created analyst, including the server-assigned &#x60;id&#x60;. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;), the last-update time as &#x60;updated_time_in_millis&#x60; (epoch milliseconds), and the &#x60;created_by&#x60; and &#x60;updated_by&#x60; users.  #### Error conditions  - &#x60;403&#x60; — missing privileges, or no view access to a referenced data source. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param createAnalystRequest  (required)
     * @return ApiResponse&lt;Analyst&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Analyst> createAnalystWithHttpInfo(CreateAnalystRequest createAnalystRequest) throws ApiException {
        okhttp3.Call localVarCall = createAnalystValidateBeforeCall(createAnalystRequest, null);
        Type localVarReturnType = new TypeToken<Analyst>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Creates a Spotter Analyst: a configured agent with a name, description, at least one data source, and optional agent instructions, MCP connectors, and starter prompts. Analysts created via API use the default icon until one is set in the UI. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;.   Version: 26.10.0.cl or later   Creates a Spotter Analyst: a configured agent with a name, description, data sources, and optional agent instructions, MCP connectors, and starter prompts that your users converse with in Spotter.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges, plus view access to every data source referenced in &#x60;sources&#x60;. Use a bearer token for the Org in which the analyst should be created.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior for this analyst. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). The caller must have view access to every referenced source. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors to link to the analyst. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts shown on the analyst landing page, each between 10 and 250 characters. Display order follows list position.  If the request is successful, the response contains the created analyst, including the server-assigned &#x60;id&#x60;. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;), the last-update time as &#x60;updated_time_in_millis&#x60; (epoch milliseconds), and the &#x60;created_by&#x60; and &#x60;updated_by&#x60; users.  #### Error conditions  - &#x60;403&#x60; — missing privileges, or no view access to a referenced data source. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param createAnalystRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createAnalystAsync(CreateAnalystRequest createAnalystRequest, final ApiCallback<Analyst> _callback) throws ApiException {

        okhttp3.Call localVarCall = createAnalystValidateBeforeCall(createAnalystRequest, _callback);
        Type localVarReturnType = new TypeToken<Analyst>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createConversation
     * @param createConversationRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createConversationCall(CreateConversationRequest createConversationRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createConversationRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/conversation/create";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call createConversationValidateBeforeCall(CreateConversationRequest createConversationRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createConversationRequest' is set
        if (createConversationRequest == null) {
            throw new ApiException("Missing the required parameter 'createConversationRequest' when calling createConversation(Async)");
        }

        return createConversationCall(createConversationRequest, _callback);

    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; instead.  Creates a new conversation session tied to a specific data model for AI-driven natural language querying.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;metadata_identifier&#x60;: the unique ID of the data source that provides context for the conversation  Optionally, you can provide: - &#x60;tokens&#x60;: a token string to set initial context for the conversation (e.g., &#x60;\&quot;[sales],[item type],[state]\&quot;&#x60;)  If the request is successful, ThoughtSpot returns a unique &#x60;conversation_identifier&#x60; that must be passed to &#x60;sendMessage&#x60; to continue the conversation.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createConversationRequest  (required)
     * @return Conversation
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public Conversation createConversation(CreateConversationRequest createConversationRequest) throws ApiException {
        ApiResponse<Conversation> localVarResp = createConversationWithHttpInfo(createConversationRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; instead.  Creates a new conversation session tied to a specific data model for AI-driven natural language querying.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;metadata_identifier&#x60;: the unique ID of the data source that provides context for the conversation  Optionally, you can provide: - &#x60;tokens&#x60;: a token string to set initial context for the conversation (e.g., &#x60;\&quot;[sales],[item type],[state]\&quot;&#x60;)  If the request is successful, ThoughtSpot returns a unique &#x60;conversation_identifier&#x60; that must be passed to &#x60;sendMessage&#x60; to continue the conversation.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createConversationRequest  (required)
     * @return ApiResponse&lt;Conversation&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<Conversation> createConversationWithHttpInfo(CreateConversationRequest createConversationRequest) throws ApiException {
        okhttp3.Call localVarCall = createConversationValidateBeforeCall(createConversationRequest, null);
        Type localVarReturnType = new TypeToken<Conversation>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; instead.  Creates a new conversation session tied to a specific data model for AI-driven natural language querying.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;metadata_identifier&#x60;: the unique ID of the data source that provides context for the conversation  Optionally, you can provide: - &#x60;tokens&#x60;: a token string to set initial context for the conversation (e.g., &#x60;\&quot;[sales],[item type],[state]\&quot;&#x60;)  If the request is successful, ThoughtSpot returns a unique &#x60;conversation_identifier&#x60; that must be passed to &#x60;sendMessage&#x60; to continue the conversation.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param createConversationRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createConversationAsync(CreateConversationRequest createConversationRequest, final ApiCallback<Conversation> _callback) throws ApiException {

        okhttp3.Call localVarCall = createConversationValidateBeforeCall(createConversationRequest, _callback);
        Type localVarReturnType = new TypeToken<Conversation>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteAnalyst
     * @param analystIdentifier Unique identifier of the analyst to delete. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteAnalystCall(String analystIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/analysts/{analyst_identifier}/delete"
            .replace("{" + "analyst_identifier" + "}", localVarApiClient.escapeString(analystIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call deleteAnalystValidateBeforeCall(String analystIdentifier, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'analystIdentifier' is set
        if (analystIdentifier == null) {
            throw new ApiException("Missing the required parameter 'analystIdentifier' when calling deleteAnalyst(Async)");
        }

        return deleteAnalystCall(analystIdentifier, _callback);

    }

    /**
     * 
     *  Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered. The request has no body; the response contains the &#x60;id&#x60; of the deleted analyst. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot delete it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request has no body — the analyst to delete is identified by the &#x60;analyst_identifier&#x60; path parameter, as returned by the create analyst API.  A successful request returns the &#x60;id&#x60; of the deleted analyst.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to delete. (required)
     * @return AnalystDeleteResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AnalystDeleteResponse deleteAnalyst(String analystIdentifier) throws ApiException {
        ApiResponse<AnalystDeleteResponse> localVarResp = deleteAnalystWithHttpInfo(analystIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered. The request has no body; the response contains the &#x60;id&#x60; of the deleted analyst. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot delete it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request has no body — the analyst to delete is identified by the &#x60;analyst_identifier&#x60; path parameter, as returned by the create analyst API.  A successful request returns the &#x60;id&#x60; of the deleted analyst.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to delete. (required)
     * @return ApiResponse&lt;AnalystDeleteResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AnalystDeleteResponse> deleteAnalystWithHttpInfo(String analystIdentifier) throws ApiException {
        okhttp3.Call localVarCall = deleteAnalystValidateBeforeCall(analystIdentifier, null);
        Type localVarReturnType = new TypeToken<AnalystDeleteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered. The request has no body; the response contains the &#x60;id&#x60; of the deleted analyst. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Permanently deletes a Spotter Analyst. This operation is irreversible — deleted analysts cannot be recovered.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot delete it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request has no body — the analyst to delete is identified by the &#x60;analyst_identifier&#x60; path parameter, as returned by the create analyst API.  A successful request returns the &#x60;id&#x60; of the deleted analyst.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to delete. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteAnalystAsync(String analystIdentifier, final ApiCallback<AnalystDeleteResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteAnalystValidateBeforeCall(analystIdentifier, _callback);
        Type localVarReturnType = new TypeToken<AnalystDeleteResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteConversation
     * @param conversationIdentifier Unique identifier of the conversation to delete. (required)
     * @param spotterExperienceVersion Version of the Spotter experience the conversation runs on. A conversation stays on the version that created it, so pass the value used when it was created. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully deleted the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteConversationCall(String conversationIdentifier, String spotterExperienceVersion, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/delete"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (spotterExperienceVersion != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("spotter_experience_version", spotterExperienceVersion));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "DELETE", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call deleteConversationValidateBeforeCall(String conversationIdentifier, String spotterExperienceVersion, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling deleteConversation(Async)");
        }

        return deleteConversationCall(conversationIdentifier, spotterExperienceVersion, _callback);

    }

    /**
     * 
     *  Deletes an existing agent conversation.    Version: 26.7.0.cl or later   Permanently deletes an existing saved agent conversation and all its associated messages. This operation is irreversible — deleted conversations cannot be recovered.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being deleted.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to delete, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. The deleted conversation no longer appears in &#x60;getConversationList&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash DELETE /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/delete &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, or the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;). | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. |  &gt; ###### Note: &gt; &gt; - Deletion is permanent and cannot be undone. Ensure the correct &#x60;conversation_identifier&#x60; is used before calling this endpoint. &gt; - On &#x60;V1&#x60;, only conversations created with &#x60;enable_save_chat: true&#x60; are persisted and can be deleted via this endpoint. On &#x60;V2&#x60;, any conversation can be deleted by its identifier, including one created without &#x60;enable_save_chat: true&#x60;. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to delete. (required)
     * @param spotterExperienceVersion Version of the Spotter experience the conversation runs on. A conversation stays on the version that created it, so pass the value used when it was created. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully deleted the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public void deleteConversation(String conversationIdentifier, String spotterExperienceVersion) throws ApiException {
        deleteConversationWithHttpInfo(conversationIdentifier, spotterExperienceVersion);
    }

    /**
     * 
     *  Deletes an existing agent conversation.    Version: 26.7.0.cl or later   Permanently deletes an existing saved agent conversation and all its associated messages. This operation is irreversible — deleted conversations cannot be recovered.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being deleted.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to delete, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. The deleted conversation no longer appears in &#x60;getConversationList&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash DELETE /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/delete &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, or the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;). | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. |  &gt; ###### Note: &gt; &gt; - Deletion is permanent and cannot be undone. Ensure the correct &#x60;conversation_identifier&#x60; is used before calling this endpoint. &gt; - On &#x60;V1&#x60;, only conversations created with &#x60;enable_save_chat: true&#x60; are persisted and can be deleted via this endpoint. On &#x60;V2&#x60;, any conversation can be deleted by its identifier, including one created without &#x60;enable_save_chat: true&#x60;. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to delete. (required)
     * @param spotterExperienceVersion Version of the Spotter experience the conversation runs on. A conversation stays on the version that created it, so pass the value used when it was created. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully deleted the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> deleteConversationWithHttpInfo(String conversationIdentifier, String spotterExperienceVersion) throws ApiException {
        okhttp3.Call localVarCall = deleteConversationValidateBeforeCall(conversationIdentifier, spotterExperienceVersion, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     *  Deletes an existing agent conversation.    Version: 26.7.0.cl or later   Permanently deletes an existing saved agent conversation and all its associated messages. This operation is irreversible — deleted conversations cannot be recovered.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being deleted.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to delete, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. The deleted conversation no longer appears in &#x60;getConversationList&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash DELETE /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/delete &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, or the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;). | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. |  &gt; ###### Note: &gt; &gt; - Deletion is permanent and cannot be undone. Ensure the correct &#x60;conversation_identifier&#x60; is used before calling this endpoint. &gt; - On &#x60;V1&#x60;, only conversations created with &#x60;enable_save_chat: true&#x60; are persisted and can be deleted via this endpoint. On &#x60;V2&#x60;, any conversation can be deleted by its identifier, including one created without &#x60;enable_save_chat: true&#x60;. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to delete. (required)
     * @param spotterExperienceVersion Version of the Spotter experience the conversation runs on. A conversation stays on the version that created it, so pass the value used when it was created. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully deleted the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteConversationAsync(String conversationIdentifier, String spotterExperienceVersion, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteConversationValidateBeforeCall(conversationIdentifier, spotterExperienceVersion, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteUsageData
     * @param deleteUsageDataRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteUsageDataCall(DeleteUsageDataRequest deleteUsageDataRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = deleteUsageDataRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/usage-data/delete";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call deleteUsageDataValidateBeforeCall(DeleteUsageDataRequest deleteUsageDataRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'deleteUsageDataRequest' is set
        if (deleteUsageDataRequest == null) {
            throw new ApiException("Missing the required parameter 'deleteUsageDataRequest' when calling deleteUsageData(Async)");
        }

        return deleteUsageDataCall(deleteUsageDataRequest, _callback);

    }

    /**
     * 
     *  Deletes Spotter usage pools. Users who no longer draw from any pool are no longer metered: their Spotter usage is unlimited, not blocked. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Deletes Spotter usage pools. Use this API to remove a limit from a user, user group, or Org, or to clear every pool before switching the scope the cluster meters at.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;keys&#x60;, with at least one entry. Each key has an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org).  Deleting a pool removes its limit rather than blocking its users. A user who no longer draws from any pool is not metered and can use Spotter without a limit.  If the request is successful, the response contains &#x60;deleted_keys&#x60;, the keys of the pools that existed and were deleted. Keys that matched no pool are omitted.  #### Error conditions  - &#x60;400&#x60; — &#x60;keys&#x60; is empty, or a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - This operation cannot be undone. Recreate a pool with &#x60;updateUsageData&#x60;; its usage restarts from &#x60;0&#x60;.      
     * @param deleteUsageDataRequest  (required)
     * @return DeleteUsageDataResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public DeleteUsageDataResponse deleteUsageData(DeleteUsageDataRequest deleteUsageDataRequest) throws ApiException {
        ApiResponse<DeleteUsageDataResponse> localVarResp = deleteUsageDataWithHttpInfo(deleteUsageDataRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Deletes Spotter usage pools. Users who no longer draw from any pool are no longer metered: their Spotter usage is unlimited, not blocked. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Deletes Spotter usage pools. Use this API to remove a limit from a user, user group, or Org, or to clear every pool before switching the scope the cluster meters at.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;keys&#x60;, with at least one entry. Each key has an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org).  Deleting a pool removes its limit rather than blocking its users. A user who no longer draws from any pool is not metered and can use Spotter without a limit.  If the request is successful, the response contains &#x60;deleted_keys&#x60;, the keys of the pools that existed and were deleted. Keys that matched no pool are omitted.  #### Error conditions  - &#x60;400&#x60; — &#x60;keys&#x60; is empty, or a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - This operation cannot be undone. Recreate a pool with &#x60;updateUsageData&#x60;; its usage restarts from &#x60;0&#x60;.      
     * @param deleteUsageDataRequest  (required)
     * @return ApiResponse&lt;DeleteUsageDataResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<DeleteUsageDataResponse> deleteUsageDataWithHttpInfo(DeleteUsageDataRequest deleteUsageDataRequest) throws ApiException {
        okhttp3.Call localVarCall = deleteUsageDataValidateBeforeCall(deleteUsageDataRequest, null);
        Type localVarReturnType = new TypeToken<DeleteUsageDataResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Deletes Spotter usage pools. Users who no longer draw from any pool are no longer metered: their Spotter usage is unlimited, not blocked. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Deletes Spotter usage pools. Use this API to remove a limit from a user, user group, or Org, or to clear every pool before switching the scope the cluster meters at.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;keys&#x60;, with at least one entry. Each key has an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org).  Deleting a pool removes its limit rather than blocking its users. A user who no longer draws from any pool is not metered and can use Spotter without a limit.  If the request is successful, the response contains &#x60;deleted_keys&#x60;, the keys of the pools that existed and were deleted. Keys that matched no pool are omitted.  #### Error conditions  - &#x60;400&#x60; — &#x60;keys&#x60; is empty, or a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - This operation cannot be undone. Recreate a pool with &#x60;updateUsageData&#x60;; its usage restarts from &#x60;0&#x60;.      
     * @param deleteUsageDataRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteUsageDataAsync(DeleteUsageDataRequest deleteUsageDataRequest, final ApiCallback<DeleteUsageDataResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteUsageDataValidateBeforeCall(deleteUsageDataRequest, _callback);
        Type localVarReturnType = new TypeToken<DeleteUsageDataResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for exportMemory
     * @param exportMemoryRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call exportMemoryCall(ExportMemoryRequest exportMemoryRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = exportMemoryRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/memory/export";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call exportMemoryValidateBeforeCall(ExportMemoryRequest exportMemoryRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'exportMemoryRequest' is set
        if (exportMemoryRequest == null) {
            throw new ApiException("Missing the required parameter 'exportMemoryRequest' when calling exportMemory(Async)");
        }

        return exportMemoryCall(exportMemoryRequest, _callback);

    }

    /**
     * 
     *  Exports memory entries (rules, recipes, and always-apply rules) for the specified data-models as a single YAML payload. The payload can be edited locally and re-submitted through &#x60;importMemory&#x60;. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;exportOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to export data-model memories for a given list of data-models. This exported yaml file can then be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To export memory for one or more data-models, the request may include: - &#x60;sources&#x60;: A list of typed scope groups identifying which data-models to export memory for. Each group contains:   - &#x60;type&#x60;: The source object type for this group — &#x60;DATA_MODEL&#x60;.   - &#x60;identifiers&#x60;: An array of GUIDs or human-readable &#x60;obj_id&#x60;s of the data-models to export memory for. obj_ids are resolved server-side before forwarding.  The API returns a response object with: - &#x60;content&#x60;: The serialized memory payload (YAML) — exactly the shape that the &#x60;importMemory&#x60; API consumes. Edit it locally and pass it back through &#x60;importMemory&#x60; to apply changes.  #### Source Type  - **DATA_MODEL**: The &#x60;identifiers&#x60; are data-model GUIDs. This is the default source type for Spotter memory and covers the rules, recipes and always-apply rules attached directly to a data-model.  #### File format  The exported &#x60;content&#x60; is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items — exactly the format the &#x60;importMemory&#x60; API consumes. The full format reference (an annotated example, memory item fields, per-type content, and &#x60;datamodel_sources&#x60; identification) is documented in the &#x60;importMemory&#x60; API&#39;s **File format** section. Exported files populate each source&#39;s &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                         | | 403  | Forbidden — the authenticated user does not have necessary permissions, or lacks read access on a referenced data-model, or the bearer token does not correspond to the data-model&#39;s org. |  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;exportOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportMemoryRequest  (required)
     * @return ExportMemoryResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ExportMemoryResponse exportMemory(ExportMemoryRequest exportMemoryRequest) throws ApiException {
        ApiResponse<ExportMemoryResponse> localVarResp = exportMemoryWithHttpInfo(exportMemoryRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Exports memory entries (rules, recipes, and always-apply rules) for the specified data-models as a single YAML payload. The payload can be edited locally and re-submitted through &#x60;importMemory&#x60;. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;exportOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to export data-model memories for a given list of data-models. This exported yaml file can then be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To export memory for one or more data-models, the request may include: - &#x60;sources&#x60;: A list of typed scope groups identifying which data-models to export memory for. Each group contains:   - &#x60;type&#x60;: The source object type for this group — &#x60;DATA_MODEL&#x60;.   - &#x60;identifiers&#x60;: An array of GUIDs or human-readable &#x60;obj_id&#x60;s of the data-models to export memory for. obj_ids are resolved server-side before forwarding.  The API returns a response object with: - &#x60;content&#x60;: The serialized memory payload (YAML) — exactly the shape that the &#x60;importMemory&#x60; API consumes. Edit it locally and pass it back through &#x60;importMemory&#x60; to apply changes.  #### Source Type  - **DATA_MODEL**: The &#x60;identifiers&#x60; are data-model GUIDs. This is the default source type for Spotter memory and covers the rules, recipes and always-apply rules attached directly to a data-model.  #### File format  The exported &#x60;content&#x60; is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items — exactly the format the &#x60;importMemory&#x60; API consumes. The full format reference (an annotated example, memory item fields, per-type content, and &#x60;datamodel_sources&#x60; identification) is documented in the &#x60;importMemory&#x60; API&#39;s **File format** section. Exported files populate each source&#39;s &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                         | | 403  | Forbidden — the authenticated user does not have necessary permissions, or lacks read access on a referenced data-model, or the bearer token does not correspond to the data-model&#39;s org. |  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;exportOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportMemoryRequest  (required)
     * @return ApiResponse&lt;ExportMemoryResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<ExportMemoryResponse> exportMemoryWithHttpInfo(ExportMemoryRequest exportMemoryRequest) throws ApiException {
        okhttp3.Call localVarCall = exportMemoryValidateBeforeCall(exportMemoryRequest, null);
        Type localVarReturnType = new TypeToken<ExportMemoryResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Exports memory entries (rules, recipes, and always-apply rules) for the specified data-models as a single YAML payload. The payload can be edited locally and re-submitted through &#x60;importMemory&#x60;. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;exportOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to export data-model memories for a given list of data-models. This exported yaml file can then be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To export memory for one or more data-models, the request may include: - &#x60;sources&#x60;: A list of typed scope groups identifying which data-models to export memory for. Each group contains:   - &#x60;type&#x60;: The source object type for this group — &#x60;DATA_MODEL&#x60;.   - &#x60;identifiers&#x60;: An array of GUIDs or human-readable &#x60;obj_id&#x60;s of the data-models to export memory for. obj_ids are resolved server-side before forwarding.  The API returns a response object with: - &#x60;content&#x60;: The serialized memory payload (YAML) — exactly the shape that the &#x60;importMemory&#x60; API consumes. Edit it locally and pass it back through &#x60;importMemory&#x60; to apply changes.  #### Source Type  - **DATA_MODEL**: The &#x60;identifiers&#x60; are data-model GUIDs. This is the default source type for Spotter memory and covers the rules, recipes and always-apply rules attached directly to a data-model.  #### File format  The exported &#x60;content&#x60; is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items — exactly the format the &#x60;importMemory&#x60; API consumes. The full format reference (an annotated example, memory item fields, per-type content, and &#x60;datamodel_sources&#x60; identification) is documented in the &#x60;importMemory&#x60; API&#39;s **File format** section. Exported files populate each source&#39;s &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                         | | 403  | Forbidden — the authenticated user does not have necessary permissions, or lacks read access on a referenced data-model, or the bearer token does not correspond to the data-model&#39;s org. |  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;exportOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportMemoryRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call exportMemoryAsync(ExportMemoryRequest exportMemoryRequest, final ApiCallback<ExportMemoryResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = exportMemoryValidateBeforeCall(exportMemoryRequest, _callback);
        Type localVarReturnType = new TypeToken<ExportMemoryResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for exportOntology
     * @param exportOntologyRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call exportOntologyCall(ExportOntologyRequest exportOntologyRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = exportOntologyRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/ontology/export";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call exportOntologyValidateBeforeCall(ExportOntologyRequest exportOntologyRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'exportOntologyRequest' is set
        if (exportOntologyRequest == null) {
            throw new ApiException("Missing the required parameter 'exportOntologyRequest' when calling exportOntology(Async)");
        }

        return exportOntologyCall(exportOntologyRequest, _callback);

    }

    /**
     * 
     *  Exports the ontology that a selection of models, Spotter analysts and the org-level ontology covers, as a YAML file to edit and import into another environment with importOntology. Requires Spotter access and the right to write each selected scope: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Exports Spotter&#39;s ontology for a selection of models, Spotter analysts and the org-level ontology as a single YAML file. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production: export from the source, edit the file if needed, and pass it to the &#x60;importOntology&#x60; API in the target.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write each selected scope:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  Use a bearer token for the Org whose ontology you are exporting.  #### Usage guidelines  Select what to export with any combination of these fields. A request that selects nothing is rejected, and so is one whose selection covers no ontology entities, since the file would have nothing to import.  - &#x60;model_identifiers&#x60;: GUIDs or obj_ids of models. Exports the entities each model owns: entities scoped to that model alone, or to several models that are all selected. - &#x60;analyst_identifiers&#x60;: IDs of Spotter analysts. Exports every entity that names only selected analysts, including entities that also name models. - &#x60;include_analyst_models&#x60;: when &#x60;true&#x60;, also selects every model the selected analysts use. - &#x60;include_org_level_ontology&#x60;: when &#x60;true&#x60;, also selects the org-level ontology, which names no model and no analyst and applies to every question in the Org. - &#x60;export_all_org_ontology&#x60;: when &#x60;true&#x60;, selects everything in the Org. Use it on its own, without the other fields.  Every kind of ontology entity is always included; there is no filter by type. Personal entities that a user saved for themselves are never exported.  The response contains:  - &#x60;content&#x60;: the YAML file. Pass it to &#x60;importOntology&#x60; as is or after editing. - &#x60;summary&#x60;: what the file holds per owner, each entry with its &#x60;scope&#x60; and &#x60;exported_count&#x60;. The &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, even with a count of 0, and so does the Org when the org-level ontology is selected. With &#x60;export_all_org_ontology&#x60;, only the owners that have ontology entities have an entry. - &#x60;additional_model_identifiers&#x60; and &#x60;additional_analyst_identifiers&#x60;: entities that a selected model or analyst shares with models or analysts outside the selection are left out of the file, because importing this selection wouldn&#39;t replace them. These lists name those other models and analysts: add them to the selection and export again to include those entities. Empty when nothing was left out. For example:   - A metric scoped to models M1 and M2 belongs to both. Selecting only M1 leaves it out and lists M2 in &#x60;additional_model_identifiers&#x60;.   - An instruction scoped to analysts A and B belongs to both. Selecting only A leaves it out and lists B in &#x60;additional_analyst_identifiers&#x60;.   - With &#x60;include_analyst_models&#x60;, analyst A&#39;s models are selected. A metric scoped to A&#39;s model M1 and to model M3, which A doesn&#39;t use, is left out, and M3 is listed.  #### What an import of this file replaces  The file records its selection. Importing it replaces exactly the part of the ontology that selection covers in the target, and nothing else:  - With &#x60;include_analyst_models&#x60;, the file lists the models the analysts use in the source, and the import replaces those models&#39; entities even if the analysts use other models in the target. - With &#x60;export_all_org_ontology&#x60;, the import replaces the target Org&#39;s whole ontology, including entities on models and analysts that exist only in the target.  Other analysts&#39; entities on a selected model are kept. A model&#39;s own entities also apply inside every analyst that uses it, so replacing them changes those analysts&#39; answers too; the import&#39;s dry run lists them.  #### Limits  An export fails rather than truncating when the selection is over the limits: 10,000 entities or a 10 MiB file. Export a smaller selection instead.  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — nothing is selected, &#x60;export_all_org_ontology&#x60; is combined with other fields, a model or analyst is unknown, the selection covers no ontology entities, the Org doesn&#39;t use the ontology layer, or the selection is over the export limits. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access, or doesn&#39;t have the right to write a selected model, analyst, the org-level ontology or the whole Org, as listed above. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportOntologyRequest  (required)
     * @return ExportOntologyResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ExportOntologyResponse exportOntology(ExportOntologyRequest exportOntologyRequest) throws ApiException {
        ApiResponse<ExportOntologyResponse> localVarResp = exportOntologyWithHttpInfo(exportOntologyRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Exports the ontology that a selection of models, Spotter analysts and the org-level ontology covers, as a YAML file to edit and import into another environment with importOntology. Requires Spotter access and the right to write each selected scope: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Exports Spotter&#39;s ontology for a selection of models, Spotter analysts and the org-level ontology as a single YAML file. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production: export from the source, edit the file if needed, and pass it to the &#x60;importOntology&#x60; API in the target.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write each selected scope:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  Use a bearer token for the Org whose ontology you are exporting.  #### Usage guidelines  Select what to export with any combination of these fields. A request that selects nothing is rejected, and so is one whose selection covers no ontology entities, since the file would have nothing to import.  - &#x60;model_identifiers&#x60;: GUIDs or obj_ids of models. Exports the entities each model owns: entities scoped to that model alone, or to several models that are all selected. - &#x60;analyst_identifiers&#x60;: IDs of Spotter analysts. Exports every entity that names only selected analysts, including entities that also name models. - &#x60;include_analyst_models&#x60;: when &#x60;true&#x60;, also selects every model the selected analysts use. - &#x60;include_org_level_ontology&#x60;: when &#x60;true&#x60;, also selects the org-level ontology, which names no model and no analyst and applies to every question in the Org. - &#x60;export_all_org_ontology&#x60;: when &#x60;true&#x60;, selects everything in the Org. Use it on its own, without the other fields.  Every kind of ontology entity is always included; there is no filter by type. Personal entities that a user saved for themselves are never exported.  The response contains:  - &#x60;content&#x60;: the YAML file. Pass it to &#x60;importOntology&#x60; as is or after editing. - &#x60;summary&#x60;: what the file holds per owner, each entry with its &#x60;scope&#x60; and &#x60;exported_count&#x60;. The &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, even with a count of 0, and so does the Org when the org-level ontology is selected. With &#x60;export_all_org_ontology&#x60;, only the owners that have ontology entities have an entry. - &#x60;additional_model_identifiers&#x60; and &#x60;additional_analyst_identifiers&#x60;: entities that a selected model or analyst shares with models or analysts outside the selection are left out of the file, because importing this selection wouldn&#39;t replace them. These lists name those other models and analysts: add them to the selection and export again to include those entities. Empty when nothing was left out. For example:   - A metric scoped to models M1 and M2 belongs to both. Selecting only M1 leaves it out and lists M2 in &#x60;additional_model_identifiers&#x60;.   - An instruction scoped to analysts A and B belongs to both. Selecting only A leaves it out and lists B in &#x60;additional_analyst_identifiers&#x60;.   - With &#x60;include_analyst_models&#x60;, analyst A&#39;s models are selected. A metric scoped to A&#39;s model M1 and to model M3, which A doesn&#39;t use, is left out, and M3 is listed.  #### What an import of this file replaces  The file records its selection. Importing it replaces exactly the part of the ontology that selection covers in the target, and nothing else:  - With &#x60;include_analyst_models&#x60;, the file lists the models the analysts use in the source, and the import replaces those models&#39; entities even if the analysts use other models in the target. - With &#x60;export_all_org_ontology&#x60;, the import replaces the target Org&#39;s whole ontology, including entities on models and analysts that exist only in the target.  Other analysts&#39; entities on a selected model are kept. A model&#39;s own entities also apply inside every analyst that uses it, so replacing them changes those analysts&#39; answers too; the import&#39;s dry run lists them.  #### Limits  An export fails rather than truncating when the selection is over the limits: 10,000 entities or a 10 MiB file. Export a smaller selection instead.  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — nothing is selected, &#x60;export_all_org_ontology&#x60; is combined with other fields, a model or analyst is unknown, the selection covers no ontology entities, the Org doesn&#39;t use the ontology layer, or the selection is over the export limits. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access, or doesn&#39;t have the right to write a selected model, analyst, the org-level ontology or the whole Org, as listed above. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportOntologyRequest  (required)
     * @return ApiResponse&lt;ExportOntologyResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ExportOntologyResponse> exportOntologyWithHttpInfo(ExportOntologyRequest exportOntologyRequest) throws ApiException {
        okhttp3.Call localVarCall = exportOntologyValidateBeforeCall(exportOntologyRequest, null);
        Type localVarReturnType = new TypeToken<ExportOntologyResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Exports the ontology that a selection of models, Spotter analysts and the org-level ontology covers, as a YAML file to edit and import into another environment with importOntology. Requires Spotter access and the right to write each selected scope: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Exports Spotter&#39;s ontology for a selection of models, Spotter analysts and the org-level ontology as a single YAML file. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production: export from the source, edit the file if needed, and pass it to the &#x60;importOntology&#x60; API in the target.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write each selected scope:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  Use a bearer token for the Org whose ontology you are exporting.  #### Usage guidelines  Select what to export with any combination of these fields. A request that selects nothing is rejected, and so is one whose selection covers no ontology entities, since the file would have nothing to import.  - &#x60;model_identifiers&#x60;: GUIDs or obj_ids of models. Exports the entities each model owns: entities scoped to that model alone, or to several models that are all selected. - &#x60;analyst_identifiers&#x60;: IDs of Spotter analysts. Exports every entity that names only selected analysts, including entities that also name models. - &#x60;include_analyst_models&#x60;: when &#x60;true&#x60;, also selects every model the selected analysts use. - &#x60;include_org_level_ontology&#x60;: when &#x60;true&#x60;, also selects the org-level ontology, which names no model and no analyst and applies to every question in the Org. - &#x60;export_all_org_ontology&#x60;: when &#x60;true&#x60;, selects everything in the Org. Use it on its own, without the other fields.  Every kind of ontology entity is always included; there is no filter by type. Personal entities that a user saved for themselves are never exported.  The response contains:  - &#x60;content&#x60;: the YAML file. Pass it to &#x60;importOntology&#x60; as is or after editing. - &#x60;summary&#x60;: what the file holds per owner, each entry with its &#x60;scope&#x60; and &#x60;exported_count&#x60;. The &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, even with a count of 0, and so does the Org when the org-level ontology is selected. With &#x60;export_all_org_ontology&#x60;, only the owners that have ontology entities have an entry. - &#x60;additional_model_identifiers&#x60; and &#x60;additional_analyst_identifiers&#x60;: entities that a selected model or analyst shares with models or analysts outside the selection are left out of the file, because importing this selection wouldn&#39;t replace them. These lists name those other models and analysts: add them to the selection and export again to include those entities. Empty when nothing was left out. For example:   - A metric scoped to models M1 and M2 belongs to both. Selecting only M1 leaves it out and lists M2 in &#x60;additional_model_identifiers&#x60;.   - An instruction scoped to analysts A and B belongs to both. Selecting only A leaves it out and lists B in &#x60;additional_analyst_identifiers&#x60;.   - With &#x60;include_analyst_models&#x60;, analyst A&#39;s models are selected. A metric scoped to A&#39;s model M1 and to model M3, which A doesn&#39;t use, is left out, and M3 is listed.  #### What an import of this file replaces  The file records its selection. Importing it replaces exactly the part of the ontology that selection covers in the target, and nothing else:  - With &#x60;include_analyst_models&#x60;, the file lists the models the analysts use in the source, and the import replaces those models&#39; entities even if the analysts use other models in the target. - With &#x60;export_all_org_ontology&#x60;, the import replaces the target Org&#39;s whole ontology, including entities on models and analysts that exist only in the target.  Other analysts&#39; entities on a selected model are kept. A model&#39;s own entities also apply inside every analyst that uses it, so replacing them changes those analysts&#39; answers too; the import&#39;s dry run lists them.  #### Limits  An export fails rather than truncating when the selection is over the limits: 10,000 entities or a 10 MiB file. Export a smaller selection instead.  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — nothing is selected, &#x60;export_all_org_ontology&#x60; is combined with other fields, a model or analyst is unknown, the selection covers no ontology entities, the Org doesn&#39;t use the ontology layer, or the selection is over the export limits. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access, or doesn&#39;t have the right to write a selected model, analyst, the org-level ontology or the whole Org, as listed above. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param exportOntologyRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call exportOntologyAsync(ExportOntologyRequest exportOntologyRequest, final ApiCallback<ExportOntologyResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = exportOntologyValidateBeforeCall(exportOntologyRequest, _callback);
        Type localVarReturnType = new TypeToken<ExportOntologyResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getAgentInstructions
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getAgentInstructionsCall(final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/instructions/get";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getAgentInstructionsValidateBeforeCall(final ApiCallback _callback) throws ApiException {
        return getAgentInstructionsCall(_callback);

    }

    /**
     * 
     *  Version: 26.6.0.cl or later   Retrieves the admin instructions currently configured for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations.  Requires admin privileges. Only users with org admin access can retrieve agent instructions.  #### Usage guidelines  No input parameters are required. The API returns the stored &#x60;AgentInstructions&#x60; record for the caller&#39;s tenant and org.  If no instructions have been configured yet, the API returns a record with an empty &#x60;instructions&#x60; field and &#x60;null&#x60; values for &#x60;id&#x60;, &#x60;created_at&#x60;, &#x60;updated_at&#x60;, and &#x60;last_updated_by&#x60;.  If the request is successful, the response includes:  - &#x60;id&#x60;: unique identifier of the instructions record - &#x60;instructions&#x60;: the configured instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first saved - &#x60;updated_at&#x60;: ISO timestamp when the instructions were last updated - &#x60;last_updated_by&#x60;: user ID of the admin who last updated the instructions (may be &#x60;null&#x60; for older records)  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to read agent instructions. |  &gt; ###### Note: &gt; &gt; - Use &#x60;setAgentInstructions&#x60; to create or update agent instructions. &gt; - Available from version 26.6.0.cl and later.      
     * @return AgentInstructions
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AgentInstructions getAgentInstructions() throws ApiException {
        ApiResponse<AgentInstructions> localVarResp = getAgentInstructionsWithHttpInfo();
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 26.6.0.cl or later   Retrieves the admin instructions currently configured for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations.  Requires admin privileges. Only users with org admin access can retrieve agent instructions.  #### Usage guidelines  No input parameters are required. The API returns the stored &#x60;AgentInstructions&#x60; record for the caller&#39;s tenant and org.  If no instructions have been configured yet, the API returns a record with an empty &#x60;instructions&#x60; field and &#x60;null&#x60; values for &#x60;id&#x60;, &#x60;created_at&#x60;, &#x60;updated_at&#x60;, and &#x60;last_updated_by&#x60;.  If the request is successful, the response includes:  - &#x60;id&#x60;: unique identifier of the instructions record - &#x60;instructions&#x60;: the configured instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first saved - &#x60;updated_at&#x60;: ISO timestamp when the instructions were last updated - &#x60;last_updated_by&#x60;: user ID of the admin who last updated the instructions (may be &#x60;null&#x60; for older records)  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to read agent instructions. |  &gt; ###### Note: &gt; &gt; - Use &#x60;setAgentInstructions&#x60; to create or update agent instructions. &gt; - Available from version 26.6.0.cl and later.      
     * @return ApiResponse&lt;AgentInstructions&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AgentInstructions> getAgentInstructionsWithHttpInfo() throws ApiException {
        okhttp3.Call localVarCall = getAgentInstructionsValidateBeforeCall(null);
        Type localVarReturnType = new TypeToken<AgentInstructions>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 26.6.0.cl or later   Retrieves the admin instructions currently configured for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations.  Requires admin privileges. Only users with org admin access can retrieve agent instructions.  #### Usage guidelines  No input parameters are required. The API returns the stored &#x60;AgentInstructions&#x60; record for the caller&#39;s tenant and org.  If no instructions have been configured yet, the API returns a record with an empty &#x60;instructions&#x60; field and &#x60;null&#x60; values for &#x60;id&#x60;, &#x60;created_at&#x60;, &#x60;updated_at&#x60;, and &#x60;last_updated_by&#x60;.  If the request is successful, the response includes:  - &#x60;id&#x60;: unique identifier of the instructions record - &#x60;instructions&#x60;: the configured instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first saved - &#x60;updated_at&#x60;: ISO timestamp when the instructions were last updated - &#x60;last_updated_by&#x60;: user ID of the admin who last updated the instructions (may be &#x60;null&#x60; for older records)  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to read agent instructions. |  &gt; ###### Note: &gt; &gt; - Use &#x60;setAgentInstructions&#x60; to create or update agent instructions. &gt; - Available from version 26.6.0.cl and later.      
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getAgentInstructionsAsync(final ApiCallback<AgentInstructions> _callback) throws ApiException {

        okhttp3.Call localVarCall = getAgentInstructionsValidateBeforeCall(_callback);
        Type localVarReturnType = new TypeToken<AgentInstructions>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getConversation
     * @param conversationIdentifier Unique identifier of the conversation to load. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getConversationCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call getConversationValidateBeforeCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling getConversation(Async)");
        }

        return getConversationCall(conversationIdentifier, _callback);

    }

    /**
     * 
     *  Retrieves the full public-safe content of a saved agent conversation: ordered turns (user messages and agent response items) and sanitized code-execution file metadata. Internal graph or branch state, Azure file identifiers, and messages with a &#x60;SYSTEM&#x60; source are omitted. The full answer payload is not embedded; fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; and keep the turns they return; list conversations with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Retrieves the full public-safe content of a saved agent conversation. Returns ordered conversation messages — each carrying an optional user prompt (the user&#39;s message and any attachments) and the agent response items produced for that turn — plus sanitized metadata for any files generated by the code-execution tool.   Use this endpoint to render a persisted conversation in a UI, build an audit trail, or post-process a completed conversation. The full answer payload is not embedded — fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; _(path parameter)_: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;.  If the request is successful, the response contains two top-level fields:  | Field                  | Type                                        | Description                                                                                                                                          | | ---------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- | | &#x60;messages&#x60;             | &#x60;ConversationMessage[]&#x60;                     | Ordered oldest to newest. Empty array when the conversation has no messages.                                                                         | | &#x60;code_execution_files&#x60; | &#x60;CodeExecutionFileMetadata[]&#x60;               | List of sanitized file metadata entries (one per &#x60;file_id&#x60;). Covers all code-execution-generated files referenced anywhere in the conversation. Empty array when there are none. |  No other top-level fields are returned.  #### ConversationMessage fields  | Field                 | Type                         | Description                                                                                                    | | --------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------- | | &#x60;message_id&#x60;          | &#x60;String&#x60;                     | Stable identifier for the turn. For liveboard-started synthetic first turns, this is the root node identifier. | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;                       | Milliseconds since Unix epoch for the turn.                                                                    | | &#x60;user_prompt&#x60;         | &#x60;UserPrompt&#x60;                 | User-authored prompt that started the turn (message and attachments). &#x60;null&#x60; for liveboard-started synthetic first turns. | | &#x60;response_items&#x60;      | &#x60;ConversationResponseItem[]&#x60; | Agent-side output produced in response to this turn. Empty array for in-progress turns.                        |  #### UserPrompt fields  | Field         | Type                   | Description                                                                                          | | ------------- | ---------------------- | ---------------------------------------------------------------------------------------------------- | | &#x60;message&#x60;     | &#x60;UserMessage&#x60;          | User query that started the turn. &#x60;null&#x60; for liveboard-started synthetic first turns.                | | &#x60;attachments&#x60; | &#x60;UserAttachmentItem[]&#x60; | Files or connector resources attached to the user message. Empty array when there are no attachments. |  #### UserMessage fields  | Field        | Type     | Description                                   | | ------------ | -------- | --------------------------------------------- | | &#x60;message_id&#x60; | &#x60;String&#x60; | Unique identifier of the user-source message. | | &#x60;content&#x60;    | &#x60;String&#x60; | Text body of the user query.                  |  #### UserAttachmentItem fields  Discriminated by &#x60;type&#x60;. Only &#x60;\&quot;file\&quot;&#x60; or &#x60;\&quot;resource\&quot;&#x60; are valid values. Only the fields for the indicated variant are populated. See &#x60;ConversationResponseItem&#x60; below for the field definitions of the &#x60;file&#x60; and &#x60;resource&#x60; variants — &#x60;UserAttachmentItem&#x60; uses the same fields.  #### ConversationResponseItem fields  Every item carries a &#x60;type&#x60; discriminator and these shared fields:  | Field                 | Type      | Description                                                                                                                    | | --------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------ | | &#x60;type&#x60;                | &#x60;String&#x60;  | Discriminator. One of &#x60;\&quot;text\&quot;&#x60;, &#x60;\&quot;tool_call\&quot;&#x60;, &#x60;\&quot;tool_result\&quot;&#x60;, &#x60;\&quot;answer\&quot;&#x60;, &#x60;\&quot;file\&quot;&#x60;, &#x60;\&quot;resource\&quot;&#x60;, &#x60;\&quot;search_datasets\&quot;&#x60;.       | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when this item was produced.                                                                     | | &#x60;is_thinking&#x60;         | &#x60;Boolean&#x60; | &#x60;true&#x60; when the item represents internal agent reasoning rather than user-facing output. Consumers may hide or collapse these. | | &#x60;step_title&#x60;          | &#x60;String&#x60;  | Human-readable label for the agent step producing this item (e.g. &#x60;\&quot;Searching\&quot;&#x60;, &#x60;\&quot;Visualising\&quot;&#x60;).                             |  Variant-specific fields:  - **&#x60;text&#x60;** — agent text output: &#x60;content&#x60; (String), &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;file_reference&#x60; (FileReference). - **&#x60;tool_call&#x60;** — agent invoked a tool: &#x60;tool_call_id&#x60; (String), &#x60;tool_name&#x60; (String), &#x60;arguments&#x60; (JSON object). - **&#x60;tool_result&#x60;** — result returned from a tool invocation: &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;, &#x60;content&#x60;, &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;success&#x60; (Boolean). - **&#x60;answer&#x60;** — slim reference to a saved answer: &#x60;answer_id&#x60; (String), &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;. - **&#x60;file&#x60;** — uploaded or generated files: &#x60;files&#x60; (&#x60;PublicFileInfo[]&#x60;). - **&#x60;resource&#x60;** — MCP connector resource: &#x60;title&#x60;, &#x60;uri&#x60;, &#x60;name&#x60;, &#x60;mime_type&#x60;, &#x60;description&#x60;, &#x60;size&#x60; (Int), &#x60;connector_id&#x60;, &#x60;connector_name&#x60;, &#x60;connector_slug&#x60;, &#x60;transport_type&#x60; (&#x60;TransportType&#x60; enum). - **&#x60;search_datasets&#x60;** — dataset discovery result: &#x60;text&#x60; (String), &#x60;data_sources&#x60; (&#x60;DataSourceInfo[]&#x60;).  Clients should switch on &#x60;type&#x60; and ignore unknown variants for forward-compatibility.  #### content_type values  &#x60;content_type&#x60; is the &#x60;ContentMimeType&#x60; enum. The following values are defined:  | Value                       | Wire MIME                   | Meaning                                              | | --------------------------- | --------------------------- | ---------------------------------------------------- | | &#x60;TEXT_PLAIN&#x60;                | &#x60;text/plain&#x60;                | Plain text. Default for &#x60;tool_result&#x60;.               | | &#x60;TEXT_MARKDOWN&#x60;             | &#x60;text/markdown&#x60;             | Markdown. Default for &#x60;text&#x60;.                        | | &#x60;TEXT_X_MARKDOWN_WITH_CODE&#x60; | &#x60;text/x-markdown-with-code&#x60; | Markdown whose body starts with a fenced code block. | | &#x60;TEXT_HTML&#x60;                 | &#x60;text/html&#x60;                 | Raw HTML.                                            |  #### transport_type values  &#x60;transport_type&#x60; is the &#x60;TransportType&#x60; enum used on the &#x60;resource&#x60; variant.  | Value              | Meaning                                       | | ------------------ | --------------------------------------------- | | &#x60;STREAMABLE_HTTP&#x60;  | Streamable HTTP transport (default for MCP).  | | &#x60;SSE&#x60;              | Server-sent events transport.                 |  #### FileReference fields  | Field                    | Type     | Description                                                  | | ------------------------ | -------- | ------------------------------------------------------------ | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the code-execution-generated file.      | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                    | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created.     |  Cross-reference &#x60;file_id&#x60; against &#x60;code_execution_files&#x60; to retrieve full metadata including the &#x60;expired&#x60; flag before attempting a download.  #### PublicFileInfo fields  | Field                    | Type     | Description                                              | | ------------------------ | -------- | -------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the file.                           | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                | | &#x60;file_type&#x60;              | &#x60;String&#x60; | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created. | | &#x60;size_bytes&#x60;             | &#x60;Int&#x60;    | File size in bytes.                                      |  #### CodeExecutionFileMetadata fields  Each entry in the &#x60;code_execution_files&#x60; array contains:  | Field                    | Type      | Description                                                                                                                     | | ------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60;  | Unique identifier of the file.                                                                                                  | | &#x60;display_name&#x60;           | &#x60;String&#x60;  | Human-readable file name.                                                                                                       | | &#x60;file_type&#x60;              | &#x60;String&#x60;  | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                                                                                       | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when the file was created.                                                                        | | &#x60;expired&#x60;                | &#x60;Boolean&#x60; | When &#x60;true&#x60;, the underlying file is no longer retrievable from code-execution storage; UIs should disable download and preview. |  #### Loading answer payloads  Each &#x60;AnswerResponseItem&#x60; in the response contains an &#x60;answer_id&#x60; field. Pass this value as the &#x60;answer_identifier&#x60; parameter to &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) to retrieve the full answer payload (TML tokens, visualization metadata) for that item.  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;node_u_01\&quot;,       \&quot;timestamp_in_millis\&quot;: 1744000000000,       \&quot;user_prompt\&quot;: {         \&quot;message\&quot;: {           \&quot;message_id\&quot;: \&quot;msg_u_01\&quot;,           \&quot;content\&quot;: \&quot;Show me revenue by region as a chart.\&quot;         },         \&quot;attachments\&quot;: []       },       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;tool_call\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_01ABC\&quot;,           \&quot;tool_name\&quot;: \&quot;search_datasets\&quot;,           \&quot;step_title\&quot;: \&quot;Searching datasets\&quot;,           \&quot;arguments\&quot;: { \&quot;query\&quot;: \&quot;revenue\&quot; },           \&quot;timestamp_in_millis\&quot;: 1744000001000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;ans_01XYZ\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_02DEF\&quot;,           \&quot;tool_name\&quot;: \&quot;fetch_and_visualize\&quot;,           \&quot;step_title\&quot;: \&quot;Visualising\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000004000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;text\&quot;,           \&quot;content\&quot;: \&quot;Revenue is highest in APAC.\&quot;,           \&quot;content_type\&quot;: \&quot;TEXT_MARKDOWN\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000005000,           \&quot;is_thinking\&quot;: false,           \&quot;step_title\&quot;: null,           \&quot;file_reference\&quot;: {             \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;created_time_in_millis\&quot;: 1744027200000           }         }       ]     }   ],   \&quot;code_execution_files\&quot;: [     {       \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;file_type\&quot;: \&quot;csv\&quot;,       \&quot;created_time_in_millis\&quot;: 1744027200000,       \&quot;expired\&quot;: false     }   ] } &#x60;&#x60;&#x60;  #### Example: liveboard-started conversation  When a conversation is initiated from a saved liveboard visualization rather than a user query, the first turn is synthetic. &#x60;user_prompt&#x60; is &#x60;null&#x60;, and &#x60;response_items&#x60; contains a single &#x60;answer&#x60; item referencing the seed visualization.  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;ROOT_NODE\&quot;,       \&quot;timestamp_in_millis\&quot;: 1743999000000,       \&quot;user_prompt\&quot;: null,       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;lb_seed_01\&quot;,           \&quot;tool_call_id\&quot;: null,           \&quot;tool_name\&quot;: null,           \&quot;step_title\&quot;: null,           \&quot;timestamp_in_millis\&quot;: 1743999000000,           \&quot;is_thinking\&quot;: false         }       ]     }   ],   \&quot;code_execution_files\&quot;: [] } &#x60;&#x60;&#x60;  Subsequent turns follow the normal user-to-agent pattern.  #### Error responses  | Code | Description                                                                                                                 | | ---- | --------------------------------------------------------------------------------------------------------------------------- | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                        | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation exists with the given identifier for the authenticated user.                                    |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Messages with an internal &#x60;SYSTEM&#x60; source are always dropped from the response. &gt; - In-progress turns are still returned with an empty &#x60;response_items&#x60; array so clients can render the user message immediately. &gt; - Do not assume every &#x60;tool_call&#x60; has a paired &#x60;tool_result&#x60; or &#x60;answer&#x60; — an interrupted conversation can leave a dangling call. &gt; - Available from version 26.7.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to load. (required)
     * @return ConversationMessageResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ConversationMessageResponse getConversation(String conversationIdentifier) throws ApiException {
        ApiResponse<ConversationMessageResponse> localVarResp = getConversationWithHttpInfo(conversationIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Retrieves the full public-safe content of a saved agent conversation: ordered turns (user messages and agent response items) and sanitized code-execution file metadata. Internal graph or branch state, Azure file identifiers, and messages with a &#x60;SYSTEM&#x60; source are omitted. The full answer payload is not embedded; fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; and keep the turns they return; list conversations with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Retrieves the full public-safe content of a saved agent conversation. Returns ordered conversation messages — each carrying an optional user prompt (the user&#39;s message and any attachments) and the agent response items produced for that turn — plus sanitized metadata for any files generated by the code-execution tool.   Use this endpoint to render a persisted conversation in a UI, build an audit trail, or post-process a completed conversation. The full answer payload is not embedded — fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; _(path parameter)_: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;.  If the request is successful, the response contains two top-level fields:  | Field                  | Type                                        | Description                                                                                                                                          | | ---------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- | | &#x60;messages&#x60;             | &#x60;ConversationMessage[]&#x60;                     | Ordered oldest to newest. Empty array when the conversation has no messages.                                                                         | | &#x60;code_execution_files&#x60; | &#x60;CodeExecutionFileMetadata[]&#x60;               | List of sanitized file metadata entries (one per &#x60;file_id&#x60;). Covers all code-execution-generated files referenced anywhere in the conversation. Empty array when there are none. |  No other top-level fields are returned.  #### ConversationMessage fields  | Field                 | Type                         | Description                                                                                                    | | --------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------- | | &#x60;message_id&#x60;          | &#x60;String&#x60;                     | Stable identifier for the turn. For liveboard-started synthetic first turns, this is the root node identifier. | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;                       | Milliseconds since Unix epoch for the turn.                                                                    | | &#x60;user_prompt&#x60;         | &#x60;UserPrompt&#x60;                 | User-authored prompt that started the turn (message and attachments). &#x60;null&#x60; for liveboard-started synthetic first turns. | | &#x60;response_items&#x60;      | &#x60;ConversationResponseItem[]&#x60; | Agent-side output produced in response to this turn. Empty array for in-progress turns.                        |  #### UserPrompt fields  | Field         | Type                   | Description                                                                                          | | ------------- | ---------------------- | ---------------------------------------------------------------------------------------------------- | | &#x60;message&#x60;     | &#x60;UserMessage&#x60;          | User query that started the turn. &#x60;null&#x60; for liveboard-started synthetic first turns.                | | &#x60;attachments&#x60; | &#x60;UserAttachmentItem[]&#x60; | Files or connector resources attached to the user message. Empty array when there are no attachments. |  #### UserMessage fields  | Field        | Type     | Description                                   | | ------------ | -------- | --------------------------------------------- | | &#x60;message_id&#x60; | &#x60;String&#x60; | Unique identifier of the user-source message. | | &#x60;content&#x60;    | &#x60;String&#x60; | Text body of the user query.                  |  #### UserAttachmentItem fields  Discriminated by &#x60;type&#x60;. Only &#x60;\&quot;file\&quot;&#x60; or &#x60;\&quot;resource\&quot;&#x60; are valid values. Only the fields for the indicated variant are populated. See &#x60;ConversationResponseItem&#x60; below for the field definitions of the &#x60;file&#x60; and &#x60;resource&#x60; variants — &#x60;UserAttachmentItem&#x60; uses the same fields.  #### ConversationResponseItem fields  Every item carries a &#x60;type&#x60; discriminator and these shared fields:  | Field                 | Type      | Description                                                                                                                    | | --------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------ | | &#x60;type&#x60;                | &#x60;String&#x60;  | Discriminator. One of &#x60;\&quot;text\&quot;&#x60;, &#x60;\&quot;tool_call\&quot;&#x60;, &#x60;\&quot;tool_result\&quot;&#x60;, &#x60;\&quot;answer\&quot;&#x60;, &#x60;\&quot;file\&quot;&#x60;, &#x60;\&quot;resource\&quot;&#x60;, &#x60;\&quot;search_datasets\&quot;&#x60;.       | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when this item was produced.                                                                     | | &#x60;is_thinking&#x60;         | &#x60;Boolean&#x60; | &#x60;true&#x60; when the item represents internal agent reasoning rather than user-facing output. Consumers may hide or collapse these. | | &#x60;step_title&#x60;          | &#x60;String&#x60;  | Human-readable label for the agent step producing this item (e.g. &#x60;\&quot;Searching\&quot;&#x60;, &#x60;\&quot;Visualising\&quot;&#x60;).                             |  Variant-specific fields:  - **&#x60;text&#x60;** — agent text output: &#x60;content&#x60; (String), &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;file_reference&#x60; (FileReference). - **&#x60;tool_call&#x60;** — agent invoked a tool: &#x60;tool_call_id&#x60; (String), &#x60;tool_name&#x60; (String), &#x60;arguments&#x60; (JSON object). - **&#x60;tool_result&#x60;** — result returned from a tool invocation: &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;, &#x60;content&#x60;, &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;success&#x60; (Boolean). - **&#x60;answer&#x60;** — slim reference to a saved answer: &#x60;answer_id&#x60; (String), &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;. - **&#x60;file&#x60;** — uploaded or generated files: &#x60;files&#x60; (&#x60;PublicFileInfo[]&#x60;). - **&#x60;resource&#x60;** — MCP connector resource: &#x60;title&#x60;, &#x60;uri&#x60;, &#x60;name&#x60;, &#x60;mime_type&#x60;, &#x60;description&#x60;, &#x60;size&#x60; (Int), &#x60;connector_id&#x60;, &#x60;connector_name&#x60;, &#x60;connector_slug&#x60;, &#x60;transport_type&#x60; (&#x60;TransportType&#x60; enum). - **&#x60;search_datasets&#x60;** — dataset discovery result: &#x60;text&#x60; (String), &#x60;data_sources&#x60; (&#x60;DataSourceInfo[]&#x60;).  Clients should switch on &#x60;type&#x60; and ignore unknown variants for forward-compatibility.  #### content_type values  &#x60;content_type&#x60; is the &#x60;ContentMimeType&#x60; enum. The following values are defined:  | Value                       | Wire MIME                   | Meaning                                              | | --------------------------- | --------------------------- | ---------------------------------------------------- | | &#x60;TEXT_PLAIN&#x60;                | &#x60;text/plain&#x60;                | Plain text. Default for &#x60;tool_result&#x60;.               | | &#x60;TEXT_MARKDOWN&#x60;             | &#x60;text/markdown&#x60;             | Markdown. Default for &#x60;text&#x60;.                        | | &#x60;TEXT_X_MARKDOWN_WITH_CODE&#x60; | &#x60;text/x-markdown-with-code&#x60; | Markdown whose body starts with a fenced code block. | | &#x60;TEXT_HTML&#x60;                 | &#x60;text/html&#x60;                 | Raw HTML.                                            |  #### transport_type values  &#x60;transport_type&#x60; is the &#x60;TransportType&#x60; enum used on the &#x60;resource&#x60; variant.  | Value              | Meaning                                       | | ------------------ | --------------------------------------------- | | &#x60;STREAMABLE_HTTP&#x60;  | Streamable HTTP transport (default for MCP).  | | &#x60;SSE&#x60;              | Server-sent events transport.                 |  #### FileReference fields  | Field                    | Type     | Description                                                  | | ------------------------ | -------- | ------------------------------------------------------------ | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the code-execution-generated file.      | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                    | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created.     |  Cross-reference &#x60;file_id&#x60; against &#x60;code_execution_files&#x60; to retrieve full metadata including the &#x60;expired&#x60; flag before attempting a download.  #### PublicFileInfo fields  | Field                    | Type     | Description                                              | | ------------------------ | -------- | -------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the file.                           | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                | | &#x60;file_type&#x60;              | &#x60;String&#x60; | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created. | | &#x60;size_bytes&#x60;             | &#x60;Int&#x60;    | File size in bytes.                                      |  #### CodeExecutionFileMetadata fields  Each entry in the &#x60;code_execution_files&#x60; array contains:  | Field                    | Type      | Description                                                                                                                     | | ------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60;  | Unique identifier of the file.                                                                                                  | | &#x60;display_name&#x60;           | &#x60;String&#x60;  | Human-readable file name.                                                                                                       | | &#x60;file_type&#x60;              | &#x60;String&#x60;  | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                                                                                       | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when the file was created.                                                                        | | &#x60;expired&#x60;                | &#x60;Boolean&#x60; | When &#x60;true&#x60;, the underlying file is no longer retrievable from code-execution storage; UIs should disable download and preview. |  #### Loading answer payloads  Each &#x60;AnswerResponseItem&#x60; in the response contains an &#x60;answer_id&#x60; field. Pass this value as the &#x60;answer_identifier&#x60; parameter to &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) to retrieve the full answer payload (TML tokens, visualization metadata) for that item.  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;node_u_01\&quot;,       \&quot;timestamp_in_millis\&quot;: 1744000000000,       \&quot;user_prompt\&quot;: {         \&quot;message\&quot;: {           \&quot;message_id\&quot;: \&quot;msg_u_01\&quot;,           \&quot;content\&quot;: \&quot;Show me revenue by region as a chart.\&quot;         },         \&quot;attachments\&quot;: []       },       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;tool_call\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_01ABC\&quot;,           \&quot;tool_name\&quot;: \&quot;search_datasets\&quot;,           \&quot;step_title\&quot;: \&quot;Searching datasets\&quot;,           \&quot;arguments\&quot;: { \&quot;query\&quot;: \&quot;revenue\&quot; },           \&quot;timestamp_in_millis\&quot;: 1744000001000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;ans_01XYZ\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_02DEF\&quot;,           \&quot;tool_name\&quot;: \&quot;fetch_and_visualize\&quot;,           \&quot;step_title\&quot;: \&quot;Visualising\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000004000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;text\&quot;,           \&quot;content\&quot;: \&quot;Revenue is highest in APAC.\&quot;,           \&quot;content_type\&quot;: \&quot;TEXT_MARKDOWN\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000005000,           \&quot;is_thinking\&quot;: false,           \&quot;step_title\&quot;: null,           \&quot;file_reference\&quot;: {             \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;created_time_in_millis\&quot;: 1744027200000           }         }       ]     }   ],   \&quot;code_execution_files\&quot;: [     {       \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;file_type\&quot;: \&quot;csv\&quot;,       \&quot;created_time_in_millis\&quot;: 1744027200000,       \&quot;expired\&quot;: false     }   ] } &#x60;&#x60;&#x60;  #### Example: liveboard-started conversation  When a conversation is initiated from a saved liveboard visualization rather than a user query, the first turn is synthetic. &#x60;user_prompt&#x60; is &#x60;null&#x60;, and &#x60;response_items&#x60; contains a single &#x60;answer&#x60; item referencing the seed visualization.  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;ROOT_NODE\&quot;,       \&quot;timestamp_in_millis\&quot;: 1743999000000,       \&quot;user_prompt\&quot;: null,       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;lb_seed_01\&quot;,           \&quot;tool_call_id\&quot;: null,           \&quot;tool_name\&quot;: null,           \&quot;step_title\&quot;: null,           \&quot;timestamp_in_millis\&quot;: 1743999000000,           \&quot;is_thinking\&quot;: false         }       ]     }   ],   \&quot;code_execution_files\&quot;: [] } &#x60;&#x60;&#x60;  Subsequent turns follow the normal user-to-agent pattern.  #### Error responses  | Code | Description                                                                                                                 | | ---- | --------------------------------------------------------------------------------------------------------------------------- | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                        | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation exists with the given identifier for the authenticated user.                                    |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Messages with an internal &#x60;SYSTEM&#x60; source are always dropped from the response. &gt; - In-progress turns are still returned with an empty &#x60;response_items&#x60; array so clients can render the user message immediately. &gt; - Do not assume every &#x60;tool_call&#x60; has a paired &#x60;tool_result&#x60; or &#x60;answer&#x60; — an interrupted conversation can leave a dangling call. &gt; - Available from version 26.7.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to load. (required)
     * @return ApiResponse&lt;ConversationMessageResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<ConversationMessageResponse> getConversationWithHttpInfo(String conversationIdentifier) throws ApiException {
        okhttp3.Call localVarCall = getConversationValidateBeforeCall(conversationIdentifier, null);
        Type localVarReturnType = new TypeToken<ConversationMessageResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Retrieves the full public-safe content of a saved agent conversation: ordered turns (user messages and agent response items) and sanitized code-execution file metadata. Internal graph or branch state, Azure file identifiers, and messages with a &#x60;SYSTEM&#x60; source are omitted. The full answer payload is not embedded; fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60; and keep the turns they return; list conversations with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Retrieves the full public-safe content of a saved agent conversation. Returns ordered conversation messages — each carrying an optional user prompt (the user&#39;s message and any attachments) and the agent response items produced for that turn — plus sanitized metadata for any files generated by the code-execution tool.   Use this endpoint to render a persisted conversation in a UI, build an audit trail, or post-process a completed conversation. The full answer payload is not embedded — fetch it separately via &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) using the &#x60;answer_id&#x60; on each &#x60;answer&#x60; response item.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; _(path parameter)_: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60;.  If the request is successful, the response contains two top-level fields:  | Field                  | Type                                        | Description                                                                                                                                          | | ---------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- | | &#x60;messages&#x60;             | &#x60;ConversationMessage[]&#x60;                     | Ordered oldest to newest. Empty array when the conversation has no messages.                                                                         | | &#x60;code_execution_files&#x60; | &#x60;CodeExecutionFileMetadata[]&#x60;               | List of sanitized file metadata entries (one per &#x60;file_id&#x60;). Covers all code-execution-generated files referenced anywhere in the conversation. Empty array when there are none. |  No other top-level fields are returned.  #### ConversationMessage fields  | Field                 | Type                         | Description                                                                                                    | | --------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------- | | &#x60;message_id&#x60;          | &#x60;String&#x60;                     | Stable identifier for the turn. For liveboard-started synthetic first turns, this is the root node identifier. | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;                       | Milliseconds since Unix epoch for the turn.                                                                    | | &#x60;user_prompt&#x60;         | &#x60;UserPrompt&#x60;                 | User-authored prompt that started the turn (message and attachments). &#x60;null&#x60; for liveboard-started synthetic first turns. | | &#x60;response_items&#x60;      | &#x60;ConversationResponseItem[]&#x60; | Agent-side output produced in response to this turn. Empty array for in-progress turns.                        |  #### UserPrompt fields  | Field         | Type                   | Description                                                                                          | | ------------- | ---------------------- | ---------------------------------------------------------------------------------------------------- | | &#x60;message&#x60;     | &#x60;UserMessage&#x60;          | User query that started the turn. &#x60;null&#x60; for liveboard-started synthetic first turns.                | | &#x60;attachments&#x60; | &#x60;UserAttachmentItem[]&#x60; | Files or connector resources attached to the user message. Empty array when there are no attachments. |  #### UserMessage fields  | Field        | Type     | Description                                   | | ------------ | -------- | --------------------------------------------- | | &#x60;message_id&#x60; | &#x60;String&#x60; | Unique identifier of the user-source message. | | &#x60;content&#x60;    | &#x60;String&#x60; | Text body of the user query.                  |  #### UserAttachmentItem fields  Discriminated by &#x60;type&#x60;. Only &#x60;\&quot;file\&quot;&#x60; or &#x60;\&quot;resource\&quot;&#x60; are valid values. Only the fields for the indicated variant are populated. See &#x60;ConversationResponseItem&#x60; below for the field definitions of the &#x60;file&#x60; and &#x60;resource&#x60; variants — &#x60;UserAttachmentItem&#x60; uses the same fields.  #### ConversationResponseItem fields  Every item carries a &#x60;type&#x60; discriminator and these shared fields:  | Field                 | Type      | Description                                                                                                                    | | --------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------ | | &#x60;type&#x60;                | &#x60;String&#x60;  | Discriminator. One of &#x60;\&quot;text\&quot;&#x60;, &#x60;\&quot;tool_call\&quot;&#x60;, &#x60;\&quot;tool_result\&quot;&#x60;, &#x60;\&quot;answer\&quot;&#x60;, &#x60;\&quot;file\&quot;&#x60;, &#x60;\&quot;resource\&quot;&#x60;, &#x60;\&quot;search_datasets\&quot;&#x60;.       | | &#x60;timestamp_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when this item was produced.                                                                     | | &#x60;is_thinking&#x60;         | &#x60;Boolean&#x60; | &#x60;true&#x60; when the item represents internal agent reasoning rather than user-facing output. Consumers may hide or collapse these. | | &#x60;step_title&#x60;          | &#x60;String&#x60;  | Human-readable label for the agent step producing this item (e.g. &#x60;\&quot;Searching\&quot;&#x60;, &#x60;\&quot;Visualising\&quot;&#x60;).                             |  Variant-specific fields:  - **&#x60;text&#x60;** — agent text output: &#x60;content&#x60; (String), &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;file_reference&#x60; (FileReference). - **&#x60;tool_call&#x60;** — agent invoked a tool: &#x60;tool_call_id&#x60; (String), &#x60;tool_name&#x60; (String), &#x60;arguments&#x60; (JSON object). - **&#x60;tool_result&#x60;** — result returned from a tool invocation: &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;, &#x60;content&#x60;, &#x60;content_type&#x60; (&#x60;ContentMimeType&#x60; enum), &#x60;success&#x60; (Boolean). - **&#x60;answer&#x60;** — slim reference to a saved answer: &#x60;answer_id&#x60; (String), &#x60;tool_call_id&#x60;, &#x60;tool_name&#x60;. - **&#x60;file&#x60;** — uploaded or generated files: &#x60;files&#x60; (&#x60;PublicFileInfo[]&#x60;). - **&#x60;resource&#x60;** — MCP connector resource: &#x60;title&#x60;, &#x60;uri&#x60;, &#x60;name&#x60;, &#x60;mime_type&#x60;, &#x60;description&#x60;, &#x60;size&#x60; (Int), &#x60;connector_id&#x60;, &#x60;connector_name&#x60;, &#x60;connector_slug&#x60;, &#x60;transport_type&#x60; (&#x60;TransportType&#x60; enum). - **&#x60;search_datasets&#x60;** — dataset discovery result: &#x60;text&#x60; (String), &#x60;data_sources&#x60; (&#x60;DataSourceInfo[]&#x60;).  Clients should switch on &#x60;type&#x60; and ignore unknown variants for forward-compatibility.  #### content_type values  &#x60;content_type&#x60; is the &#x60;ContentMimeType&#x60; enum. The following values are defined:  | Value                       | Wire MIME                   | Meaning                                              | | --------------------------- | --------------------------- | ---------------------------------------------------- | | &#x60;TEXT_PLAIN&#x60;                | &#x60;text/plain&#x60;                | Plain text. Default for &#x60;tool_result&#x60;.               | | &#x60;TEXT_MARKDOWN&#x60;             | &#x60;text/markdown&#x60;             | Markdown. Default for &#x60;text&#x60;.                        | | &#x60;TEXT_X_MARKDOWN_WITH_CODE&#x60; | &#x60;text/x-markdown-with-code&#x60; | Markdown whose body starts with a fenced code block. | | &#x60;TEXT_HTML&#x60;                 | &#x60;text/html&#x60;                 | Raw HTML.                                            |  #### transport_type values  &#x60;transport_type&#x60; is the &#x60;TransportType&#x60; enum used on the &#x60;resource&#x60; variant.  | Value              | Meaning                                       | | ------------------ | --------------------------------------------- | | &#x60;STREAMABLE_HTTP&#x60;  | Streamable HTTP transport (default for MCP).  | | &#x60;SSE&#x60;              | Server-sent events transport.                 |  #### FileReference fields  | Field                    | Type     | Description                                                  | | ------------------------ | -------- | ------------------------------------------------------------ | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the code-execution-generated file.      | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                    | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created.     |  Cross-reference &#x60;file_id&#x60; against &#x60;code_execution_files&#x60; to retrieve full metadata including the &#x60;expired&#x60; flag before attempting a download.  #### PublicFileInfo fields  | Field                    | Type     | Description                                              | | ------------------------ | -------- | -------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60; | Unique identifier of the file.                           | | &#x60;display_name&#x60;           | &#x60;String&#x60; | Human-readable file name.                                | | &#x60;file_type&#x60;              | &#x60;String&#x60; | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;   | Milliseconds since Unix epoch when the file was created. | | &#x60;size_bytes&#x60;             | &#x60;Int&#x60;    | File size in bytes.                                      |  #### CodeExecutionFileMetadata fields  Each entry in the &#x60;code_execution_files&#x60; array contains:  | Field                    | Type      | Description                                                                                                                     | | ------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------- | | &#x60;file_id&#x60;                | &#x60;String&#x60;  | Unique identifier of the file.                                                                                                  | | &#x60;display_name&#x60;           | &#x60;String&#x60;  | Human-readable file name.                                                                                                       | | &#x60;file_type&#x60;              | &#x60;String&#x60;  | File type such as &#x60;csv&#x60;, &#x60;pdf&#x60;, or &#x60;png&#x60;.                                                                                       | | &#x60;created_time_in_millis&#x60; | &#x60;Long&#x60;    | Milliseconds since Unix epoch when the file was created.                                                                        | | &#x60;expired&#x60;                | &#x60;Boolean&#x60; | When &#x60;true&#x60;, the underlying file is no longer retrievable from code-execution storage; UIs should disable download and preview. |  #### Loading answer payloads  Each &#x60;AnswerResponseItem&#x60; in the response contains an &#x60;answer_id&#x60; field. Pass this value as the &#x60;answer_identifier&#x60; parameter to &#x60;loadAnswer&#x60; (also deprecated from 26.12.0.cl) to retrieve the full answer payload (TML tokens, visualization metadata) for that item.  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;node_u_01\&quot;,       \&quot;timestamp_in_millis\&quot;: 1744000000000,       \&quot;user_prompt\&quot;: {         \&quot;message\&quot;: {           \&quot;message_id\&quot;: \&quot;msg_u_01\&quot;,           \&quot;content\&quot;: \&quot;Show me revenue by region as a chart.\&quot;         },         \&quot;attachments\&quot;: []       },       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;tool_call\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_01ABC\&quot;,           \&quot;tool_name\&quot;: \&quot;search_datasets\&quot;,           \&quot;step_title\&quot;: \&quot;Searching datasets\&quot;,           \&quot;arguments\&quot;: { \&quot;query\&quot;: \&quot;revenue\&quot; },           \&quot;timestamp_in_millis\&quot;: 1744000001000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;ans_01XYZ\&quot;,           \&quot;tool_call_id\&quot;: \&quot;toolu_02DEF\&quot;,           \&quot;tool_name\&quot;: \&quot;fetch_and_visualize\&quot;,           \&quot;step_title\&quot;: \&quot;Visualising\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000004000,           \&quot;is_thinking\&quot;: false         },         {           \&quot;type\&quot;: \&quot;text\&quot;,           \&quot;content\&quot;: \&quot;Revenue is highest in APAC.\&quot;,           \&quot;content_type\&quot;: \&quot;TEXT_MARKDOWN\&quot;,           \&quot;timestamp_in_millis\&quot;: 1744000005000,           \&quot;is_thinking\&quot;: false,           \&quot;step_title\&quot;: null,           \&quot;file_reference\&quot;: {             \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,             \&quot;created_time_in_millis\&quot;: 1744027200000           }         }       ]     }   ],   \&quot;code_execution_files\&quot;: [     {       \&quot;file_id\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;display_name\&quot;: \&quot;revenue_by_region.csv\&quot;,       \&quot;file_type\&quot;: \&quot;csv\&quot;,       \&quot;created_time_in_millis\&quot;: 1744027200000,       \&quot;expired\&quot;: false     }   ] } &#x60;&#x60;&#x60;  #### Example: liveboard-started conversation  When a conversation is initiated from a saved liveboard visualization rather than a user query, the first turn is synthetic. &#x60;user_prompt&#x60; is &#x60;null&#x60;, and &#x60;response_items&#x60; contains a single &#x60;answer&#x60; item referencing the seed visualization.  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     {       \&quot;message_id\&quot;: \&quot;ROOT_NODE\&quot;,       \&quot;timestamp_in_millis\&quot;: 1743999000000,       \&quot;user_prompt\&quot;: null,       \&quot;response_items\&quot;: [         {           \&quot;type\&quot;: \&quot;answer\&quot;,           \&quot;answer_id\&quot;: \&quot;lb_seed_01\&quot;,           \&quot;tool_call_id\&quot;: null,           \&quot;tool_name\&quot;: null,           \&quot;step_title\&quot;: null,           \&quot;timestamp_in_millis\&quot;: 1743999000000,           \&quot;is_thinking\&quot;: false         }       ]     }   ],   \&quot;code_execution_files\&quot;: [] } &#x60;&#x60;&#x60;  Subsequent turns follow the normal user-to-agent pattern.  #### Error responses  | Code | Description                                                                                                                 | | ---- | --------------------------------------------------------------------------------------------------------------------------- | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                        | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation exists with the given identifier for the authenticated user.                                    |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Messages with an internal &#x60;SYSTEM&#x60; source are always dropped from the response. &gt; - In-progress turns are still returned with an empty &#x60;response_items&#x60; array so clients can render the user message immediately. &gt; - Do not assume every &#x60;tool_call&#x60; has a paired &#x60;tool_result&#x60; or &#x60;answer&#x60; — an interrupted conversation can leave a dangling call. &gt; - Available from version 26.7.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to load. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getConversationAsync(String conversationIdentifier, final ApiCallback<ConversationMessageResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getConversationValidateBeforeCall(conversationIdentifier, _callback);
        Type localVarReturnType = new TypeToken<ConversationMessageResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getConversationList
     * @param limit Maximum number of conversations to return. Used for pagination. (optional, default to 30)
     * @param offset Number of conversations to skip before returning results. Used for pagination. (optional, default to 0)
     * @param skipEmpty When true, excludes conversations with no messages. Defaults to true. (optional, default to true)
     * @param spotterExperienceVersion Version of the Spotter experience whose conversations to list. Each version lists only the conversations created on it. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getConversationListCall(Integer limit, Integer offset, Boolean skipEmpty, String spotterExperienceVersion, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (limit != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("limit", limit));
        }

        if (offset != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("offset", offset));
        }

        if (skipEmpty != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("skip_empty", skipEmpty));
        }

        if (spotterExperienceVersion != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("spotter_experience_version", spotterExperienceVersion));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getConversationListValidateBeforeCall(Integer limit, Integer offset, Boolean skipEmpty, String spotterExperienceVersion, final ApiCallback _callback) throws ApiException {
        return getConversationListCall(limit, offset, skipEmpty, spotterExperienceVersion, _callback);

    }

    /**
     * 
     *  Retrieves the list of saved agent conversations for the currently authenticated user. Only conversations created with &#x60;enable_save_chat: true&#x60; are returned.    Version: 26.7.0.cl or later   Retrieves a paginated list of saved agent conversations for the currently authenticated user. Only conversations that were created with &#x60;enable_save_chat: true&#x60; in &#x60;createAgentConversation&#x60; are returned.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  Each version lists only its own conversations.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request includes:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version whose conversations to list. A request that omits it lists &#x60;V1&#x60; conversations, the default, so pass &#x60;V2&#x60; to list conversations created on that version. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;.  and supports the following optional query parameters:  - &#x60;limit&#x60;: maximum number of conversations to return. Use this together with &#x60;offset&#x60; for pagination. - &#x60;offset&#x60;: number of conversations to skip before returning results. Defaults to &#x60;0&#x60;. - &#x60;skip_empty&#x60;: when &#x60;true&#x60; (default), conversations with no messages are excluded from the results. Set to &#x60;false&#x60; to include empty conversations. Applies to &#x60;V1&#x60; only; &#x60;V2&#x60; always excludes conversations with no messages.  If the request is successful, the response includes a &#x60;conversations&#x60; array. Each entry contains:  - &#x60;conversation_identifier&#x60;: the unique ID of the conversation, used as input to &#x60;sendAgentConversationMessage&#x60;, &#x60;updateConversation&#x60;, &#x60;deleteConversation&#x60;, &#x60;stopConversation&#x60;, and &#x60;loadAnswer&#x60; (deprecated from 26.12.0.cl) - &#x60;conversation_title&#x60;: the display name of the conversation - &#x60;created_at&#x60;: ISO 8601 timestamp of when the conversation was created - &#x60;updated_at&#x60;: ISO 8601 timestamp of the most recent update to the conversation - &#x60;data_source_identifiers&#x60;: list of unique IDs of the data sources associated with the conversation - &#x60;data_source_names&#x60;: array of &#x60;{ id, name }&#x60; objects for the data sources associated with the conversation - &#x60;is_pinned&#x60;: whether the current user has pinned this conversation. Pinned conversations are surfaced first in the list. Available from version 26.10.0.cl. - &#x60;analyst_id&#x60;: unique identifier of the Spotter Analyst the conversation is associated with, or &#x60;null&#x60; when the conversation is not associated with an analyst. Available from version 26.10.0.cl.  #### Pagination  Use &#x60;limit&#x60; and &#x60;offset&#x60; to page through large result sets:  &#x60;&#x60;&#x60; GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;0   → first page GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;20  → second page &#x60;&#x60;&#x60;  #### Pagination and &#x60;has_more&#x60;  The response includes a &#x60;has_more: Boolean&#x60; field. When &#x60;true&#x60;, there are additional conversations beyond the current page — increment &#x60;offset&#x60; by &#x60;limit&#x60; to fetch the next page. When &#x60;has_more&#x60; is &#x60;false&#x60;, the current page is the last. Note that &#x60;total_count&#x60; is not returned; use &#x60;has_more&#x60; to drive paging controls.  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;conversations\&quot;: [     {       \&quot;conversation_identifier\&quot;: \&quot;abc123\&quot;,       \&quot;conversation_title\&quot;: \&quot;Sales by Region Q1\&quot;,       \&quot;created_at\&quot;: \&quot;2026-03-01T10:00:00Z\&quot;,       \&quot;updated_at\&quot;: \&quot;2026-03-05T14:23:00Z\&quot;,       \&quot;data_source_identifiers\&quot;: [\&quot;ds-001\&quot;],       \&quot;data_source_names\&quot;: [{ \&quot;id\&quot;: \&quot;ds-001\&quot;, \&quot;name\&quot;: \&quot;Retail Sales\&quot; }],       \&quot;is_pinned\&quot;: true     }   ],   \&quot;has_more\&quot;: false } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege. |  &gt; ###### Note: &gt; &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; appear in this list. On &#x60;V1&#x60;, conversations created with &#x60;enable_save_chat: false&#x60; (the default) are not persisted and cannot be retrieved. On &#x60;V2&#x60;, they are kept out of this list but can still be continued and deleted by their identifier. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param limit Maximum number of conversations to return. Used for pagination. (optional, default to 30)
     * @param offset Number of conversations to skip before returning results. Used for pagination. (optional, default to 0)
     * @param skipEmpty When true, excludes conversations with no messages. Defaults to true. (optional, default to true)
     * @param spotterExperienceVersion Version of the Spotter experience whose conversations to list. Each version lists only the conversations created on it. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @return AgentConversationHistoryResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AgentConversationHistoryResponse getConversationList(Integer limit, Integer offset, Boolean skipEmpty, String spotterExperienceVersion) throws ApiException {
        ApiResponse<AgentConversationHistoryResponse> localVarResp = getConversationListWithHttpInfo(limit, offset, skipEmpty, spotterExperienceVersion);
        return localVarResp.getData();
    }

    /**
     * 
     *  Retrieves the list of saved agent conversations for the currently authenticated user. Only conversations created with &#x60;enable_save_chat: true&#x60; are returned.    Version: 26.7.0.cl or later   Retrieves a paginated list of saved agent conversations for the currently authenticated user. Only conversations that were created with &#x60;enable_save_chat: true&#x60; in &#x60;createAgentConversation&#x60; are returned.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  Each version lists only its own conversations.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request includes:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version whose conversations to list. A request that omits it lists &#x60;V1&#x60; conversations, the default, so pass &#x60;V2&#x60; to list conversations created on that version. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;.  and supports the following optional query parameters:  - &#x60;limit&#x60;: maximum number of conversations to return. Use this together with &#x60;offset&#x60; for pagination. - &#x60;offset&#x60;: number of conversations to skip before returning results. Defaults to &#x60;0&#x60;. - &#x60;skip_empty&#x60;: when &#x60;true&#x60; (default), conversations with no messages are excluded from the results. Set to &#x60;false&#x60; to include empty conversations. Applies to &#x60;V1&#x60; only; &#x60;V2&#x60; always excludes conversations with no messages.  If the request is successful, the response includes a &#x60;conversations&#x60; array. Each entry contains:  - &#x60;conversation_identifier&#x60;: the unique ID of the conversation, used as input to &#x60;sendAgentConversationMessage&#x60;, &#x60;updateConversation&#x60;, &#x60;deleteConversation&#x60;, &#x60;stopConversation&#x60;, and &#x60;loadAnswer&#x60; (deprecated from 26.12.0.cl) - &#x60;conversation_title&#x60;: the display name of the conversation - &#x60;created_at&#x60;: ISO 8601 timestamp of when the conversation was created - &#x60;updated_at&#x60;: ISO 8601 timestamp of the most recent update to the conversation - &#x60;data_source_identifiers&#x60;: list of unique IDs of the data sources associated with the conversation - &#x60;data_source_names&#x60;: array of &#x60;{ id, name }&#x60; objects for the data sources associated with the conversation - &#x60;is_pinned&#x60;: whether the current user has pinned this conversation. Pinned conversations are surfaced first in the list. Available from version 26.10.0.cl. - &#x60;analyst_id&#x60;: unique identifier of the Spotter Analyst the conversation is associated with, or &#x60;null&#x60; when the conversation is not associated with an analyst. Available from version 26.10.0.cl.  #### Pagination  Use &#x60;limit&#x60; and &#x60;offset&#x60; to page through large result sets:  &#x60;&#x60;&#x60; GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;0   → first page GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;20  → second page &#x60;&#x60;&#x60;  #### Pagination and &#x60;has_more&#x60;  The response includes a &#x60;has_more: Boolean&#x60; field. When &#x60;true&#x60;, there are additional conversations beyond the current page — increment &#x60;offset&#x60; by &#x60;limit&#x60; to fetch the next page. When &#x60;has_more&#x60; is &#x60;false&#x60;, the current page is the last. Note that &#x60;total_count&#x60; is not returned; use &#x60;has_more&#x60; to drive paging controls.  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;conversations\&quot;: [     {       \&quot;conversation_identifier\&quot;: \&quot;abc123\&quot;,       \&quot;conversation_title\&quot;: \&quot;Sales by Region Q1\&quot;,       \&quot;created_at\&quot;: \&quot;2026-03-01T10:00:00Z\&quot;,       \&quot;updated_at\&quot;: \&quot;2026-03-05T14:23:00Z\&quot;,       \&quot;data_source_identifiers\&quot;: [\&quot;ds-001\&quot;],       \&quot;data_source_names\&quot;: [{ \&quot;id\&quot;: \&quot;ds-001\&quot;, \&quot;name\&quot;: \&quot;Retail Sales\&quot; }],       \&quot;is_pinned\&quot;: true     }   ],   \&quot;has_more\&quot;: false } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege. |  &gt; ###### Note: &gt; &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; appear in this list. On &#x60;V1&#x60;, conversations created with &#x60;enable_save_chat: false&#x60; (the default) are not persisted and cannot be retrieved. On &#x60;V2&#x60;, they are kept out of this list but can still be continued and deleted by their identifier. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param limit Maximum number of conversations to return. Used for pagination. (optional, default to 30)
     * @param offset Number of conversations to skip before returning results. Used for pagination. (optional, default to 0)
     * @param skipEmpty When true, excludes conversations with no messages. Defaults to true. (optional, default to true)
     * @param spotterExperienceVersion Version of the Spotter experience whose conversations to list. Each version lists only the conversations created on it. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @return ApiResponse&lt;AgentConversationHistoryResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AgentConversationHistoryResponse> getConversationListWithHttpInfo(Integer limit, Integer offset, Boolean skipEmpty, String spotterExperienceVersion) throws ApiException {
        okhttp3.Call localVarCall = getConversationListValidateBeforeCall(limit, offset, skipEmpty, spotterExperienceVersion, null);
        Type localVarReturnType = new TypeToken<AgentConversationHistoryResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Retrieves the list of saved agent conversations for the currently authenticated user. Only conversations created with &#x60;enable_save_chat: true&#x60; are returned.    Version: 26.7.0.cl or later   Retrieves a paginated list of saved agent conversations for the currently authenticated user. Only conversations that were created with &#x60;enable_save_chat: true&#x60; in &#x60;createAgentConversation&#x60; are returned.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* is a query parameter that selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  Each version lists only its own conversations.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request includes:  - &#x60;spotter_experience_version&#x60; *(query parameter; required for &#x60;V2&#x60;)*: the version whose conversations to list. A request that omits it lists &#x60;V1&#x60; conversations, the default, so pass &#x60;V2&#x60; to list conversations created on that version. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;.  and supports the following optional query parameters:  - &#x60;limit&#x60;: maximum number of conversations to return. Use this together with &#x60;offset&#x60; for pagination. - &#x60;offset&#x60;: number of conversations to skip before returning results. Defaults to &#x60;0&#x60;. - &#x60;skip_empty&#x60;: when &#x60;true&#x60; (default), conversations with no messages are excluded from the results. Set to &#x60;false&#x60; to include empty conversations. Applies to &#x60;V1&#x60; only; &#x60;V2&#x60; always excludes conversations with no messages.  If the request is successful, the response includes a &#x60;conversations&#x60; array. Each entry contains:  - &#x60;conversation_identifier&#x60;: the unique ID of the conversation, used as input to &#x60;sendAgentConversationMessage&#x60;, &#x60;updateConversation&#x60;, &#x60;deleteConversation&#x60;, &#x60;stopConversation&#x60;, and &#x60;loadAnswer&#x60; (deprecated from 26.12.0.cl) - &#x60;conversation_title&#x60;: the display name of the conversation - &#x60;created_at&#x60;: ISO 8601 timestamp of when the conversation was created - &#x60;updated_at&#x60;: ISO 8601 timestamp of the most recent update to the conversation - &#x60;data_source_identifiers&#x60;: list of unique IDs of the data sources associated with the conversation - &#x60;data_source_names&#x60;: array of &#x60;{ id, name }&#x60; objects for the data sources associated with the conversation - &#x60;is_pinned&#x60;: whether the current user has pinned this conversation. Pinned conversations are surfaced first in the list. Available from version 26.10.0.cl. - &#x60;analyst_id&#x60;: unique identifier of the Spotter Analyst the conversation is associated with, or &#x60;null&#x60; when the conversation is not associated with an analyst. Available from version 26.10.0.cl.  #### Pagination  Use &#x60;limit&#x60; and &#x60;offset&#x60; to page through large result sets:  &#x60;&#x60;&#x60; GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;0   → first page GET /api/rest/2.0/ai/agent/conversations?limit&#x3D;20&amp;offset&#x3D;20  → second page &#x60;&#x60;&#x60;  #### Pagination and &#x60;has_more&#x60;  The response includes a &#x60;has_more: Boolean&#x60; field. When &#x60;true&#x60;, there are additional conversations beyond the current page — increment &#x60;offset&#x60; by &#x60;limit&#x60; to fetch the next page. When &#x60;has_more&#x60; is &#x60;false&#x60;, the current page is the last. Note that &#x60;total_count&#x60; is not returned; use &#x60;has_more&#x60; to drive paging controls.  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;conversations\&quot;: [     {       \&quot;conversation_identifier\&quot;: \&quot;abc123\&quot;,       \&quot;conversation_title\&quot;: \&quot;Sales by Region Q1\&quot;,       \&quot;created_at\&quot;: \&quot;2026-03-01T10:00:00Z\&quot;,       \&quot;updated_at\&quot;: \&quot;2026-03-05T14:23:00Z\&quot;,       \&quot;data_source_identifiers\&quot;: [\&quot;ds-001\&quot;],       \&quot;data_source_names\&quot;: [{ \&quot;id\&quot;: \&quot;ds-001\&quot;, \&quot;name\&quot;: \&quot;Retail Sales\&quot; }],       \&quot;is_pinned\&quot;: true     }   ],   \&quot;has_more\&quot;: false } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege. |  &gt; ###### Note: &gt; &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; appear in this list. On &#x60;V1&#x60;, conversations created with &#x60;enable_save_chat: false&#x60; (the default) are not persisted and cannot be retrieved. On &#x60;V2&#x60;, they are kept out of this list but can still be continued and deleted by their identifier. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param limit Maximum number of conversations to return. Used for pagination. (optional, default to 30)
     * @param offset Number of conversations to skip before returning results. Used for pagination. (optional, default to 0)
     * @param skipEmpty When true, excludes conversations with no messages. Defaults to true. (optional, default to true)
     * @param spotterExperienceVersion Version of the Spotter experience whose conversations to list. Each version lists only the conversations created on it. - &#x60;V1&#x60; (default): the Spotter conversation API available before   26.12.0.cl. Used when the parameter is omitted. - &#x60;V2&#x60;: the new Spotter experience, the same one behind the Liveboard side   panel (New); new Spotter capabilities ship here. Requires a cluster admin   to set Spotter 3 Liveboard experience to Liveboard side panel (New);   otherwise the request returns a 400.    Version: 26.12.0.cl or later  (optional, default to V1)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getConversationListAsync(Integer limit, Integer offset, Boolean skipEmpty, String spotterExperienceVersion, final ApiCallback<AgentConversationHistoryResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getConversationListValidateBeforeCall(limit, offset, skipEmpty, spotterExperienceVersion, _callback);
        Type localVarReturnType = new TypeToken<AgentConversationHistoryResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getDataSourceSuggestions
     * @param getDataSourceSuggestionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getDataSourceSuggestionsCall(GetDataSourceSuggestionsRequest getDataSourceSuggestionsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = getDataSourceSuggestionsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/data-source-suggestions";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call getDataSourceSuggestionsValidateBeforeCall(GetDataSourceSuggestionsRequest getDataSourceSuggestionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'getDataSourceSuggestionsRequest' is set
        if (getDataSourceSuggestionsRequest == null) {
            throw new ApiException("Missing the required parameter 'getDataSourceSuggestionsRequest' when calling getDataSourceSuggestions(Async)");
        }

        return getDataSourceSuggestionsCall(getDataSourceSuggestionsRequest, _callback);

    }

    /**
     * 
     *  Version: 10.15.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter selects the data source within the conversation.  Suggests the most relevant data sources for a given natural language query, ranked by confidence with LLM-generated reasoning.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the underlying metadata entities referenced in the response.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to find relevant data sources for  If the request is successful, the API returns a ranked list of suggested data sources, each containing: - &#x60;confidence&#x60;: a float score indicating the model&#39;s confidence in the relevance of the suggestion - &#x60;details&#x60;: metadata about the data source   - &#x60;data_source_identifier&#x60;: the unique ID of the data source   - &#x60;data_source_name&#x60;: the display name of the data source   - &#x60;description&#x60;: a description of the data source - &#x60;reasoning&#x60;: LLM-generated rationale explaining why the data source was recommended  #### Error responses  | Code | Description                                                                                                                                | |------|--------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                       | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the underlying metadata entities. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before it is made Generally Available. &gt; * This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param getDataSourceSuggestionsRequest  (required)
     * @return EurekaDataSourceSuggestionResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public EurekaDataSourceSuggestionResponse getDataSourceSuggestions(GetDataSourceSuggestionsRequest getDataSourceSuggestionsRequest) throws ApiException {
        ApiResponse<EurekaDataSourceSuggestionResponse> localVarResp = getDataSourceSuggestionsWithHttpInfo(getDataSourceSuggestionsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.15.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter selects the data source within the conversation.  Suggests the most relevant data sources for a given natural language query, ranked by confidence with LLM-generated reasoning.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the underlying metadata entities referenced in the response.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to find relevant data sources for  If the request is successful, the API returns a ranked list of suggested data sources, each containing: - &#x60;confidence&#x60;: a float score indicating the model&#39;s confidence in the relevance of the suggestion - &#x60;details&#x60;: metadata about the data source   - &#x60;data_source_identifier&#x60;: the unique ID of the data source   - &#x60;data_source_name&#x60;: the display name of the data source   - &#x60;description&#x60;: a description of the data source - &#x60;reasoning&#x60;: LLM-generated rationale explaining why the data source was recommended  #### Error responses  | Code | Description                                                                                                                                | |------|--------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                       | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the underlying metadata entities. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before it is made Generally Available. &gt; * This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param getDataSourceSuggestionsRequest  (required)
     * @return ApiResponse&lt;EurekaDataSourceSuggestionResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<EurekaDataSourceSuggestionResponse> getDataSourceSuggestionsWithHttpInfo(GetDataSourceSuggestionsRequest getDataSourceSuggestionsRequest) throws ApiException {
        okhttp3.Call localVarCall = getDataSourceSuggestionsValidateBeforeCall(getDataSourceSuggestionsRequest, null);
        Type localVarReturnType = new TypeToken<EurekaDataSourceSuggestionResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.15.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter selects the data source within the conversation.  Suggests the most relevant data sources for a given natural language query, ranked by confidence with LLM-generated reasoning.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the underlying metadata entities referenced in the response.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to find relevant data sources for  If the request is successful, the API returns a ranked list of suggested data sources, each containing: - &#x60;confidence&#x60;: a float score indicating the model&#39;s confidence in the relevance of the suggestion - &#x60;details&#x60;: metadata about the data source   - &#x60;data_source_identifier&#x60;: the unique ID of the data source   - &#x60;data_source_name&#x60;: the display name of the data source   - &#x60;description&#x60;: a description of the data source - &#x60;reasoning&#x60;: LLM-generated rationale explaining why the data source was recommended  #### Error responses  | Code | Description                                                                                                                                | |------|--------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                       | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the underlying metadata entities. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before it is made Generally Available. &gt; * This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param getDataSourceSuggestionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getDataSourceSuggestionsAsync(GetDataSourceSuggestionsRequest getDataSourceSuggestionsRequest, final ApiCallback<EurekaDataSourceSuggestionResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getDataSourceSuggestionsValidateBeforeCall(getDataSourceSuggestionsRequest, _callback);
        Type localVarReturnType = new TypeToken<EurekaDataSourceSuggestionResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getNLInstructions
     * @param getNLInstructionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getNLInstructionsCall(GetNLInstructionsRequest getNLInstructionsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = getNLInstructionsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/instructions/get";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getNLInstructionsValidateBeforeCall(GetNLInstructionsRequest getNLInstructionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'getNLInstructionsRequest' is set
        if (getNLInstructionsRequest == null) {
            throw new ApiException("Missing the required parameter 'getNLInstructionsRequest' when calling getNLInstructions(Async)");
        }

        return getNLInstructionsCall(getNLInstructionsRequest, _callback);

    }

    /**
     * 
     *  Version: 10.15.0.cl or later   Retrieves the data model instructions configured for a specific data model. These instructions guide the AI system in understanding data context and generating more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, at least view access on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  The request must include:  - &#x60;data_source_identifier&#x60;: the unique ID of the data model to retrieve instructions for  If the request is successful, the API returns:  - &#x60;nl_instructions_info&#x60;: an array of instruction objects, each containing:   - &#x60;instructions&#x60;: the configured text instructions for AI processing   - &#x60;scope&#x60;: the scope of the instruction — currently only &#x60;GLOBAL&#x60; is supported  #### Instructions scope  - **GLOBAL**: Instructions that apply globally across the system on the given data-model (currently only global instructions are supported)  #### Error responses  | Code | Description                                                                                                                                                                                        | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view access on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs at least view access on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Use this API to review currently configured instructions before modifying them with &#x60;setNLInstructions&#x60;.      
     * @param getNLInstructionsRequest  (required)
     * @return EurekaGetNLInstructionsResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public EurekaGetNLInstructionsResponse getNLInstructions(GetNLInstructionsRequest getNLInstructionsRequest) throws ApiException {
        ApiResponse<EurekaGetNLInstructionsResponse> localVarResp = getNLInstructionsWithHttpInfo(getNLInstructionsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.15.0.cl or later   Retrieves the data model instructions configured for a specific data model. These instructions guide the AI system in understanding data context and generating more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, at least view access on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  The request must include:  - &#x60;data_source_identifier&#x60;: the unique ID of the data model to retrieve instructions for  If the request is successful, the API returns:  - &#x60;nl_instructions_info&#x60;: an array of instruction objects, each containing:   - &#x60;instructions&#x60;: the configured text instructions for AI processing   - &#x60;scope&#x60;: the scope of the instruction — currently only &#x60;GLOBAL&#x60; is supported  #### Instructions scope  - **GLOBAL**: Instructions that apply globally across the system on the given data-model (currently only global instructions are supported)  #### Error responses  | Code | Description                                                                                                                                                                                        | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view access on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs at least view access on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Use this API to review currently configured instructions before modifying them with &#x60;setNLInstructions&#x60;.      
     * @param getNLInstructionsRequest  (required)
     * @return ApiResponse&lt;EurekaGetNLInstructionsResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<EurekaGetNLInstructionsResponse> getNLInstructionsWithHttpInfo(GetNLInstructionsRequest getNLInstructionsRequest) throws ApiException {
        okhttp3.Call localVarCall = getNLInstructionsValidateBeforeCall(getNLInstructionsRequest, null);
        Type localVarReturnType = new TypeToken<EurekaGetNLInstructionsResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.15.0.cl or later   Retrieves the data model instructions configured for a specific data model. These instructions guide the AI system in understanding data context and generating more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, at least view access on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  The request must include:  - &#x60;data_source_identifier&#x60;: the unique ID of the data model to retrieve instructions for  If the request is successful, the API returns:  - &#x60;nl_instructions_info&#x60;: an array of instruction objects, each containing:   - &#x60;instructions&#x60;: the configured text instructions for AI processing   - &#x60;scope&#x60;: the scope of the instruction — currently only &#x60;GLOBAL&#x60; is supported  #### Instructions scope  - **GLOBAL**: Instructions that apply globally across the system on the given data-model (currently only global instructions are supported)  #### Error responses  | Code | Description                                                                                                                                                                                        | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks view access on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs at least view access on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Use this API to review currently configured instructions before modifying them with &#x60;setNLInstructions&#x60;.      
     * @param getNLInstructionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getNLInstructionsAsync(GetNLInstructionsRequest getNLInstructionsRequest, final ApiCallback<EurekaGetNLInstructionsResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getNLInstructionsValidateBeforeCall(getNLInstructionsRequest, _callback);
        Type localVarReturnType = new TypeToken<EurekaGetNLInstructionsResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getRelevantQuestions
     * @param getRelevantQuestionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getRelevantQuestionsCall(GetRelevantQuestionsRequest getRelevantQuestionsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = getRelevantQuestionsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/relevant-questions/";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call getRelevantQuestionsValidateBeforeCall(GetRelevantQuestionsRequest getRelevantQuestionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'getRelevantQuestionsRequest' is set
        if (getRelevantQuestionsRequest == null) {
            throw new ApiException("Missing the required parameter 'getRelevantQuestionsRequest' when calling getRelevantQuestions(Async)");
        }

        return getRelevantQuestionsCall(getRelevantQuestionsRequest, _callback);

    }

    /**
     * 
     *  Version: 10.13.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter decomposes the question within the conversation.  Breaks down a natural language query into a series of smaller analytical sub-questions, each mapped to a relevant data source.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the referenced metadata objects.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to decompose into analytical sub-questions - &#x60;metadata_context&#x60;: at least one of the following context identifiers to guide question generation:   - &#x60;conversation_identifier&#x60; — an existing conversation session ID   - &#x60;answer_identifiers&#x60; — a list of Answer GUIDs   - &#x60;liveboard_identifiers&#x60; — a list of Liveboard GUIDs   - &#x60;data_source_identifiers&#x60; — a list of data source GUIDs  Optional parameters for refining the output: - &#x60;ai_context&#x60;: additional context to improve response quality   - &#x60;content&#x60; — supplementary text or CSV data as string input   - &#x60;instructions&#x60; — custom text instructions for the AI system - &#x60;limit_relevant_questions&#x60;: maximum number of questions to return (default: &#x60;5&#x60;) - &#x60;bypass_cache&#x60;: if &#x60;true&#x60;, forces fresh computation instead of returning cached results  If the request is successful, the API returns a list of relevant analytical questions, each containing: - &#x60;query&#x60;: the generated sub-question - &#x60;data_source_identifier&#x60;: the unique ID of the data source the question targets - &#x60;data_source_name&#x60;: the display name of the corresponding data source  #### Error responses  | Code | Description                                                                                                                           | |------|---------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                  | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view access to the referenced metadata objects. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param getRelevantQuestionsRequest  (required)
     * @return EurekaGetRelevantQuestionsResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public EurekaGetRelevantQuestionsResponse getRelevantQuestions(GetRelevantQuestionsRequest getRelevantQuestionsRequest) throws ApiException {
        ApiResponse<EurekaGetRelevantQuestionsResponse> localVarResp = getRelevantQuestionsWithHttpInfo(getRelevantQuestionsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.13.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter decomposes the question within the conversation.  Breaks down a natural language query into a series of smaller analytical sub-questions, each mapped to a relevant data source.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the referenced metadata objects.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to decompose into analytical sub-questions - &#x60;metadata_context&#x60;: at least one of the following context identifiers to guide question generation:   - &#x60;conversation_identifier&#x60; — an existing conversation session ID   - &#x60;answer_identifiers&#x60; — a list of Answer GUIDs   - &#x60;liveboard_identifiers&#x60; — a list of Liveboard GUIDs   - &#x60;data_source_identifiers&#x60; — a list of data source GUIDs  Optional parameters for refining the output: - &#x60;ai_context&#x60;: additional context to improve response quality   - &#x60;content&#x60; — supplementary text or CSV data as string input   - &#x60;instructions&#x60; — custom text instructions for the AI system - &#x60;limit_relevant_questions&#x60;: maximum number of questions to return (default: &#x60;5&#x60;) - &#x60;bypass_cache&#x60;: if &#x60;true&#x60;, forces fresh computation instead of returning cached results  If the request is successful, the API returns a list of relevant analytical questions, each containing: - &#x60;query&#x60;: the generated sub-question - &#x60;data_source_identifier&#x60;: the unique ID of the data source the question targets - &#x60;data_source_name&#x60;: the display name of the corresponding data source  #### Error responses  | Code | Description                                                                                                                           | |------|---------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                  | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view access to the referenced metadata objects. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param getRelevantQuestionsRequest  (required)
     * @return ApiResponse&lt;EurekaGetRelevantQuestionsResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<EurekaGetRelevantQuestionsResponse> getRelevantQuestionsWithHttpInfo(GetRelevantQuestionsRequest getRelevantQuestionsRequest) throws ApiException {
        okhttp3.Call localVarCall = getRelevantQuestionsValidateBeforeCall(getRelevantQuestionsRequest, null);
        Type localVarReturnType = new TypeToken<EurekaGetRelevantQuestionsResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.13.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead. Spotter decomposes the question within the conversation.  Breaks down a natural language query into a series of smaller analytical sub-questions, each mapped to a relevant data source.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view-level access to the referenced metadata objects.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: the natural language question to decompose into analytical sub-questions - &#x60;metadata_context&#x60;: at least one of the following context identifiers to guide question generation:   - &#x60;conversation_identifier&#x60; — an existing conversation session ID   - &#x60;answer_identifiers&#x60; — a list of Answer GUIDs   - &#x60;liveboard_identifiers&#x60; — a list of Liveboard GUIDs   - &#x60;data_source_identifiers&#x60; — a list of data source GUIDs  Optional parameters for refining the output: - &#x60;ai_context&#x60;: additional context to improve response quality   - &#x60;content&#x60; — supplementary text or CSV data as string input   - &#x60;instructions&#x60; — custom text instructions for the AI system - &#x60;limit_relevant_questions&#x60;: maximum number of questions to return (default: &#x60;5&#x60;) - &#x60;bypass_cache&#x60;: if &#x60;true&#x60;, forces fresh computation instead of returning cached results  If the request is successful, the API returns a list of relevant analytical questions, each containing: - &#x60;query&#x60;: the generated sub-question - &#x60;data_source_identifier&#x60;: the unique ID of the data source the question targets - &#x60;data_source_name&#x60;: the display name of the corresponding data source  #### Error responses  | Code | Description                                                                                                                           | |------|---------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                  | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view access to the referenced metadata objects. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param getRelevantQuestionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getRelevantQuestionsAsync(GetRelevantQuestionsRequest getRelevantQuestionsRequest, final ApiCallback<EurekaGetRelevantQuestionsResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getRelevantQuestionsValidateBeforeCall(getRelevantQuestionsRequest, _callback);
        Type localVarReturnType = new TypeToken<EurekaGetRelevantQuestionsResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getShareInfo
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getShareInfoCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/get-share-info"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call getShareInfoValidateBeforeCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling getShareInfo(Async)");
        }

        return getShareInfoCall(conversationIdentifier, _callback);

    }

    /**
     * 
     *  Returns the current share state for a conversation the caller owns: whether the shared view is outdated relative to the latest conversation content, and the list of principals that currently have access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @return ConversationShareStatusResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ConversationShareStatusResponse getShareInfo(String conversationIdentifier) throws ApiException {
        ApiResponse<ConversationShareStatusResponse> localVarResp = getShareInfoWithHttpInfo(conversationIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Returns the current share state for a conversation the caller owns: whether the shared view is outdated relative to the latest conversation content, and the list of principals that currently have access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @return ApiResponse&lt;ConversationShareStatusResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<ConversationShareStatusResponse> getShareInfoWithHttpInfo(String conversationIdentifier) throws ApiException {
        okhttp3.Call localVarCall = getShareInfoValidateBeforeCall(conversationIdentifier, null);
        Type localVarReturnType = new TypeToken<ConversationShareStatusResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Returns the current share state for a conversation the caller owns: whether the shared view is outdated relative to the latest conversation content, and the list of principals that currently have access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getShareInfoAsync(String conversationIdentifier, final ApiCallback<ConversationShareStatusResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getShareInfoValidateBeforeCall(conversationIdentifier, _callback);
        Type localVarReturnType = new TypeToken<ConversationShareStatusResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getSharedContent
     * @param conversationIdentifier Unique identifier of the source conversation. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getSharedContentCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/get-shared-content"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call getSharedContentValidateBeforeCall(String conversationIdentifier, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling getSharedContent(Async)");
        }

        return getSharedContentCall(conversationIdentifier, _callback);

    }

    /**
     * 
     *  Returns the full read-only view of a shared conversation, including ordered messages and data source metadata. Accessible by the conversation owner and any principal (user or group) that has been granted access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the source conversation. (required)
     * @return SharedConversationResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public SharedConversationResponse getSharedContent(String conversationIdentifier) throws ApiException {
        ApiResponse<SharedConversationResponse> localVarResp = getSharedContentWithHttpInfo(conversationIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Returns the full read-only view of a shared conversation, including ordered messages and data source metadata. Accessible by the conversation owner and any principal (user or group) that has been granted access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the source conversation. (required)
     * @return ApiResponse&lt;SharedConversationResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<SharedConversationResponse> getSharedContentWithHttpInfo(String conversationIdentifier) throws ApiException {
        okhttp3.Call localVarCall = getSharedContentValidateBeforeCall(conversationIdentifier, null);
        Type localVarReturnType = new TypeToken<SharedConversationResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Returns the full read-only view of a shared conversation, including ordered messages and data source metadata. Accessible by the conversation owner and any principal (user or group) that has been granted access. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the source conversation. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call getSharedContentAsync(String conversationIdentifier, final ApiCallback<SharedConversationResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getSharedContentValidateBeforeCall(conversationIdentifier, _callback);
        Type localVarReturnType = new TypeToken<SharedConversationResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getUsageDataForUser
     * @param userIdentifier GUID of the user whose usage to retrieve. Defaults to the authenticated user. Passing another user&#39;s GUID requires &#x60;ADMINISTRATION&#x60; privilege. (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getUsageDataForUserCall(String userIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/usage-data/user";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (userIdentifier != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("user_identifier", userIdentifier));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getUsageDataForUserValidateBeforeCall(String userIdentifier, final ApiCallback _callback) throws ApiException {
        return getUsageDataForUserCall(userIdentifier, _callback);

    }

    /**
     * 
     *  Retrieves a user&#39;s combined Spotter usage position: every pool the user draws from, with usage, warning limits, and limits summed across them. Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves a user&#39;s combined Spotter usage: every usage pool the user draws from, with usage, warning limits, and limits summed across them. Use this API to show users how many Spotter questions they have left, or to check whether a user is blocked by a usage limit.  Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege; &#x60;CAN_MANAGE_SPOTTER&#x60; is not sufficient.  #### Usage guidelines  - Omit &#x60;user_identifier&#x60; to retrieve the usage of the authenticated user. - Pass &#x60;user_identifier&#x60; with a user GUID to retrieve that user&#39;s usage.  A user draws from every pool that meters them: their own pool, the pools of the user groups they belong to (including inherited groups), or their Org&#39;s pool, depending on the scope the cluster meters at. The totals in the response are sums over those pools. For example, a user in two groups with limits of 100 and 50 has a &#x60;total_limit&#x60; of 150.  If the request is successful, the response contains &#x60;summary&#x60;:  - &#x60;pools&#x60;: the individual pools the user draws from. - &#x60;total_usage&#x60;, &#x60;total_warning_limit&#x60;, and &#x60;total_limit&#x60;: sums across the pools. - &#x60;total_remaining&#x60;: questions the user can still ask. Absent when &#x60;has_unlimited_pool&#x60; is &#x60;true&#x60;. - &#x60;is_at_warning&#x60;: &#x60;true&#x60; when usage has reached the combined warning limit. - &#x60;is_at_limit&#x60;: &#x60;true&#x60; when usage has reached the combined limit and further Spotter questions are blocked. - &#x60;has_unlimited_pool&#x60;: &#x60;true&#x60; when any of the user&#39;s pools has no limit, which makes the user unlimited.  A user who draws from no pool is not metered: &#x60;pools&#x60; is empty and &#x60;is_at_limit&#x60; is &#x60;false&#x60;.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller requested another user&#39;s usage without &#x60;ADMINISTRATION&#x60; privilege.      
     * @param userIdentifier GUID of the user whose usage to retrieve. Defaults to the authenticated user. Passing another user&#39;s GUID requires &#x60;ADMINISTRATION&#x60; privilege. (optional)
     * @return UsageDataForUserResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public UsageDataForUserResponse getUsageDataForUser(String userIdentifier) throws ApiException {
        ApiResponse<UsageDataForUserResponse> localVarResp = getUsageDataForUserWithHttpInfo(userIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Retrieves a user&#39;s combined Spotter usage position: every pool the user draws from, with usage, warning limits, and limits summed across them. Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves a user&#39;s combined Spotter usage: every usage pool the user draws from, with usage, warning limits, and limits summed across them. Use this API to show users how many Spotter questions they have left, or to check whether a user is blocked by a usage limit.  Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege; &#x60;CAN_MANAGE_SPOTTER&#x60; is not sufficient.  #### Usage guidelines  - Omit &#x60;user_identifier&#x60; to retrieve the usage of the authenticated user. - Pass &#x60;user_identifier&#x60; with a user GUID to retrieve that user&#39;s usage.  A user draws from every pool that meters them: their own pool, the pools of the user groups they belong to (including inherited groups), or their Org&#39;s pool, depending on the scope the cluster meters at. The totals in the response are sums over those pools. For example, a user in two groups with limits of 100 and 50 has a &#x60;total_limit&#x60; of 150.  If the request is successful, the response contains &#x60;summary&#x60;:  - &#x60;pools&#x60;: the individual pools the user draws from. - &#x60;total_usage&#x60;, &#x60;total_warning_limit&#x60;, and &#x60;total_limit&#x60;: sums across the pools. - &#x60;total_remaining&#x60;: questions the user can still ask. Absent when &#x60;has_unlimited_pool&#x60; is &#x60;true&#x60;. - &#x60;is_at_warning&#x60;: &#x60;true&#x60; when usage has reached the combined warning limit. - &#x60;is_at_limit&#x60;: &#x60;true&#x60; when usage has reached the combined limit and further Spotter questions are blocked. - &#x60;has_unlimited_pool&#x60;: &#x60;true&#x60; when any of the user&#39;s pools has no limit, which makes the user unlimited.  A user who draws from no pool is not metered: &#x60;pools&#x60; is empty and &#x60;is_at_limit&#x60; is &#x60;false&#x60;.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller requested another user&#39;s usage without &#x60;ADMINISTRATION&#x60; privilege.      
     * @param userIdentifier GUID of the user whose usage to retrieve. Defaults to the authenticated user. Passing another user&#39;s GUID requires &#x60;ADMINISTRATION&#x60; privilege. (optional)
     * @return ApiResponse&lt;UsageDataForUserResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<UsageDataForUserResponse> getUsageDataForUserWithHttpInfo(String userIdentifier) throws ApiException {
        okhttp3.Call localVarCall = getUsageDataForUserValidateBeforeCall(userIdentifier, null);
        Type localVarReturnType = new TypeToken<UsageDataForUserResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Retrieves a user&#39;s combined Spotter usage position: every pool the user draws from, with usage, warning limits, and limits summed across them. Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves a user&#39;s combined Spotter usage: every usage pool the user draws from, with usage, warning limits, and limits summed across them. Use this API to show users how many Spotter questions they have left, or to check whether a user is blocked by a usage limit.  Any user can retrieve their own usage. Retrieving another user&#39;s usage requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege; &#x60;CAN_MANAGE_SPOTTER&#x60; is not sufficient.  #### Usage guidelines  - Omit &#x60;user_identifier&#x60; to retrieve the usage of the authenticated user. - Pass &#x60;user_identifier&#x60; with a user GUID to retrieve that user&#39;s usage.  A user draws from every pool that meters them: their own pool, the pools of the user groups they belong to (including inherited groups), or their Org&#39;s pool, depending on the scope the cluster meters at. The totals in the response are sums over those pools. For example, a user in two groups with limits of 100 and 50 has a &#x60;total_limit&#x60; of 150.  If the request is successful, the response contains &#x60;summary&#x60;:  - &#x60;pools&#x60;: the individual pools the user draws from. - &#x60;total_usage&#x60;, &#x60;total_warning_limit&#x60;, and &#x60;total_limit&#x60;: sums across the pools. - &#x60;total_remaining&#x60;: questions the user can still ask. Absent when &#x60;has_unlimited_pool&#x60; is &#x60;true&#x60;. - &#x60;is_at_warning&#x60;: &#x60;true&#x60; when usage has reached the combined warning limit. - &#x60;is_at_limit&#x60;: &#x60;true&#x60; when usage has reached the combined limit and further Spotter questions are blocked. - &#x60;has_unlimited_pool&#x60;: &#x60;true&#x60; when any of the user&#39;s pools has no limit, which makes the user unlimited.  A user who draws from no pool is not metered: &#x60;pools&#x60; is empty and &#x60;is_at_limit&#x60; is &#x60;false&#x60;.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller requested another user&#39;s usage without &#x60;ADMINISTRATION&#x60; privilege.      
     * @param userIdentifier GUID of the user whose usage to retrieve. Defaults to the authenticated user. Passing another user&#39;s GUID requires &#x60;ADMINISTRATION&#x60; privilege. (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getUsageDataForUserAsync(String userIdentifier, final ApiCallback<UsageDataForUserResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getUsageDataForUserValidateBeforeCall(userIdentifier, _callback);
        Type localVarReturnType = new TypeToken<UsageDataForUserResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for importMemory
     * @param importMemoryRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call importMemoryCall(ImportMemoryRequest importMemoryRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = importMemoryRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/memory/import";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call importMemoryValidateBeforeCall(ImportMemoryRequest importMemoryRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'importMemoryRequest' is set
        if (importMemoryRequest == null) {
            throw new ApiException("Missing the required parameter 'importMemoryRequest' when calling importMemory(Async)");
        }

        return importMemoryCall(importMemoryRequest, _callback);

    }

    /**
     * 
     *  Imports memory entries (rules, recipes, and always-apply rules) from a YAML payload, typically a payload produced by &#x60;exportMemory&#x60; and edited locally. The imported entries replace the existing memory for the data-models referenced in the payload. &#x60;dry_run&#x60; is required. Pass &#x60;true&#x60; first to validate the payload and review the preview counts and any row-level failures without making changes, then re-run with &#x60;dry_run &#x3D; false&#x60; to apply the import. An import is not applied if any row fails validation. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;importOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to import data-model memories using a given yaml file. This yaml file can be obtained from the export memory API in source env and can be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To import memory, the request must include: - &#x60;content&#x60;: The full serialized memory payload to import (YAML). Typically the &#x60;content&#x60; value returned by the &#x60;exportMemory&#x60; API, edited locally and re-submitted. The payload itself identifies which data-models the memory applies to, so no separate identifier list is required. - &#x60;dry_run&#x60;: Required. When &#x60;true&#x60;, validate the payload and return preview counts without writing anything; when &#x60;false&#x60;, apply the import. Always run with &#x60;dry_run &#x3D; true&#x60; first, then re-run with &#x60;dry_run &#x3D; false&#x60; once you are satisfied with the preview.  The import replaces the existing global memories on the data-models referenced in the payload with the entries supplied in the payload.  The API returns a response object with: - &#x60;status&#x60;: The terminal status of the import (&#x60;SUCCESS&#x60;, &#x60;VALIDATION_FAILED&#x60;, or &#x60;FAILED&#x60;). - &#x60;summary&#x60;: Per &#x60;(memory_type, source)&#x60; counts. In a dry run the &#x60;deleted_record_count&#x60;/&#x60;inserted_record_count&#x60; are previews; in a real import they are actuals. On &#x60;VALIDATION_FAILED&#x60;, &#x60;summary&#x60; is &#x60;null&#x60; when validation fails before any item is processed (e.g. an unresolved or inaccessible data-model source) and an empty list otherwise — treat both as \&quot;no counts available\&quot;. - &#x60;validation_failures&#x60;: Per-item validation failures, each with &#x60;line_number&#x60;, &#x60;reason&#x60;, &#x60;field_name&#x60;, and &#x60;message&#x60; for click-to-locate and inline highlighting. - &#x60;diagnostics&#x60;: Groups of diagnostic messages, each with a &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60;, &#x60;ROLLED_BACK&#x60;, or &#x60;UNKNOWN&#x60;) and a &#x60;messages&#x60; list. This is the single channel for both non-fatal warnings (under &#x60;WARNING&#x60;, e.g. when some older memory entries could not be fully cleaned up) and fatal causes (e.g. the failure reason under &#x60;FAILURE&#x60;, or a &#x60;ROLLED_BACK&#x60; group when new entries were undone). - &#x60;operation_id&#x60;: A server-generated identifier for this import operation; include it when contacting support to help correlate server-side logs. Populated once the server registers the import operation; &#x60;null&#x60; when the request fails earlier (e.g. while parsing the payload or resolving its data-model sources).  #### File format  The payload is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items. Each item is self-contained: a &#x60;type&#x60;, a typed &#x60;content&#x60; block, a &#x60;datamodel_sources&#x60; list, and optional &#x60;tags&#x60;. Typically you don&#39;t hand-author this file — you obtain it from &#x60;exportMemory&#x60;, edit it, and submit it back through &#x60;importMemory&#x60;.  &#x60;&#x60;&#x60;yaml memories: - type: RULE   content:     rule_definition: \&quot;Always filter revenue to closed-won deals.\&quot;   datamodel_sources:   - guid: 11111111-1111-1111-1111-111111111111     obj_id: sales_data_model   tags:   - finance - type: RULE   content:     rule_definition: \&quot;Exclude internal test accounts from all results.\&quot;   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;top accounts by revenue\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;monthly new customer count\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: ALWAYS_APPLY_RULES   content:     rules:     - \&quot;Never show internal test accounts.\&quot;     - \&quot;Round currency to whole dollars.\&quot;   datamodel_sources:   - guid: 22222222-2222-2222-2222-222222222222 &#x60;&#x60;&#x60;  A file can contain multiple &#x60;RULE&#x60; and multiple &#x60;RECIPE&#x60; items for a data-model, but at most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model.  ##### Memory item fields  | Field | Required | Type | Description | |-------|----------|------|-------------| | &#x60;type&#x60; | Yes | String enum | One of &#x60;RULE&#x60;, &#x60;RECIPE&#x60;, or &#x60;ALWAYS_APPLY_RULES&#x60;. | | &#x60;content&#x60; | Yes | Mapping | Type-specific content block (see below). | | &#x60;datamodel_sources&#x60; | Yes | Non-empty list | The data-model(s) the memory attaches to. | | &#x60;tags&#x60; | No | List of strings | Free-form labels. |  ##### Memory types and content  | &#x60;type&#x60; | Content fields | Notes | |--------|----------------|-------| | &#x60;RULE&#x60; | &#x60;rule_definition&#x60; — required, non-empty string | A single semantic rule. | | &#x60;RECIPE&#x60; | &#x60;recipe&#x60; and &#x60;user_query&#x60; — both required, non-empty strings | &#x60;recipe&#x60; is an opaque serialized blob; &#x60;user_query&#x60; is the natural-language query it answers. | | &#x60;ALWAYS_APPLY_RULES&#x60; | &#x60;rules&#x60; — required, non-empty list of non-empty strings | Data-model-wide always-apply rules. At most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model. |  ##### Identifying data-models (&#x60;datamodel_sources&#x60;)  Each item must list at least one source. Each entry identifies a data-model by at least one of: - &#x60;guid&#x60; — the data-model GUID. - &#x60;obj_id&#x60; — a stable object ID, resolved to a GUID server-side.  If both are supplied, &#x60;obj_id&#x60; takes precedence and &#x60;guid&#x60; is ignored entirely; &#x60;guid&#x60; takes effect only when &#x60;obj_id&#x60; is absent. Exported files populate &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  &gt; ⚠️ **Cross-environment import:** When &#x60;obj_id&#x60; is present it is &gt; authoritative — the accompanying &#x60;guid&#x60; is **not** used as a fallback. &gt; If an &#x60;obj_id&#x60; does not exist in the target environment, that item &gt; fails with &#x60;UNRESOLVED_SOURCE&#x60;. Remove or correct stale &#x60;obj_id&#x60; &gt; values before importing across environments.  #### Validations reference  The payload is fully validated before anything is written. This applies to &#x60;dry_run &#x3D; true&#x60; and &#x60;dry_run &#x3D; false&#x60; alike: if any item fails validation, the entire import is rejected — no partial writes — and all failures are returned together so you can fix them in one pass.  ##### Limits  Default limits (may be adjusted in future if the need arises):  | Limit | Default | |-------|---------| | Uploaded file size | 10 MiB | | Total memory items | 10,000 | | &#x60;rule_definition&#x60; length | 1,000 characters | | &#x60;user_query&#x60; length | 1,000 characters | | &#x60;recipe&#x60; length | 2,000 characters | | &#x60;rules&#x60; combined length (&#x60;ALWAYS_APPLY_RULES&#x60;) | 2,000 characters | | Tags per item | 10 | | Characters per tag | 50 |  The &#x60;rules&#x60; limit in &#x60;ALWAYS_APPLY_RULES&#x60; is a combined budget across all entries in the list, not per entry.  ##### Structural rules  - The document must be a mapping with a &#x60;memories&#x60; key whose value is a list. - Unknown keys — at the top level, within an item, or under &#x60;content&#x60; — are rejected. - Each item&#39;s &#x60;type&#x60; must be one of the three supported values, and &#x60;content&#x60; must match that type&#39;s shape. - Null, empty-string, or wrong-typed values in a required field are treated as missing. - Non-string or empty &#x60;tags&#x60; entries are dropped silently; certain tags reserved for internal use are stripped automatically before the item is stored.  ##### Cross-item rules  - A data-model referenced by more than one &#x60;ALWAYS_APPLY_RULES&#x60; item is rejected — combine them into a single item&#39;s &#x60;rules&#x60; list.  ##### Failure reasons  Each entry in &#x60;validation_failures&#x60; carries one of:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | YAML structure is invalid or unsupported. | | &#x60;VALIDATION&#x60; | A required field is missing/empty, a count exceeds a limit, or a GUID is malformed. | | &#x60;CHAR_LIMIT&#x60; | A content field or tag exceeds its size limit. | | &#x60;UNRESOLVED_SOURCE&#x60; | A &#x60;guid&#x60; or &#x60;obj_id&#x60; could not be resolved to an existing data-model. | | &#x60;ACCESS_DENIED&#x60; | The caller lacks sufficient access on the referenced data-model. |  #### Dry run  &#x60;dry_run&#x60; is required and has no default, so the import is always a deliberate two-step flow:  1. **First, call with &#x60;dry_run &#x3D; true&#x60;.** This validates the payload and previews what would happen — the counts in &#x60;summary&#x60; and any &#x60;validation_failures&#x60; — without writing anything. 2. **Then, after reviewing a clean preview, call again with &#x60;dry_run &#x3D; false&#x60;** (same &#x60;content&#x60;). This applies the import. It refuses to write when any item fails validation, so fix the reported &#x60;validation_failures&#x60; and resubmit.  &gt; ###### Important: &gt; Never call &#x60;dry_run &#x3D; false&#x60; without first inspecting a &#x60;dry_run &#x3D; true&#x60; preview. A real import deletes and replaces existing global memories on the referenced data-models.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                        | | 403  | Forbidden — the authenticated user does not have the necessary Spotter permissions, or the bearer token does not correspond to the data-model&#39;s org. Per-data-model access failures do not use this code — they surface as &#x60;ACCESS_DENIED&#x60; validation failures with HTTP &#x60;200&#x60; (see Logical failures below). |  #### Logical failures  Validation and write failures are not returned in the error envelope. The call returns &#x60;200&#x60; with a terminal &#x60;status&#x60; of &#x60;VALIDATION_FAILED&#x60; or &#x60;FAILED&#x60;, and the details live in &#x60;validation_failures&#x60; / &#x60;diagnostics&#x60;:  - **VALIDATION_FAILED** — one or more items failed schema/semantic validation; nothing was written. Inspect &#x60;validation_failures&#x60;, fix the items, and resubmit. - **FAILED** — the import did not complete. Inspect &#x60;diagnostics&#x60;: a &#x60;ROLLED_BACK&#x60; group means writing the new entries failed and any entries written before the failure were undone (existing memory is intact, no destructive change), while a &#x60;FAILURE&#x60; group carries another non-validation cause.  Sample &#x60;VALIDATION_FAILED&#x60; responses (HTTP 200):  **Invalid data-model (unresolved source):**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;UNRESOLVED_SOURCE\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0].guid\&quot;,             \&quot;message\&quot;: \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Inaccessible data-models:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;\&quot;         },         {             \&quot;line_number\&quot;: 8,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Memory import validation failed with 2 error(s): Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;; Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Character-limit validations:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: [],     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 3,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.rule_definition\&quot;,             \&quot;message\&quot;: \&quot;content.rule_definition is 1073 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.user_query\&quot;,             \&quot;message\&quot;: \&quot;content.user_query is 1150 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.recipe\&quot;,             \&quot;message\&quot;: \&quot;content.recipe is 3574 characters; max allowed is 2000\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Validation failures present; fix them and re-run to see the DRY_RUN preview.\&quot;             ]         }     ],     \&quot;operation_id\&quot;: \&quot;66666666-6666-6666-6666-666666666666\&quot; } &#x60;&#x60;&#x60;  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;importOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importMemoryRequest  (required)
     * @return ImportMemoryResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ImportMemoryResponse importMemory(ImportMemoryRequest importMemoryRequest) throws ApiException {
        ApiResponse<ImportMemoryResponse> localVarResp = importMemoryWithHttpInfo(importMemoryRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Imports memory entries (rules, recipes, and always-apply rules) from a YAML payload, typically a payload produced by &#x60;exportMemory&#x60; and edited locally. The imported entries replace the existing memory for the data-models referenced in the payload. &#x60;dry_run&#x60; is required. Pass &#x60;true&#x60; first to validate the payload and review the preview counts and any row-level failures without making changes, then re-run with &#x60;dry_run &#x3D; false&#x60; to apply the import. An import is not applied if any row fails validation. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;importOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to import data-model memories using a given yaml file. This yaml file can be obtained from the export memory API in source env and can be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To import memory, the request must include: - &#x60;content&#x60;: The full serialized memory payload to import (YAML). Typically the &#x60;content&#x60; value returned by the &#x60;exportMemory&#x60; API, edited locally and re-submitted. The payload itself identifies which data-models the memory applies to, so no separate identifier list is required. - &#x60;dry_run&#x60;: Required. When &#x60;true&#x60;, validate the payload and return preview counts without writing anything; when &#x60;false&#x60;, apply the import. Always run with &#x60;dry_run &#x3D; true&#x60; first, then re-run with &#x60;dry_run &#x3D; false&#x60; once you are satisfied with the preview.  The import replaces the existing global memories on the data-models referenced in the payload with the entries supplied in the payload.  The API returns a response object with: - &#x60;status&#x60;: The terminal status of the import (&#x60;SUCCESS&#x60;, &#x60;VALIDATION_FAILED&#x60;, or &#x60;FAILED&#x60;). - &#x60;summary&#x60;: Per &#x60;(memory_type, source)&#x60; counts. In a dry run the &#x60;deleted_record_count&#x60;/&#x60;inserted_record_count&#x60; are previews; in a real import they are actuals. On &#x60;VALIDATION_FAILED&#x60;, &#x60;summary&#x60; is &#x60;null&#x60; when validation fails before any item is processed (e.g. an unresolved or inaccessible data-model source) and an empty list otherwise — treat both as \&quot;no counts available\&quot;. - &#x60;validation_failures&#x60;: Per-item validation failures, each with &#x60;line_number&#x60;, &#x60;reason&#x60;, &#x60;field_name&#x60;, and &#x60;message&#x60; for click-to-locate and inline highlighting. - &#x60;diagnostics&#x60;: Groups of diagnostic messages, each with a &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60;, &#x60;ROLLED_BACK&#x60;, or &#x60;UNKNOWN&#x60;) and a &#x60;messages&#x60; list. This is the single channel for both non-fatal warnings (under &#x60;WARNING&#x60;, e.g. when some older memory entries could not be fully cleaned up) and fatal causes (e.g. the failure reason under &#x60;FAILURE&#x60;, or a &#x60;ROLLED_BACK&#x60; group when new entries were undone). - &#x60;operation_id&#x60;: A server-generated identifier for this import operation; include it when contacting support to help correlate server-side logs. Populated once the server registers the import operation; &#x60;null&#x60; when the request fails earlier (e.g. while parsing the payload or resolving its data-model sources).  #### File format  The payload is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items. Each item is self-contained: a &#x60;type&#x60;, a typed &#x60;content&#x60; block, a &#x60;datamodel_sources&#x60; list, and optional &#x60;tags&#x60;. Typically you don&#39;t hand-author this file — you obtain it from &#x60;exportMemory&#x60;, edit it, and submit it back through &#x60;importMemory&#x60;.  &#x60;&#x60;&#x60;yaml memories: - type: RULE   content:     rule_definition: \&quot;Always filter revenue to closed-won deals.\&quot;   datamodel_sources:   - guid: 11111111-1111-1111-1111-111111111111     obj_id: sales_data_model   tags:   - finance - type: RULE   content:     rule_definition: \&quot;Exclude internal test accounts from all results.\&quot;   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;top accounts by revenue\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;monthly new customer count\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: ALWAYS_APPLY_RULES   content:     rules:     - \&quot;Never show internal test accounts.\&quot;     - \&quot;Round currency to whole dollars.\&quot;   datamodel_sources:   - guid: 22222222-2222-2222-2222-222222222222 &#x60;&#x60;&#x60;  A file can contain multiple &#x60;RULE&#x60; and multiple &#x60;RECIPE&#x60; items for a data-model, but at most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model.  ##### Memory item fields  | Field | Required | Type | Description | |-------|----------|------|-------------| | &#x60;type&#x60; | Yes | String enum | One of &#x60;RULE&#x60;, &#x60;RECIPE&#x60;, or &#x60;ALWAYS_APPLY_RULES&#x60;. | | &#x60;content&#x60; | Yes | Mapping | Type-specific content block (see below). | | &#x60;datamodel_sources&#x60; | Yes | Non-empty list | The data-model(s) the memory attaches to. | | &#x60;tags&#x60; | No | List of strings | Free-form labels. |  ##### Memory types and content  | &#x60;type&#x60; | Content fields | Notes | |--------|----------------|-------| | &#x60;RULE&#x60; | &#x60;rule_definition&#x60; — required, non-empty string | A single semantic rule. | | &#x60;RECIPE&#x60; | &#x60;recipe&#x60; and &#x60;user_query&#x60; — both required, non-empty strings | &#x60;recipe&#x60; is an opaque serialized blob; &#x60;user_query&#x60; is the natural-language query it answers. | | &#x60;ALWAYS_APPLY_RULES&#x60; | &#x60;rules&#x60; — required, non-empty list of non-empty strings | Data-model-wide always-apply rules. At most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model. |  ##### Identifying data-models (&#x60;datamodel_sources&#x60;)  Each item must list at least one source. Each entry identifies a data-model by at least one of: - &#x60;guid&#x60; — the data-model GUID. - &#x60;obj_id&#x60; — a stable object ID, resolved to a GUID server-side.  If both are supplied, &#x60;obj_id&#x60; takes precedence and &#x60;guid&#x60; is ignored entirely; &#x60;guid&#x60; takes effect only when &#x60;obj_id&#x60; is absent. Exported files populate &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  &gt; ⚠️ **Cross-environment import:** When &#x60;obj_id&#x60; is present it is &gt; authoritative — the accompanying &#x60;guid&#x60; is **not** used as a fallback. &gt; If an &#x60;obj_id&#x60; does not exist in the target environment, that item &gt; fails with &#x60;UNRESOLVED_SOURCE&#x60;. Remove or correct stale &#x60;obj_id&#x60; &gt; values before importing across environments.  #### Validations reference  The payload is fully validated before anything is written. This applies to &#x60;dry_run &#x3D; true&#x60; and &#x60;dry_run &#x3D; false&#x60; alike: if any item fails validation, the entire import is rejected — no partial writes — and all failures are returned together so you can fix them in one pass.  ##### Limits  Default limits (may be adjusted in future if the need arises):  | Limit | Default | |-------|---------| | Uploaded file size | 10 MiB | | Total memory items | 10,000 | | &#x60;rule_definition&#x60; length | 1,000 characters | | &#x60;user_query&#x60; length | 1,000 characters | | &#x60;recipe&#x60; length | 2,000 characters | | &#x60;rules&#x60; combined length (&#x60;ALWAYS_APPLY_RULES&#x60;) | 2,000 characters | | Tags per item | 10 | | Characters per tag | 50 |  The &#x60;rules&#x60; limit in &#x60;ALWAYS_APPLY_RULES&#x60; is a combined budget across all entries in the list, not per entry.  ##### Structural rules  - The document must be a mapping with a &#x60;memories&#x60; key whose value is a list. - Unknown keys — at the top level, within an item, or under &#x60;content&#x60; — are rejected. - Each item&#39;s &#x60;type&#x60; must be one of the three supported values, and &#x60;content&#x60; must match that type&#39;s shape. - Null, empty-string, or wrong-typed values in a required field are treated as missing. - Non-string or empty &#x60;tags&#x60; entries are dropped silently; certain tags reserved for internal use are stripped automatically before the item is stored.  ##### Cross-item rules  - A data-model referenced by more than one &#x60;ALWAYS_APPLY_RULES&#x60; item is rejected — combine them into a single item&#39;s &#x60;rules&#x60; list.  ##### Failure reasons  Each entry in &#x60;validation_failures&#x60; carries one of:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | YAML structure is invalid or unsupported. | | &#x60;VALIDATION&#x60; | A required field is missing/empty, a count exceeds a limit, or a GUID is malformed. | | &#x60;CHAR_LIMIT&#x60; | A content field or tag exceeds its size limit. | | &#x60;UNRESOLVED_SOURCE&#x60; | A &#x60;guid&#x60; or &#x60;obj_id&#x60; could not be resolved to an existing data-model. | | &#x60;ACCESS_DENIED&#x60; | The caller lacks sufficient access on the referenced data-model. |  #### Dry run  &#x60;dry_run&#x60; is required and has no default, so the import is always a deliberate two-step flow:  1. **First, call with &#x60;dry_run &#x3D; true&#x60;.** This validates the payload and previews what would happen — the counts in &#x60;summary&#x60; and any &#x60;validation_failures&#x60; — without writing anything. 2. **Then, after reviewing a clean preview, call again with &#x60;dry_run &#x3D; false&#x60;** (same &#x60;content&#x60;). This applies the import. It refuses to write when any item fails validation, so fix the reported &#x60;validation_failures&#x60; and resubmit.  &gt; ###### Important: &gt; Never call &#x60;dry_run &#x3D; false&#x60; without first inspecting a &#x60;dry_run &#x3D; true&#x60; preview. A real import deletes and replaces existing global memories on the referenced data-models.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                        | | 403  | Forbidden — the authenticated user does not have the necessary Spotter permissions, or the bearer token does not correspond to the data-model&#39;s org. Per-data-model access failures do not use this code — they surface as &#x60;ACCESS_DENIED&#x60; validation failures with HTTP &#x60;200&#x60; (see Logical failures below). |  #### Logical failures  Validation and write failures are not returned in the error envelope. The call returns &#x60;200&#x60; with a terminal &#x60;status&#x60; of &#x60;VALIDATION_FAILED&#x60; or &#x60;FAILED&#x60;, and the details live in &#x60;validation_failures&#x60; / &#x60;diagnostics&#x60;:  - **VALIDATION_FAILED** — one or more items failed schema/semantic validation; nothing was written. Inspect &#x60;validation_failures&#x60;, fix the items, and resubmit. - **FAILED** — the import did not complete. Inspect &#x60;diagnostics&#x60;: a &#x60;ROLLED_BACK&#x60; group means writing the new entries failed and any entries written before the failure were undone (existing memory is intact, no destructive change), while a &#x60;FAILURE&#x60; group carries another non-validation cause.  Sample &#x60;VALIDATION_FAILED&#x60; responses (HTTP 200):  **Invalid data-model (unresolved source):**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;UNRESOLVED_SOURCE\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0].guid\&quot;,             \&quot;message\&quot;: \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Inaccessible data-models:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;\&quot;         },         {             \&quot;line_number\&quot;: 8,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Memory import validation failed with 2 error(s): Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;; Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Character-limit validations:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: [],     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 3,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.rule_definition\&quot;,             \&quot;message\&quot;: \&quot;content.rule_definition is 1073 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.user_query\&quot;,             \&quot;message\&quot;: \&quot;content.user_query is 1150 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.recipe\&quot;,             \&quot;message\&quot;: \&quot;content.recipe is 3574 characters; max allowed is 2000\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Validation failures present; fix them and re-run to see the DRY_RUN preview.\&quot;             ]         }     ],     \&quot;operation_id\&quot;: \&quot;66666666-6666-6666-6666-666666666666\&quot; } &#x60;&#x60;&#x60;  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;importOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importMemoryRequest  (required)
     * @return ApiResponse&lt;ImportMemoryResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<ImportMemoryResponse> importMemoryWithHttpInfo(ImportMemoryRequest importMemoryRequest) throws ApiException {
        okhttp3.Call localVarCall = importMemoryValidateBeforeCall(importMemoryRequest, null);
        Type localVarReturnType = new TypeToken<ImportMemoryResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Imports memory entries (rules, recipes, and always-apply rules) from a YAML payload, typically a payload produced by &#x60;exportMemory&#x60; and edited locally. The imported entries replace the existing memory for the data-models referenced in the payload. &#x60;dry_run&#x60; is required. Pass &#x60;true&#x60; first to validate the payload and review the preview counts and any row-level failures without making changes, then re-run with &#x60;dry_run &#x3D; false&#x60; to apply the import. An import is not applied if any row fails validation. Requires Spotter access (use/manage) and either edit or memory access on corresponding data model sources.   Version: 26.8.0.cl or later   **Deprecated** — Use &#x60;importOntology&#x60; instead in Orgs that use the ontology layer.  This API allows users to import data-model memories using a given yaml file. This yaml file can be obtained from the export memory API in source env and can be modified and used as input to the import API in target env.  This API enables customers to migrate memories from a source env to a target env. This improves memory adoption for Spotter by giving the users a chance to develop their memories in one env and replicate the same in another env.  #### Usage guidelines  To import memory, the request must include: - &#x60;content&#x60;: The full serialized memory payload to import (YAML). Typically the &#x60;content&#x60; value returned by the &#x60;exportMemory&#x60; API, edited locally and re-submitted. The payload itself identifies which data-models the memory applies to, so no separate identifier list is required. - &#x60;dry_run&#x60;: Required. When &#x60;true&#x60;, validate the payload and return preview counts without writing anything; when &#x60;false&#x60;, apply the import. Always run with &#x60;dry_run &#x3D; true&#x60; first, then re-run with &#x60;dry_run &#x3D; false&#x60; once you are satisfied with the preview.  The import replaces the existing global memories on the data-models referenced in the payload with the entries supplied in the payload.  The API returns a response object with: - &#x60;status&#x60;: The terminal status of the import (&#x60;SUCCESS&#x60;, &#x60;VALIDATION_FAILED&#x60;, or &#x60;FAILED&#x60;). - &#x60;summary&#x60;: Per &#x60;(memory_type, source)&#x60; counts. In a dry run the &#x60;deleted_record_count&#x60;/&#x60;inserted_record_count&#x60; are previews; in a real import they are actuals. On &#x60;VALIDATION_FAILED&#x60;, &#x60;summary&#x60; is &#x60;null&#x60; when validation fails before any item is processed (e.g. an unresolved or inaccessible data-model source) and an empty list otherwise — treat both as \&quot;no counts available\&quot;. - &#x60;validation_failures&#x60;: Per-item validation failures, each with &#x60;line_number&#x60;, &#x60;reason&#x60;, &#x60;field_name&#x60;, and &#x60;message&#x60; for click-to-locate and inline highlighting. - &#x60;diagnostics&#x60;: Groups of diagnostic messages, each with a &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60;, &#x60;ROLLED_BACK&#x60;, or &#x60;UNKNOWN&#x60;) and a &#x60;messages&#x60; list. This is the single channel for both non-fatal warnings (under &#x60;WARNING&#x60;, e.g. when some older memory entries could not be fully cleaned up) and fatal causes (e.g. the failure reason under &#x60;FAILURE&#x60;, or a &#x60;ROLLED_BACK&#x60; group when new entries were undone). - &#x60;operation_id&#x60;: A server-generated identifier for this import operation; include it when contacting support to help correlate server-side logs. Populated once the server registers the import operation; &#x60;null&#x60; when the request fails earlier (e.g. while parsing the payload or resolving its data-model sources).  #### File format  The payload is a YAML document with a single top-level &#x60;memories&#x60; key holding a list of memory items. Each item is self-contained: a &#x60;type&#x60;, a typed &#x60;content&#x60; block, a &#x60;datamodel_sources&#x60; list, and optional &#x60;tags&#x60;. Typically you don&#39;t hand-author this file — you obtain it from &#x60;exportMemory&#x60;, edit it, and submit it back through &#x60;importMemory&#x60;.  &#x60;&#x60;&#x60;yaml memories: - type: RULE   content:     rule_definition: \&quot;Always filter revenue to closed-won deals.\&quot;   datamodel_sources:   - guid: 11111111-1111-1111-1111-111111111111     obj_id: sales_data_model   tags:   - finance - type: RULE   content:     rule_definition: \&quot;Exclude internal test accounts from all results.\&quot;   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;top accounts by revenue\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: RECIPE   content:     user_query: \&quot;monthly new customer count\&quot;     recipe: |       {\&quot;steps\&quot;: [...serialized recipe blob...]}   datamodel_sources:   - obj_id: sales_data_model - type: ALWAYS_APPLY_RULES   content:     rules:     - \&quot;Never show internal test accounts.\&quot;     - \&quot;Round currency to whole dollars.\&quot;   datamodel_sources:   - guid: 22222222-2222-2222-2222-222222222222 &#x60;&#x60;&#x60;  A file can contain multiple &#x60;RULE&#x60; and multiple &#x60;RECIPE&#x60; items for a data-model, but at most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model.  ##### Memory item fields  | Field | Required | Type | Description | |-------|----------|------|-------------| | &#x60;type&#x60; | Yes | String enum | One of &#x60;RULE&#x60;, &#x60;RECIPE&#x60;, or &#x60;ALWAYS_APPLY_RULES&#x60;. | | &#x60;content&#x60; | Yes | Mapping | Type-specific content block (see below). | | &#x60;datamodel_sources&#x60; | Yes | Non-empty list | The data-model(s) the memory attaches to. | | &#x60;tags&#x60; | No | List of strings | Free-form labels. |  ##### Memory types and content  | &#x60;type&#x60; | Content fields | Notes | |--------|----------------|-------| | &#x60;RULE&#x60; | &#x60;rule_definition&#x60; — required, non-empty string | A single semantic rule. | | &#x60;RECIPE&#x60; | &#x60;recipe&#x60; and &#x60;user_query&#x60; — both required, non-empty strings | &#x60;recipe&#x60; is an opaque serialized blob; &#x60;user_query&#x60; is the natural-language query it answers. | | &#x60;ALWAYS_APPLY_RULES&#x60; | &#x60;rules&#x60; — required, non-empty list of non-empty strings | Data-model-wide always-apply rules. At most one &#x60;ALWAYS_APPLY_RULES&#x60; item per data-model. |  ##### Identifying data-models (&#x60;datamodel_sources&#x60;)  Each item must list at least one source. Each entry identifies a data-model by at least one of: - &#x60;guid&#x60; — the data-model GUID. - &#x60;obj_id&#x60; — a stable object ID, resolved to a GUID server-side.  If both are supplied, &#x60;obj_id&#x60; takes precedence and &#x60;guid&#x60; is ignored entirely; &#x60;guid&#x60; takes effect only when &#x60;obj_id&#x60; is absent. Exported files populate &#x60;guid&#x60; and, if present, &#x60;obj_id&#x60; as well.  &gt; ⚠️ **Cross-environment import:** When &#x60;obj_id&#x60; is present it is &gt; authoritative — the accompanying &#x60;guid&#x60; is **not** used as a fallback. &gt; If an &#x60;obj_id&#x60; does not exist in the target environment, that item &gt; fails with &#x60;UNRESOLVED_SOURCE&#x60;. Remove or correct stale &#x60;obj_id&#x60; &gt; values before importing across environments.  #### Validations reference  The payload is fully validated before anything is written. This applies to &#x60;dry_run &#x3D; true&#x60; and &#x60;dry_run &#x3D; false&#x60; alike: if any item fails validation, the entire import is rejected — no partial writes — and all failures are returned together so you can fix them in one pass.  ##### Limits  Default limits (may be adjusted in future if the need arises):  | Limit | Default | |-------|---------| | Uploaded file size | 10 MiB | | Total memory items | 10,000 | | &#x60;rule_definition&#x60; length | 1,000 characters | | &#x60;user_query&#x60; length | 1,000 characters | | &#x60;recipe&#x60; length | 2,000 characters | | &#x60;rules&#x60; combined length (&#x60;ALWAYS_APPLY_RULES&#x60;) | 2,000 characters | | Tags per item | 10 | | Characters per tag | 50 |  The &#x60;rules&#x60; limit in &#x60;ALWAYS_APPLY_RULES&#x60; is a combined budget across all entries in the list, not per entry.  ##### Structural rules  - The document must be a mapping with a &#x60;memories&#x60; key whose value is a list. - Unknown keys — at the top level, within an item, or under &#x60;content&#x60; — are rejected. - Each item&#39;s &#x60;type&#x60; must be one of the three supported values, and &#x60;content&#x60; must match that type&#39;s shape. - Null, empty-string, or wrong-typed values in a required field are treated as missing. - Non-string or empty &#x60;tags&#x60; entries are dropped silently; certain tags reserved for internal use are stripped automatically before the item is stored.  ##### Cross-item rules  - A data-model referenced by more than one &#x60;ALWAYS_APPLY_RULES&#x60; item is rejected — combine them into a single item&#39;s &#x60;rules&#x60; list.  ##### Failure reasons  Each entry in &#x60;validation_failures&#x60; carries one of:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | YAML structure is invalid or unsupported. | | &#x60;VALIDATION&#x60; | A required field is missing/empty, a count exceeds a limit, or a GUID is malformed. | | &#x60;CHAR_LIMIT&#x60; | A content field or tag exceeds its size limit. | | &#x60;UNRESOLVED_SOURCE&#x60; | A &#x60;guid&#x60; or &#x60;obj_id&#x60; could not be resolved to an existing data-model. | | &#x60;ACCESS_DENIED&#x60; | The caller lacks sufficient access on the referenced data-model. |  #### Dry run  &#x60;dry_run&#x60; is required and has no default, so the import is always a deliberate two-step flow:  1. **First, call with &#x60;dry_run &#x3D; true&#x60;.** This validates the payload and previews what would happen — the counts in &#x60;summary&#x60; and any &#x60;validation_failures&#x60; — without writing anything. 2. **Then, after reviewing a clean preview, call again with &#x60;dry_run &#x3D; false&#x60;** (same &#x60;content&#x60;). This applies the import. It refuses to write when any item fails validation, so fix the reported &#x60;validation_failures&#x60; and resubmit.  &gt; ###### Important: &gt; Never call &#x60;dry_run &#x3D; false&#x60; without first inspecting a &#x60;dry_run &#x3D; true&#x60; preview. A real import deletes and replaces existing global memories on the referenced data-models.  #### Error responses  | Code | Description                                                                                                                                                                                  | |------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                        | | 403  | Forbidden — the authenticated user does not have the necessary Spotter permissions, or the bearer token does not correspond to the data-model&#39;s org. Per-data-model access failures do not use this code — they surface as &#x60;ACCESS_DENIED&#x60; validation failures with HTTP &#x60;200&#x60; (see Logical failures below). |  #### Logical failures  Validation and write failures are not returned in the error envelope. The call returns &#x60;200&#x60; with a terminal &#x60;status&#x60; of &#x60;VALIDATION_FAILED&#x60; or &#x60;FAILED&#x60;, and the details live in &#x60;validation_failures&#x60; / &#x60;diagnostics&#x60;:  - **VALIDATION_FAILED** — one or more items failed schema/semantic validation; nothing was written. Inspect &#x60;validation_failures&#x60;, fix the items, and resubmit. - **FAILED** — the import did not complete. Inspect &#x60;diagnostics&#x60;: a &#x60;ROLLED_BACK&#x60; group means writing the new entries failed and any entries written before the failure were undone (existing memory is intact, no destructive change), while a &#x60;FAILURE&#x60; group carries another non-validation cause.  Sample &#x60;VALIDATION_FAILED&#x60; responses (HTTP 200):  **Invalid data-model (unresolved source):**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;UNRESOLVED_SOURCE\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0].guid\&quot;,             \&quot;message\&quot;: \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;unknown datamodel guid: 55555555-5555-5555-5555-555555555555\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Inaccessible data-models:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: null,     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 2,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;\&quot;         },         {             \&quot;line_number\&quot;: 8,             \&quot;reason\&quot;: \&quot;ACCESS_DENIED\&quot;,             \&quot;field_name\&quot;: \&quot;datamodel_sources[0]\&quot;,             \&quot;message\&quot;: \&quot;Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Memory import validation failed with 2 error(s): Insufficient permissions on datamodel &#39;44444444-4444-4444-4444-444444444444&#39;; Insufficient permissions on datamodel &#39;33333333-3333-3333-3333-333333333333&#39;\&quot;             ]         }     ],     \&quot;operation_id\&quot;: null } &#x60;&#x60;&#x60;  **Character-limit validations:**  &#x60;&#x60;&#x60;json {     \&quot;status\&quot;: \&quot;VALIDATION_FAILED\&quot;,     \&quot;summary\&quot;: [],     \&quot;validation_failures\&quot;: [         {             \&quot;line_number\&quot;: 3,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.rule_definition\&quot;,             \&quot;message\&quot;: \&quot;content.rule_definition is 1073 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.user_query\&quot;,             \&quot;message\&quot;: \&quot;content.user_query is 1150 characters; max allowed is 1000\&quot;         },         {             \&quot;line_number\&quot;: 49,             \&quot;reason\&quot;: \&quot;CHAR_LIMIT\&quot;,             \&quot;field_name\&quot;: \&quot;content.recipe\&quot;,             \&quot;message\&quot;: \&quot;content.recipe is 3574 characters; max allowed is 2000\&quot;         }     ],     \&quot;diagnostics\&quot;: [         {             \&quot;sub_status\&quot;: \&quot;FAILURE\&quot;,             \&quot;messages\&quot;: [                 \&quot;Validation failures present; fix them and re-run to see the DRY_RUN preview.\&quot;             ]         }     ],     \&quot;operation_id\&quot;: \&quot;66666666-6666-6666-6666-666666666666\&quot; } &#x60;&#x60;&#x60;  &gt; ###### Note: &gt; - This endpoint is deprecated from 27.1.0.cl. In Orgs that use the ontology layer, Spotter answers from the ontology rather than memory, so use &#x60;importOntology&#x60; there. Orgs that still store Spotter memory can keep using this endpoint until they move to the ontology layer. &gt; - To use this API, the user needs Spotter access (use/manage) and either edit or memory access on the data-model and they must use corresponding org related bearerToken where the data-model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 26.8.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importMemoryRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call importMemoryAsync(ImportMemoryRequest importMemoryRequest, final ApiCallback<ImportMemoryResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = importMemoryValidateBeforeCall(importMemoryRequest, _callback);
        Type localVarReturnType = new TypeToken<ImportMemoryResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for importOntology
     * @param importOntologyRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call importOntologyCall(ImportOntologyRequest importOntologyRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = importOntologyRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/ontology/import";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call importOntologyValidateBeforeCall(ImportOntologyRequest importOntologyRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'importOntologyRequest' is set
        if (importOntologyRequest == null) {
            throw new ApiException("Missing the required parameter 'importOntologyRequest' when calling importOntology(Async)");
        }

        return importOntologyCall(importOntologyRequest, _callback);

    }

    /**
     * 
     *  Imports a YAML file of ontology entities, usually from exportOntology, and replaces the part of the ontology its selection covers in this environment: it inserts the file&#39;s entities with new IDs, then deletes the rest of that part. Run with &#x60;dry_run&#x60; set to &#x60;true&#x60; first to validate the file and preview the changes. Requires Spotter access and the right to write every scope in the file: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Imports a YAML file of Spotter&#39;s ontology, usually one produced by the &#x60;exportOntology&#x60; API, and replaces the part of the ontology its selection covers in this environment. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production. Always run it with &#x60;dry_run&#x60; set to &#x60;true&#x60; first: the dry run validates the whole file and shows what the import would delete and insert, without writing anything.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write every scope in the file:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  A scope you can&#39;t write is reported as an &#x60;ACCESS_DENIED&#x60; validation failure. Use a bearer token for the Org you are importing into.  #### Usage guidelines  The request must include:  - &#x60;content&#x60;: the YAML file, typically the &#x60;content&#x60; returned by &#x60;exportOntology&#x60;, as is or edited. The file names its own selection, so no other identifiers are needed. Up to 10 MiB. - &#x60;dry_run&#x60;: required, with no default. &#x60;true&#x60; validates the file and previews the changes; &#x60;false&#x60; applies them.  An import is a full replace. The file&#39;s entities are inserted as new entities with new IDs, then everything else its selection covers is deleted. Nothing outside the selection changes, except that an entity outside it can gain a relationship the file lists.  The response contains:  - &#x60;status&#x60;: &#x60;SUCCESS&#x60; (in a dry run, the preview is complete), &#x60;VALIDATION_FAILED&#x60; (the file has problems, listed in &#x60;validation_failures&#x60;; nothing was written) or &#x60;FAILED&#x60; (a valid file hit a server error; see &#x60;diagnostics&#x60;). - &#x60;summary&#x60;: per owner, the entities before the import (&#x60;existing_record_count&#x60;), deleted and inserted. Previews in a dry run. Each entry&#39;s &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, and so does the Org when the file selects the org-level ontology. When the file selects the whole Org, only the owners with ontology entities in this environment or in the file have an entry. - &#x60;validation_failures&#x60;: every problem in the file, each with its &#x60;line_number&#x60;, &#x60;entity_key&#x60;, &#x60;field_name&#x60;, &#x60;reason&#x60; and &#x60;message&#x60;, so you can fix the file in one pass. - &#x60;diagnostics&#x60;: warnings and failure causes, grouped by &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60; or &#x60;ROLLED_BACK&#x60;). Warnings include a selected model or analyst left with no ontology entities, an analyst&#39;s entities deleted on a model the file doesn&#39;t name, analysts outside the selection whose answers change through a replaced model&#39;s entities, and entities outside the import whose references or relationships into the replaced part break, because the entities they point at get new IDs. - &#x60;operation_id&#x60;: include it when contacting support.  #### What is replaced  Only the file&#39;s selection decides what is replaced; the entities in the file neither widen nor narrow it. Each entity belongs to exactly one owner, decided by the names in its scope:  - An entity that names analysts belongs to those analysts. - Otherwise, an entity that names models belongs to those models. - Otherwise, it is part of the org-level ontology.  An entity is replaced when the selection includes every part of its owner. For example, a file that selects analyst A and model M1 replaces M1&#39;s own entities and all of A&#39;s entities, including A&#39;s entities on models the file never names. It keeps analyst B&#39;s entities on M1, and entities that also name an unselected model or analyst.  #### File format  The file is YAML with the file&#39;s &#x60;selection&#x60;, the &#x60;models&#x60; and &#x60;analysts&#x60; it refers to by alias, and its &#x60;entities&#x60;:  &#x60;&#x60;&#x60;yaml selection: { models: [gtm], analysts: [sales] } models:   gtm: { guid: 3f1c0e2a-…, obj_id: gtm_model }    # used to find the model; not stored analysts:   sales: { id: 9b7d41c0-…, name: Sales analyst }  # used to find the analyst; not stored entities: - id: ctx_2a7c11                                 # a key within this file; not stored   type: BUSINESS_DEFINITION   title: Region   scope: { models: [gtm] }   definition: Region means sales territory, not billing country. - id: ctx_51c3d0   type: NON_SEMANTIC_INSTRUCTION   title: Answer format   scope: { analysts: [sales] }   instruction: Lead with a short table, then one sentence. &#x60;&#x60;&#x60;  The identifiers in the file are for reference only and aren&#39;t stored as written:  - Entity &#x60;id&#x60;s are keys within the file, which references and relationships use to point at each other. The target gives every entity a new ID. - The aliases (&#x60;gtm&#x60;, &#x60;sales&#x60;) only link the entities&#39; scopes to the &#x60;models&#x60; and &#x60;analysts&#x60; entries. - The &#x60;guid&#x60;, &#x60;obj_id&#x60;, &#x60;id&#x60; and &#x60;name&#x60; values under &#x60;models&#x60; and &#x60;analysts&#x60; are only used to find each model and analyst in the target: models by obj_id, then by GUID; analysts by ID, then by name. Stored entities point at the target&#39;s own objects.  #### Validations  The whole file is validated before anything is written, in a dry run and a real import alike. If anything fails, nothing is written and every failure is returned together.  Each failure has one of these reasons:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | The YAML is invalid, or has an unknown field or a bad value. | | &#x60;VALIDATION&#x60; | A required field is missing, a key is duplicated, the file has no entities, or a limit is passed. | | &#x60;CHAR_LIMIT&#x60; | A field is longer than its limit. | | &#x60;CHAR_BUDGET&#x60; | A scope&#39;s non-semantic instructions or guardrails together exceed their character budget. | | &#x60;SCOPE&#x60; | An entity is outside the file&#39;s selection, is a personal entity, or names a model that isn&#39;t one of its analyst&#39;s models. | | &#x60;UNRESOLVED_SOURCE&#x60; | A model or analyst isn&#39;t found in this environment. | | &#x60;UNRESOLVED_COLUMN&#x60; | A column isn&#39;t found by name in its model. | | &#x60;UNRESOLVED_REFERENCE&#x60; | A reference or relationship names an entity key that isn&#39;t in the file. | | &#x60;INVALID_RELATIONSHIP&#x60; | A relationship isn&#39;t allowed between those kinds of entity, forms a loop, or is part of a chain deeper than 10. | | &#x60;ACCESS_DENIED&#x60; | You can&#39;t write a scope the file involves. |  #### Limits  The current limits, and what a file over each one fails with:  | Limit | Value | Fails with | |-------|-------|------------| | File size | 10 MiB | A &#x60;400&#x60; error, before the file is validated | | Entities per file | 10,000 | &#x60;VALIDATION&#x60; | | Title of an entity | 120 characters | &#x60;CHAR_LIMIT&#x60; | | Any other text field of an entity | 4,000 characters | &#x60;CHAR_LIMIT&#x60; | | &#x60;NON_SEMANTIC_INSTRUCTION&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | &#x60;GUARDRAIL&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | Depth of a chain of relationships | 10 | &#x60;INVALID_RELATIONSHIP&#x60; |  A &#x60;DATA_GUIDE&#x60; entity must also name at least one model and no analyst; otherwise it fails with &#x60;SCOPE&#x60;.  #### Error responses  Problems in the file are not errors: the call returns &#x60;200&#x60; with &#x60;VALIDATION_FAILED&#x60;, and the details are in &#x60;validation_failures&#x60;.  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;dry_run&#x60; is missing, the file is over 10 MiB, or the Org doesn&#39;t use the ontology layer. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Important: &gt; Never run with &#x60;dry_run&#x60; set to &#x60;false&#x60; without first checking a dry run. A real import deletes and replaces the part of the ontology the file&#39;s selection covers.  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importOntologyRequest  (required)
     * @return ImportOntologyResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ImportOntologyResponse importOntology(ImportOntologyRequest importOntologyRequest) throws ApiException {
        ApiResponse<ImportOntologyResponse> localVarResp = importOntologyWithHttpInfo(importOntologyRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Imports a YAML file of ontology entities, usually from exportOntology, and replaces the part of the ontology its selection covers in this environment: it inserts the file&#39;s entities with new IDs, then deletes the rest of that part. Run with &#x60;dry_run&#x60; set to &#x60;true&#x60; first to validate the file and preview the changes. Requires Spotter access and the right to write every scope in the file: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Imports a YAML file of Spotter&#39;s ontology, usually one produced by the &#x60;exportOntology&#x60; API, and replaces the part of the ontology its selection covers in this environment. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production. Always run it with &#x60;dry_run&#x60; set to &#x60;true&#x60; first: the dry run validates the whole file and shows what the import would delete and insert, without writing anything.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write every scope in the file:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  A scope you can&#39;t write is reported as an &#x60;ACCESS_DENIED&#x60; validation failure. Use a bearer token for the Org you are importing into.  #### Usage guidelines  The request must include:  - &#x60;content&#x60;: the YAML file, typically the &#x60;content&#x60; returned by &#x60;exportOntology&#x60;, as is or edited. The file names its own selection, so no other identifiers are needed. Up to 10 MiB. - &#x60;dry_run&#x60;: required, with no default. &#x60;true&#x60; validates the file and previews the changes; &#x60;false&#x60; applies them.  An import is a full replace. The file&#39;s entities are inserted as new entities with new IDs, then everything else its selection covers is deleted. Nothing outside the selection changes, except that an entity outside it can gain a relationship the file lists.  The response contains:  - &#x60;status&#x60;: &#x60;SUCCESS&#x60; (in a dry run, the preview is complete), &#x60;VALIDATION_FAILED&#x60; (the file has problems, listed in &#x60;validation_failures&#x60;; nothing was written) or &#x60;FAILED&#x60; (a valid file hit a server error; see &#x60;diagnostics&#x60;). - &#x60;summary&#x60;: per owner, the entities before the import (&#x60;existing_record_count&#x60;), deleted and inserted. Previews in a dry run. Each entry&#39;s &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, and so does the Org when the file selects the org-level ontology. When the file selects the whole Org, only the owners with ontology entities in this environment or in the file have an entry. - &#x60;validation_failures&#x60;: every problem in the file, each with its &#x60;line_number&#x60;, &#x60;entity_key&#x60;, &#x60;field_name&#x60;, &#x60;reason&#x60; and &#x60;message&#x60;, so you can fix the file in one pass. - &#x60;diagnostics&#x60;: warnings and failure causes, grouped by &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60; or &#x60;ROLLED_BACK&#x60;). Warnings include a selected model or analyst left with no ontology entities, an analyst&#39;s entities deleted on a model the file doesn&#39;t name, analysts outside the selection whose answers change through a replaced model&#39;s entities, and entities outside the import whose references or relationships into the replaced part break, because the entities they point at get new IDs. - &#x60;operation_id&#x60;: include it when contacting support.  #### What is replaced  Only the file&#39;s selection decides what is replaced; the entities in the file neither widen nor narrow it. Each entity belongs to exactly one owner, decided by the names in its scope:  - An entity that names analysts belongs to those analysts. - Otherwise, an entity that names models belongs to those models. - Otherwise, it is part of the org-level ontology.  An entity is replaced when the selection includes every part of its owner. For example, a file that selects analyst A and model M1 replaces M1&#39;s own entities and all of A&#39;s entities, including A&#39;s entities on models the file never names. It keeps analyst B&#39;s entities on M1, and entities that also name an unselected model or analyst.  #### File format  The file is YAML with the file&#39;s &#x60;selection&#x60;, the &#x60;models&#x60; and &#x60;analysts&#x60; it refers to by alias, and its &#x60;entities&#x60;:  &#x60;&#x60;&#x60;yaml selection: { models: [gtm], analysts: [sales] } models:   gtm: { guid: 3f1c0e2a-…, obj_id: gtm_model }    # used to find the model; not stored analysts:   sales: { id: 9b7d41c0-…, name: Sales analyst }  # used to find the analyst; not stored entities: - id: ctx_2a7c11                                 # a key within this file; not stored   type: BUSINESS_DEFINITION   title: Region   scope: { models: [gtm] }   definition: Region means sales territory, not billing country. - id: ctx_51c3d0   type: NON_SEMANTIC_INSTRUCTION   title: Answer format   scope: { analysts: [sales] }   instruction: Lead with a short table, then one sentence. &#x60;&#x60;&#x60;  The identifiers in the file are for reference only and aren&#39;t stored as written:  - Entity &#x60;id&#x60;s are keys within the file, which references and relationships use to point at each other. The target gives every entity a new ID. - The aliases (&#x60;gtm&#x60;, &#x60;sales&#x60;) only link the entities&#39; scopes to the &#x60;models&#x60; and &#x60;analysts&#x60; entries. - The &#x60;guid&#x60;, &#x60;obj_id&#x60;, &#x60;id&#x60; and &#x60;name&#x60; values under &#x60;models&#x60; and &#x60;analysts&#x60; are only used to find each model and analyst in the target: models by obj_id, then by GUID; analysts by ID, then by name. Stored entities point at the target&#39;s own objects.  #### Validations  The whole file is validated before anything is written, in a dry run and a real import alike. If anything fails, nothing is written and every failure is returned together.  Each failure has one of these reasons:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | The YAML is invalid, or has an unknown field or a bad value. | | &#x60;VALIDATION&#x60; | A required field is missing, a key is duplicated, the file has no entities, or a limit is passed. | | &#x60;CHAR_LIMIT&#x60; | A field is longer than its limit. | | &#x60;CHAR_BUDGET&#x60; | A scope&#39;s non-semantic instructions or guardrails together exceed their character budget. | | &#x60;SCOPE&#x60; | An entity is outside the file&#39;s selection, is a personal entity, or names a model that isn&#39;t one of its analyst&#39;s models. | | &#x60;UNRESOLVED_SOURCE&#x60; | A model or analyst isn&#39;t found in this environment. | | &#x60;UNRESOLVED_COLUMN&#x60; | A column isn&#39;t found by name in its model. | | &#x60;UNRESOLVED_REFERENCE&#x60; | A reference or relationship names an entity key that isn&#39;t in the file. | | &#x60;INVALID_RELATIONSHIP&#x60; | A relationship isn&#39;t allowed between those kinds of entity, forms a loop, or is part of a chain deeper than 10. | | &#x60;ACCESS_DENIED&#x60; | You can&#39;t write a scope the file involves. |  #### Limits  The current limits, and what a file over each one fails with:  | Limit | Value | Fails with | |-------|-------|------------| | File size | 10 MiB | A &#x60;400&#x60; error, before the file is validated | | Entities per file | 10,000 | &#x60;VALIDATION&#x60; | | Title of an entity | 120 characters | &#x60;CHAR_LIMIT&#x60; | | Any other text field of an entity | 4,000 characters | &#x60;CHAR_LIMIT&#x60; | | &#x60;NON_SEMANTIC_INSTRUCTION&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | &#x60;GUARDRAIL&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | Depth of a chain of relationships | 10 | &#x60;INVALID_RELATIONSHIP&#x60; |  A &#x60;DATA_GUIDE&#x60; entity must also name at least one model and no analyst; otherwise it fails with &#x60;SCOPE&#x60;.  #### Error responses  Problems in the file are not errors: the call returns &#x60;200&#x60; with &#x60;VALIDATION_FAILED&#x60;, and the details are in &#x60;validation_failures&#x60;.  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;dry_run&#x60; is missing, the file is over 10 MiB, or the Org doesn&#39;t use the ontology layer. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Important: &gt; Never run with &#x60;dry_run&#x60; set to &#x60;false&#x60; without first checking a dry run. A real import deletes and replaces the part of the ontology the file&#39;s selection covers.  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importOntologyRequest  (required)
     * @return ApiResponse&lt;ImportOntologyResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ImportOntologyResponse> importOntologyWithHttpInfo(ImportOntologyRequest importOntologyRequest) throws ApiException {
        okhttp3.Call localVarCall = importOntologyValidateBeforeCall(importOntologyRequest, null);
        Type localVarReturnType = new TypeToken<ImportOntologyResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Imports a YAML file of ontology entities, usually from exportOntology, and replaces the part of the ontology its selection covers in this environment: it inserts the file&#39;s entities with new IDs, then deletes the rest of that part. Run with &#x60;dry_run&#x60; set to &#x60;true&#x60; first to validate the file and preview the changes. Requires Spotter access and the right to write every scope in the file: on each model, edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model; on each Spotter analyst, having created it, having it shared with you in &#x60;MODIFY&#x60; mode, the &#x60;ADMINISTRATION&#x60; privilege, or the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it; and the &#x60;ADMINISTRATION&#x60; privilege for the org-level ontology and the whole Org&#39;s ontology.    Version: 27.1.0.cl or later   Imports a YAML file of Spotter&#39;s ontology, usually one produced by the &#x60;exportOntology&#x60; API, and replaces the part of the ontology its selection covers in this environment. The ontology is the knowledge Spotter uses to answer questions: metrics, business definitions, answer plans, instructions, guardrails and data guides.  Use it to move the ontology between environments, for example from development to production. Always run it with &#x60;dry_run&#x60; set to &#x60;true&#x60; first: the dry run validates the whole file and shows what the import would delete and insert, without writing anything.  Requires Spotter access: the &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60; or &#x60;CAN_USE_SPOTTER&#x60; privilege. You also need the right to write every scope in the file:  - Each model: edit access, or view access together with the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege or the &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on that model. - Each Spotter analyst: you created it, it is shared with you in &#x60;MODIFY&#x60; mode (the &#x60;share_mode&#x60; of the &#x60;shareAnalyst&#x60; API), you have the &#x60;ADMINISTRATION&#x60; privilege, or you have the &#x60;CAN_MANAGE_SPOTTER&#x60; privilege together with view access to it. - The org-level ontology or the whole Org: the &#x60;ADMINISTRATION&#x60; privilege.  A scope you can&#39;t write is reported as an &#x60;ACCESS_DENIED&#x60; validation failure. Use a bearer token for the Org you are importing into.  #### Usage guidelines  The request must include:  - &#x60;content&#x60;: the YAML file, typically the &#x60;content&#x60; returned by &#x60;exportOntology&#x60;, as is or edited. The file names its own selection, so no other identifiers are needed. Up to 10 MiB. - &#x60;dry_run&#x60;: required, with no default. &#x60;true&#x60; validates the file and previews the changes; &#x60;false&#x60; applies them.  An import is a full replace. The file&#39;s entities are inserted as new entities with new IDs, then everything else its selection covers is deleted. Nothing outside the selection changes, except that an entity outside it can gain a relationship the file lists.  The response contains:  - &#x60;status&#x60;: &#x60;SUCCESS&#x60; (in a dry run, the preview is complete), &#x60;VALIDATION_FAILED&#x60; (the file has problems, listed in &#x60;validation_failures&#x60;; nothing was written) or &#x60;FAILED&#x60; (a valid file hit a server error; see &#x60;diagnostics&#x60;). - &#x60;summary&#x60;: per owner, the entities before the import (&#x60;existing_record_count&#x60;), deleted and inserted. Previews in a dry run. Each entry&#39;s &#x60;scope&#x60; has a &#x60;type&#x60; (&#x60;DATA_MODEL&#x60;, &#x60;ANALYST&#x60; or &#x60;ORG&#x60;) and the &#x60;identifiers&#x60; of the models or analysts, empty for &#x60;ORG&#x60;. Every selected model and analyst has an entry, and so does the Org when the file selects the org-level ontology. When the file selects the whole Org, only the owners with ontology entities in this environment or in the file have an entry. - &#x60;validation_failures&#x60;: every problem in the file, each with its &#x60;line_number&#x60;, &#x60;entity_key&#x60;, &#x60;field_name&#x60;, &#x60;reason&#x60; and &#x60;message&#x60;, so you can fix the file in one pass. - &#x60;diagnostics&#x60;: warnings and failure causes, grouped by &#x60;sub_status&#x60; (&#x60;WARNING&#x60;, &#x60;FAILURE&#x60; or &#x60;ROLLED_BACK&#x60;). Warnings include a selected model or analyst left with no ontology entities, an analyst&#39;s entities deleted on a model the file doesn&#39;t name, analysts outside the selection whose answers change through a replaced model&#39;s entities, and entities outside the import whose references or relationships into the replaced part break, because the entities they point at get new IDs. - &#x60;operation_id&#x60;: include it when contacting support.  #### What is replaced  Only the file&#39;s selection decides what is replaced; the entities in the file neither widen nor narrow it. Each entity belongs to exactly one owner, decided by the names in its scope:  - An entity that names analysts belongs to those analysts. - Otherwise, an entity that names models belongs to those models. - Otherwise, it is part of the org-level ontology.  An entity is replaced when the selection includes every part of its owner. For example, a file that selects analyst A and model M1 replaces M1&#39;s own entities and all of A&#39;s entities, including A&#39;s entities on models the file never names. It keeps analyst B&#39;s entities on M1, and entities that also name an unselected model or analyst.  #### File format  The file is YAML with the file&#39;s &#x60;selection&#x60;, the &#x60;models&#x60; and &#x60;analysts&#x60; it refers to by alias, and its &#x60;entities&#x60;:  &#x60;&#x60;&#x60;yaml selection: { models: [gtm], analysts: [sales] } models:   gtm: { guid: 3f1c0e2a-…, obj_id: gtm_model }    # used to find the model; not stored analysts:   sales: { id: 9b7d41c0-…, name: Sales analyst }  # used to find the analyst; not stored entities: - id: ctx_2a7c11                                 # a key within this file; not stored   type: BUSINESS_DEFINITION   title: Region   scope: { models: [gtm] }   definition: Region means sales territory, not billing country. - id: ctx_51c3d0   type: NON_SEMANTIC_INSTRUCTION   title: Answer format   scope: { analysts: [sales] }   instruction: Lead with a short table, then one sentence. &#x60;&#x60;&#x60;  The identifiers in the file are for reference only and aren&#39;t stored as written:  - Entity &#x60;id&#x60;s are keys within the file, which references and relationships use to point at each other. The target gives every entity a new ID. - The aliases (&#x60;gtm&#x60;, &#x60;sales&#x60;) only link the entities&#39; scopes to the &#x60;models&#x60; and &#x60;analysts&#x60; entries. - The &#x60;guid&#x60;, &#x60;obj_id&#x60;, &#x60;id&#x60; and &#x60;name&#x60; values under &#x60;models&#x60; and &#x60;analysts&#x60; are only used to find each model and analyst in the target: models by obj_id, then by GUID; analysts by ID, then by name. Stored entities point at the target&#39;s own objects.  #### Validations  The whole file is validated before anything is written, in a dry run and a real import alike. If anything fails, nothing is written and every failure is returned together.  Each failure has one of these reasons:  | Reason | Meaning | |--------|---------| | &#x60;SCHEMA&#x60; | The YAML is invalid, or has an unknown field or a bad value. | | &#x60;VALIDATION&#x60; | A required field is missing, a key is duplicated, the file has no entities, or a limit is passed. | | &#x60;CHAR_LIMIT&#x60; | A field is longer than its limit. | | &#x60;CHAR_BUDGET&#x60; | A scope&#39;s non-semantic instructions or guardrails together exceed their character budget. | | &#x60;SCOPE&#x60; | An entity is outside the file&#39;s selection, is a personal entity, or names a model that isn&#39;t one of its analyst&#39;s models. | | &#x60;UNRESOLVED_SOURCE&#x60; | A model or analyst isn&#39;t found in this environment. | | &#x60;UNRESOLVED_COLUMN&#x60; | A column isn&#39;t found by name in its model. | | &#x60;UNRESOLVED_REFERENCE&#x60; | A reference or relationship names an entity key that isn&#39;t in the file. | | &#x60;INVALID_RELATIONSHIP&#x60; | A relationship isn&#39;t allowed between those kinds of entity, forms a loop, or is part of a chain deeper than 10. | | &#x60;ACCESS_DENIED&#x60; | You can&#39;t write a scope the file involves. |  #### Limits  The current limits, and what a file over each one fails with:  | Limit | Value | Fails with | |-------|-------|------------| | File size | 10 MiB | A &#x60;400&#x60; error, before the file is validated | | Entities per file | 10,000 | &#x60;VALIDATION&#x60; | | Title of an entity | 120 characters | &#x60;CHAR_LIMIT&#x60; | | Any other text field of an entity | 4,000 characters | &#x60;CHAR_LIMIT&#x60; | | &#x60;NON_SEMANTIC_INSTRUCTION&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | &#x60;GUARDRAIL&#x60; entities of one scope, combined | 2,000 characters | &#x60;CHAR_BUDGET&#x60; | | Depth of a chain of relationships | 10 | &#x60;INVALID_RELATIONSHIP&#x60; |  A &#x60;DATA_GUIDE&#x60; entity must also name at least one model and no analyst; otherwise it fails with &#x60;SCOPE&#x60;.  #### Error responses  Problems in the file are not errors: the call returns &#x60;200&#x60; with &#x60;VALIDATION_FAILED&#x60;, and the details are in &#x60;validation_failures&#x60;.  | Code | Description | |------|-------------| | 400  | Bad request — &#x60;dry_run&#x60; is missing, the file is over 10 MiB, or the Org doesn&#39;t use the ontology layer. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the user doesn&#39;t have Spotter access. | | 500  | Unexpected error — include the &#x60;incident_id_guid&#x60; from the error response when contacting support. |  &gt; ###### Important: &gt; Never run with &#x60;dry_run&#x60; set to &#x60;false&#x60; without first checking a dry run. A real import deletes and replaces the part of the ontology the file&#39;s selection covers.  &gt; ###### Note: &gt; - Available from version 27.1.0.cl and later, for Orgs that use the ontology layer. Orgs that store Spotter memory instead use the &#x60;exportMemory&#x60; and &#x60;importMemory&#x60; APIs (deprecated from 27.1.0.cl). &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param importOntologyRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call importOntologyAsync(ImportOntologyRequest importOntologyRequest, final ApiCallback<ImportOntologyResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = importOntologyValidateBeforeCall(importOntologyRequest, _callback);
        Type localVarReturnType = new TypeToken<ImportOntologyResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for loadAnswer
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param answerIdentifier Unique identifier of the answer to load. Use the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; returned by &#x60;getConversation&#x60;. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call loadAnswerCall(String conversationIdentifier, String answerIdentifier, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()))
            .replace("{" + "answer_identifier" + "}", localVarApiClient.escapeString(answerIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call loadAnswerValidateBeforeCall(String conversationIdentifier, String answerIdentifier, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling loadAnswer(Async)");
        }

        // verify the required parameter 'answerIdentifier' is set
        if (answerIdentifier == null) {
            throw new ApiException("Missing the required parameter 'answerIdentifier' when calling loadAnswer(Async)");
        }

        return loadAnswerCall(conversationIdentifier, answerIdentifier, _callback);

    }

    /**
     * 
     *  Loads the full answer payload for a specific answer item in an agent conversation. Returns structured answer data including the TML query, token breakdown, visualization metadata, and agent context state. Pass the &#x60;answer_id&#x60; from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response as the &#x60;answer_identifier&#x60; parameter. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead, which returns answers in the conversation response.  Loads the answer details for a specific answer item in an agent conversation. Returns structured answer data including the TML token list, visualization metadata, and agent context state. Use this endpoint to retrieve the full answer representation for an answer item — for example, to re-render a chart, export a query, or inspect the generated TML.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; - &#x60;answer_identifier&#x60; *(path parameter)*: the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response  If the request is successful, the response contains an &#x60;answer&#x60; object with the following fields:  | Field | Type | Description | |-------|------|-------------| | &#x60;title&#x60; | &#x60;String&#x60; | Display title of the generated answer (e.g., &#x60;\&quot;sales by month\&quot;&#x60;). | | &#x60;description&#x60; | &#x60;String&#x60; | Optional description of the answer. | | &#x60;session_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the session in which this answer was generated. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation sequence number of this answer within the session. | | &#x60;tokens&#x60; | &#x60;[String]&#x60; | Ordered list of TML token strings that make up the answer query (e.g., &#x60;[\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;]&#x60;). | | &#x60;visualization_type&#x60; | &#x60;VizType&#x60; | Suggested visualization type: &#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;. &#x60;null&#x60; if no suggestion is available. | | &#x60;formulas&#x60; | &#x60;[String]&#x60; | List of formula names referenced in the answer. Empty if none are used. | | &#x60;parameters&#x60; | &#x60;[String]&#x60; | List of parameter names applied to the answer. Empty if none are used. | | &#x60;sub_queries&#x60; | &#x60;[JSON]&#x60; | List of sub-query objects used in the answer. Empty if none are present. | | &#x60;ac_state&#x60; | &#x60;ACState&#x60; | Agent context state, including &#x60;transaction_identifier&#x60; and &#x60;generation_number&#x60;, used to correlate this answer with a specific agent turn. |  #### ACState fields  | Field | Type | Description | |-------|------|-------------| | &#x60;transaction_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the agent transaction that produced this answer. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation number within the transaction. |  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;answer\&quot;: {     \&quot;title\&quot;: \&quot;sales by month\&quot;,     \&quot;description\&quot;: \&quot;\&quot;,     \&quot;session_identifier\&quot;: \&quot;7b00b801-73f4-4639-af5e-e775584ceba6\&quot;,     \&quot;generation_number\&quot;: 1,     \&quot;tokens\&quot;: [\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;],     \&quot;visualization_type\&quot;: null,     \&quot;formulas\&quot;: [],     \&quot;parameters\&quot;: [],     \&quot;sub_queries\&quot;: [],     \&quot;ac_state\&quot;: {       \&quot;transaction_identifier\&quot;: \&quot;7f6c9948-b4c7-4098-bb1f-6c67bc0e5699\&quot;,       \&quot;generation_number\&quot;: 1     }   } } &#x60;&#x60;&#x60;  #### Typical usage scenario  1. Call &#x60;getConversation&#x60; to retrieve the full conversation history. 2. Locate an &#x60;AnswerResponseItem&#x60; in &#x60;response_items&#x60; — note its &#x60;answer_id&#x60; field. 3. Call &#x60;loadAnswer&#x60; with the &#x60;conversation_identifier&#x60; and &#x60;answer_id&#x60; as &#x60;answer_identifier&#x60;. 4. The returned &#x60;tokens&#x60; array can be used to open the answer in the ThoughtSpot search interface or rendered as pill chips in the UI.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation or message exists with the given identifiers for the authenticated user. | | 422  | Unprocessable Entity — the message does not contain an answer of the expected type. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; - This endpoint only loads answer-type messages. Other message types are not supported. &gt; - &#x60;visualization_type&#x60; may be &#x60;null&#x60; if the agent did not produce a visualization suggestion for this answer. &gt; - &#x60;formulas&#x60;, &#x60;parameters&#x60;, and &#x60;sub_queries&#x60; are returned as empty arrays when not applicable — they are never &#x60;null&#x60;. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param answerIdentifier Unique identifier of the answer to load. Use the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; returned by &#x60;getConversation&#x60;. (required)
     * @return LoadAnswerResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public LoadAnswerResponse loadAnswer(String conversationIdentifier, String answerIdentifier) throws ApiException {
        ApiResponse<LoadAnswerResponse> localVarResp = loadAnswerWithHttpInfo(conversationIdentifier, answerIdentifier);
        return localVarResp.getData();
    }

    /**
     * 
     *  Loads the full answer payload for a specific answer item in an agent conversation. Returns structured answer data including the TML query, token breakdown, visualization metadata, and agent context state. Pass the &#x60;answer_id&#x60; from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response as the &#x60;answer_identifier&#x60; parameter. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead, which returns answers in the conversation response.  Loads the answer details for a specific answer item in an agent conversation. Returns structured answer data including the TML token list, visualization metadata, and agent context state. Use this endpoint to retrieve the full answer representation for an answer item — for example, to re-render a chart, export a query, or inspect the generated TML.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; - &#x60;answer_identifier&#x60; *(path parameter)*: the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response  If the request is successful, the response contains an &#x60;answer&#x60; object with the following fields:  | Field | Type | Description | |-------|------|-------------| | &#x60;title&#x60; | &#x60;String&#x60; | Display title of the generated answer (e.g., &#x60;\&quot;sales by month\&quot;&#x60;). | | &#x60;description&#x60; | &#x60;String&#x60; | Optional description of the answer. | | &#x60;session_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the session in which this answer was generated. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation sequence number of this answer within the session. | | &#x60;tokens&#x60; | &#x60;[String]&#x60; | Ordered list of TML token strings that make up the answer query (e.g., &#x60;[\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;]&#x60;). | | &#x60;visualization_type&#x60; | &#x60;VizType&#x60; | Suggested visualization type: &#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;. &#x60;null&#x60; if no suggestion is available. | | &#x60;formulas&#x60; | &#x60;[String]&#x60; | List of formula names referenced in the answer. Empty if none are used. | | &#x60;parameters&#x60; | &#x60;[String]&#x60; | List of parameter names applied to the answer. Empty if none are used. | | &#x60;sub_queries&#x60; | &#x60;[JSON]&#x60; | List of sub-query objects used in the answer. Empty if none are present. | | &#x60;ac_state&#x60; | &#x60;ACState&#x60; | Agent context state, including &#x60;transaction_identifier&#x60; and &#x60;generation_number&#x60;, used to correlate this answer with a specific agent turn. |  #### ACState fields  | Field | Type | Description | |-------|------|-------------| | &#x60;transaction_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the agent transaction that produced this answer. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation number within the transaction. |  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;answer\&quot;: {     \&quot;title\&quot;: \&quot;sales by month\&quot;,     \&quot;description\&quot;: \&quot;\&quot;,     \&quot;session_identifier\&quot;: \&quot;7b00b801-73f4-4639-af5e-e775584ceba6\&quot;,     \&quot;generation_number\&quot;: 1,     \&quot;tokens\&quot;: [\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;],     \&quot;visualization_type\&quot;: null,     \&quot;formulas\&quot;: [],     \&quot;parameters\&quot;: [],     \&quot;sub_queries\&quot;: [],     \&quot;ac_state\&quot;: {       \&quot;transaction_identifier\&quot;: \&quot;7f6c9948-b4c7-4098-bb1f-6c67bc0e5699\&quot;,       \&quot;generation_number\&quot;: 1     }   } } &#x60;&#x60;&#x60;  #### Typical usage scenario  1. Call &#x60;getConversation&#x60; to retrieve the full conversation history. 2. Locate an &#x60;AnswerResponseItem&#x60; in &#x60;response_items&#x60; — note its &#x60;answer_id&#x60; field. 3. Call &#x60;loadAnswer&#x60; with the &#x60;conversation_identifier&#x60; and &#x60;answer_id&#x60; as &#x60;answer_identifier&#x60;. 4. The returned &#x60;tokens&#x60; array can be used to open the answer in the ThoughtSpot search interface or rendered as pill chips in the UI.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation or message exists with the given identifiers for the authenticated user. | | 422  | Unprocessable Entity — the message does not contain an answer of the expected type. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; - This endpoint only loads answer-type messages. Other message types are not supported. &gt; - &#x60;visualization_type&#x60; may be &#x60;null&#x60; if the agent did not produce a visualization suggestion for this answer. &gt; - &#x60;formulas&#x60;, &#x60;parameters&#x60;, and &#x60;sub_queries&#x60; are returned as empty arrays when not applicable — they are never &#x60;null&#x60;. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param answerIdentifier Unique identifier of the answer to load. Use the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; returned by &#x60;getConversation&#x60;. (required)
     * @return ApiResponse&lt;LoadAnswerResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<LoadAnswerResponse> loadAnswerWithHttpInfo(String conversationIdentifier, String answerIdentifier) throws ApiException {
        okhttp3.Call localVarCall = loadAnswerValidateBeforeCall(conversationIdentifier, answerIdentifier, null);
        Type localVarReturnType = new TypeToken<LoadAnswerResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Loads the full answer payload for a specific answer item in an agent conversation. Returns structured answer data including the TML query, token breakdown, visualization metadata, and agent context state. Pass the &#x60;answer_id&#x60; from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response as the &#x60;answer_identifier&#x60; parameter. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.    Version: 26.7.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead, which returns answers in the conversation response.  Loads the answer details for a specific answer item in an agent conversation. Returns structured answer data including the TML token list, visualization metadata, and agent context state. Use this endpoint to retrieve the full answer representation for an answer item — for example, to re-render a chart, export a query, or inspect the generated TML.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation, as returned by &#x60;createAgentConversation&#x60; - &#x60;answer_identifier&#x60; *(path parameter)*: the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; in the &#x60;getConversation&#x60; response  If the request is successful, the response contains an &#x60;answer&#x60; object with the following fields:  | Field | Type | Description | |-------|------|-------------| | &#x60;title&#x60; | &#x60;String&#x60; | Display title of the generated answer (e.g., &#x60;\&quot;sales by month\&quot;&#x60;). | | &#x60;description&#x60; | &#x60;String&#x60; | Optional description of the answer. | | &#x60;session_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the session in which this answer was generated. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation sequence number of this answer within the session. | | &#x60;tokens&#x60; | &#x60;[String]&#x60; | Ordered list of TML token strings that make up the answer query (e.g., &#x60;[\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;]&#x60;). | | &#x60;visualization_type&#x60; | &#x60;VizType&#x60; | Suggested visualization type: &#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;. &#x60;null&#x60; if no suggestion is available. | | &#x60;formulas&#x60; | &#x60;[String]&#x60; | List of formula names referenced in the answer. Empty if none are used. | | &#x60;parameters&#x60; | &#x60;[String]&#x60; | List of parameter names applied to the answer. Empty if none are used. | | &#x60;sub_queries&#x60; | &#x60;[JSON]&#x60; | List of sub-query objects used in the answer. Empty if none are present. | | &#x60;ac_state&#x60; | &#x60;ACState&#x60; | Agent context state, including &#x60;transaction_identifier&#x60; and &#x60;generation_number&#x60;, used to correlate this answer with a specific agent turn. |  #### ACState fields  | Field | Type | Description | |-------|------|-------------| | &#x60;transaction_identifier&#x60; | &#x60;String&#x60; | Unique identifier of the agent transaction that produced this answer. | | &#x60;generation_number&#x60; | &#x60;Int&#x60; | Generation number within the transaction. |  #### Example request  &#x60;&#x60;&#x60;bash GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details &#x60;&#x60;&#x60;  #### Example response  &#x60;&#x60;&#x60;json {   \&quot;answer\&quot;: {     \&quot;title\&quot;: \&quot;sales by month\&quot;,     \&quot;description\&quot;: \&quot;\&quot;,     \&quot;session_identifier\&quot;: \&quot;7b00b801-73f4-4639-af5e-e775584ceba6\&quot;,     \&quot;generation_number\&quot;: 1,     \&quot;tokens\&quot;: [\&quot;[sales]\&quot;, \&quot;[date].&#39;monthly&#39;\&quot;],     \&quot;visualization_type\&quot;: null,     \&quot;formulas\&quot;: [],     \&quot;parameters\&quot;: [],     \&quot;sub_queries\&quot;: [],     \&quot;ac_state\&quot;: {       \&quot;transaction_identifier\&quot;: \&quot;7f6c9948-b4c7-4098-bb1f-6c67bc0e5699\&quot;,       \&quot;generation_number\&quot;: 1     }   } } &#x60;&#x60;&#x60;  #### Typical usage scenario  1. Call &#x60;getConversation&#x60; to retrieve the full conversation history. 2. Locate an &#x60;AnswerResponseItem&#x60; in &#x60;response_items&#x60; — note its &#x60;answer_id&#x60; field. 3. Call &#x60;loadAnswer&#x60; with the &#x60;conversation_identifier&#x60; and &#x60;answer_id&#x60; as &#x60;answer_identifier&#x60;. 4. The returned &#x60;tokens&#x60; array can be used to open the answer in the ThoughtSpot search interface or rendered as pill chips in the UI.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. | | 404  | Not Found — no conversation or message exists with the given identifiers for the authenticated user. | | 422  | Unprocessable Entity — the message does not contain an answer of the expected type. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; - This endpoint only loads answer-type messages. Other message types are not supported. &gt; - &#x60;visualization_type&#x60; may be &#x60;null&#x60; if the agent did not produce a visualization suggestion for this answer. &gt; - &#x60;formulas&#x60;, &#x60;parameters&#x60;, and &#x60;sub_queries&#x60; are returned as empty arrays when not applicable — they are never &#x60;null&#x60;. &gt; - Available from version 26.7.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param answerIdentifier Unique identifier of the answer to load. Use the &#x60;answer_id&#x60; field from an &#x60;AnswerResponseItem&#x60; returned by &#x60;getConversation&#x60;. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call loadAnswerAsync(String conversationIdentifier, String answerIdentifier, final ApiCallback<LoadAnswerResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = loadAnswerValidateBeforeCall(conversationIdentifier, answerIdentifier, _callback);
        Type localVarReturnType = new TypeToken<LoadAnswerResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for queryGetDecomposedQuery
     * @param queryGetDecomposedQueryRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call queryGetDecomposedQueryCall(QueryGetDecomposedQueryRequest queryGetDecomposedQueryRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = queryGetDecomposedQueryRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/analytical-questions";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call queryGetDecomposedQueryValidateBeforeCall(QueryGetDecomposedQueryRequest queryGetDecomposedQueryRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'queryGetDecomposedQueryRequest' is set
        if (queryGetDecomposedQueryRequest == null) {
            throw new ApiException("Missing the required parameter 'queryGetDecomposedQueryRequest' when calling queryGetDecomposedQuery(Async)");
        }

        return queryGetDecomposedQueryCall(queryGetDecomposedQueryRequest, _callback);

    }

    /**
     * 
     *  Version: 10.7.0.cl or later        
     * @param queryGetDecomposedQueryRequest  (required)
     * @return EurekaDecomposeQueryResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public EurekaDecomposeQueryResponse queryGetDecomposedQuery(QueryGetDecomposedQueryRequest queryGetDecomposedQueryRequest) throws ApiException {
        ApiResponse<EurekaDecomposeQueryResponse> localVarResp = queryGetDecomposedQueryWithHttpInfo(queryGetDecomposedQueryRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.7.0.cl or later        
     * @param queryGetDecomposedQueryRequest  (required)
     * @return ApiResponse&lt;EurekaDecomposeQueryResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<EurekaDecomposeQueryResponse> queryGetDecomposedQueryWithHttpInfo(QueryGetDecomposedQueryRequest queryGetDecomposedQueryRequest) throws ApiException {
        okhttp3.Call localVarCall = queryGetDecomposedQueryValidateBeforeCall(queryGetDecomposedQueryRequest, null);
        Type localVarReturnType = new TypeToken<EurekaDecomposeQueryResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.7.0.cl or later        
     * @param queryGetDecomposedQueryRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call queryGetDecomposedQueryAsync(QueryGetDecomposedQueryRequest queryGetDecomposedQueryRequest, final ApiCallback<EurekaDecomposeQueryResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = queryGetDecomposedQueryValidateBeforeCall(queryGetDecomposedQueryRequest, _callback);
        Type localVarReturnType = new TypeToken<EurekaDecomposeQueryResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchAnalysts
     * @param searchAnalystsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAnalystsCall(SearchAnalystsRequest searchAnalystsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = searchAnalystsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/analysts/search";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call searchAnalystsValidateBeforeCall(SearchAnalystsRequest searchAnalystsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchAnalystsRequest' is set
        if (searchAnalystsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchAnalystsRequest' when calling searchAnalysts(Async)");
        }

        return searchAnalystsCall(searchAnalystsRequest, _callback);

    }

    /**
     * 
     *  Searches Spotter Analysts. Two modes: - Fetch mode: when &#x60;analyst_identifier&#x60; is provided, the response contains   exactly that analyst and all other filters are ignored. - List mode: returns a paginated list of analysts visible to the caller,   optionally filtered by a case-insensitive substring match on the   analyst name (&#x60;query&#x60;) and by ownership (&#x60;type&#x60;). Results are ordered   by most recently accessed. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Searches Spotter Analysts. Use this endpoint to page through the analysts visible to you, or to fetch a single analyst by its identifier.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges. Use a bearer token for the Org whose analysts should be searched.  #### Usage guidelines  The endpoint operates in one of two modes:  **Fetch mode** — when &#x60;analyst_identifier&#x60; is provided, the response contains exactly that analyst (&#x60;total_size&#x60; is 1) and all other filters are ignored. The caller must have access to the analyst (owner, shared with, or admin/Spotter-management privileges).  **List mode** — when &#x60;analyst_identifier&#x60; is omitted, the response is a paginated list of analysts the caller can see, ordered by most recently accessed:  - &#x60;record_size&#x60; (optional): number of records per page. Default 50, between 1 and 500. - &#x60;record_offset&#x60; (optional): zero-based index of the first record. Default 0, maximum 10000. - &#x60;query&#x60; (optional): case-insensitive substring match applied to the analyst **name only**. - &#x60;type&#x60; (optional): ownership filter — &#x60;ALL&#x60; (default; created by or shared with me), &#x60;CREATED_BY_ME&#x60;, or &#x60;SHARED_TO_ME&#x60;.  The response contains &#x60;analysts&#x60; — the page of matching analysts — and &#x60;total_size&#x60;, the total number of matches before pagination. Each analyst includes its &#x60;id&#x60;, &#x60;name&#x60;, &#x60;description&#x60;, &#x60;instructions&#x60;, &#x60;sources&#x60; (with &#x60;id&#x60;, &#x60;type&#x60;, and display &#x60;name&#x60;), enriched &#x60;mcp_connectors&#x60; (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;icon_url&#x60;), &#x60;icon_id&#x60;, &#x60;starter_prompts&#x60; (including the server-managed fixed prompt, marked &#x60;is_fixed&#x60;), &#x60;updated_time_in_millis&#x60; and &#x60;last_accessed_time_in_millis&#x60; (epoch milliseconds), and &#x60;created_by&#x60; / &#x60;updated_by&#x60; user references (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;display_name&#x60;).  #### Error conditions  - &#x60;403&#x60; — missing privileges, or (fetch mode) no access to the requested analyst. - &#x60;404&#x60; — (fetch mode) no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as &#x60;record_size&#x60; or &#x60;record_offset&#x60; out of range.      
     * @param searchAnalystsRequest  (required)
     * @return AnalystSearchResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AnalystSearchResponse searchAnalysts(SearchAnalystsRequest searchAnalystsRequest) throws ApiException {
        ApiResponse<AnalystSearchResponse> localVarResp = searchAnalystsWithHttpInfo(searchAnalystsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Searches Spotter Analysts. Two modes: - Fetch mode: when &#x60;analyst_identifier&#x60; is provided, the response contains   exactly that analyst and all other filters are ignored. - List mode: returns a paginated list of analysts visible to the caller,   optionally filtered by a case-insensitive substring match on the   analyst name (&#x60;query&#x60;) and by ownership (&#x60;type&#x60;). Results are ordered   by most recently accessed. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Searches Spotter Analysts. Use this endpoint to page through the analysts visible to you, or to fetch a single analyst by its identifier.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges. Use a bearer token for the Org whose analysts should be searched.  #### Usage guidelines  The endpoint operates in one of two modes:  **Fetch mode** — when &#x60;analyst_identifier&#x60; is provided, the response contains exactly that analyst (&#x60;total_size&#x60; is 1) and all other filters are ignored. The caller must have access to the analyst (owner, shared with, or admin/Spotter-management privileges).  **List mode** — when &#x60;analyst_identifier&#x60; is omitted, the response is a paginated list of analysts the caller can see, ordered by most recently accessed:  - &#x60;record_size&#x60; (optional): number of records per page. Default 50, between 1 and 500. - &#x60;record_offset&#x60; (optional): zero-based index of the first record. Default 0, maximum 10000. - &#x60;query&#x60; (optional): case-insensitive substring match applied to the analyst **name only**. - &#x60;type&#x60; (optional): ownership filter — &#x60;ALL&#x60; (default; created by or shared with me), &#x60;CREATED_BY_ME&#x60;, or &#x60;SHARED_TO_ME&#x60;.  The response contains &#x60;analysts&#x60; — the page of matching analysts — and &#x60;total_size&#x60;, the total number of matches before pagination. Each analyst includes its &#x60;id&#x60;, &#x60;name&#x60;, &#x60;description&#x60;, &#x60;instructions&#x60;, &#x60;sources&#x60; (with &#x60;id&#x60;, &#x60;type&#x60;, and display &#x60;name&#x60;), enriched &#x60;mcp_connectors&#x60; (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;icon_url&#x60;), &#x60;icon_id&#x60;, &#x60;starter_prompts&#x60; (including the server-managed fixed prompt, marked &#x60;is_fixed&#x60;), &#x60;updated_time_in_millis&#x60; and &#x60;last_accessed_time_in_millis&#x60; (epoch milliseconds), and &#x60;created_by&#x60; / &#x60;updated_by&#x60; user references (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;display_name&#x60;).  #### Error conditions  - &#x60;403&#x60; — missing privileges, or (fetch mode) no access to the requested analyst. - &#x60;404&#x60; — (fetch mode) no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as &#x60;record_size&#x60; or &#x60;record_offset&#x60; out of range.      
     * @param searchAnalystsRequest  (required)
     * @return ApiResponse&lt;AnalystSearchResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AnalystSearchResponse> searchAnalystsWithHttpInfo(SearchAnalystsRequest searchAnalystsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchAnalystsValidateBeforeCall(searchAnalystsRequest, null);
        Type localVarReturnType = new TypeToken<AnalystSearchResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Searches Spotter Analysts. Two modes: - Fetch mode: when &#x60;analyst_identifier&#x60; is provided, the response contains   exactly that analyst and all other filters are ignored. - List mode: returns a paginated list of analysts visible to the caller,   optionally filtered by a case-insensitive substring match on the   analyst name (&#x60;query&#x60;) and by ownership (&#x60;type&#x60;). Results are ordered   by most recently accessed. Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Searches Spotter Analysts. Use this endpoint to page through the analysts visible to you, or to fetch a single analyst by its identifier.  Requires at least one of &#x60;ADMINISTRATION&#x60;, &#x60;CAN_MANAGE_SPOTTER&#x60;, or &#x60;CAN_USE_SPOTTER&#x60; privileges. Use a bearer token for the Org whose analysts should be searched.  #### Usage guidelines  The endpoint operates in one of two modes:  **Fetch mode** — when &#x60;analyst_identifier&#x60; is provided, the response contains exactly that analyst (&#x60;total_size&#x60; is 1) and all other filters are ignored. The caller must have access to the analyst (owner, shared with, or admin/Spotter-management privileges).  **List mode** — when &#x60;analyst_identifier&#x60; is omitted, the response is a paginated list of analysts the caller can see, ordered by most recently accessed:  - &#x60;record_size&#x60; (optional): number of records per page. Default 50, between 1 and 500. - &#x60;record_offset&#x60; (optional): zero-based index of the first record. Default 0, maximum 10000. - &#x60;query&#x60; (optional): case-insensitive substring match applied to the analyst **name only**. - &#x60;type&#x60; (optional): ownership filter — &#x60;ALL&#x60; (default; created by or shared with me), &#x60;CREATED_BY_ME&#x60;, or &#x60;SHARED_TO_ME&#x60;.  The response contains &#x60;analysts&#x60; — the page of matching analysts — and &#x60;total_size&#x60;, the total number of matches before pagination. Each analyst includes its &#x60;id&#x60;, &#x60;name&#x60;, &#x60;description&#x60;, &#x60;instructions&#x60;, &#x60;sources&#x60; (with &#x60;id&#x60;, &#x60;type&#x60;, and display &#x60;name&#x60;), enriched &#x60;mcp_connectors&#x60; (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;icon_url&#x60;), &#x60;icon_id&#x60;, &#x60;starter_prompts&#x60; (including the server-managed fixed prompt, marked &#x60;is_fixed&#x60;), &#x60;updated_time_in_millis&#x60; and &#x60;last_accessed_time_in_millis&#x60; (epoch milliseconds), and &#x60;created_by&#x60; / &#x60;updated_by&#x60; user references (with &#x60;id&#x60;, &#x60;name&#x60;, and &#x60;display_name&#x60;).  #### Error conditions  - &#x60;403&#x60; — missing privileges, or (fetch mode) no access to the requested analyst. - &#x60;404&#x60; — (fetch mode) no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as &#x60;record_size&#x60; or &#x60;record_offset&#x60; out of range.      
     * @param searchAnalystsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAnalystsAsync(SearchAnalystsRequest searchAnalystsRequest, final ApiCallback<AnalystSearchResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchAnalystsValidateBeforeCall(searchAnalystsRequest, _callback);
        Type localVarReturnType = new TypeToken<AnalystSearchResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchUsageData
     * @param searchUsageDataRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchUsageDataCall(SearchUsageDataRequest searchUsageDataRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = searchUsageDataRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/usage-data/search";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call searchUsageDataValidateBeforeCall(SearchUsageDataRequest searchUsageDataRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUsageDataRequest' is set
        if (searchUsageDataRequest == null) {
            throw new ApiException("Missing the required parameter 'searchUsageDataRequest' when calling searchUsageData(Async)");
        }

        return searchUsageDataCall(searchUsageDataRequest, _callback);

    }

    /**
     * 
     *  Retrieves Spotter usage pools: the question allowance configured for each user, user group, or Org and how much of it has been consumed. Pass &#x60;keys&#x60; to fetch specific pools, or omit it to fetch every pool on the cluster. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves Spotter usage pools. A usage pool is the Spotter question allowance configured for a user, user group, or Org, together with how many questions have been consumed from it. Use this API to monitor usage across your users, for example to find pools that are close to their limit.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  A cluster meters Spotter usage at exactly one scope: per user, per user group, or per Org. Every pool on a cluster therefore has the same &#x60;entity_type&#x60;.  - To retrieve every pool on the cluster, send an empty request body. - To retrieve specific pools, pass &#x60;keys&#x60;, each with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). Keys that match no pool are omitted from the response.  If the request is successful, the response contains &#x60;usage_data&#x60;, one entry per pool:  - &#x60;key&#x60;: the entity the pool meters. - &#x60;usage&#x60;: questions consumed from the pool. - &#x60;warning_limit&#x60;: usage level at which users are warned. Absent when no warning is configured. - &#x60;limit&#x60;: maximum questions the pool allows. Absent when the pool is unlimited. - &#x60;updated_time_in_millis&#x60; and &#x60;updated_by&#x60;: when and by whom the pool was last configured.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - Use &#x60;getUsageDataForUser&#x60; to see the combined usage of a single user across every pool they draw from.      
     * @param searchUsageDataRequest  (required)
     * @return UsageDataResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public UsageDataResponse searchUsageData(SearchUsageDataRequest searchUsageDataRequest) throws ApiException {
        ApiResponse<UsageDataResponse> localVarResp = searchUsageDataWithHttpInfo(searchUsageDataRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Retrieves Spotter usage pools: the question allowance configured for each user, user group, or Org and how much of it has been consumed. Pass &#x60;keys&#x60; to fetch specific pools, or omit it to fetch every pool on the cluster. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves Spotter usage pools. A usage pool is the Spotter question allowance configured for a user, user group, or Org, together with how many questions have been consumed from it. Use this API to monitor usage across your users, for example to find pools that are close to their limit.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  A cluster meters Spotter usage at exactly one scope: per user, per user group, or per Org. Every pool on a cluster therefore has the same &#x60;entity_type&#x60;.  - To retrieve every pool on the cluster, send an empty request body. - To retrieve specific pools, pass &#x60;keys&#x60;, each with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). Keys that match no pool are omitted from the response.  If the request is successful, the response contains &#x60;usage_data&#x60;, one entry per pool:  - &#x60;key&#x60;: the entity the pool meters. - &#x60;usage&#x60;: questions consumed from the pool. - &#x60;warning_limit&#x60;: usage level at which users are warned. Absent when no warning is configured. - &#x60;limit&#x60;: maximum questions the pool allows. Absent when the pool is unlimited. - &#x60;updated_time_in_millis&#x60; and &#x60;updated_by&#x60;: when and by whom the pool was last configured.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - Use &#x60;getUsageDataForUser&#x60; to see the combined usage of a single user across every pool they draw from.      
     * @param searchUsageDataRequest  (required)
     * @return ApiResponse&lt;UsageDataResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<UsageDataResponse> searchUsageDataWithHttpInfo(SearchUsageDataRequest searchUsageDataRequest) throws ApiException {
        okhttp3.Call localVarCall = searchUsageDataValidateBeforeCall(searchUsageDataRequest, null);
        Type localVarReturnType = new TypeToken<UsageDataResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Retrieves Spotter usage pools: the question allowance configured for each user, user group, or Org and how much of it has been consumed. Pass &#x60;keys&#x60; to fetch specific pools, or omit it to fetch every pool on the cluster. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Retrieves Spotter usage pools. A usage pool is the Spotter question allowance configured for a user, user group, or Org, together with how many questions have been consumed from it. Use this API to monitor usage across your users, for example to find pools that are close to their limit.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  A cluster meters Spotter usage at exactly one scope: per user, per user group, or per Org. Every pool on a cluster therefore has the same &#x60;entity_type&#x60;.  - To retrieve every pool on the cluster, send an empty request body. - To retrieve specific pools, pass &#x60;keys&#x60;, each with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). Keys that match no pool are omitted from the response.  If the request is successful, the response contains &#x60;usage_data&#x60;, one entry per pool:  - &#x60;key&#x60;: the entity the pool meters. - &#x60;usage&#x60;: questions consumed from the pool. - &#x60;warning_limit&#x60;: usage level at which users are warned. Absent when no warning is configured. - &#x60;limit&#x60;: maximum questions the pool allows. Absent when the pool is unlimited. - &#x60;updated_time_in_millis&#x60; and &#x60;updated_by&#x60;: when and by whom the pool was last configured.  #### Error conditions  - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.  &gt; ###### Note: &gt; &gt; - Use &#x60;getUsageDataForUser&#x60; to see the combined usage of a single user across every pool they draw from.      
     * @param searchUsageDataRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchUsageDataAsync(SearchUsageDataRequest searchUsageDataRequest, final ApiCallback<UsageDataResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchUsageDataValidateBeforeCall(searchUsageDataRequest, _callback);
        Type localVarReturnType = new TypeToken<UsageDataResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for sendAgentConversationMessage
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call sendAgentConversationMessageCall(String conversationIdentifier, SendAgentConversationMessageRequest sendAgentConversationMessageRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = sendAgentConversationMessageRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call sendAgentConversationMessageValidateBeforeCall(String conversationIdentifier, SendAgentConversationMessageRequest sendAgentConversationMessageRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling sendAgentConversationMessage(Async)");
        }

        // verify the required parameter 'sendAgentConversationMessageRequest' is set
        if (sendAgentConversationMessageRequest == null) {
            throw new ApiException("Missing the required parameter 'sendAgentConversationMessageRequest' when calling sendAgentConversationMessage(Async)");
        }

        return sendAgentConversationMessageCall(conversationIdentifier, sendAgentConversationMessageRequest, _callback);

    }

    /**
     * 
     *   Version: 26.5.0.cl or later   Sends natural language messages to a Spotter agent conversation and returns the complete response synchronously.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  Use this when you want the finished answer in a single response — a scheduled job, a server-side integration, or any caller that cannot consume Server-Sent Events. For a response that arrives progressively, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the response shape: &#x60;AgentTurnResponse&#x60;, a list of events, on &#x60;V2&#x60;, and &#x60;AgentMessagesResponse&#x60;, a list of messages, on &#x60;V1&#x60;. See the sections below for each version&#39;s requests and responses.  The response is declared as a JSON object, so SDK methods return it untyped. For typed access, deserialize it into the &#x60;SendAgentConversationMessageResponse&#x60; schema, which is one of &#x60;AgentMessagesResponse&#x60; or &#x60;AgentTurnResponse&#x60;.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  The response collects every event of the turn into one &#x60;events&#x60; array, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the response body and in the &#x60;x-conversation-identifier&#x60; response header, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot;,   \&quot;events\&quot;: [     { \&quot;tool_call\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot; } },     { \&quot;progress\&quot;: { \&quot;code\&quot;: \&quot;TML_GEN\&quot;, \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot; } },     { \&quot;tool_result\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;answer\&quot;: { \&quot;session_id\&quot;: \&quot;c5c25b33\&quot; } } },     {       \&quot;event\&quot;: {         \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot; }] }       }     },     { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } }   ] } &#x60;&#x60;&#x60;  This endpoint waits for Spotter to finish, so the request stays open for the length of the turn — commonly 10-60 seconds, longer for a question that runs several queries. Set your client&#39;s read timeout to several minutes; a turn that runs too long is ended with a &#x60;504&#x60;.  &#x60;events&#x60; contains exactly what the streaming endpoint publishes on &#x60;V2&#x60;, in the same order, collected into an array. Every key and its meaning is documented under &#x60;sendAgentConversationMessageStreaming&#x60; — &#x60;event&#x60;, &#x60;tool_call&#x60;, &#x60;progress&#x60;, &#x60;tool_result&#x60;, &#x60;error&#x60; and &#x60;done&#x60;.  To render the answer, concatenate &#x60;parts[].text&#x60; from each &#x60;event&#x60; frame in order, skipping parts marked &#x60;thought: true&#x60; if you do not want to show Spotter&#39;s reasoning. Text is published once — no part repeats content from an earlier one.  A turn that failed carries an &#x60;error&#x60; frame; &#x60;done&#x60; reports that the turn ended, not that it succeeded. An &#x60;event&#x60; can also carry an &#x60;error_code&#x60; when Spotter failed while producing that event; the streaming endpoint explains how the two differ.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     { \&quot;type\&quot;: \&quot;text\&quot;, \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot;, \&quot;metadata\&quot;: {} }   ] } &#x60;&#x60;&#x60;  The response contains a &#x60;messages&#x60; array, in order. Each message has:  - &#x60;type&#x60;: the kind of message — &#x60;text&#x60;, &#x60;answer&#x60;, &#x60;error&#x60;, and others - &#x60;metadata&#x60;: additional information depending on the type (for example, answer metadata includes analytics and visualization details) - the fields of that type: &#x60;text&#x60; for a &#x60;text&#x60; message, &#x60;title&#x60; and &#x60;session_id&#x60; for an &#x60;answer&#x60;, &#x60;code&#x60; and &#x60;message&#x60; for an &#x60;error&#x60;  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                      | |------|----------------------------------------------------------------------------------------------------------------------------------| | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. | | 404  | Not found — on &#x60;V2&#x60;, no conversation with the given identifier exists for this user, or it belongs to another user. | | 504  | Gateway timeout — on &#x60;V2&#x60;, the turn did not finish in the time allowed. Retry, or use &#x60;sendAgentConversationMessageStreaming&#x60; for questions that run long. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - For real-time streamed responses, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageRequest  (required)
     * @return Object
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public Object sendAgentConversationMessage(String conversationIdentifier, SendAgentConversationMessageRequest sendAgentConversationMessageRequest) throws ApiException {
        ApiResponse<Object> localVarResp = sendAgentConversationMessageWithHttpInfo(conversationIdentifier, sendAgentConversationMessageRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *   Version: 26.5.0.cl or later   Sends natural language messages to a Spotter agent conversation and returns the complete response synchronously.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  Use this when you want the finished answer in a single response — a scheduled job, a server-side integration, or any caller that cannot consume Server-Sent Events. For a response that arrives progressively, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the response shape: &#x60;AgentTurnResponse&#x60;, a list of events, on &#x60;V2&#x60;, and &#x60;AgentMessagesResponse&#x60;, a list of messages, on &#x60;V1&#x60;. See the sections below for each version&#39;s requests and responses.  The response is declared as a JSON object, so SDK methods return it untyped. For typed access, deserialize it into the &#x60;SendAgentConversationMessageResponse&#x60; schema, which is one of &#x60;AgentMessagesResponse&#x60; or &#x60;AgentTurnResponse&#x60;.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  The response collects every event of the turn into one &#x60;events&#x60; array, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the response body and in the &#x60;x-conversation-identifier&#x60; response header, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot;,   \&quot;events\&quot;: [     { \&quot;tool_call\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot; } },     { \&quot;progress\&quot;: { \&quot;code\&quot;: \&quot;TML_GEN\&quot;, \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot; } },     { \&quot;tool_result\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;answer\&quot;: { \&quot;session_id\&quot;: \&quot;c5c25b33\&quot; } } },     {       \&quot;event\&quot;: {         \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot; }] }       }     },     { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } }   ] } &#x60;&#x60;&#x60;  This endpoint waits for Spotter to finish, so the request stays open for the length of the turn — commonly 10-60 seconds, longer for a question that runs several queries. Set your client&#39;s read timeout to several minutes; a turn that runs too long is ended with a &#x60;504&#x60;.  &#x60;events&#x60; contains exactly what the streaming endpoint publishes on &#x60;V2&#x60;, in the same order, collected into an array. Every key and its meaning is documented under &#x60;sendAgentConversationMessageStreaming&#x60; — &#x60;event&#x60;, &#x60;tool_call&#x60;, &#x60;progress&#x60;, &#x60;tool_result&#x60;, &#x60;error&#x60; and &#x60;done&#x60;.  To render the answer, concatenate &#x60;parts[].text&#x60; from each &#x60;event&#x60; frame in order, skipping parts marked &#x60;thought: true&#x60; if you do not want to show Spotter&#39;s reasoning. Text is published once — no part repeats content from an earlier one.  A turn that failed carries an &#x60;error&#x60; frame; &#x60;done&#x60; reports that the turn ended, not that it succeeded. An &#x60;event&#x60; can also carry an &#x60;error_code&#x60; when Spotter failed while producing that event; the streaming endpoint explains how the two differ.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     { \&quot;type\&quot;: \&quot;text\&quot;, \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot;, \&quot;metadata\&quot;: {} }   ] } &#x60;&#x60;&#x60;  The response contains a &#x60;messages&#x60; array, in order. Each message has:  - &#x60;type&#x60;: the kind of message — &#x60;text&#x60;, &#x60;answer&#x60;, &#x60;error&#x60;, and others - &#x60;metadata&#x60;: additional information depending on the type (for example, answer metadata includes analytics and visualization details) - the fields of that type: &#x60;text&#x60; for a &#x60;text&#x60; message, &#x60;title&#x60; and &#x60;session_id&#x60; for an &#x60;answer&#x60;, &#x60;code&#x60; and &#x60;message&#x60; for an &#x60;error&#x60;  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                      | |------|----------------------------------------------------------------------------------------------------------------------------------| | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. | | 404  | Not found — on &#x60;V2&#x60;, no conversation with the given identifier exists for this user, or it belongs to another user. | | 504  | Gateway timeout — on &#x60;V2&#x60;, the turn did not finish in the time allowed. Retry, or use &#x60;sendAgentConversationMessageStreaming&#x60; for questions that run long. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - For real-time streamed responses, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageRequest  (required)
     * @return ApiResponse&lt;Object&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Object> sendAgentConversationMessageWithHttpInfo(String conversationIdentifier, SendAgentConversationMessageRequest sendAgentConversationMessageRequest) throws ApiException {
        okhttp3.Call localVarCall = sendAgentConversationMessageValidateBeforeCall(conversationIdentifier, sendAgentConversationMessageRequest, null);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *   Version: 26.5.0.cl or later   Sends natural language messages to a Spotter agent conversation and returns the complete response synchronously.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  Use this when you want the finished answer in a single response — a scheduled job, a server-side integration, or any caller that cannot consume Server-Sent Events. For a response that arrives progressively, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the response shape: &#x60;AgentTurnResponse&#x60;, a list of events, on &#x60;V2&#x60;, and &#x60;AgentMessagesResponse&#x60;, a list of messages, on &#x60;V1&#x60;. See the sections below for each version&#39;s requests and responses.  The response is declared as a JSON object, so SDK methods return it untyped. For typed access, deserialize it into the &#x60;SendAgentConversationMessageResponse&#x60; schema, which is one of &#x60;AgentMessagesResponse&#x60; or &#x60;AgentTurnResponse&#x60;.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  The response collects every event of the turn into one &#x60;events&#x60; array, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the response body and in the &#x60;x-conversation-identifier&#x60; response header, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot;,   \&quot;events\&quot;: [     { \&quot;tool_call\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot; } },     { \&quot;progress\&quot;: { \&quot;code\&quot;: \&quot;TML_GEN\&quot;, \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot; } },     { \&quot;tool_result\&quot;: { \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;, \&quot;answer\&quot;: { \&quot;session_id\&quot;: \&quot;c5c25b33\&quot; } } },     {       \&quot;event\&quot;: {         \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot; }] }       }     },     { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } }   ] } &#x60;&#x60;&#x60;  This endpoint waits for Spotter to finish, so the request stays open for the length of the turn — commonly 10-60 seconds, longer for a question that runs several queries. Set your client&#39;s read timeout to several minutes; a turn that runs too long is ended with a &#x60;504&#x60;.  &#x60;events&#x60; contains exactly what the streaming endpoint publishes on &#x60;V2&#x60;, in the same order, collected into an array. Every key and its meaning is documented under &#x60;sendAgentConversationMessageStreaming&#x60; — &#x60;event&#x60;, &#x60;tool_call&#x60;, &#x60;progress&#x60;, &#x60;tool_result&#x60;, &#x60;error&#x60; and &#x60;done&#x60;.  To render the answer, concatenate &#x60;parts[].text&#x60; from each &#x60;event&#x60; frame in order, skipping parts marked &#x60;thought: true&#x60; if you do not want to show Spotter&#39;s reasoning. Text is published once — no part repeats content from an earlier one.  A turn that failed carries an &#x60;error&#x60; frame; &#x60;done&#x60; reports that the turn ended, not that it succeeded. An &#x60;event&#x60; can also carry an &#x60;error_code&#x60; when Spotter failed while producing that event; the streaming endpoint explains how the two differ.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  ##### Response  &#x60;&#x60;&#x60;json {   \&quot;messages\&quot;: [     { \&quot;type\&quot;: \&quot;text\&quot;, \&quot;text\&quot;: \&quot;Sales were highest in the West.\&quot;, \&quot;metadata\&quot;: {} }   ] } &#x60;&#x60;&#x60;  The response contains a &#x60;messages&#x60; array, in order. Each message has:  - &#x60;type&#x60;: the kind of message — &#x60;text&#x60;, &#x60;answer&#x60;, &#x60;error&#x60;, and others - &#x60;metadata&#x60;: additional information depending on the type (for example, answer metadata includes analytics and visualization details) - the fields of that type: &#x60;text&#x60; for a &#x60;text&#x60; message, &#x60;title&#x60; and &#x60;session_id&#x60; for an &#x60;answer&#x60;, &#x60;code&#x60; and &#x60;message&#x60; for an &#x60;error&#x60;  &lt;/details&gt;  #### Error responses  | Code | Description                                                                                                                      | |------|----------------------------------------------------------------------------------------------------------------------------------| | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. | | 404  | Not found — on &#x60;V2&#x60;, no conversation with the given identifier exists for this user, or it belongs to another user. | | 504  | Gateway timeout — on &#x60;V2&#x60;, the turn did not finish in the time allowed. Retry, or use &#x60;sendAgentConversationMessageStreaming&#x60; for questions that run long. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - For real-time streamed responses, use &#x60;sendAgentConversationMessageStreaming&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call sendAgentConversationMessageAsync(String conversationIdentifier, SendAgentConversationMessageRequest sendAgentConversationMessageRequest, final ApiCallback<Object> _callback) throws ApiException {

        okhttp3.Call localVarCall = sendAgentConversationMessageValidateBeforeCall(conversationIdentifier, sendAgentConversationMessageRequest, _callback);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for sendAgentConversationMessageStreaming
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageStreamingRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call sendAgentConversationMessageStreamingCall(String conversationIdentifier, SendAgentConversationMessageStreamingRequest sendAgentConversationMessageStreamingRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = sendAgentConversationMessageStreamingRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call sendAgentConversationMessageStreamingValidateBeforeCall(String conversationIdentifier, SendAgentConversationMessageStreamingRequest sendAgentConversationMessageStreamingRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling sendAgentConversationMessageStreaming(Async)");
        }

        // verify the required parameter 'sendAgentConversationMessageStreamingRequest' is set
        if (sendAgentConversationMessageStreamingRequest == null) {
            throw new ApiException("Missing the required parameter 'sendAgentConversationMessageStreamingRequest' when calling sendAgentConversationMessageStreaming(Async)");
        }

        return sendAgentConversationMessageStreamingCall(conversationIdentifier, sendAgentConversationMessageStreamingRequest, _callback);

    }

    /**
     * 
     *   Version: 26.5.0.cl or later   Sends one or more natural language messages to a Spotter agent conversation and returns the response as a real-time Server-Sent Events stream.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the events the stream carries. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Each event is a single JSON object with one top-level key, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the &#x60;x-conversation-identifier&#x60; response header and in the final &#x60;done&#x60; event, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each event is a &#x60;data:&#x60; line carrying a single JSON object, with exactly one top-level key:  | Key           | Meaning                                                             | | ------------- | ------------------------------------------------------------------- | | &#x60;event&#x60;       | Text from Spotter — its reasoning or its answer.                    | | &#x60;tool_call&#x60;   | Spotter started a step, such as querying a data source.             | | &#x60;progress&#x60;    | A stage of a step in flight, so you can show what Spotter is doing. | | &#x60;tool_result&#x60; | A step finished; carries its result, including any answer produced. | | &#x60;error&#x60;       | The turn failed.                                                    | | &#x60;done&#x60;        | End of turn. Always last.                                           |  A turn that queries data runs them in this order:  &#x60;&#x60;&#x60; tool_call  →  progress (several)  →  tool_result  →  event (the answer text)  →  done &#x60;&#x60;&#x60;  &#x60;tool_call&#x60;, &#x60;progress&#x60; and &#x60;tool_result&#x60; for one step share a &#x60;tool_call_id&#x60;, so you can group them. A turn may run several steps, or none.  Ignore any key you don&#39;t recognise — new event types may be added.  Lines beginning with &#x60;:&#x60; are SSE keep-alive comments. They carry no data and exist only to hold the connection open while Spotter is thinking — standard SSE clients discard them automatically, and a hand-written client should skip any line starting with &#x60;:&#x60;.  An event with content has the shape:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;partial\&quot;: true,     \&quot;content\&quot;: {       \&quot;role\&quot;: \&quot;model\&quot;,       \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot; asking for data\&quot;, \&quot;thought\&quot;: true }]     }   } } &#x60;&#x60;&#x60;  - &#x60;parts[].text&#x60; carries the text to render. Text arrives incrementally, so concatenate parts in the order received. - &#x60;parts[].thought&#x60; is &#x60;true&#x60; when the text is Spotter&#39;s reasoning rather than its answer. Use it to render reasoning separately, or to hide it. - &#x60;partial&#x60; is &#x60;true&#x60; for an incremental chunk and &#x60;false&#x60; for a frame that restates the accumulated text of a completed segment. - &#x60;invocation_id&#x60; is stable for one turn; &#x60;id&#x60; identifies a single event.  ###### Steps: tool_call, progress, tool_result  When Spotter needs to do something — query a data source, run code — it reports the step as it happens.  **&#x60;tool_call&#x60;** announces the step and the arguments it ran with:  &#x60;&#x60;&#x60;json {   \&quot;tool_call\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;args\&quot;: {       \&quot;dataset_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;english_query\&quot;: \&quot;total sales by region last quarter\&quot;     }   } } &#x60;&#x60;&#x60;  **&#x60;progress&#x60;** reports each stage while the step runs:  &#x60;&#x60;&#x60;json {   \&quot;progress\&quot;: {     \&quot;code\&quot;: \&quot;ANSWER_GEN\&quot;,     \&quot;message\&quot;: \&quot;Verifying results with the Trust Layer\&quot;,     \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot;   } } &#x60;&#x60;&#x60;  &#x60;message&#x60; is human-facing text you can show directly; it is absent for stages that have none. Treat an unfamiliar &#x60;code&#x60; as \&quot;still working\&quot; rather than an error.  **&#x60;tool_result&#x60;** carries what the step produced:  &#x60;&#x60;&#x60;json {   \&quot;tool_result\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;is_error\&quot;: false,     \&quot;text\&quot;: \&quot;**total sales by region last quarter**\\nTML query: &#x60;[sales] [region] [date] &#x3D; &#39;last quarter&#39;&#x60;\\n...\&quot;,     \&quot;answer\&quot;: {       \&quot;title\&quot;: \&quot;total sales by region last quarter\&quot;,       \&quot;session_id\&quot;: \&quot;c5c25b33-74b8-4e83-b7f3-f7f384323903\&quot;,       \&quot;gen_no\&quot;: 2,       \&quot;transaction_id\&quot;: \&quot;6fafbc09-1b08-4c49-a017-fa331612a76f\&quot;,       \&quot;worksheet_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;sage_query\&quot;: \&quot;[sales] [region] [date] &#x3D; &#39;last quarter&#39;\&quot;,       \&quot;visualization\&quot;: { \&quot;chart_type\&quot;: \&quot;ADVANCED_COLUMN\&quot; },       \&quot;table_data\&quot;: { \&quot;total_rows\&quot;: 5, \&quot;columns\&quot;: [{ \&quot;name\&quot;: \&quot;region\&quot;, \&quot;type\&quot;: \&quot;ATTRIBUTE\&quot; }] }     }   } } &#x60;&#x60;&#x60;  - &#x60;text&#x60; is the step&#39;s own human-readable summary. For a data query it includes a sample of the rows — a sample, not the result set; read &#x60;answer.table_data.total_rows&#x60; for the true count. - &#x60;answer&#x60; is present when the step produced a ThoughtSpot answer. Use &#x60;session_id&#x60; with &#x60;gen_no&#x60; to fetch or deep-link it, and &#x60;sage_query&#x60; to show how the question was interpreted. - &#x60;is_error&#x60; is &#x60;true&#x60; when the step failed. Spotter usually explains the failure in the text that follows, so this is a signal to read rather than a reason to stop.  &#x60;args&#x60; and &#x60;answer&#x60; are forwarded as the backend produces them, so both may carry fields not listed here, and may gain more over time. Read the fields you need and ignore the rest.  ###### End of turn  The stream ends with a terminal event:  &#x60;&#x60;&#x60;json { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } } &#x60;&#x60;&#x60;  Nothing follows it. Treat its arrival — not the socket closing — as the signal that the turn is complete: a stream that ends _without_ a &#x60;done&#x60; event was interrupted, and whatever text arrived before it is partial. This is the only way to distinguish a finished answer from a truncated one.  &#x60;done&#x60; reports that the stream completed, not that the turn succeeded; a turn that emitted an &#x60;error&#x60; event still ends with &#x60;done&#x60;. Check for an &#x60;error&#x60; event to determine the outcome.  The &#x60;conversation_identifier&#x60; is repeated here so a client that cannot read response headers — a browser &#x60;EventSource&#x60;, for example — can still continue a conversation it created by omitting the conversation identifier.  ###### Errors during a turn  If the turn fails after streaming has begun, an event carries an error instead of content:  &#x60;&#x60;&#x60;json {   \&quot;error\&quot;: {     \&quot;code\&quot;: \&quot;409\&quot;,     \&quot;source\&quot;: \&quot;transport\&quot;,     \&quot;display_message\&quot;: \&quot;Another request is still running in this conversation.\&quot;,     \&quot;error_bucket\&quot;: \&quot;RETRY\&quot;   } } &#x60;&#x60;&#x60;  Render &#x60;display_message&#x60;. &#x60;code&#x60; is always a string; quote it when reporting an issue. Branch on &#x60;error_bucket&#x60;: &#x60;RETRY&#x60; (retry the request), &#x60;REFRESH&#x60; (reload and retry), &#x60;NEW_CHAT&#x60; (start a new conversation), &#x60;SUPPORT&#x60; (contact support). Treat any unrecognized value as &#x60;SUPPORT&#x60;.  A conversation that does not exist, or that belongs to another user, is reported the same way: an &#x60;error&#x60; event with &#x60;code&#x60; &#x60;\&quot;404\&quot;&#x60; and &#x60;error_bucket&#x60; &#x60;NEW_CHAT&#x60;, after a &#x60;200&#x60; response has started. The two cases cannot be told apart.  A failure at the transport layer after streaming has begun cannot be surfaced as an HTTP error; in that case the stream will end with only a &#x60;done&#x60; event and no &#x60;error&#x60; event.  A failure can also be reported on an &#x60;event&#x60; itself, when Spotter fails while producing that event. Its &#x60;error_code&#x60; is set and its &#x60;parts&#x60; are empty:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;error_code\&quot;: \&quot;MALFORMED_FUNCTION_CALL\&quot;,     \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [] }   } } &#x60;&#x60;&#x60;  The two report different things:  | Where                     | What failed                                                                   | What to do                                                                   | | ------------------------- | ----------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | | &#x60;error&#x60; frame             | The turn as a whole. Carries &#x60;display_message&#x60; and &#x60;error_bucket&#x60;.            | Show &#x60;display_message&#x60; and act on &#x60;error_bucket&#x60;.                            | | &#x60;event&#x60; with &#x60;error_code&#x60; | One event, while Spotter was producing it. Carries only the code, no message. | Treat the event as having no text. If an &#x60;error&#x60; frame follows, act on that. |  &#x60;error_code&#x60; is diagnostic, not a fixed set of values: quote it when reporting an issue rather than branching on it.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each line has the form &#x60;data: [{\&quot;type\&quot;: \&quot;...\&quot;, ...}]&#x60; — a JSON array of event objects. Event types include:  - &#x60;ack&#x60;: confirms receipt of the request (&#x60;node_id&#x60;) - &#x60;conv_title&#x60;: conversation title (&#x60;title&#x60;, &#x60;conv_id&#x60;) - &#x60;notification&#x60;: status updates on operations (&#x60;group_id&#x60;, &#x60;metadata&#x60;, &#x60;code&#x60; — e.g. &#x60;TOOL_CALL_NOTIFICATION&#x60;, &#x60;nls_start&#x60;, &#x60;FINAL_RESPONSE_NOTIFICATION&#x60;) - &#x60;text-chunk&#x60;: incremental content chunks (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;format&#x60; and &#x60;type&#x60; such as &#x60;thinking&#x60; or &#x60;text&#x60;, &#x60;content&#x60;) - &#x60;text&#x60;: full text block with same structure as &#x60;text-chunk&#x60; - &#x60;answer&#x60;: structured answer with metadata (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;sage_query&#x60;, &#x60;session_id&#x60;, &#x60;title&#x60;, etc., &#x60;title&#x60;) - &#x60;error&#x60;: if a failure occurs  &lt;/details&gt;  #### Error responses  Errors detected before streaming begins are returned as a normal HTTP response.  | Code | Description                                                                                                                      | | ---- | -------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - The streaming protocol uses Server-Sent Events (SSE). &gt; - For the complete response in a single payload, use &#x60;sendAgentConversationMessage&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageStreamingRequest  (required)
     * @return SendAgentConversationMessageStreaming200Response
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public InputStream sendAgentConversationMessageStreaming(String conversationIdentifier, SendAgentConversationMessageStreamingRequest sendAgentConversationMessageStreamingRequest) throws ApiException {
        InputStream localVarResp = sendAgentConversationMessageStreamingWithHttpInfo(conversationIdentifier, sendAgentConversationMessageStreamingRequest);
        return localVarResp;
    }

    /**
     * 
     *   Version: 26.5.0.cl or later   Sends one or more natural language messages to a Spotter agent conversation and returns the response as a real-time Server-Sent Events stream.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the events the stream carries. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Each event is a single JSON object with one top-level key, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the &#x60;x-conversation-identifier&#x60; response header and in the final &#x60;done&#x60; event, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each event is a &#x60;data:&#x60; line carrying a single JSON object, with exactly one top-level key:  | Key           | Meaning                                                             | | ------------- | ------------------------------------------------------------------- | | &#x60;event&#x60;       | Text from Spotter — its reasoning or its answer.                    | | &#x60;tool_call&#x60;   | Spotter started a step, such as querying a data source.             | | &#x60;progress&#x60;    | A stage of a step in flight, so you can show what Spotter is doing. | | &#x60;tool_result&#x60; | A step finished; carries its result, including any answer produced. | | &#x60;error&#x60;       | The turn failed.                                                    | | &#x60;done&#x60;        | End of turn. Always last.                                           |  A turn that queries data runs them in this order:  &#x60;&#x60;&#x60; tool_call  →  progress (several)  →  tool_result  →  event (the answer text)  →  done &#x60;&#x60;&#x60;  &#x60;tool_call&#x60;, &#x60;progress&#x60; and &#x60;tool_result&#x60; for one step share a &#x60;tool_call_id&#x60;, so you can group them. A turn may run several steps, or none.  Ignore any key you don&#39;t recognise — new event types may be added.  Lines beginning with &#x60;:&#x60; are SSE keep-alive comments. They carry no data and exist only to hold the connection open while Spotter is thinking — standard SSE clients discard them automatically, and a hand-written client should skip any line starting with &#x60;:&#x60;.  An event with content has the shape:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;partial\&quot;: true,     \&quot;content\&quot;: {       \&quot;role\&quot;: \&quot;model\&quot;,       \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot; asking for data\&quot;, \&quot;thought\&quot;: true }]     }   } } &#x60;&#x60;&#x60;  - &#x60;parts[].text&#x60; carries the text to render. Text arrives incrementally, so concatenate parts in the order received. - &#x60;parts[].thought&#x60; is &#x60;true&#x60; when the text is Spotter&#39;s reasoning rather than its answer. Use it to render reasoning separately, or to hide it. - &#x60;partial&#x60; is &#x60;true&#x60; for an incremental chunk and &#x60;false&#x60; for a frame that restates the accumulated text of a completed segment. - &#x60;invocation_id&#x60; is stable for one turn; &#x60;id&#x60; identifies a single event.  ###### Steps: tool_call, progress, tool_result  When Spotter needs to do something — query a data source, run code — it reports the step as it happens.  **&#x60;tool_call&#x60;** announces the step and the arguments it ran with:  &#x60;&#x60;&#x60;json {   \&quot;tool_call\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;args\&quot;: {       \&quot;dataset_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;english_query\&quot;: \&quot;total sales by region last quarter\&quot;     }   } } &#x60;&#x60;&#x60;  **&#x60;progress&#x60;** reports each stage while the step runs:  &#x60;&#x60;&#x60;json {   \&quot;progress\&quot;: {     \&quot;code\&quot;: \&quot;ANSWER_GEN\&quot;,     \&quot;message\&quot;: \&quot;Verifying results with the Trust Layer\&quot;,     \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot;   } } &#x60;&#x60;&#x60;  &#x60;message&#x60; is human-facing text you can show directly; it is absent for stages that have none. Treat an unfamiliar &#x60;code&#x60; as \&quot;still working\&quot; rather than an error.  **&#x60;tool_result&#x60;** carries what the step produced:  &#x60;&#x60;&#x60;json {   \&quot;tool_result\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;is_error\&quot;: false,     \&quot;text\&quot;: \&quot;**total sales by region last quarter**\\nTML query: &#x60;[sales] [region] [date] &#x3D; &#39;last quarter&#39;&#x60;\\n...\&quot;,     \&quot;answer\&quot;: {       \&quot;title\&quot;: \&quot;total sales by region last quarter\&quot;,       \&quot;session_id\&quot;: \&quot;c5c25b33-74b8-4e83-b7f3-f7f384323903\&quot;,       \&quot;gen_no\&quot;: 2,       \&quot;transaction_id\&quot;: \&quot;6fafbc09-1b08-4c49-a017-fa331612a76f\&quot;,       \&quot;worksheet_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;sage_query\&quot;: \&quot;[sales] [region] [date] &#x3D; &#39;last quarter&#39;\&quot;,       \&quot;visualization\&quot;: { \&quot;chart_type\&quot;: \&quot;ADVANCED_COLUMN\&quot; },       \&quot;table_data\&quot;: { \&quot;total_rows\&quot;: 5, \&quot;columns\&quot;: [{ \&quot;name\&quot;: \&quot;region\&quot;, \&quot;type\&quot;: \&quot;ATTRIBUTE\&quot; }] }     }   } } &#x60;&#x60;&#x60;  - &#x60;text&#x60; is the step&#39;s own human-readable summary. For a data query it includes a sample of the rows — a sample, not the result set; read &#x60;answer.table_data.total_rows&#x60; for the true count. - &#x60;answer&#x60; is present when the step produced a ThoughtSpot answer. Use &#x60;session_id&#x60; with &#x60;gen_no&#x60; to fetch or deep-link it, and &#x60;sage_query&#x60; to show how the question was interpreted. - &#x60;is_error&#x60; is &#x60;true&#x60; when the step failed. Spotter usually explains the failure in the text that follows, so this is a signal to read rather than a reason to stop.  &#x60;args&#x60; and &#x60;answer&#x60; are forwarded as the backend produces them, so both may carry fields not listed here, and may gain more over time. Read the fields you need and ignore the rest.  ###### End of turn  The stream ends with a terminal event:  &#x60;&#x60;&#x60;json { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } } &#x60;&#x60;&#x60;  Nothing follows it. Treat its arrival — not the socket closing — as the signal that the turn is complete: a stream that ends _without_ a &#x60;done&#x60; event was interrupted, and whatever text arrived before it is partial. This is the only way to distinguish a finished answer from a truncated one.  &#x60;done&#x60; reports that the stream completed, not that the turn succeeded; a turn that emitted an &#x60;error&#x60; event still ends with &#x60;done&#x60;. Check for an &#x60;error&#x60; event to determine the outcome.  The &#x60;conversation_identifier&#x60; is repeated here so a client that cannot read response headers — a browser &#x60;EventSource&#x60;, for example — can still continue a conversation it created by omitting the conversation identifier.  ###### Errors during a turn  If the turn fails after streaming has begun, an event carries an error instead of content:  &#x60;&#x60;&#x60;json {   \&quot;error\&quot;: {     \&quot;code\&quot;: \&quot;409\&quot;,     \&quot;source\&quot;: \&quot;transport\&quot;,     \&quot;display_message\&quot;: \&quot;Another request is still running in this conversation.\&quot;,     \&quot;error_bucket\&quot;: \&quot;RETRY\&quot;   } } &#x60;&#x60;&#x60;  Render &#x60;display_message&#x60;. &#x60;code&#x60; is always a string; quote it when reporting an issue. Branch on &#x60;error_bucket&#x60;: &#x60;RETRY&#x60; (retry the request), &#x60;REFRESH&#x60; (reload and retry), &#x60;NEW_CHAT&#x60; (start a new conversation), &#x60;SUPPORT&#x60; (contact support). Treat any unrecognized value as &#x60;SUPPORT&#x60;.  A conversation that does not exist, or that belongs to another user, is reported the same way: an &#x60;error&#x60; event with &#x60;code&#x60; &#x60;\&quot;404\&quot;&#x60; and &#x60;error_bucket&#x60; &#x60;NEW_CHAT&#x60;, after a &#x60;200&#x60; response has started. The two cases cannot be told apart.  A failure at the transport layer after streaming has begun cannot be surfaced as an HTTP error; in that case the stream will end with only a &#x60;done&#x60; event and no &#x60;error&#x60; event.  A failure can also be reported on an &#x60;event&#x60; itself, when Spotter fails while producing that event. Its &#x60;error_code&#x60; is set and its &#x60;parts&#x60; are empty:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;error_code\&quot;: \&quot;MALFORMED_FUNCTION_CALL\&quot;,     \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [] }   } } &#x60;&#x60;&#x60;  The two report different things:  | Where                     | What failed                                                                   | What to do                                                                   | | ------------------------- | ----------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | | &#x60;error&#x60; frame             | The turn as a whole. Carries &#x60;display_message&#x60; and &#x60;error_bucket&#x60;.            | Show &#x60;display_message&#x60; and act on &#x60;error_bucket&#x60;.                            | | &#x60;event&#x60; with &#x60;error_code&#x60; | One event, while Spotter was producing it. Carries only the code, no message. | Treat the event as having no text. If an &#x60;error&#x60; frame follows, act on that. |  &#x60;error_code&#x60; is diagnostic, not a fixed set of values: quote it when reporting an issue rather than branching on it.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each line has the form &#x60;data: [{\&quot;type\&quot;: \&quot;...\&quot;, ...}]&#x60; — a JSON array of event objects. Event types include:  - &#x60;ack&#x60;: confirms receipt of the request (&#x60;node_id&#x60;) - &#x60;conv_title&#x60;: conversation title (&#x60;title&#x60;, &#x60;conv_id&#x60;) - &#x60;notification&#x60;: status updates on operations (&#x60;group_id&#x60;, &#x60;metadata&#x60;, &#x60;code&#x60; — e.g. &#x60;TOOL_CALL_NOTIFICATION&#x60;, &#x60;nls_start&#x60;, &#x60;FINAL_RESPONSE_NOTIFICATION&#x60;) - &#x60;text-chunk&#x60;: incremental content chunks (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;format&#x60; and &#x60;type&#x60; such as &#x60;thinking&#x60; or &#x60;text&#x60;, &#x60;content&#x60;) - &#x60;text&#x60;: full text block with same structure as &#x60;text-chunk&#x60; - &#x60;answer&#x60;: structured answer with metadata (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;sage_query&#x60;, &#x60;session_id&#x60;, &#x60;title&#x60;, etc., &#x60;title&#x60;) - &#x60;error&#x60;: if a failure occurs  &lt;/details&gt;  #### Error responses  Errors detected before streaming begins are returned as a normal HTTP response.  | Code | Description                                                                                                                      | | ---- | -------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - The streaming protocol uses Server-Sent Events (SSE). &gt; - For the complete response in a single payload, use &#x60;sendAgentConversationMessage&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageStreamingRequest  (required)
     * @return ApiResponse&lt;SendAgentConversationMessageStreaming200Response&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public InputStream sendAgentConversationMessageStreamingWithHttpInfo(String conversationIdentifier, SendAgentConversationMessageStreamingRequest sendAgentConversationMessageStreamingRequest) throws ApiException {
        okhttp3.Call localVarCall = sendAgentConversationMessageStreamingValidateBeforeCall(conversationIdentifier, sendAgentConversationMessageStreamingRequest, null);
        Type localVarReturnType = new TypeToken<SendAgentConversationMessageStreaming200Response>(){}.getType();
        return localVarApiClient.executeStream(localVarCall, localVarReturnType);
    }
    
    /**
     *  (asynchronously)
     *   Version: 26.5.0.cl or later   Sends one or more natural language messages to a Spotter agent conversation and returns the response as a real-time Server-Sent Events stream.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the metadata object associated with the conversation. The user must have access to the conversation session referenced by &#x60;conversation_identifier&#x60;.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  The two versions differ in the events the stream carries. See the sections below for each version&#39;s requests and responses.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V2&lt;/code&gt;&lt;/summary&gt;  Each event is a single JSON object with one top-level key, and a message can be sent without a conversation identifier to start a new conversation.  Before you send requests, confirm that the cluster&#39;s **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**. If it isn&#39;t, requests return a &#x60;400&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;, or &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; to start a new conversation  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V2\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(required for this version)*: &#x60;V2&#x60;. A request that omits it runs on &#x60;V1&#x60;, the default, so pass it on every request for the conversation. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter, optional)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. Omit the segment — &#x60;POST /api/rest/2.0/ai/agent/conversation/send/stream&#x60; — to ask a one-off question. A conversation is created automatically, and its identifier is returned in the &#x60;x-conversation-identifier&#x60; response header and in the final &#x60;done&#x60; event, so a follow-up can continue it. The new conversation is not saved: it does not appear in &#x60;getConversationList&#x60;, but it can be continued by its identifier. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each event is a &#x60;data:&#x60; line carrying a single JSON object, with exactly one top-level key:  | Key           | Meaning                                                             | | ------------- | ------------------------------------------------------------------- | | &#x60;event&#x60;       | Text from Spotter — its reasoning or its answer.                    | | &#x60;tool_call&#x60;   | Spotter started a step, such as querying a data source.             | | &#x60;progress&#x60;    | A stage of a step in flight, so you can show what Spotter is doing. | | &#x60;tool_result&#x60; | A step finished; carries its result, including any answer produced. | | &#x60;error&#x60;       | The turn failed.                                                    | | &#x60;done&#x60;        | End of turn. Always last.                                           |  A turn that queries data runs them in this order:  &#x60;&#x60;&#x60; tool_call  →  progress (several)  →  tool_result  →  event (the answer text)  →  done &#x60;&#x60;&#x60;  &#x60;tool_call&#x60;, &#x60;progress&#x60; and &#x60;tool_result&#x60; for one step share a &#x60;tool_call_id&#x60;, so you can group them. A turn may run several steps, or none.  Ignore any key you don&#39;t recognise — new event types may be added.  Lines beginning with &#x60;:&#x60; are SSE keep-alive comments. They carry no data and exist only to hold the connection open while Spotter is thinking — standard SSE clients discard them automatically, and a hand-written client should skip any line starting with &#x60;:&#x60;.  An event with content has the shape:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;partial\&quot;: true,     \&quot;content\&quot;: {       \&quot;role\&quot;: \&quot;model\&quot;,       \&quot;parts\&quot;: [{ \&quot;text\&quot;: \&quot; asking for data\&quot;, \&quot;thought\&quot;: true }]     }   } } &#x60;&#x60;&#x60;  - &#x60;parts[].text&#x60; carries the text to render. Text arrives incrementally, so concatenate parts in the order received. - &#x60;parts[].thought&#x60; is &#x60;true&#x60; when the text is Spotter&#39;s reasoning rather than its answer. Use it to render reasoning separately, or to hide it. - &#x60;partial&#x60; is &#x60;true&#x60; for an incremental chunk and &#x60;false&#x60; for a frame that restates the accumulated text of a completed segment. - &#x60;invocation_id&#x60; is stable for one turn; &#x60;id&#x60; identifies a single event.  ###### Steps: tool_call, progress, tool_result  When Spotter needs to do something — query a data source, run code — it reports the step as it happens.  **&#x60;tool_call&#x60;** announces the step and the arguments it ran with:  &#x60;&#x60;&#x60;json {   \&quot;tool_call\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;args\&quot;: {       \&quot;dataset_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;english_query\&quot;: \&quot;total sales by region last quarter\&quot;     }   } } &#x60;&#x60;&#x60;  **&#x60;progress&#x60;** reports each stage while the step runs:  &#x60;&#x60;&#x60;json {   \&quot;progress\&quot;: {     \&quot;code\&quot;: \&quot;ANSWER_GEN\&quot;,     \&quot;message\&quot;: \&quot;Verifying results with the Trust Layer\&quot;,     \&quot;tool_call_id\&quot;: \&quot;toolu_01AMjCrr\&quot;   } } &#x60;&#x60;&#x60;  &#x60;message&#x60; is human-facing text you can show directly; it is absent for stages that have none. Treat an unfamiliar &#x60;code&#x60; as \&quot;still working\&quot; rather than an error.  **&#x60;tool_result&#x60;** carries what the step produced:  &#x60;&#x60;&#x60;json {   \&quot;tool_result\&quot;: {     \&quot;id\&quot;: \&quot;toolu_01AMjCrr\&quot;,     \&quot;name\&quot;: \&quot;spotter_tools_fetch_and_visualize_data\&quot;,     \&quot;is_error\&quot;: false,     \&quot;text\&quot;: \&quot;**total sales by region last quarter**\\nTML query: &#x60;[sales] [region] [date] &#x3D; &#39;last quarter&#39;&#x60;\\n...\&quot;,     \&quot;answer\&quot;: {       \&quot;title\&quot;: \&quot;total sales by region last quarter\&quot;,       \&quot;session_id\&quot;: \&quot;c5c25b33-74b8-4e83-b7f3-f7f384323903\&quot;,       \&quot;gen_no\&quot;: 2,       \&quot;transaction_id\&quot;: \&quot;6fafbc09-1b08-4c49-a017-fa331612a76f\&quot;,       \&quot;worksheet_id\&quot;: \&quot;cd252e5c-b552-49a8-821d-3eadaa049cca\&quot;,       \&quot;sage_query\&quot;: \&quot;[sales] [region] [date] &#x3D; &#39;last quarter&#39;\&quot;,       \&quot;visualization\&quot;: { \&quot;chart_type\&quot;: \&quot;ADVANCED_COLUMN\&quot; },       \&quot;table_data\&quot;: { \&quot;total_rows\&quot;: 5, \&quot;columns\&quot;: [{ \&quot;name\&quot;: \&quot;region\&quot;, \&quot;type\&quot;: \&quot;ATTRIBUTE\&quot; }] }     }   } } &#x60;&#x60;&#x60;  - &#x60;text&#x60; is the step&#39;s own human-readable summary. For a data query it includes a sample of the rows — a sample, not the result set; read &#x60;answer.table_data.total_rows&#x60; for the true count. - &#x60;answer&#x60; is present when the step produced a ThoughtSpot answer. Use &#x60;session_id&#x60; with &#x60;gen_no&#x60; to fetch or deep-link it, and &#x60;sage_query&#x60; to show how the question was interpreted. - &#x60;is_error&#x60; is &#x60;true&#x60; when the step failed. Spotter usually explains the failure in the text that follows, so this is a signal to read rather than a reason to stop.  &#x60;args&#x60; and &#x60;answer&#x60; are forwarded as the backend produces them, so both may carry fields not listed here, and may gain more over time. Read the fields you need and ignore the rest.  ###### End of turn  The stream ends with a terminal event:  &#x60;&#x60;&#x60;json { \&quot;done\&quot;: { \&quot;conversation_identifier\&quot;: \&quot;5612260428840173568\&quot; } } &#x60;&#x60;&#x60;  Nothing follows it. Treat its arrival — not the socket closing — as the signal that the turn is complete: a stream that ends _without_ a &#x60;done&#x60; event was interrupted, and whatever text arrived before it is partial. This is the only way to distinguish a finished answer from a truncated one.  &#x60;done&#x60; reports that the stream completed, not that the turn succeeded; a turn that emitted an &#x60;error&#x60; event still ends with &#x60;done&#x60;. Check for an &#x60;error&#x60; event to determine the outcome.  The &#x60;conversation_identifier&#x60; is repeated here so a client that cannot read response headers — a browser &#x60;EventSource&#x60;, for example — can still continue a conversation it created by omitting the conversation identifier.  ###### Errors during a turn  If the turn fails after streaming has begun, an event carries an error instead of content:  &#x60;&#x60;&#x60;json {   \&quot;error\&quot;: {     \&quot;code\&quot;: \&quot;409\&quot;,     \&quot;source\&quot;: \&quot;transport\&quot;,     \&quot;display_message\&quot;: \&quot;Another request is still running in this conversation.\&quot;,     \&quot;error_bucket\&quot;: \&quot;RETRY\&quot;   } } &#x60;&#x60;&#x60;  Render &#x60;display_message&#x60;. &#x60;code&#x60; is always a string; quote it when reporting an issue. Branch on &#x60;error_bucket&#x60;: &#x60;RETRY&#x60; (retry the request), &#x60;REFRESH&#x60; (reload and retry), &#x60;NEW_CHAT&#x60; (start a new conversation), &#x60;SUPPORT&#x60; (contact support). Treat any unrecognized value as &#x60;SUPPORT&#x60;.  A conversation that does not exist, or that belongs to another user, is reported the same way: an &#x60;error&#x60; event with &#x60;code&#x60; &#x60;\&quot;404\&quot;&#x60; and &#x60;error_bucket&#x60; &#x60;NEW_CHAT&#x60;, after a &#x60;200&#x60; response has started. The two cases cannot be told apart.  A failure at the transport layer after streaming has begun cannot be surfaced as an HTTP error; in that case the stream will end with only a &#x60;done&#x60; event and no &#x60;error&#x60; event.  A failure can also be reported on an &#x60;event&#x60; itself, when Spotter fails while producing that event. Its &#x60;error_code&#x60; is set and its &#x60;parts&#x60; are empty:  &#x60;&#x60;&#x60;json {   \&quot;event\&quot;: {     \&quot;id\&quot;: \&quot;c506785a-0493-4273-97c0-128ab2bdd7aa\&quot;,     \&quot;invocation_id\&quot;: \&quot;e-613f7481-2ddf-4b6b-8b60-5e2d10c8c974\&quot;,     \&quot;error_code\&quot;: \&quot;MALFORMED_FUNCTION_CALL\&quot;,     \&quot;content\&quot;: { \&quot;role\&quot;: \&quot;model\&quot;, \&quot;parts\&quot;: [] }   } } &#x60;&#x60;&#x60;  The two report different things:  | Where                     | What failed                                                                   | What to do                                                                   | | ------------------------- | ----------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | | &#x60;error&#x60; frame             | The turn as a whole. Carries &#x60;display_message&#x60; and &#x60;error_bucket&#x60;.            | Show &#x60;display_message&#x60; and act on &#x60;error_bucket&#x60;.                            | | &#x60;event&#x60; with &#x60;error_code&#x60; | One event, while Spotter was producing it. Carries only the code, no message. | Treat the event as having no text. If an &#x60;error&#x60; frame follows, act on that. |  &#x60;error_code&#x60; is diagnostic, not a fixed set of values: quote it when reporting an issue rather than branching on it.  &lt;/details&gt;  &lt;details&gt; &lt;summary&gt;When &lt;code&gt;spotter_experience_version&lt;/code&gt; is &lt;code&gt;V1&lt;/code&gt;&lt;/summary&gt;  Use this version only if your cluster must stay on the previous experience. New Spotter capabilities ship in &#x60;V2&#x60;.  ##### Request  &#x60;POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream&#x60;  &#x60;&#x60;&#x60;json {   \&quot;spotter_experience_version\&quot;: \&quot;V1\&quot;,   \&quot;messages\&quot;: [\&quot;Which region had the highest sales last quarter?\&quot;] } &#x60;&#x60;&#x60;  - &#x60;spotter_experience_version&#x60; *(optional)*: &#x60;V1&#x60;, the default. A request that omits it runs on this version. - &#x60;conversation_identifier&#x60; *(path parameter, required)*: the conversation to send the messages in, as returned by &#x60;createAgentConversation&#x60;. - &#x60;messages&#x60;: an array of one or more text messages to send to the agent. The messages are sent together as one turn.  Send &#x60;Accept: text/event-stream&#x60; and read the response incrementally. With &#x60;curl&#x60;, use &#x60;-N&#x60; to disable buffering.  ##### Response  Each line has the form &#x60;data: [{\&quot;type\&quot;: \&quot;...\&quot;, ...}]&#x60; — a JSON array of event objects. Event types include:  - &#x60;ack&#x60;: confirms receipt of the request (&#x60;node_id&#x60;) - &#x60;conv_title&#x60;: conversation title (&#x60;title&#x60;, &#x60;conv_id&#x60;) - &#x60;notification&#x60;: status updates on operations (&#x60;group_id&#x60;, &#x60;metadata&#x60;, &#x60;code&#x60; — e.g. &#x60;TOOL_CALL_NOTIFICATION&#x60;, &#x60;nls_start&#x60;, &#x60;FINAL_RESPONSE_NOTIFICATION&#x60;) - &#x60;text-chunk&#x60;: incremental content chunks (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;format&#x60; and &#x60;type&#x60; such as &#x60;thinking&#x60; or &#x60;text&#x60;, &#x60;content&#x60;) - &#x60;text&#x60;: full text block with same structure as &#x60;text-chunk&#x60; - &#x60;answer&#x60;: structured answer with metadata (&#x60;id&#x60;, &#x60;group_id&#x60;, &#x60;metadata&#x60; with &#x60;sage_query&#x60;, &#x60;session_id&#x60;, &#x60;title&#x60;, etc., &#x60;title&#x60;) - &#x60;error&#x60;: if a failure occurs  &lt;/details&gt;  #### Error responses  Errors detected before streaming begins are returned as a normal HTTP response.  | Code | Description                                                                                                                      | | ---- | -------------------------------------------------------------------------------------------------------------------------------- | | 400  | Bad request — &#x60;messages&#x60; is missing or invalid, &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or the conversation identifier is omitted on &#x60;V1&#x60;. | | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                             | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks permission on the referenced conversation. |  &gt; ###### Note: &gt; &gt; - This endpoint is Generally Available from version 26.5.0.cl. &gt; - &#x60;spotter_experience_version&#x60;, the optional conversation identifier and &#x60;V2&#x60; support are in Beta from 26.12.0.cl. &gt; - This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster. &gt; - The streaming protocol uses Server-Sent Events (SSE). &gt; - For the complete response in a single payload, use &#x60;sendAgentConversationMessage&#x60; instead.      
     * @param conversationIdentifier Unique identifier of the conversation. Optional: on V2, omit this path segment to start a new conversation; its identifier is returned in the response and the &#x60;x-conversation-identifier&#x60; header. (required)
     * @param sendAgentConversationMessageStreamingRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call sendAgentConversationMessageStreamingAsync(String conversationIdentifier, SendAgentConversationMessageStreamingRequest sendAgentConversationMessageStreamingRequest, final ApiCallback<SendAgentConversationMessageStreaming200Response> _callback) throws ApiException {

        okhttp3.Call localVarCall = sendAgentConversationMessageStreamingValidateBeforeCall(conversationIdentifier, sendAgentConversationMessageStreamingRequest, _callback);
        Type localVarReturnType = new TypeToken<SendAgentConversationMessageStreaming200Response>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for sendAgentMessage
     * @param conversationIdentifier Unique identifier for the conversation (used to track context) (required)
     * @param sendAgentMessageRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendAgentMessageCall(String conversationIdentifier, SendAgentMessageRequest sendAgentMessageRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = sendAgentMessageRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/{conversation_identifier}/converse"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call sendAgentMessageValidateBeforeCall(String conversationIdentifier, SendAgentMessageRequest sendAgentMessageRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling sendAgentMessage(Async)");
        }

        // verify the required parameter 'sendAgentMessageRequest' is set
        if (sendAgentMessageRequest == null) {
            throw new ApiException("Missing the required parameter 'sendAgentMessageRequest' when calling sendAgentMessage(Async)");
        }

        return sendAgentMessageCall(conversationIdentifier, sendAgentMessageRequest, _callback);

    }

    /**
     * 
     *  Version: 26.2.0.cl or later        
     * @param conversationIdentifier Unique identifier for the conversation (used to track context) (required)
     * @param sendAgentMessageRequest  (required)
     * @return Object
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public Object sendAgentMessage(String conversationIdentifier, SendAgentMessageRequest sendAgentMessageRequest) throws ApiException {
        ApiResponse<Object> localVarResp = sendAgentMessageWithHttpInfo(conversationIdentifier, sendAgentMessageRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 26.2.0.cl or later        
     * @param conversationIdentifier Unique identifier for the conversation (used to track context) (required)
     * @param sendAgentMessageRequest  (required)
     * @return ApiResponse&lt;Object&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<Object> sendAgentMessageWithHttpInfo(String conversationIdentifier, SendAgentMessageRequest sendAgentMessageRequest) throws ApiException {
        okhttp3.Call localVarCall = sendAgentMessageValidateBeforeCall(conversationIdentifier, sendAgentMessageRequest, null);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 26.2.0.cl or later        
     * @param conversationIdentifier Unique identifier for the conversation (used to track context) (required)
     * @param sendAgentMessageRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendAgentMessageAsync(String conversationIdentifier, SendAgentMessageRequest sendAgentMessageRequest, final ApiCallback<Object> _callback) throws ApiException {

        okhttp3.Call localVarCall = sendAgentMessageValidateBeforeCall(conversationIdentifier, sendAgentMessageRequest, _callback);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for sendAgentMessageStreaming
     * @param sendAgentMessageStreamingRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendAgentMessageStreamingCall(SendAgentMessageStreamingRequest sendAgentMessageStreamingRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = sendAgentMessageStreamingRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/converse/sse";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call sendAgentMessageStreamingValidateBeforeCall(SendAgentMessageStreamingRequest sendAgentMessageStreamingRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'sendAgentMessageStreamingRequest' is set
        if (sendAgentMessageStreamingRequest == null) {
            throw new ApiException("Missing the required parameter 'sendAgentMessageStreamingRequest' when calling sendAgentMessageStreaming(Async)");
        }

        return sendAgentMessageStreamingCall(sendAgentMessageStreamingRequest, _callback);

    }

    /**
     * 
     *  Version: 26.2.0.cl or later        
     * @param sendAgentMessageStreamingRequest  (required)
     * @return SendAgentMessageResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public SendAgentMessageResponse sendAgentMessageStreaming(SendAgentMessageStreamingRequest sendAgentMessageStreamingRequest) throws ApiException {
        ApiResponse<SendAgentMessageResponse> localVarResp = sendAgentMessageStreamingWithHttpInfo(sendAgentMessageStreamingRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 26.2.0.cl or later        
     * @param sendAgentMessageStreamingRequest  (required)
     * @return ApiResponse&lt;SendAgentMessageResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<SendAgentMessageResponse> sendAgentMessageStreamingWithHttpInfo(SendAgentMessageStreamingRequest sendAgentMessageStreamingRequest) throws ApiException {
        okhttp3.Call localVarCall = sendAgentMessageStreamingValidateBeforeCall(sendAgentMessageStreamingRequest, null);
        Type localVarReturnType = new TypeToken<SendAgentMessageResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 26.2.0.cl or later        
     * @param sendAgentMessageStreamingRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendAgentMessageStreamingAsync(SendAgentMessageStreamingRequest sendAgentMessageStreamingRequest, final ApiCallback<SendAgentMessageResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = sendAgentMessageStreamingValidateBeforeCall(sendAgentMessageStreamingRequest, _callback);
        Type localVarReturnType = new TypeToken<SendAgentMessageResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for sendMessage
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param sendMessageRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendMessageCall(String conversationIdentifier, SendMessageRequest sendMessageRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = sendMessageRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/conversation/{conversation_identifier}/converse"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call sendMessageValidateBeforeCall(String conversationIdentifier, SendMessageRequest sendMessageRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling sendMessage(Async)");
        }

        // verify the required parameter 'sendMessageRequest' is set
        if (sendMessageRequest == null) {
            throw new ApiException("Missing the required parameter 'sendMessageRequest' when calling sendMessage(Async)");
        }

        return sendMessageCall(conversationIdentifier, sendMessageRequest, _callback);

    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead.  Sends a follow-up message to an existing conversation within the context of a data model.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request. A conversation must first be created using the &#x60;createConversation&#x60; API.  #### Usage guidelines  The request must include: - &#x60;conversation_identifier&#x60;: the unique session ID returned by &#x60;createConversation&#x60; - &#x60;metadata_identifier&#x60;: the unique ID of the data source used for the conversation - &#x60;message&#x60;: a natural language string with the follow-up question  If the request is successful, the API returns an array of response messages, each containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param sendMessageRequest  (required)
     * @return List&lt;ResponseMessage&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public List<ResponseMessage> sendMessage(String conversationIdentifier, SendMessageRequest sendMessageRequest) throws ApiException {
        ApiResponse<List<ResponseMessage>> localVarResp = sendMessageWithHttpInfo(conversationIdentifier, sendMessageRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead.  Sends a follow-up message to an existing conversation within the context of a data model.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request. A conversation must first be created using the &#x60;createConversation&#x60; API.  #### Usage guidelines  The request must include: - &#x60;conversation_identifier&#x60;: the unique session ID returned by &#x60;createConversation&#x60; - &#x60;metadata_identifier&#x60;: the unique ID of the data source used for the conversation - &#x60;message&#x60;: a natural language string with the follow-up question  If the request is successful, the API returns an array of response messages, each containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param sendMessageRequest  (required)
     * @return ApiResponse&lt;List&lt;ResponseMessage&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<List<ResponseMessage>> sendMessageWithHttpInfo(String conversationIdentifier, SendMessageRequest sendMessageRequest) throws ApiException {
        okhttp3.Call localVarCall = sendMessageValidateBeforeCall(conversationIdentifier, sendMessageRequest, null);
        Type localVarReturnType = new TypeToken<List<ResponseMessage>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;sendAgentConversationMessage&#x60; instead.  Sends a follow-up message to an existing conversation within the context of a data model.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request. A conversation must first be created using the &#x60;createConversation&#x60; API.  #### Usage guidelines  The request must include: - &#x60;conversation_identifier&#x60;: the unique session ID returned by &#x60;createConversation&#x60; - &#x60;metadata_identifier&#x60;: the unique ID of the data source used for the conversation - &#x60;message&#x60;: a natural language string with the follow-up question  If the request is successful, the API returns an array of response messages, each containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation. (required)
     * @param sendMessageRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call sendMessageAsync(String conversationIdentifier, SendMessageRequest sendMessageRequest, final ApiCallback<List<ResponseMessage>> _callback) throws ApiException {

        okhttp3.Call localVarCall = sendMessageValidateBeforeCall(conversationIdentifier, sendMessageRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ResponseMessage>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setAgentInstructions
     * @param setAgentInstructionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAgentInstructionsCall(SetAgentInstructionsRequest setAgentInstructionsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = setAgentInstructionsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/instructions/set";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "PUT", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call setAgentInstructionsValidateBeforeCall(SetAgentInstructionsRequest setAgentInstructionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setAgentInstructionsRequest' is set
        if (setAgentInstructionsRequest == null) {
            throw new ApiException("Missing the required parameter 'setAgentInstructionsRequest' when calling setAgentInstructions(Async)");
        }

        return setAgentInstructionsCall(setAgentInstructionsRequest, _callback);

    }

    /**
     * 
     *  Version: 26.6.0.cl or later   Creates or updates the admin instructions for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations. If instructions already exist for the org, they are replaced (upsert semantics).  Requires admin privileges. Only users with org admin access can set agent instructions.  #### Usage guidelines  The request must include:  - &#x60;instructions&#x60;: the instructions text to apply to the agent (maximum 5000 characters)  Instructions are validated against system guardrails before being saved. If the instructions contain content that conflicts with guardrails, the request is rejected with a &#x60;409&#x60; error and the existing instructions remain unchanged.  If the request is successful, the response includes the saved &#x60;AgentInstructions&#x60; record:  - &#x60;id&#x60;: unique identifier of the record - &#x60;instructions&#x60;: the saved instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first created - &#x60;updated_at&#x60;: ISO timestamp of this update - &#x60;last_updated_by&#x60;: user ID of the admin who performed this update  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — the request body is missing required fields or the &#x60;instructions&#x60; field exceeds the maximum allowed length of 5000 characters. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to set agent instructions. | | 409  | Conflict — the provided instructions conflict with system guardrails. Review and revise the instructions text before retrying. | | 500  | Internal server error. |  &gt; ###### Note: &gt; &gt; - This operation uses upsert semantics: it creates the instructions record if none exists, or replaces the existing one. &gt; - Instructions take effect immediately for new conversations created after the update. &gt; - Use &#x60;getAgentInstructions&#x60; to retrieve the current instructions before making changes. &gt; - Available from version 26.6.0.cl and later.      
     * @param setAgentInstructionsRequest  (required)
     * @return AgentInstructions
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public AgentInstructions setAgentInstructions(SetAgentInstructionsRequest setAgentInstructionsRequest) throws ApiException {
        ApiResponse<AgentInstructions> localVarResp = setAgentInstructionsWithHttpInfo(setAgentInstructionsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 26.6.0.cl or later   Creates or updates the admin instructions for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations. If instructions already exist for the org, they are replaced (upsert semantics).  Requires admin privileges. Only users with org admin access can set agent instructions.  #### Usage guidelines  The request must include:  - &#x60;instructions&#x60;: the instructions text to apply to the agent (maximum 5000 characters)  Instructions are validated against system guardrails before being saved. If the instructions contain content that conflicts with guardrails, the request is rejected with a &#x60;409&#x60; error and the existing instructions remain unchanged.  If the request is successful, the response includes the saved &#x60;AgentInstructions&#x60; record:  - &#x60;id&#x60;: unique identifier of the record - &#x60;instructions&#x60;: the saved instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first created - &#x60;updated_at&#x60;: ISO timestamp of this update - &#x60;last_updated_by&#x60;: user ID of the admin who performed this update  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — the request body is missing required fields or the &#x60;instructions&#x60; field exceeds the maximum allowed length of 5000 characters. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to set agent instructions. | | 409  | Conflict — the provided instructions conflict with system guardrails. Review and revise the instructions text before retrying. | | 500  | Internal server error. |  &gt; ###### Note: &gt; &gt; - This operation uses upsert semantics: it creates the instructions record if none exists, or replaces the existing one. &gt; - Instructions take effect immediately for new conversations created after the update. &gt; - Use &#x60;getAgentInstructions&#x60; to retrieve the current instructions before making changes. &gt; - Available from version 26.6.0.cl and later.      
     * @param setAgentInstructionsRequest  (required)
     * @return ApiResponse&lt;AgentInstructions&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AgentInstructions> setAgentInstructionsWithHttpInfo(SetAgentInstructionsRequest setAgentInstructionsRequest) throws ApiException {
        okhttp3.Call localVarCall = setAgentInstructionsValidateBeforeCall(setAgentInstructionsRequest, null);
        Type localVarReturnType = new TypeToken<AgentInstructions>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 26.6.0.cl or later   Creates or updates the admin instructions for the AI agent (Spotter). Admin instructions are tenant- and org-scoped text that guide agent behavior across all conversations. If instructions already exist for the org, they are replaced (upsert semantics).  Requires admin privileges. Only users with org admin access can set agent instructions.  #### Usage guidelines  The request must include:  - &#x60;instructions&#x60;: the instructions text to apply to the agent (maximum 5000 characters)  Instructions are validated against system guardrails before being saved. If the instructions contain content that conflicts with guardrails, the request is rejected with a &#x60;409&#x60; error and the existing instructions remain unchanged.  If the request is successful, the response includes the saved &#x60;AgentInstructions&#x60; record:  - &#x60;id&#x60;: unique identifier of the record - &#x60;instructions&#x60;: the saved instructions text - &#x60;created_at&#x60;: ISO timestamp when the instructions were first created - &#x60;updated_at&#x60;: ISO timestamp of this update - &#x60;last_updated_by&#x60;: user ID of the admin who performed this update  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad request — the request body is missing required fields or the &#x60;instructions&#x60; field exceeds the maximum allowed length of 5000 characters. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have org admin privileges required to set agent instructions. | | 409  | Conflict — the provided instructions conflict with system guardrails. Review and revise the instructions text before retrying. | | 500  | Internal server error. |  &gt; ###### Note: &gt; &gt; - This operation uses upsert semantics: it creates the instructions record if none exists, or replaces the existing one. &gt; - Instructions take effect immediately for new conversations created after the update. &gt; - Use &#x60;getAgentInstructions&#x60; to retrieve the current instructions before making changes. &gt; - Available from version 26.6.0.cl and later.      
     * @param setAgentInstructionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAgentInstructionsAsync(SetAgentInstructionsRequest setAgentInstructionsRequest, final ApiCallback<AgentInstructions> _callback) throws ApiException {

        okhttp3.Call localVarCall = setAgentInstructionsValidateBeforeCall(setAgentInstructionsRequest, _callback);
        Type localVarReturnType = new TypeToken<AgentInstructions>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setNLInstructions
     * @param setNLInstructionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setNLInstructionsCall(SetNLInstructionsRequest setNLInstructionsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = setNLInstructionsRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/instructions/set";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call setNLInstructionsValidateBeforeCall(SetNLInstructionsRequest setNLInstructionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setNLInstructionsRequest' is set
        if (setNLInstructionsRequest == null) {
            throw new ApiException("Missing the required parameter 'setNLInstructionsRequest' when calling setNLInstructions(Async)");
        }

        return setNLInstructionsCall(setNLInstructionsRequest, _callback);

    }

    /**
     * 
     *  Version: 10.15.0.cl or later   Sets the data model instructions for a specific data model to improve AI-generated answers and query processing. These instructions help guide the AI system to better understand the data context and provide more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  To set NL instructions for a data-model, the request must include:  - &#x60;data_source_identifier&#x60;: The unique ID of the data-model for which to set NL instructions - &#x60;nl_instructions_info&#x60;: An array of instruction objects, each containing:   - &#x60;instructions&#x60;: Array of text instructions for the LLM   - &#x60;scope&#x60;: The scope of the instruction (&#x60;GLOBAL&#x60;). Currently only &#x60;GLOBAL&#x60; is supported. It can be extended to data-model-user scope in future.  #### Instructions scope  - **GLOBAL**: instructions that apply to all users querying this data model  If the request is successful, the API returns:  - &#x60;success&#x60;: a boolean indicating whether the operation completed successfully  #### Error responses  | Code | Description                                                                                                                                                                                                                        | |------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Instructions help improve the accuracy and relevance of AI-generated responses for the specified data-model.      
     * @param setNLInstructionsRequest  (required)
     * @return EurekaSetNLInstructionsResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public EurekaSetNLInstructionsResponse setNLInstructions(SetNLInstructionsRequest setNLInstructionsRequest) throws ApiException {
        ApiResponse<EurekaSetNLInstructionsResponse> localVarResp = setNLInstructionsWithHttpInfo(setNLInstructionsRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.15.0.cl or later   Sets the data model instructions for a specific data model to improve AI-generated answers and query processing. These instructions help guide the AI system to better understand the data context and provide more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  To set NL instructions for a data-model, the request must include:  - &#x60;data_source_identifier&#x60;: The unique ID of the data-model for which to set NL instructions - &#x60;nl_instructions_info&#x60;: An array of instruction objects, each containing:   - &#x60;instructions&#x60;: Array of text instructions for the LLM   - &#x60;scope&#x60;: The scope of the instruction (&#x60;GLOBAL&#x60;). Currently only &#x60;GLOBAL&#x60; is supported. It can be extended to data-model-user scope in future.  #### Instructions scope  - **GLOBAL**: instructions that apply to all users querying this data model  If the request is successful, the API returns:  - &#x60;success&#x60;: a boolean indicating whether the operation completed successfully  #### Error responses  | Code | Description                                                                                                                                                                                                                        | |------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Instructions help improve the accuracy and relevance of AI-generated responses for the specified data-model.      
     * @param setNLInstructionsRequest  (required)
     * @return ApiResponse&lt;EurekaSetNLInstructionsResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<EurekaSetNLInstructionsResponse> setNLInstructionsWithHttpInfo(SetNLInstructionsRequest setNLInstructionsRequest) throws ApiException {
        okhttp3.Call localVarCall = setNLInstructionsValidateBeforeCall(setNLInstructionsRequest, null);
        Type localVarReturnType = new TypeToken<EurekaSetNLInstructionsResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.15.0.cl or later   Sets the data model instructions for a specific data model to improve AI-generated answers and query processing. These instructions help guide the AI system to better understand the data context and provide more accurate responses.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege, either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and a bearer token corresponding to the org where the data model exists.  #### Usage guidelines  To set NL instructions for a data-model, the request must include:  - &#x60;data_source_identifier&#x60;: The unique ID of the data-model for which to set NL instructions - &#x60;nl_instructions_info&#x60;: An array of instruction objects, each containing:   - &#x60;instructions&#x60;: Array of text instructions for the LLM   - &#x60;scope&#x60;: The scope of the instruction (&#x60;GLOBAL&#x60;). Currently only &#x60;GLOBAL&#x60; is supported. It can be extended to data-model-user scope in future.  #### Instructions scope  - **GLOBAL**: instructions that apply to all users querying this data model  If the request is successful, the API returns:  - &#x60;success&#x60;: a boolean indicating whether the operation completed successfully  #### Error responses  | Code | Description                                                                                                                                                                                                                        | |------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                                                                                                               | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege, lacks edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, or the bearer token does not correspond to the org where the data model exists. |  &gt; ###### Note: &gt; &gt; - To use this API, the user needs either edit access or &#x60;SPOTTER_COACHING_PRIVILEGE&#x60; on the data model, and must use the bearer token corresponding to the org where the data model exists. &gt; - This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; - Available from version 10.15.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - Instructions help improve the accuracy and relevance of AI-generated responses for the specified data-model.      
     * @param setNLInstructionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setNLInstructionsAsync(SetNLInstructionsRequest setNLInstructionsRequest, final ApiCallback<EurekaSetNLInstructionsResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = setNLInstructionsValidateBeforeCall(setNLInstructionsRequest, _callback);
        Type localVarReturnType = new TypeToken<EurekaSetNLInstructionsResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for shareAnalyst
     * @param analystIdentifier Unique identifier of the analyst to share. (required)
     * @param shareAnalystRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call shareAnalystCall(String analystIdentifier, ShareAnalystRequest shareAnalystRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = shareAnalystRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/analysts/{analyst_identifier}/share"
            .replace("{" + "analyst_identifier" + "}", localVarApiClient.escapeString(analystIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call shareAnalystValidateBeforeCall(String analystIdentifier, ShareAnalystRequest shareAnalystRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'analystIdentifier' is set
        if (analystIdentifier == null) {
            throw new ApiException("Missing the required parameter 'analystIdentifier' when calling shareAnalyst(Async)");
        }

        // verify the required parameter 'shareAnalystRequest' is set
        if (shareAnalystRequest == null) {
            throw new ApiException("Missing the required parameter 'shareAnalystRequest' when calling shareAnalyst(Async)");
        }

        return shareAnalystCall(analystIdentifier, shareAnalystRequest, _callback);

    }

    /**
     * 
     *  Updates share permissions on a Spotter Analyst, one entry per principal (user or group). &#x60;READ_ONLY&#x60; and &#x60;MODIFY&#x60; grant or change the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it. Granting access also shares the analyst&#39;s data sources with the principal so the analyst keeps working for them. A successful share returns an empty &#x60;204 No Content&#x60; response. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Updates share permissions on a Spotter Analyst for one or more principals (users or groups).  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The analyst is identified by the &#x60;analyst_identifier&#x60; path parameter. The request body contains a &#x60;permissions&#x60; array with one entry per principal:  - &#x60;principal.identifier&#x60; (required): unique identifier of the user or group. - &#x60;principal.type&#x60; (required): &#x60;USER&#x60; or &#x60;USER_GROUP&#x60;. - &#x60;share_mode&#x60; (required): &#x60;READ_ONLY&#x60; or &#x60;MODIFY&#x60; grants (or changes) the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it.  A principal may appear at most once per request. When access is granted, the analyst&#39;s data sources are automatically shared with the principal as well, so the analyst keeps working for them.  A successful request returns an empty &#x60;204 No Content&#x60; response.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as an empty &#x60;permissions&#x60; array, a duplicate principal, or a missing field. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to share. (required)
     * @param shareAnalystRequest  (required)
     * @return Object
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public Object shareAnalyst(String analystIdentifier, ShareAnalystRequest shareAnalystRequest) throws ApiException {
        ApiResponse<Object> localVarResp = shareAnalystWithHttpInfo(analystIdentifier, shareAnalystRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Updates share permissions on a Spotter Analyst, one entry per principal (user or group). &#x60;READ_ONLY&#x60; and &#x60;MODIFY&#x60; grant or change the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it. Granting access also shares the analyst&#39;s data sources with the principal so the analyst keeps working for them. A successful share returns an empty &#x60;204 No Content&#x60; response. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Updates share permissions on a Spotter Analyst for one or more principals (users or groups).  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The analyst is identified by the &#x60;analyst_identifier&#x60; path parameter. The request body contains a &#x60;permissions&#x60; array with one entry per principal:  - &#x60;principal.identifier&#x60; (required): unique identifier of the user or group. - &#x60;principal.type&#x60; (required): &#x60;USER&#x60; or &#x60;USER_GROUP&#x60;. - &#x60;share_mode&#x60; (required): &#x60;READ_ONLY&#x60; or &#x60;MODIFY&#x60; grants (or changes) the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it.  A principal may appear at most once per request. When access is granted, the analyst&#39;s data sources are automatically shared with the principal as well, so the analyst keeps working for them.  A successful request returns an empty &#x60;204 No Content&#x60; response.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as an empty &#x60;permissions&#x60; array, a duplicate principal, or a missing field. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to share. (required)
     * @param shareAnalystRequest  (required)
     * @return ApiResponse&lt;Object&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Object> shareAnalystWithHttpInfo(String analystIdentifier, ShareAnalystRequest shareAnalystRequest) throws ApiException {
        okhttp3.Call localVarCall = shareAnalystValidateBeforeCall(analystIdentifier, shareAnalystRequest, null);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Updates share permissions on a Spotter Analyst, one entry per principal (user or group). &#x60;READ_ONLY&#x60; and &#x60;MODIFY&#x60; grant or change the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it. Granting access also shares the analyst&#39;s data sources with the principal so the analyst keeps working for them. A successful share returns an empty &#x60;204 No Content&#x60; response. Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges.   Version: 26.10.0.cl or later   Updates share permissions on a Spotter Analyst for one or more principals (users or groups).  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The analyst is identified by the &#x60;analyst_identifier&#x60; path parameter. The request body contains a &#x60;permissions&#x60; array with one entry per principal:  - &#x60;principal.identifier&#x60; (required): unique identifier of the user or group. - &#x60;principal.type&#x60; (required): &#x60;USER&#x60; or &#x60;USER_GROUP&#x60;. - &#x60;share_mode&#x60; (required): &#x60;READ_ONLY&#x60; or &#x60;MODIFY&#x60; grants (or changes) the principal&#39;s access; &#x60;NO_ACCESS&#x60; revokes it.  A principal may appear at most once per request. When access is granted, the analyst&#39;s data sources are automatically shared with the principal as well, so the analyst keeps working for them.  A successful request returns an empty &#x60;204 No Content&#x60; response.  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;422&#x60; — validation failure, such as an empty &#x60;permissions&#x60; array, a duplicate principal, or a missing field. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to share. (required)
     * @param shareAnalystRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call shareAnalystAsync(String analystIdentifier, ShareAnalystRequest shareAnalystRequest, final ApiCallback<Object> _callback) throws ApiException {

        okhttp3.Call localVarCall = shareAnalystValidateBeforeCall(analystIdentifier, shareAnalystRequest, _callback);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for shareConversation
     * @param conversationIdentifier Unique identifier of the conversation to share. (required)
     * @param shareConversationRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the share access for the conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call shareConversationCall(String conversationIdentifier, ShareConversationRequest shareConversationRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = shareConversationRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/share"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call shareConversationValidateBeforeCall(String conversationIdentifier, ShareConversationRequest shareConversationRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling shareConversation(Async)");
        }

        // verify the required parameter 'shareConversationRequest' is set
        if (shareConversationRequest == null) {
            throw new ApiException("Missing the required parameter 'shareConversationRequest' when calling shareConversation(Async)");
        }

        return shareConversationCall(conversationIdentifier, shareConversationRequest, _callback);

    }

    /**
     * 
     *  Grants or revokes access to a shared conversation for one or more principals (users or groups). When principals are added, a read-only shared view of the conversation is created from its current state. Use &#x60;refresh_shared_content&#x60; to regenerate the shared view with the latest conversation content. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation to share. (required)
     * @param shareConversationRequest  (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the share access for the conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public void shareConversation(String conversationIdentifier, ShareConversationRequest shareConversationRequest) throws ApiException {
        shareConversationWithHttpInfo(conversationIdentifier, shareConversationRequest);
    }

    /**
     * 
     *  Grants or revokes access to a shared conversation for one or more principals (users or groups). When principals are added, a read-only shared view of the conversation is created from its current state. Use &#x60;refresh_shared_content&#x60; to regenerate the shared view with the latest conversation content. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation to share. (required)
     * @param shareConversationRequest  (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the share access for the conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> shareConversationWithHttpInfo(String conversationIdentifier, ShareConversationRequest shareConversationRequest) throws ApiException {
        okhttp3.Call localVarCall = shareConversationValidateBeforeCall(conversationIdentifier, shareConversationRequest, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     *  Grants or revokes access to a shared conversation for one or more principals (users or groups). When principals are added, a read-only shared view of the conversation is created from its current state. Use &#x60;refresh_shared_content&#x60; to regenerate the shared view with the latest conversation content. Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the specified conversation.    Version: 26.9.0.cl or later       
     * @param conversationIdentifier Unique identifier of the conversation to share. (required)
     * @param shareConversationRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the share access for the conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call shareConversationAsync(String conversationIdentifier, ShareConversationRequest shareConversationRequest, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = shareConversationValidateBeforeCall(conversationIdentifier, shareConversationRequest, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for singleAnswer
     * @param singleAnswerRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call singleAnswerCall(SingleAnswerRequest singleAnswerRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = singleAnswerRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/answer/create";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call singleAnswerValidateBeforeCall(SingleAnswerRequest singleAnswerRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'singleAnswerRequest' is set
        if (singleAnswerRequest == null) {
            throw new ApiException("Missing the required parameter 'singleAnswerRequest' when calling singleAnswer(Async)");
        }

        return singleAnswerCall(singleAnswerRequest, _callback);

    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; followed by &#x60;sendAgentConversationMessage&#x60; instead.  Processes a natural language query against a specified data model and returns a single AI-generated answer without requiring a conversation session.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: a natural language question (e.g., \&quot;What were total sales last quarter?\&quot;) - &#x60;metadata_identifier&#x60;: the unique ID of the data source to query against  If the request is successful, the API returns a response message containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; and &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param singleAnswerRequest  (required)
     * @return ResponseMessage
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ResponseMessage singleAnswer(SingleAnswerRequest singleAnswerRequest) throws ApiException {
        ApiResponse<ResponseMessage> localVarResp = singleAnswerWithHttpInfo(singleAnswerRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; followed by &#x60;sendAgentConversationMessage&#x60; instead.  Processes a natural language query against a specified data model and returns a single AI-generated answer without requiring a conversation session.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: a natural language question (e.g., \&quot;What were total sales last quarter?\&quot;) - &#x60;metadata_identifier&#x60;: the unique ID of the data source to query against  If the request is successful, the API returns a response message containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; and &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param singleAnswerRequest  (required)
     * @return ApiResponse&lt;ResponseMessage&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<ResponseMessage> singleAnswerWithHttpInfo(SingleAnswerRequest singleAnswerRequest) throws ApiException {
        okhttp3.Call localVarCall = singleAnswerValidateBeforeCall(singleAnswerRequest, null);
        Type localVarReturnType = new TypeToken<ResponseMessage>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Version: 10.4.0.cl or later   **Deprecated** — Use &#x60;createAgentConversation&#x60; followed by &#x60;sendAgentConversationMessage&#x60; instead.  Processes a natural language query against a specified data model and returns a single AI-generated answer without requiring a conversation session.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and at least view access to the metadata object specified in the request.  #### Usage guidelines  The request must include: - &#x60;query&#x60;: a natural language question (e.g., \&quot;What were total sales last quarter?\&quot;) - &#x60;metadata_identifier&#x60;: the unique ID of the data source to query against  If the request is successful, the API returns a response message containing: - &#x60;session_identifier&#x60;: the unique ID of the generated response - &#x60;generation_number&#x60;: the generation number of the response - &#x60;message_type&#x60;: the type of the response (e.g., &#x60;TSAnswer&#x60;) - &#x60;visualization_type&#x60;: the generated visualization type (&#x60;Chart&#x60;, &#x60;Table&#x60;, or &#x60;Undefined&#x60;) - &#x60;tokens&#x60; / &#x60;display_tokens&#x60;: the search tokens and user-friendly display tokens for the response  #### Error responses  | Code | Description                                                                                                                             | |------|-----------------------------------------------------------------------------------------------------------------------------------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid.                                                                    | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks view permission on the specified metadata object. |  &gt; ###### Note: &gt; * This endpoint is deprecated from 26.12.0.cl. Use &#x60;createAgentConversation&#x60; and &#x60;sendAgentConversationMessage&#x60; for new integrations. &gt; * This endpoint is currently in Beta. Breaking changes may be introduced before the endpoint is made Generally Available. &gt; * This endpoint requires Spotter - please contact ThoughtSpot support to enable Spotter on your cluster.      
     * @param singleAnswerRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call singleAnswerAsync(SingleAnswerRequest singleAnswerRequest, final ApiCallback<ResponseMessage> _callback) throws ApiException {

        okhttp3.Call localVarCall = singleAnswerValidateBeforeCall(singleAnswerRequest, _callback);
        Type localVarReturnType = new TypeToken<ResponseMessage>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for stopConversation
     * @param conversationIdentifier Unique identifier of the conversation to stop. (required)
     * @param stopConversationRequest  (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully stopped the in-progress agent conversation response for the given. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call stopConversationCall(String conversationIdentifier, StopConversationRequest stopConversationRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = stopConversationRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversation/{conversation_identifier}/stop-response"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call stopConversationValidateBeforeCall(String conversationIdentifier, StopConversationRequest stopConversationRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling stopConversation(Async)");
        }

        return stopConversationCall(conversationIdentifier, stopConversationRequest, _callback);

    }

    /**
     * 
     *  Stops an in-progress agent conversation response.    Version: 26.6.0.cl or later   &lt;span&gt;Version: 26.6.0.cl or later   Stops an in-progress agent response for the specified conversation. Use this endpoint to cancel a response that is actively being generated — for example, when the user navigates away, reformulates their question, or no longer needs the current result.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(body parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation whose active response should be stopped, as returned by &#x60;createAgentConversation&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. If there is no active response in progress at the time of the call, the request is still treated as successful.  After stopping a response, the conversation session remains active. You can continue sending messages using &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/stop-response &#x60;&#x60;&#x60;  #### Typical usage scenario  This endpoint is useful when integrating Spotter into a chat UI where users can cancel a long-running query. For example:  1. User sends a message via &#x60;sendAgentConversationMessageStreaming&#x60;. 2. User clicks a \&quot;Stop generating\&quot; button while the response is streaming. 3. Your client calls &#x60;stopConversation&#x60; with the active &#x60;conversation_identifier&#x60;. 4. The stream is terminated and the user can ask a new question.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or, on &#x60;V2&#x60;, no conversation with the given identifier exists for this user. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. |  &gt; ###### Note: &gt; &gt; - Calling this endpoint when no response is in progress does not return an error. &gt; - The conversation context is preserved after stopping — previous messages and answers remain accessible. &gt; - Available from version 26.6.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl.      
     * @param conversationIdentifier Unique identifier of the conversation to stop. (required)
     * @param stopConversationRequest  (optional)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully stopped the in-progress agent conversation response for the given. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public void stopConversation(String conversationIdentifier, StopConversationRequest stopConversationRequest) throws ApiException {
        stopConversationWithHttpInfo(conversationIdentifier, stopConversationRequest);
    }

    /**
     * 
     *  Stops an in-progress agent conversation response.    Version: 26.6.0.cl or later   &lt;span&gt;Version: 26.6.0.cl or later   Stops an in-progress agent response for the specified conversation. Use this endpoint to cancel a response that is actively being generated — for example, when the user navigates away, reformulates their question, or no longer needs the current result.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(body parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation whose active response should be stopped, as returned by &#x60;createAgentConversation&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. If there is no active response in progress at the time of the call, the request is still treated as successful.  After stopping a response, the conversation session remains active. You can continue sending messages using &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/stop-response &#x60;&#x60;&#x60;  #### Typical usage scenario  This endpoint is useful when integrating Spotter into a chat UI where users can cancel a long-running query. For example:  1. User sends a message via &#x60;sendAgentConversationMessageStreaming&#x60;. 2. User clicks a \&quot;Stop generating\&quot; button while the response is streaming. 3. Your client calls &#x60;stopConversation&#x60; with the active &#x60;conversation_identifier&#x60;. 4. The stream is terminated and the user can ask a new question.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or, on &#x60;V2&#x60;, no conversation with the given identifier exists for this user. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. |  &gt; ###### Note: &gt; &gt; - Calling this endpoint when no response is in progress does not return an error. &gt; - The conversation context is preserved after stopping — previous messages and answers remain accessible. &gt; - Available from version 26.6.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl.      
     * @param conversationIdentifier Unique identifier of the conversation to stop. (required)
     * @param stopConversationRequest  (optional)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully stopped the in-progress agent conversation response for the given. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> stopConversationWithHttpInfo(String conversationIdentifier, StopConversationRequest stopConversationRequest) throws ApiException {
        okhttp3.Call localVarCall = stopConversationValidateBeforeCall(conversationIdentifier, stopConversationRequest, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     *  Stops an in-progress agent conversation response.    Version: 26.6.0.cl or later   &lt;span&gt;Version: 26.6.0.cl or later   Stops an in-progress agent response for the specified conversation. Use this endpoint to cancel a response that is actively being generated — for example, when the user navigates away, reformulates their question, or no longer needs the current result.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and access to the specified conversation.  #### Spotter version  &#x60;spotter_experience_version&#x60; *(available from 26.12.0.cl)* selects the version of Spotter a conversation runs on:  - &#x60;V2&#x60;: the new Spotter experience, the same one behind the **Liveboard side panel (New)**. New Spotter capabilities ship here. Requires a cluster admin to set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise returns a &#x60;400&#x60;. - &#x60;V1&#x60; (default): the Spotter conversation API available before 26.12.0.cl. Used when the parameter is omitted. Use it explicitly only if your cluster must stay on the previous experience.  **Keep the version consistent per conversation.** A conversation belongs to the version that created it. Pass the same value on every later request for that conversation, including when you continue it, stream a response, or retrieve its history. A request with a different value returns not found.  **Default: &#x60;V1&#x60;.** A request that omits the parameter runs on &#x60;V1&#x60; on every cluster, including one whose **Spotter 3 Liveboard experience** setting is **Liveboard side panel (New)**.  #### Usage guidelines  The request must include:  - &#x60;spotter_experience_version&#x60; *(body parameter; required for &#x60;V2&#x60;)*: the version the conversation was created on. A request that omits it runs on &#x60;V1&#x60;, the default, so a &#x60;V2&#x60; conversation is found only when the parameter is passed. Available only when a cluster admin has set **Spotter 3 Liveboard experience** to **Liveboard side panel (New)**; otherwise the request returns a &#x60;400&#x60;. - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation whose active response should be stopped, as returned by &#x60;createAgentConversation&#x60;  A successful request returns an empty &#x60;204 No Content&#x60; response. If there is no active response in progress at the time of the call, the request is still treated as successful.  After stopping a response, the conversation session remains active. You can continue sending messages using &#x60;sendAgentConversationMessage&#x60; or &#x60;sendAgentConversationMessageStreaming&#x60;.  #### Example request  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/stop-response &#x60;&#x60;&#x60;  #### Typical usage scenario  This endpoint is useful when integrating Spotter into a chat UI where users can cancel a long-running query. For example:  1. User sends a message via &#x60;sendAgentConversationMessageStreaming&#x60;. 2. User clicks a \&quot;Stop generating\&quot; button while the response is streaming. 3. Your client calls &#x60;stopConversation&#x60; with the active &#x60;conversation_identifier&#x60;. 4. The stream is terminated and the user can ask a new question.  #### Error responses  | Code | Description | |------|-------------| | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 400  | Bad request — &#x60;spotter_experience_version&#x60; is &#x60;V2&#x60; and the cluster&#39;s **Spotter 3 Liveboard experience** setting is not **Liveboard side panel (New)**, the conversation identifier is malformed on &#x60;V2&#x60; (it must be letters, digits, &#x60;-&#x60; and &#x60;_&#x60;), or, on &#x60;V2&#x60;, no conversation with the given identifier exists for this user. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or lacks access to the specified conversation. |  &gt; ###### Note: &gt; &gt; - Calling this endpoint when no response is in progress does not return an error. &gt; - The conversation context is preserved after stopping — previous messages and answers remain accessible. &gt; - Available from version 26.6.0.cl and later. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster. &gt; - &#x60;spotter_experience_version&#x60; and &#x60;V2&#x60; support are in Beta from 26.12.0.cl.      
     * @param conversationIdentifier Unique identifier of the conversation to stop. (required)
     * @param stopConversationRequest  (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully stopped the in-progress agent conversation response for the given. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call stopConversationAsync(String conversationIdentifier, StopConversationRequest stopConversationRequest, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = stopConversationValidateBeforeCall(conversationIdentifier, stopConversationRequest, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateAnalyst
     * @param analystIdentifier Unique identifier of the analyst to update. (required)
     * @param updateAnalystRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateAnalystCall(String analystIdentifier, UpdateAnalystRequest updateAnalystRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = updateAnalystRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/analysts/{analyst_identifier}/update"
            .replace("{" + "analyst_identifier" + "}", localVarApiClient.escapeString(analystIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call updateAnalystValidateBeforeCall(String analystIdentifier, UpdateAnalystRequest updateAnalystRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'analystIdentifier' is set
        if (analystIdentifier == null) {
            throw new ApiException("Missing the required parameter 'analystIdentifier' when calling updateAnalyst(Async)");
        }

        // verify the required parameter 'updateAnalystRequest' is set
        if (updateAnalystRequest == null) {
            throw new ApiException("Missing the required parameter 'updateAnalystRequest' when calling updateAnalyst(Async)");
        }

        return updateAnalystCall(analystIdentifier, updateAnalystRequest, _callback);

    }

    /**
     * 
     *  Updates a Spotter Analyst. The request body is identical to &#x60;createAnalyst&#x60; and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset (no instructions, no MCP connectors, no starter prompts). Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot edit it.   Version: 26.10.0.cl or later   Updates a Spotter Analyst. The request body is identical to the create analyst API, and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with can use it but cannot edit it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. Omitting this field clears any existing instructions. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). Replaces the existing list in full. When new sources are added, they are automatically shared with users the analyst was previously shared with, so those users keep a working analyst. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors. Replaces the existing list in full; omit or pass an empty array to clear. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts, each between 10 and 250 characters; display order follows list position. Replaces the existing list in full; omit or pass an empty array to clear.  If the request is successful, the response contains the updated analyst, including the refreshed &#x60;updated_time_in_millis&#x60; timestamp (epoch milliseconds) and &#x60;updated_by&#x60; user. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, and starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;).  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to update. (required)
     * @param updateAnalystRequest  (required)
     * @return Analyst
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public Analyst updateAnalyst(String analystIdentifier, UpdateAnalystRequest updateAnalystRequest) throws ApiException {
        ApiResponse<Analyst> localVarResp = updateAnalystWithHttpInfo(analystIdentifier, updateAnalystRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Updates a Spotter Analyst. The request body is identical to &#x60;createAnalyst&#x60; and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset (no instructions, no MCP connectors, no starter prompts). Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot edit it.   Version: 26.10.0.cl or later   Updates a Spotter Analyst. The request body is identical to the create analyst API, and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with can use it but cannot edit it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. Omitting this field clears any existing instructions. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). Replaces the existing list in full. When new sources are added, they are automatically shared with users the analyst was previously shared with, so those users keep a working analyst. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors. Replaces the existing list in full; omit or pass an empty array to clear. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts, each between 10 and 250 characters; display order follows list position. Replaces the existing list in full; omit or pass an empty array to clear.  If the request is successful, the response contains the updated analyst, including the refreshed &#x60;updated_time_in_millis&#x60; timestamp (epoch milliseconds) and &#x60;updated_by&#x60; user. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, and starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;).  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to update. (required)
     * @param updateAnalystRequest  (required)
     * @return ApiResponse&lt;Analyst&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Analyst> updateAnalystWithHttpInfo(String analystIdentifier, UpdateAnalystRequest updateAnalystRequest) throws ApiException {
        okhttp3.Call localVarCall = updateAnalystValidateBeforeCall(analystIdentifier, updateAnalystRequest, null);
        Type localVarReturnType = new TypeToken<Analyst>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Updates a Spotter Analyst. The request body is identical to &#x60;createAnalyst&#x60; and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset (no instructions, no MCP connectors, no starter prompts). Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with cannot edit it.   Version: 26.10.0.cl or later   Updates a Spotter Analyst. The request body is identical to the create analyst API, and the update is a full replace: the analyst is rewritten from the request, and optional fields omitted from the request are reset.  Requires ownership of the analyst, or &#x60;ADMINISTRATION&#x60; or &#x60;CAN_MANAGE_SPOTTER&#x60; privileges. Users the analyst is shared with can use it but cannot edit it. Use a bearer token for the Org in which the analyst exists.  #### Usage guidelines  The request body is flat — all fields are top-level:  - &#x60;name&#x60; (required): display name of the analyst. - &#x60;description&#x60; (required): up to 200 characters. - &#x60;instructions&#x60; (optional): natural-language instructions that guide the agent&#39;s behavior. Instructions that conflict with system guardrails are rejected with &#x60;409&#x60;. Omitting this field clears any existing instructions. - &#x60;sources&#x60; (required): at least one data source the analyst can query, each with an &#x60;identifier&#x60;, an optional &#x60;name&#x60;, and a &#x60;type&#x60; (&#x60;MODEL&#x60;, &#x60;ANSWER&#x60;, &#x60;LIVEBOARD&#x60;, or &#x60;CONVERSATION&#x60;). Replaces the existing list in full. When new sources are added, they are automatically shared with users the analyst was previously shared with, so those users keep a working analyst. - &#x60;mcp_connector_identifiers&#x60; (optional): identifiers of MCP connectors. Replaces the existing list in full; omit or pass an empty array to clear. - &#x60;starter_prompts&#x60; (optional): up to 4 plain-text prompts, each between 10 and 250 characters; display order follows list position. Replaces the existing list in full; omit or pass an empty array to clear.  If the request is successful, the response contains the updated analyst, including the refreshed &#x60;updated_time_in_millis&#x60; timestamp (epoch milliseconds) and &#x60;updated_by&#x60; user. In responses, sources are returned with &#x60;id&#x60; and &#x60;type&#x60;, connector identifiers as &#x60;mcp_connectors&#x60;, and starter prompts as structured objects (&#x60;label&#x60;, &#x60;text&#x60;, &#x60;order&#x60;, &#x60;is_ai_generated&#x60;).  #### Error conditions  - &#x60;400&#x60; — malformed analyst identifier. - &#x60;403&#x60; — the caller is not the analyst&#39;s author and lacks admin / Spotter-management privileges. - &#x60;404&#x60; — no analyst with the given identifier exists in the caller&#39;s Org. - &#x60;409&#x60; — &#x60;instructions&#x60; conflict with system guardrails. - &#x60;422&#x60; — validation failure, such as a missing required field (&#x60;name&#x60;, &#x60;description&#x60;, or &#x60;sources&#x60;), an empty &#x60;sources&#x60; list, too many starter prompts, or field-length violations. - &#x60;429&#x60; — rate limit exceeded.      
     * @param analystIdentifier Unique identifier of the analyst to update. (required)
     * @param updateAnalystRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateAnalystAsync(String analystIdentifier, UpdateAnalystRequest updateAnalystRequest, final ApiCallback<Analyst> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateAnalystValidateBeforeCall(analystIdentifier, updateAnalystRequest, _callback);
        Type localVarReturnType = new TypeToken<Analyst>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateConversation
     * @param conversationIdentifier Unique identifier of the conversation to update. (required)
     * @param updateConversationRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call updateConversationCall(String conversationIdentifier, UpdateConversationRequest updateConversationRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = updateConversationRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update"
            .replace("{" + "conversation_identifier" + "}", localVarApiClient.escapeString(conversationIdentifier.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call updateConversationValidateBeforeCall(String conversationIdentifier, UpdateConversationRequest updateConversationRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'conversationIdentifier' is set
        if (conversationIdentifier == null) {
            throw new ApiException("Missing the required parameter 'conversationIdentifier' when calling updateConversation(Async)");
        }

        // verify the required parameter 'updateConversationRequest' is set
        if (updateConversationRequest == null) {
            throw new ApiException("Missing the required parameter 'updateConversationRequest' when calling updateConversation(Async)");
        }

        return updateConversationCall(conversationIdentifier, updateConversationRequest, _callback);

    }

    /**
     * 
     *  Updates attributes of an existing agent conversation. Supports updating the display title and the pinned state; additional conversation attributes may be supported in future versions. At least one updatable attribute must be provided in the request body. Each attribute is applied independently, so omitted attributes are left unchanged.    Version: 26.7.0.cl or later   **Deprecated** — Spotter names conversations automatically; read the title with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Updates attributes of an existing saved agent conversation. Supports updating the conversation&#39;s display &#x60;title&#x60; and its &#x60;is_pinned&#x60; state; additional updatable attributes may be supported in future versions. At least one updatable attribute must be supplied in the request body.  Use this endpoint to rename a conversation, or to pin a conversation so that it is surfaced first in the conversation list for quick access.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being updated.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to update, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60; - At least one updatable attribute in the request body:     - &#x60;title&#x60; *(optional)*: the new display name for the conversation. An empty or whitespace-only value is replaced with a default title rather than rejected.     - &#x60;is_pinned&#x60; *(optional)*: &#x60;true&#x60; to pin the conversation, &#x60;false&#x60; to unpin it. Available from version 26.10.0.cl.  Each attribute is applied independently: omitted attributes are left unchanged, so you can update the title and the pinned state in a single request or in separate requests. Updating &#x60;is_pinned&#x60; is idempotent — pinning an already-pinned conversation, or unpinning an already-unpinned one, succeeds with no side effects.  A successful request returns an empty &#x60;204 No Content&#x60; response. Updated attributes are reflected immediately in subsequent calls to &#x60;getConversationList&#x60;.  #### Example request  Rename a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot; } &#x60;&#x60;&#x60;  Pin a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  Update both attributes in a single request:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot;,   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad Request — the request body supplies neither &#x60;title&#x60; nor &#x60;is_pinned&#x60;, or &#x60;is_pinned&#x60; is not a boolean. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. | | 422  | Unprocessable Entity — the request body is malformed or contains an invalid field value. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; can be updated. Unsaved conversations are not persisted and do not have a retrievable identifier. &gt; - There is no limit on the number of conversations a user can pin. &gt; - Available from version 26.7.0.cl and later. The &#x60;is_pinned&#x60; attribute is available from version 26.10.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to update. (required)
     * @param updateConversationRequest  (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public void updateConversation(String conversationIdentifier, UpdateConversationRequest updateConversationRequest) throws ApiException {
        updateConversationWithHttpInfo(conversationIdentifier, updateConversationRequest);
    }

    /**
     * 
     *  Updates attributes of an existing agent conversation. Supports updating the display title and the pinned state; additional conversation attributes may be supported in future versions. At least one updatable attribute must be provided in the request body. Each attribute is applied independently, so omitted attributes are left unchanged.    Version: 26.7.0.cl or later   **Deprecated** — Spotter names conversations automatically; read the title with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Updates attributes of an existing saved agent conversation. Supports updating the conversation&#39;s display &#x60;title&#x60; and its &#x60;is_pinned&#x60; state; additional updatable attributes may be supported in future versions. At least one updatable attribute must be supplied in the request body.  Use this endpoint to rename a conversation, or to pin a conversation so that it is surfaced first in the conversation list for quick access.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being updated.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to update, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60; - At least one updatable attribute in the request body:     - &#x60;title&#x60; *(optional)*: the new display name for the conversation. An empty or whitespace-only value is replaced with a default title rather than rejected.     - &#x60;is_pinned&#x60; *(optional)*: &#x60;true&#x60; to pin the conversation, &#x60;false&#x60; to unpin it. Available from version 26.10.0.cl.  Each attribute is applied independently: omitted attributes are left unchanged, so you can update the title and the pinned state in a single request or in separate requests. Updating &#x60;is_pinned&#x60; is idempotent — pinning an already-pinned conversation, or unpinning an already-unpinned one, succeeds with no side effects.  A successful request returns an empty &#x60;204 No Content&#x60; response. Updated attributes are reflected immediately in subsequent calls to &#x60;getConversationList&#x60;.  #### Example request  Rename a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot; } &#x60;&#x60;&#x60;  Pin a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  Update both attributes in a single request:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot;,   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad Request — the request body supplies neither &#x60;title&#x60; nor &#x60;is_pinned&#x60;, or &#x60;is_pinned&#x60; is not a boolean. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. | | 422  | Unprocessable Entity — the request body is malformed or contains an invalid field value. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; can be updated. Unsaved conversations are not persisted and do not have a retrievable identifier. &gt; - There is no limit on the number of conversations a user can pin. &gt; - Available from version 26.7.0.cl and later. The &#x60;is_pinned&#x60; attribute is available from version 26.10.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to update. (required)
     * @param updateConversationRequest  (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<Void> updateConversationWithHttpInfo(String conversationIdentifier, UpdateConversationRequest updateConversationRequest) throws ApiException {
        okhttp3.Call localVarCall = updateConversationValidateBeforeCall(conversationIdentifier, updateConversationRequest, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     *  Updates attributes of an existing agent conversation. Supports updating the display title and the pinned state; additional conversation attributes may be supported in future versions. At least one updatable attribute must be provided in the request body. Each attribute is applied independently, so omitted attributes are left unchanged.    Version: 26.7.0.cl or later   **Deprecated** — Spotter names conversations automatically; read the title with &#x60;getConversationList&#x60;. This endpoint will be removed in a future release.  Updates attributes of an existing saved agent conversation. Supports updating the conversation&#39;s display &#x60;title&#x60; and its &#x60;is_pinned&#x60; state; additional updatable attributes may be supported in future versions. At least one updatable attribute must be supplied in the request body.  Use this endpoint to rename a conversation, or to pin a conversation so that it is surfaced first in the conversation list for quick access.  Requires &#x60;CAN_USE_SPOTTER&#x60; privilege and ownership of the conversation being updated.  #### Usage guidelines  The request must include:  - &#x60;conversation_identifier&#x60; *(path parameter)*: the unique ID of the conversation to update, as returned by &#x60;createAgentConversation&#x60; or &#x60;getConversationList&#x60; - At least one updatable attribute in the request body:     - &#x60;title&#x60; *(optional)*: the new display name for the conversation. An empty or whitespace-only value is replaced with a default title rather than rejected.     - &#x60;is_pinned&#x60; *(optional)*: &#x60;true&#x60; to pin the conversation, &#x60;false&#x60; to unpin it. Available from version 26.10.0.cl.  Each attribute is applied independently: omitted attributes are left unchanged, so you can update the title and the pinned state in a single request or in separate requests. Updating &#x60;is_pinned&#x60; is idempotent — pinning an already-pinned conversation, or unpinning an already-unpinned one, succeeds with no side effects.  A successful request returns an empty &#x60;204 No Content&#x60; response. Updated attributes are reflected immediately in subsequent calls to &#x60;getConversationList&#x60;.  #### Example request  Rename a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot; } &#x60;&#x60;&#x60;  Pin a conversation:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  Update both attributes in a single request:  &#x60;&#x60;&#x60;bash POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update Content-Type: application/json  {   \&quot;title\&quot;: \&quot;Revenue Breakdown by Product Line\&quot;,   \&quot;is_pinned\&quot;: true } &#x60;&#x60;&#x60;  #### Error responses  | Code | Description | |------|-------------| | 400  | Bad Request — the request body supplies neither &#x60;title&#x60; nor &#x60;is_pinned&#x60;, or &#x60;is_pinned&#x60; is not a boolean. | | 401  | Unauthorized — authentication token is missing, expired, or invalid. | | 403  | Forbidden — the authenticated user does not have &#x60;CAN_USE_SPOTTER&#x60; privilege or does not own the specified conversation. | | 404  | Not Found — no conversation exists with the given &#x60;conversation_identifier&#x60; for the authenticated user. | | 422  | Unprocessable Entity — the request body is malformed or contains an invalid field value. |  &gt; ###### Note: &gt; &gt; - This endpoint is deprecated from 26.12.0.cl and will be removed in a future release. &gt; - Only conversations created with &#x60;enable_save_chat: true&#x60; can be updated. Unsaved conversations are not persisted and do not have a retrievable identifier. &gt; - There is no limit on the number of conversations a user can pin. &gt; - Available from version 26.7.0.cl and later. The &#x60;is_pinned&#x60; attribute is available from version 26.10.0.cl and later. &gt; - Supports &#x60;V1&#x60; conversations only. Conversations created with &#x60;spotter_experience_version: V2&#x60; are not found. &gt; - This endpoint requires Spotter — please contact ThoughtSpot Support to enable Spotter on your cluster.      
     * @param conversationIdentifier Unique identifier of the conversation to update. (required)
     * @param updateConversationRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> Successfully updated the agent conversation. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call updateConversationAsync(String conversationIdentifier, UpdateConversationRequest updateConversationRequest, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateConversationValidateBeforeCall(conversationIdentifier, updateConversationRequest, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateUsageData
     * @param updateUsageDataRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateUsageDataCall(UpdateUsageDataRequest updateUsageDataRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = updateUsageDataRequest;

        // create path and map variables
        String localVarPath = "/api/rest/2.0/ai/usage-data/update";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "bearerAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call updateUsageDataValidateBeforeCall(UpdateUsageDataRequest updateUsageDataRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'updateUsageDataRequest' is set
        if (updateUsageDataRequest == null) {
            throw new ApiException("Missing the required parameter 'updateUsageDataRequest' when calling updateUsageData(Async)");
        }

        return updateUsageDataCall(updateUsageDataRequest, _callback);

    }

    /**
     * 
     *  Creates or updates Spotter usage pools, setting the question allowance for a user, user group, or Org. A pool that does not exist is created; fields omitted from an update keep their current value. Every key must use the scope the cluster meters at. Switching scope requires deleting the existing pools first. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Creates or updates Spotter usage pools. A usage pool sets how many Spotter questions a user, user group, or Org can ask. Use this API to provision limits for new users or groups, raise or lower an existing limit, or reset usage at the start of a billing period.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;updates&#x60;, with at least one entry. Each entry contains:  - &#x60;key&#x60; (required): the pool to create or update, with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). - &#x60;limit&#x60; (optional): maximum Spotter questions the pool allows. - &#x60;warning_limit&#x60; (optional): usage level at which users are warned that they are approaching the limit. - &#x60;usage&#x60; (optional): questions consumed so far. Set to &#x60;0&#x60; to reset the pool.  A pool that does not exist is created. Fields omitted from an entry keep their current value.  A cluster meters Spotter usage at exactly one scope. The first pool created sets the scope, and every later key must use the same &#x60;entity_type&#x60;. To switch scope, delete the existing pools with &#x60;deleteUsageData&#x60; first.  If the request is successful, the response contains &#x60;usage_data&#x60;, with each updated pool as it stands after the change.  #### Error conditions  - &#x60;400&#x60; — &#x60;updates&#x60; is empty, a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;, or a key uses a different &#x60;entity_type&#x60; from the cluster&#39;s existing pools. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.      
     * @param updateUsageDataRequest  (required)
     * @return UsageDataResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public UsageDataResponse updateUsageData(UpdateUsageDataRequest updateUsageDataRequest) throws ApiException {
        ApiResponse<UsageDataResponse> localVarResp = updateUsageDataWithHttpInfo(updateUsageDataRequest);
        return localVarResp.getData();
    }

    /**
     * 
     *  Creates or updates Spotter usage pools, setting the question allowance for a user, user group, or Org. A pool that does not exist is created; fields omitted from an update keep their current value. Every key must use the scope the cluster meters at. Switching scope requires deleting the existing pools first. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Creates or updates Spotter usage pools. A usage pool sets how many Spotter questions a user, user group, or Org can ask. Use this API to provision limits for new users or groups, raise or lower an existing limit, or reset usage at the start of a billing period.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;updates&#x60;, with at least one entry. Each entry contains:  - &#x60;key&#x60; (required): the pool to create or update, with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). - &#x60;limit&#x60; (optional): maximum Spotter questions the pool allows. - &#x60;warning_limit&#x60; (optional): usage level at which users are warned that they are approaching the limit. - &#x60;usage&#x60; (optional): questions consumed so far. Set to &#x60;0&#x60; to reset the pool.  A pool that does not exist is created. Fields omitted from an entry keep their current value.  A cluster meters Spotter usage at exactly one scope. The first pool created sets the scope, and every later key must use the same &#x60;entity_type&#x60;. To switch scope, delete the existing pools with &#x60;deleteUsageData&#x60; first.  If the request is successful, the response contains &#x60;usage_data&#x60;, with each updated pool as it stands after the change.  #### Error conditions  - &#x60;400&#x60; — &#x60;updates&#x60; is empty, a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;, or a key uses a different &#x60;entity_type&#x60; from the cluster&#39;s existing pools. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.      
     * @param updateUsageDataRequest  (required)
     * @return ApiResponse&lt;UsageDataResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<UsageDataResponse> updateUsageDataWithHttpInfo(UpdateUsageDataRequest updateUsageDataRequest) throws ApiException {
        okhttp3.Call localVarCall = updateUsageDataValidateBeforeCall(updateUsageDataRequest, null);
        Type localVarReturnType = new TypeToken<UsageDataResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     *  Creates or updates Spotter usage pools, setting the question allowance for a user, user group, or Org. A pool that does not exist is created; fields omitted from an update keep their current value. Every key must use the scope the cluster meters at. Switching scope requires deleting the existing pools first. Requires &#x60;ADMINISTRATION&#x60; privilege.    Version: 26.11.0.cl or later   Creates or updates Spotter usage pools. A usage pool sets how many Spotter questions a user, user group, or Org can ask. Use this API to provision limits for new users or groups, raise or lower an existing limit, or reset usage at the start of a billing period.  Requires &#x60;ADMINISTRATION&#x60; (Can administer ThoughtSpot) privilege. Users with only &#x60;CAN_MANAGE_SPOTTER&#x60;, and Org administrators without cluster-level &#x60;ADMINISTRATION&#x60;, cannot call this API.  #### Usage guidelines  The request must include &#x60;updates&#x60;, with at least one entry. Each entry contains:  - &#x60;key&#x60; (required): the pool to create or update, with an &#x60;entity_type&#x60; (&#x60;USER&#x60;, &#x60;USER_GROUP&#x60;, or &#x60;ORG&#x60;) and an &#x60;entity_identifier&#x60; (the GUID of the user or user group, or the ID of the Org). - &#x60;limit&#x60; (optional): maximum Spotter questions the pool allows. - &#x60;warning_limit&#x60; (optional): usage level at which users are warned that they are approaching the limit. - &#x60;usage&#x60; (optional): questions consumed so far. Set to &#x60;0&#x60; to reset the pool.  A pool that does not exist is created. Fields omitted from an entry keep their current value.  A cluster meters Spotter usage at exactly one scope. The first pool created sets the scope, and every later key must use the same &#x60;entity_type&#x60;. To switch scope, delete the existing pools with &#x60;deleteUsageData&#x60; first.  If the request is successful, the response contains &#x60;usage_data&#x60;, with each updated pool as it stands after the change.  #### Error conditions  - &#x60;400&#x60; — &#x60;updates&#x60; is empty, a key is missing its &#x60;entity_type&#x60; or &#x60;entity_identifier&#x60;, or a key uses a different &#x60;entity_type&#x60; from the cluster&#39;s existing pools. - &#x60;401&#x60; — authentication token is missing, expired, or invalid. - &#x60;403&#x60; — the caller does not have &#x60;ADMINISTRATION&#x60; privilege.      
     * @param updateUsageDataRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Common successful response </td><td>  -  </td></tr>
        <tr><td> 201 </td><td> Common error response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> Operation failed </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> Unauthorized access. </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> Forbidden access. </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> Operation failed </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateUsageDataAsync(UpdateUsageDataRequest updateUsageDataRequest, final ApiCallback<UsageDataResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateUsageDataValidateBeforeCall(updateUsageDataRequest, _callback);
        Type localVarReturnType = new TypeToken<UsageDataResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
