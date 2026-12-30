# ThoughtSpot.RestApi.Sdk.Model.VersionControlPromotionResponse
What a promotion did, or on a dry run what one would do.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Source** | [**VersionControlOrgBranch**](VersionControlOrgBranch.md) |  | 
**Target** | [**VersionControlOrgBranch**](VersionControlOrgBranch.md) |  | 
**BranchDivergence** | [**VersionControlBranchDivergence**](VersionControlBranchDivergence.md) |  | [optional] 
**RevisionDetails** | [**VersionControlRevisionDetails**](VersionControlRevisionDetails.md) |  | [optional] 
**FileChanges** | [**VersionControlFileChanges**](VersionControlFileChanges.md) |  | 
**PullRequest** | [**VersionControlPromotePullRequest**](VersionControlPromotePullRequest.md) |  | [optional] 
**Message** | **string** | What the promotion did, or on a dry run would do, in prose. If the source Org has newer changes waiting in a pull request of its own, this says that they are not included and links to it.    Version: 27.3.0.cl or later  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

