# ThoughtSpot.RestApi.Sdk.Model.UpdateVersionControlConfigRequest

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Provider** | **string** | Version control provider hosting the repository. Omit this to leave the stored provider unchanged. | [optional] 
**RepositoryUrl** | **string** | HTTPS URL of the repository your Org versions to. Omit this to leave the stored repository unchanged. | [optional] 
**CommitBranch** | **string** | Branch that versioning runs commit to. Omit this to leave the stored branch unchanged. | [optional] 
**RootDir** | **string** | Repository-relative directory that every write must resolve under. Send an empty string to use the repository root. Omit this to leave the stored directory unchanged. | [optional] 
**Credential** | [**VersionControlCredentialInput**](VersionControlCredentialInput.md) | Credential ThoughtSpot uses to reach the repository. Omit this to keep the stored credential, unless the provider, host or repository owner changed, in which case a new credential is required. | [optional] 
**DisabledOperations** | **List&lt;UpdateVersionControlConfigRequest.DisabledOperationsEnum&gt;** | Operations to turn off for this Org, replacing whatever is stored. Send an empty array to disable nothing. Omit this to leave the stored set unchanged. | [optional] 
**WriteMode** | **string** | How commits and promotions reach commit_branch. The token must be able to write that way. If a pull request is in progress, a new mode applies once it is merged or closed. Omit this to leave the stored mode unchanged.    Version: 27.3.0.cl or later  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

