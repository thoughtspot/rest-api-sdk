

# VersionControlPullRequest

A pull request in the provider, as ThoughtSpot last read it: every few minutes, and before a run or promotion that depends on it. It is no longer read once the Org's configuration is deleted or points elsewhere.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**state** | [**StateEnum**](#StateEnum) | CLOSED: closed without being merged, or deleted. If someone reopens it within 14 days it is OPEN again, unless newer changes went elsewhere; then it stays CLOSED until it merges. NOT_CREATED: not open yet. Open it from create_url. |  |
|**url** | **String** | Page of the pull request in the provider. Absent when state is NOT_CREATED. |  [optional] |
|**createUrl** | **String** | Page that opens the pull request by hand. Present only when state is NOT_CREATED. |  [optional] |
|**headBranch** | **String** | Branch that holds the changes. |  |
|**baseBranch** | **String** | Branch the pull request merges into. |  |
|**mergeRevision** | **String** | Revision of base_branch that brought the changes in, once merged. Deploy this revision to get them. |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| OPEN | &quot;OPEN&quot; |
| MERGED | &quot;MERGED&quot; |
| CLOSED | &quot;CLOSED&quot; |
| NOT_CREATED | &quot;NOT_CREATED&quot; |


## Implemented Interfaces

* Serializable


