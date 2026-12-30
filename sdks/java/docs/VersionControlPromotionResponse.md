

# VersionControlPromotionResponse

What a promotion did, or on a dry run what one would do.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**source** | [**VersionControlOrgBranch**](VersionControlOrgBranch.md) |  |  |
|**target** | [**VersionControlOrgBranch**](VersionControlOrgBranch.md) |  |  |
|**branchDivergence** | [**VersionControlBranchDivergence**](VersionControlBranchDivergence.md) |  |  [optional] |
|**revisionDetails** | [**VersionControlRevisionDetails**](VersionControlRevisionDetails.md) |  |  [optional] |
|**fileChanges** | [**VersionControlFileChanges**](VersionControlFileChanges.md) |  |  |
|**pullRequest** | [**VersionControlPromotePullRequest**](VersionControlPromotePullRequest.md) |  |  [optional] |
|**message** | **String** | What the promotion did, or on a dry run would do, in prose. If the source Org has newer changes waiting in a pull request of its own, this says that they are not included and links to it.    Version: 27.3.0.cl or later  |  [optional] |


## Implemented Interfaces

* Serializable


