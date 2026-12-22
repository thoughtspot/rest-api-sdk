# RolesApi

All URIs are relative to *CLUSTER_URL*

| Method | HTTP request |
|------------- | ------------- |
| [**createRole**](RolesApi.md#createRole) | **POST** /api/rest/2.0/roles/create |
| [**deleteRole**](RolesApi.md#deleteRole) | **POST** /api/rest/2.0/roles/{role_identifier}/delete |
| [**searchRoles**](RolesApi.md#searchRoles) | **POST** /api/rest/2.0/roles/search |
| [**updateRole**](RolesApi.md#updateRole) | **POST** /api/rest/2.0/roles/{role_identifier}/update |


<a id="createRole"></a>
# **createRole**
> RoleResponse createRole(createRoleRequest)



  Version: 9.5.0.cl or later   Creates a Role object in ThoughtSpot.  A Role is a named set of privileges that you assign to groups.  Available only if [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance. To create a Role, the &#x60;ROLE_ADMINISTRATION&#x60; (**Can manage roles**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **createRoleRequest** | [**CreateRoleRequest**](CreateRoleRequest.md)

### Return type

[**RoleResponse**](RoleResponse.md)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Role successfully created. |  -  |
| **400** | Invalid parameters. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Internal error |  -  |

<a id="deleteRole"></a>
# **deleteRole**
> deleteRole(roleIdentifier)



  Version: 9.5.0.cl or later   Deletes a Role object from the ThoughtSpot system.  Available only if [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance. To delete a Role, the &#x60;ROLE_ADMINISTRATION&#x60; (**Can manage roles**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **roleIdentifier** | **String**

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
| **204** | Role successfully deleted. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Internal error |  -  |

<a id="searchRoles"></a>
# **searchRoles**
> List&lt;SearchRoleResponse&gt; searchRoles(searchRolesRequest)



  Version: 9.5.0.cl or later   Gets a list of Role objects from the ThoughtSpot system.  A Role is a named set of privileges that you assign to groups.  Available if [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance. To search for Roles, the &#x60;ROLE_ADMINISTRATION&#x60; (**Can manage roles**) privilege is required.  To get details of a specific Role object, specify the GUID or name. You can also filter the API response based on user group and Org identifiers, privileges assigned to the Role, and deprecation status.  **NOTE**: In addition to the GUID and name, &#x60;role_identifiers&#x60; accepts a Custom object ID if one is configured for the role. The response also includes the &#x60;obj_id&#x60; field for each role that has one set.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **searchRolesRequest** | [**SearchRolesRequest**](SearchRolesRequest.md)

### Return type

[**List&lt;SearchRoleResponse&gt;**](SearchRoleResponse.md)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Roles search result. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Internal error |  -  |

<a id="updateRole"></a>
# **updateRole**
> RoleResponse updateRole(roleIdentifier, updateRoleRequest)



  Version: 9.5.0.cl or later   Updates the properties of a Role object.  A Role is a named set of privileges that you assign to groups.  Available only if [Role-Based Access Control (RBAC)](https://developers.thoughtspot.com/docs/rbac) is enabled on your instance. To update a Role, the &#x60;ROLE_ADMINISTRATION&#x60; (**Can manage roles**) privilege is required.      

### Parameters

| Name | Type |
|------------- | ------------- |
| **roleIdentifier** | **String**
| **updateRoleRequest** | [**UpdateRoleRequest**](UpdateRoleRequest.md)

### Return type

[**RoleResponse**](RoleResponse.md)

### Authorization

[orgSelector](../README.md#orgSelector), [bearerAuth](../README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Role successfully updated. |  -  |
| **400** | Invalid request. |  -  |
| **401** | Unauthorized access. |  -  |
| **403** | Forbidden access. |  -  |
| **500** | Unexpected error |  -  |

