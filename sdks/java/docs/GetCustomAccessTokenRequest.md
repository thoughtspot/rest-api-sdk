

# GetCustomAccessTokenRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**username** | **String** | Username of the ThoughtSpot user. The username is stored in the &#x60;name&#x60; attribute of the user object. |  |
|**password** | **String** | Password of the user account |  [optional] |
|**secretKey** | **String** | The secret key string provided by the ThoughtSpot application server. ThoughtSpot generates a secret key when Trusted authentication is enabled. |  [optional] |
|**validityTimeInSec** | **Integer** | Token validity duration in seconds |  [optional] |
|**orgIdentifier** | **String** | ID or name of the Org context to log in to. If the Org ID or name is not specified but a secret key is provided, the user will be logged into the Org associated with the secret key. If neither the Org ID/name nor the secret key is provided, the user will be logged into the Org context from their previous login session. |  [optional] |
|**scope** | [**TokenScopeInput**](TokenScopeInput.md) | The set of Orgs this token is authorized to operate in, recorded at issuance. Only applicable to a Tenant Administrator. Only SPECIFIC_ORGS is supported for a custom (ABAC) token -- it authorizes the token for the Orgs listed in org_identifiers. Each subsequent request selects one Org from this set using the &#x60;X-Org-Selector&#x60; header.   Version: 26.10.0.cl or later  |  [optional] |
|**persistOption** | [**PersistOptionEnum**](#PersistOptionEnum) | Indicates whether the specified attributes should be persisted or not. RESET and NONE are not applicable if you are setting variable_values. |  |
|**resetOption** | [**List&lt;ResetOptionEnum&gt;**](#List&lt;ResetOptionEnum&gt;) | &lt;div&gt;Beta &lt;/div&gt;  The attributes to clear when &#x60;persist_option&#x60; is &#x60;RESET&#x60;. &#x60;PARAMETERS&#x60; clears the runtime parameters. &#x60;GROUPS&#x60; keeps the user only in the All group of the Org, and requires JWT RBAC and a &#x60;secret_key&#x60;. &#x60;VARIABLE_VALUES&#x60; clears the user&#39;s &#x60;variable_values&#x60; in the Org. &#x60;ALL&#x60; clears the runtime parameters, groups and &#x60;variable_values&#x60;. If empty, the runtime parameters are cleared. |  [optional] |
|**filterRules** | [**List&lt;FilterRules&gt;**](FilterRules.md) | Filter rules. |  [optional] |
|**parameterValues** | [**List&lt;ParameterValues&gt;**](ParameterValues.md) | Allows developers to assign parameter values for existing parameters to a user at login. Note: Using parameter values for row level security use cases will ultimately be deprecated. Developers can still pass data security values via the Custom Access token via the variable_values field and create RLS rules based on custom variables. Please refer to the [ABAC via RLS documentation](https://developers.thoughtspot.com/docs/abac-user-parameters) for more details. |  [optional] |
|**variableValues** | [**List&lt;VariableValues&gt;**](VariableValues.md) | List of variable values where &#x60;name&#x60; references an existing formula variable and &#x60;values&#x60; is any value from the corresponding column.    Version: 10.14.0.cl or later  |  [optional] |
|**objects** | [**List&lt;TokenAccessScopeObject&gt;**](TokenAccessScopeObject.md) | Objects on which the parameter and variable values should be applied to |  [optional] |
|**email** | **String** | (just-in-time (JIT) provisioning)Email address of the user. Specify this attribute when creating a new user. |  [optional] |
|**displayName** | **String** | (just-in-time (JIT) provisioning) Indicates display name of the user. Specify this attribute when creating a new user. |  [optional] |
|**groups** | [**List&lt;GroupObject&gt;**](GroupObject.md) | ID or name of the groups to assign to the user. A new user is created in these groups. For an existing user, &#x60;APPEND&#x60; adds the groups, &#x60;REPLACE&#x60; replaces them, and &#x60;NONE&#x60; and &#x60;RESET&#x60; ignore them. &#x60;REPLACE&#x60; with an empty list removes all groups except the All group. If &#x60;auto_create&#x60; is true, &#x60;APPEND&#x60; and &#x60;REPLACE&#x60; create missing groups. If it is false, missing groups are ignored. Group changes for an existing user require JWT RBAC and a &#x60;secret_key&#x60;. Without them, for example with &#x60;password&#x60;, the groups are ignored. |  [optional] |
|**autoCreate** | **Boolean** |    Creates a new user if the specified username does not exist in ThoughtSpot. To provision a user just-in-time (JIT), set this attribute to true.      Note: For JIT provisioning of a user, the secret_key is required. New formula variables won&#39;t be created.     Version: 10.5.0.cl or later  |  [optional] |



## Enum: PersistOptionEnum

| Name | Value |
|---- | -----|
| REPLACE | &quot;REPLACE&quot; |
| APPEND | &quot;APPEND&quot; |
| NONE | &quot;NONE&quot; |
| RESET | &quot;RESET&quot; |



## Enum: List&lt;ResetOptionEnum&gt;

| Name | Value |
|---- | -----|
| PARAMETERS | &quot;PARAMETERS&quot; |
| GROUPS | &quot;GROUPS&quot; |
| VARIABLE_VALUES | &quot;VARIABLE_VALUES&quot; |
| ALL | &quot;ALL&quot; |


## Implemented Interfaces

* Serializable


