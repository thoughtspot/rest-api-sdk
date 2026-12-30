/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.api;

import com.thoughtspot.client.ApiException;
import com.thoughtspot.client.model.CommunicationChannelPreferencesResponse;
import com.thoughtspot.client.model.CommunicationChannelValidateResponse;
import com.thoughtspot.client.model.ConfigureCommunicationChannelPreferencesRequest;
import com.thoughtspot.client.model.ConfigureSecuritySettingsRequest;
import com.thoughtspot.client.model.ErrorResponse;
import com.thoughtspot.client.model.SearchCommunicationChannelPreferencesRequest;
import com.thoughtspot.client.model.SearchSecuritySettingsRequest;
import com.thoughtspot.client.model.SecuritySettingsResponse;
import com.thoughtspot.client.model.SystemConfig;
import com.thoughtspot.client.model.SystemInfo;
import com.thoughtspot.client.model.SystemOverrideInfo;
import com.thoughtspot.client.model.UpdateSystemConfigRequest;
import com.thoughtspot.client.model.ValidateCommunicationChannelRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.InputStream;

/**
 * API tests for SystemApi
 */
@Disabled
public class SystemApiTest {

    private final SystemApi api = new SystemApi();

    /**
     *  Version: 10.14.0.cl or later   Configure communication channel preferences.  Communication channels decide how ThoughtSpot sends event notifications, such as Liveboard schedule notifications: by email or to a webhook. Use this to choose the channel for the whole instance or for one Org. - Use &#x60;cluster_preferences&#x60; to update the default preferences for your ThoughtSpot application instance. - If your instance has [Orgs](https://docs.thoughtspot.com/cloud/latest/orgs-overview), use &#x60;org_preferences&#x60; to specify Org-specific preferences that override the defaults.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) or &#x60;DEVELOPER&#x60; (**Has developer privilege**) privilege. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, users with &#x60;APPLICATION_ADMINISTRATION&#x60; (**Can manage application settings**) privilege are also authorized to perform this action.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void configureCommunicationChannelPreferencesTest() throws ApiException {
        ConfigureCommunicationChannelPreferencesRequest configureCommunicationChannelPreferencesRequest = null;
        api.configureCommunicationChannelPreferences(configureCommunicationChannelPreferencesRequest);
        // TODO: test validations
    }

    /**
     *   Version: 26.2.0.cl or later   Configure security settings for your ThoughtSpot application instance. - Use &#x60;cluster_preferences&#x60; to update cluster-level security settings including CORS whitelisted URLs, CSP settings, SAML redirect URLs, partitioned cookies, and non-embed access configuration. - Use &#x60;org_preferences&#x60; to configure Org-specific security settings. If your instance has [Orgs](https://docs.thoughtspot.com/cloud/latest/orgs-overview), this allows configuring CORS and non-embed access settings specific to the Org.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) or &#x60;DEVELOPER&#x60; (**Has developer privilege**) privilege. Cluster-level SAML and script-src settings require &#x60;ADMINISTRATION&#x60; privilege. The API is available only when ThoughtSpot Embedded is enabled on the instance, and returns &#x60;403&#x60; to non-administrators when embed settings are locked. &#x60;org_preferences&#x60; is accepted only when per-Org security settings are enabled and the **Develop** tab is available to Orgs; otherwise the request returns &#x60;403&#x60;. See [Security Settings](https://developers.thoughtspot.com/docs/security-settings) for more details.  #### Usage guidelines  - **Values you send replace the existing values. They are not appended.** For each list field in the request, such as &#x60;cors_whitelisted_urls&#x60;, &#x60;saml_redirect_urls&#x60;, a CSP directive in &#x60;csp_settings&#x60; (including &#x60;csp_settings.script_src_urls.urls&#x60;), or &#x60;groups_identifiers_with_access&#x60;, the list you send becomes the complete new list. Any existing value that is not in the request is removed. - Fields that you omit are left unchanged. For example, sending only &#x60;csp_settings.img_src_urls&#x60; updates the &#x60;img-src&#x60; allowlist and leaves CORS, SAML, and the other CSP directives as they are. - In &#x60;org_preferences&#x60;, only the Orgs you include are updated. Orgs that you omit from the array are left unchanged. - To add a value, first call &#x60;POST /api/rest/2.0/system/security-settings/search&#x60; to get the current values, then send the current list together with the new value. - To remove a value, send the current list without that value. - For &#x60;groups_identifiers_with_access&#x60;, groups not included in the request lose non-embed full application access.  #### Example request  To add &#x60;https://app3.example.com&#x60; to a CORS allowlist that already contains &#x60;https://app1.example.com&#x60; and &#x60;https://app2.example.com&#x60;, send all three URLs:  &#x60;&#x60;&#x60;json {   \&quot;cluster_preferences\&quot;: {     \&quot;cors_whitelisted_urls\&quot;: [       \&quot;https://app1.example.com\&quot;,       \&quot;https://app2.example.com\&quot;,       \&quot;https://app3.example.com\&quot;     ]   } } &#x60;&#x60;&#x60;  If you send only &#x60;[\&quot;https://app3.example.com\&quot;]&#x60;, the allowlist is overwritten and contains only &#x60;https://app3.example.com&#x60;.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void configureSecuritySettingsTest() throws ApiException {
        ConfigureSecuritySettingsRequest configureSecuritySettingsRequest = null;
        api.configureSecuritySettings(configureSecuritySettingsRequest);
        // TODO: test validations
    }

    /**
     *   Version: 9.0.0.cl or later   Retrieves the current configuration details of the cluster. If the request is successful, the API returns a list configuration settings applied on the cluster.  Requires &#x60;ADMINISTRATION&#x60;(**Can administer ThoughtSpot**) privilege to view these complete configuration settings of the cluster. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;SYSTEM_INFO_ADMINISTRATION&#x60; (**Can view system activities**) privilege is required.  This API does not require any parameters to be passed in the request.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getSystemConfigTest() throws ApiException {
        SystemConfig response = api.getSystemConfig();
        // TODO: test validations
    }

    /**
     *   Version: 9.0.0.cl or later   Gets system information such as the release version, locale, time zone, deployment environment, date format, and date time format of the cluster.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) privileges. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;SYSTEM_INFO_ADMINISTRATION&#x60; (**Can view system activities**) privilege is required.  This API does not require any parameters to be passed in the request.        
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getSystemInformationTest() throws ApiException {
        SystemInfo response = api.getSystemInformation();
        // TODO: test validations
    }

    /**
     *   Version: 9.2.0.cl or later   Gets a list of configuration overrides applied on the cluster.    Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) privilege. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;APPLICATION_ADMINISTRATION&#x60; (**Can manage application settings**) privilege is required.  This API does not require any parameters to be passed in the request.    If Orgs are enabled on your instance, only users with cluster administration privileges (&#x60;ADMINISTRATION&#x60; in the Primary Org) get all settings. Other callers get only these settings, and for a per-Org setting only their own Org&#39;s value: &#x60;automaticTranslationOfObjectMetadata&#x60;, &#x60;automaticTranslationOfObjectMetadataPerOrg&#x60;, &#x60;liveboardVizDataCacheOrgEnabled&#x60;, &#x60;liveboardVizDataCacheAllLiveboardsPerOrg&#x60;, and &#x60;liveboardVizDataCacheLiveboardIdsPerOrg&#x60;.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getSystemOverrideInfoTest() throws ApiException {
        SystemOverrideInfo response = api.getSystemOverrideInfo();
        // TODO: test validations
    }

    /**
     *  Version: 10.14.0.cl or later   Fetch communication channel preferences.  Use this to see where event notifications, such as Liveboard schedule notifications, are sent (by email or to a webhook), for the whole instance or for each Org. - Use &#x60;cluster_preferences&#x60; to fetch the default preferences for your ThoughtSpot application instance. - If your instance has [Orgs](https://docs.thoughtspot.com/cloud/latest/orgs-overview), use &#x60;org_preferences&#x60; to fetch any Org-specific preferences that override the defaults.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) or &#x60;DEVELOPER&#x60; (**Has developer privilege**) privilege. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, users with &#x60;APPLICATION_ADMINISTRATION&#x60; (**Can manage application settings**) privilege are also authorized to perform this action.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchCommunicationChannelPreferencesTest() throws ApiException {
        SearchCommunicationChannelPreferencesRequest searchCommunicationChannelPreferencesRequest = null;
        CommunicationChannelPreferencesResponse response = api.searchCommunicationChannelPreferences(searchCommunicationChannelPreferencesRequest);
        // TODO: test validations
    }

    /**
     *   Version: 26.2.0.cl or later   Fetch security settings for your ThoughtSpot application instance.  Use this to see which websites (domains) are allowed to embed ThoughtSpot, through the CORS and CSP allowlists. - Use &#x60;scope: CLUSTER&#x60; to retrieve cluster-level security settings, including CORS and CSP allowlists, SAML redirect URLs, and settings that control access to non-embedded pages. - Use &#x60;scope: ORG&#x60; to retrieve Org-level security settings. If your instance has [Orgs](https://docs.thoughtspot.com/cloud/latest/orgs-overview), this returns CORS and non-embed access settings specific to the Org. - If &#x60;scope&#x60; is not specified, returns both cluster and Org-specific settings based on user privileges.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) or &#x60;DEVELOPER&#x60; (**Has developer privilege**) privilege. The API is available only when ThoughtSpot Embedded is enabled on the instance, and returns &#x60;403&#x60; to non-administrators when embed settings are locked. &#x60;scope: ORG&#x60; returns &#x60;403&#x60; unless per-Org security settings are enabled and the **Develop** tab is available to Orgs. When they are not, a request without &#x60;scope&#x60; omits Org-specific settings, or returns &#x60;403&#x60; if Org-specific settings are all it could return. See [Security Settings](https://developers.thoughtspot.com/docs/security-settings) for more details.     
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchSecuritySettingsTest() throws ApiException {
        SearchSecuritySettingsRequest searchSecuritySettingsRequest = null;
        SecuritySettingsResponse response = api.searchSecuritySettings(searchSecuritySettingsRequest);
        // TODO: test validations
    }

    /**
     *   Version: 9.2.0.cl or later   Updates the current configuration of the cluster. You must send the configuration data in JSON format.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) privileges. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;APPLICATION_ADMINISTRATION&#x60; (**Can manage application settings**) privilege is required.  If Orgs are enabled on your instance, only users with cluster administration privileges (&#x60;ADMINISTRATION&#x60; in the Primary Org) can update cluster-wide settings. Org administrators can update only their own Org&#39;s value in these per-Org settings: &#x60;automaticTranslationOfObjectMetadataPerOrg&#x60;, &#x60;manualTranslationOfObjectMetadataPerOrg&#x60;, &#x60;liveboardVizDataCacheAllLiveboardsPerOrg&#x60;, and &#x60;liveboardVizDataCacheLiveboardIdsPerOrg&#x60;. If the request includes any other setting, the API returns a 403 error.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateSystemConfigTest() throws ApiException {
        UpdateSystemConfigRequest updateSystemConfigRequest = null;
        api.updateSystemConfig(updateSystemConfigRequest);
        // TODO: test validations
    }

    /**
     *  Version: 26.4.0.cl or later   Validates a communication channel configuration to ensure it is properly set up and can receive events.  Use this to check that ThoughtSpot can reach your webhook and deliver Liveboard schedule notifications to it. - Use &#x60;channel_type&#x60; to specify the type of communication channel to validate (e.g., WEBHOOK). - Use &#x60;channel_identifier&#x60; to provide the unique identifier or name for the communication channel. - Use &#x60;event_type&#x60; to specify the event type to validate for this channel.  Requires &#x60;ADMINISTRATION&#x60; (**Can administer ThoughtSpot**) or &#x60;DEVELOPER&#x60; (**Has developer privilege**) privilege. For webhook channels, users with &#x60;CAN_MANAGE_WEBHOOKS&#x60; (**Can manage webhooks**) privilege are also authorized to perform this action.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void validateCommunicationChannelTest() throws ApiException {
        ValidateCommunicationChannelRequest validateCommunicationChannelRequest = null;
        CommunicationChannelValidateResponse response = api.validateCommunicationChannel(validateCommunicationChannelRequest);
        // TODO: test validations
    }

}
