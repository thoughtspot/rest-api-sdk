# OrgsApi

All URIs are relative to *CLUSTER_URL*

| Method | HTTP request |
|------------- | ------------- |
| [**createOrg**](OrgsApi.md#createOrg) | **POST** /api/rest/2.0/orgs/create |
| [**deleteOrg**](OrgsApi.md#deleteOrg) | **POST** /api/rest/2.0/orgs/{org_identifier}/delete |
| [**searchOrgs**](OrgsApi.md#searchOrgs) | **POST** /api/rest/2.0/orgs/search |
| [**updateOrg**](OrgsApi.md#updateOrg) | **POST** /api/rest/2.0/orgs/{org_identifier}/update |


<a id="createOrg"></a>
# **createOrg**
> OrgResponse createOrg(createOrgRequest)



  Version: 9.0.0.cl or later   Creates an Org object.  An Org is a separate tenant: an isolated space with its own users, groups, and content, for example one for each of your customers.  To use this API, the [Orgs](https://docs.thoughtspot.com/cloud/latest/orgs-overview) feature must be enabled in your cluster.  Requires cluster administration (**Can administer Org**) privileges. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;ORG_ADMINISTRATION&#x60; (**Can manage Orgs**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **createOrgRequest** | [**CreateOrgRequest**](CreateOrgRequest.md)

### Return type

[**OrgResponse**](OrgResponse.md)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Organization successfully created. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Unexpected error |  -  |

<a id="deleteOrg"></a>
# **deleteOrg**
> deleteOrg(orgIdentifier)



  Version: 9.0.0.cl or later   Deletes an Org object from the ThoughtSpot system.  An Org is a separate tenant: an isolated space with its own users, groups, and content, for example one for each of your customers.  Requires cluster administration (**Can administer Org**) privilege. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;ORG_ADMINISTRATION&#x60; (**Can manage Orgs**) privilege is required.  When you delete an Org, all its users and objects created in that Org context are removed. However, if the users in the deleted Org also exists in other Orgs, they are removed only from the deleted Org.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **orgIdentifier** | **String**

### Return type

null (empty response body)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Organization successfully deleted. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Unexpected error |  -  |

<a id="searchOrgs"></a>
# **searchOrgs**
> List&lt;OrgResponse&gt; searchOrgs(searchOrgsRequest)



  Version: 9.0.0.cl or later   Gets a list of Orgs configured on the ThoughtSpot system. To get details of a specific Org, specify the Org ID or name. You can also pass parameters such as status, visibility, and user identifiers to get a specific list of Orgs.  An Org is a separate tenant: an isolated space with its own users, groups, and content, for example one for each of your customers.  To paginate the results, &#x60;record_size&#x60; sets the number of Orgs returned and &#x60;record_offset&#x60; (default &#x60;0&#x60;) sets the starting record: increase &#x60;record_offset&#x60; by &#x60;record_size&#x60; until a page returns fewer than &#x60;record_size&#x60; Orgs. If &#x60;record_size&#x60; is omitted or &#x60;-1&#x60;, all matching Orgs are returned.  Requires cluster administration (**Can administer Org**) privileges. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;ORG_ADMINISTRATION&#x60; (**Can manage Orgs**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **searchOrgsRequest** | [**SearchOrgsRequest**](SearchOrgsRequest.md)

### Return type

[**List&lt;OrgResponse&gt;**](OrgResponse.md)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Organization search result. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Unexpected error |  -  |

<a id="updateOrg"></a>
# **updateOrg**
> updateOrg(orgIdentifier, updateOrgRequest)



  Version: 9.0.0.cl or later   Updates an Org object. You can modify Org properties such as name, description, and user associations.  An Org is a separate tenant: an isolated space with its own users, groups, and content, for example one for each of your customers.  Requires cluster administration (**Can administer Org**) privileges. If [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance, the &#x60;ORG_ADMINISTRATION&#x60; (**Can manage Orgs**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **orgIdentifier** | **String**
| **updateOrgRequest** | [**UpdateOrgRequest**](UpdateOrgRequest.md)

### Return type

null (empty response body)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Organization successfully updated. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Unexpected error |  -  |

