# ThoughtSpot.RestApi.Sdk.Model.VersionControlPromotePullRequest
The pull request that a promotion opened or updated.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**State** | **string** | Where the pull request stands. NOT_CREATED: the changes are on head_branch, but the pull request is not open yet. Open it from create_url. | 
**Url** | **string** | Page of the pull request in the provider. Absent when state is NOT_CREATED. | [optional] 
**CreateUrl** | **string** | Page that opens the pull request by hand. Present only when state is NOT_CREATED. | [optional] 
**HeadBranch** | **string** | Branch that holds the changes. | 
**BaseBranch** | **string** | Branch the pull request merges into. | 
**Message** | **string** | A warning that the promoted changes may be out of date: the source Org has newer ones waiting in a pull request of its own, which this links to. Absent when nothing was left out. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

