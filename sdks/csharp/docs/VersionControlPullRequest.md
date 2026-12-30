# ThoughtSpot.RestApi.Sdk.Model.VersionControlPullRequest
A pull request in the provider, as ThoughtSpot last read it: every few minutes, and before a run or promotion that depends on it. It is no longer read once the Org's configuration is deleted or points elsewhere.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**State** | **string** | CLOSED: closed without being merged, or deleted. If someone reopens it within 14 days it is OPEN again, unless newer changes went elsewhere; then it stays CLOSED until it merges. NOT_CREATED: not open yet. Open it from create_url. | 
**Url** | **string** | Page of the pull request in the provider. Absent when state is NOT_CREATED. | [optional] 
**CreateUrl** | **string** | Page that opens the pull request by hand. Present only when state is NOT_CREATED. | [optional] 
**HeadBranch** | **string** | Branch that holds the changes. | 
**BaseBranch** | **string** | Branch the pull request merges into. | 
**MergeRevision** | **string** | Revision of base_branch that brought the changes in, once merged. Deploy this revision to get them. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

