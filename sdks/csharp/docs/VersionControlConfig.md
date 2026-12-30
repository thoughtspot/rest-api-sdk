# ThoughtSpot.RestApi.Sdk.Model.VersionControlConfig
An Org's stored version control configuration.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Org** | [**Org**](Org.md) |  | 
**Provider** | **string** | Version control provider hosting the repository. | 
**RepositoryUrl** | **string** | HTTPS URL of the repository this Org versions to. | 
**CommitBranch** | **string** | Branch that versioning runs commit to. | 
**RootDir** | **string** | Repository-relative directory that every write resolves under. Empty when writes go to the repository root. | [optional] 
**Credential** | [**VersionControlCredentialStatus**](VersionControlCredentialStatus.md) |  | 
**DisabledOperations** | **List&lt;VersionControlConfig.DisabledOperationsEnum&gt;** | Operations turned off for this Org. Empty when none are. | 
**WriteMode** | **string** | How commits and promotions reach commit_branch. DIRECT_TO_BRANCH pushes to it. PULL_REQUEST opens a pull request into it.    Version: 27.3.0.cl or later  | [optional] 
**CreatedBy** | [**VersionControlPrincipal**](VersionControlPrincipal.md) |  | 
**CreationTimeInMillis** | **float** | Creation time, in milliseconds since the Unix epoch. | 
**LastModifiedBy** | [**VersionControlPrincipal**](VersionControlPrincipal.md) |  | 
**ModificationTimeInMillis** | **float** | Last write time, in milliseconds since the Unix epoch. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

