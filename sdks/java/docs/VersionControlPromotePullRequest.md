

# VersionControlPromotePullRequest

The pull request that a promotion opened or updated.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | Where the pull request stands. NOT_CREATED: the changes are on head_branch, but the pull request is not open yet. Open it from create_url. |  |
|**url** | **String** | Page of the pull request in the provider. Absent when state is NOT_CREATED. |  [optional] |
|**createUrl** | **String** | Page that opens the pull request by hand. Present only when state is NOT_CREATED. |  [optional] |
|**headBranch** | **String** | Branch that holds the changes. |  |
|**baseBranch** | **String** | Branch the pull request merges into. |  |
|**message** | **String** | A warning that the promoted changes may be out of date: the source Org has newer ones waiting in a pull request of its own, which this links to. Absent when nothing was left out. |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| OPEN | &quot;OPEN&quot; |
| MERGED | &quot;MERGED&quot; |
| CLOSED | &quot;CLOSED&quot; |
| NOT_CREATED | &quot;NOT_CREATED&quot; |


## Implemented Interfaces

* Serializable


