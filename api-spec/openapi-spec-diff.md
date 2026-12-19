# API Changelog - 27.1.0.cl vs. 26.12.0.cl


## API Changes

### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details
-  endpoint deprecated


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/get-share-info
-  endpoint deprecated


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/get-shared-content
-  endpoint deprecated


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages
-  endpoint deprecated


### POST /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/update
-  endpoint deprecated


### POST /api/rest/2.0/ai/answer/create
-  endpoint deprecated


### POST /api/rest/2.0/ai/conversation/create
-  endpoint deprecated


### POST /api/rest/2.0/ai/conversation/{conversation_identifier}/converse
-  endpoint deprecated


### POST /api/rest/2.0/ai/data-source-suggestions
-  endpoint deprecated


### POST /api/rest/2.0/ai/memory/import
- :warning: added the new `CHAR_BUDGET` enum value to the `validation_failures/items/reason` response property for the response status `200`
- :warning: added the new `CHAR_BUDGET` enum value to the `validation_failures/items/reason` response property for the response status `201`
- :warning: added the new `INVALID_RELATIONSHIP` enum value to the `validation_failures/items/reason` response property for the response status `200`
- :warning: added the new `INVALID_RELATIONSHIP` enum value to the `validation_failures/items/reason` response property for the response status `201`
- :warning: added the new `SCOPE` enum value to the `validation_failures/items/reason` response property for the response status `200`
- :warning: added the new `SCOPE` enum value to the `validation_failures/items/reason` response property for the response status `201`
- :warning: added the new `UNRESOLVED_COLUMN` enum value to the `validation_failures/items/reason` response property for the response status `200`
- :warning: added the new `UNRESOLVED_COLUMN` enum value to the `validation_failures/items/reason` response property for the response status `201`
- :warning: added the new `UNRESOLVED_REFERENCE` enum value to the `validation_failures/items/reason` response property for the response status `200`
- :warning: added the new `UNRESOLVED_REFERENCE` enum value to the `validation_failures/items/reason` response property for the response status `201`
-  added the optional property `validation_failures/items/entity_key` to the response with the `200` status
-  added the optional property `validation_failures/items/entity_key` to the response with the `201` status


### POST /api/rest/2.0/ai/ontology/export
-  endpoint added


### POST /api/rest/2.0/ai/ontology/import
-  endpoint added


### POST /api/rest/2.0/ai/relevant-questions/
-  endpoint deprecated


### POST /api/rest/2.0/auth/configure
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/auth/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/auth/session/login
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/auth/session/logout
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/auth/session/user
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `last_active_time_in_millis` to the response with the `200` status


### POST /api/rest/2.0/auth/token/custom
-  added the new optional request property `reset_option`


### POST /api/rest/2.0/calendars/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/calendars/generate-csv
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/calendars/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/calendars/{calendar_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/calendars/{calendar_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/collections/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/collections/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/collections/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/collections/{collection_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/configurations/features/assignments/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/configurations/features/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/docs_new_window` to the response with the `200` status
-  added the optional property `items/features/items/docs_new_window` to the response with the `200` status


### POST /api/rest/2.0/configurations/features/values/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/{configuration_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/download-connection-metadata-changes/{connection_identifier}
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/fetch-connection-diff-status/{connection_identifier}
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/{connection_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/{connection_identifier}/resync-metadata
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/{connection_identifier}/revoke-refresh-tokens
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/{connection_identifier}/status
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connections/{connection_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/custom-actions
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/custom-actions/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/custom-actions/{custom_action_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/custom-actions/{custom_action_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/email
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_spotter` to the response with the `200` status


### POST /api/rest/2.0/customization/email/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/email/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_spotter` to the response with the `200` status


### POST /api/rest/2.0/customization/email/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/email/validate
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/email/{template_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/links/search
- :warning: added the new `DATA_APP_SHARE_URL` enum value to the `items/templates/items/type` response property for the response status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/links/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `DATA_APP_SHARE_URL` enum value to the request property `templates/items/type`


### POST /api/rest/2.0/customization/styles/fonts/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/fonts/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/fonts/upload
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/fonts/{font_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/logos/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/styles/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/dbt-connection
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/generate-sync-tml
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/generate-tml
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/update-dbt-connection
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/dbt/{dbt_connection_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/{group_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/{group_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/{input_table_identifier}/columns/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/{input_table_identifier}/columns/{column_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/{input_table_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/{input_table_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/jobs/history/communication-channels/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  removed the non-success response with the status `404`


### POST /api/rest/2.0/localizations/manual-translation/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/locales/{locale}/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/template/export
-  endpoint added


### POST /api/rest/2.0/logs/fetch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/answer/data
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `contents/items/sql_query` to the response with the `200` status


### POST /api/rest/2.0/metadata/answer/sql
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/column-aliases/delete
-  endpoint added


### POST /api/rest/2.0/metadata/column-aliases/export
-  endpoint added


### POST /api/rest/2.0/metadata/column-aliases/import
-  endpoint added


### POST /api/rest/2.0/metadata/copyobject
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `delete_mode`
-  added the new optional request property `delete_reason`


### POST /api/rest/2.0/metadata/headers/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/liveboard/data
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/liveboard/sql
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/parameterize
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/parameterize-fields
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/visualization_headers/items/objId` to the response with the `200` status


### POST /api/rest/2.0/metadata/sql/fetch
-  endpoint added


### POST /api/rest/2.0/metadata/tml/async/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/tml/async/status
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/tml/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/tml/export/batch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/tml/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/unparameterize
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/update-obj-id
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/worksheets/convert
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/metadata/{guid}/search-readiness
-  endpoint added


### POST /api/rest/2.0/metadata/{logical_table_identifier}/build-index
-  endpoint added


### POST /api/rest/2.0/orgs/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/orgs/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `record_offset`
-  added the new optional request property `record_size`


### POST /api/rest/2.0/orgs/{org_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/orgs/{org_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/report/answer
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/report/liveboard
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/search
- :warning: added the new `CAN_CREATE_DATA_APP` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_MUZE_STUDIO_TEMPLATES` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_EDIT_INPUT_TABLES` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_MANAGE_INPUT_TABLES` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_MODIFY_FOLDERS` enum value to the `items/privileges/items/` response property for the response status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `CAN_CREATE_DATA_APP` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_MUZE_STUDIO_TEMPLATES` enum value to the request property `privileges/items/`
-  added the new `CAN_EDIT_INPUT_TABLES` enum value to the request property `privileges/items/`
-  added the new `CAN_MANAGE_INPUT_TABLES` enum value to the request property `privileges/items/`
-  added the new `CAN_MODIFY_FOLDERS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/roles/{role_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/{role_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/schedules/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/schedules/run
-  endpoint added


### POST /api/rest/2.0/schedules/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `run_filter`


### POST /api/rest/2.0/schedules/{schedule_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/schedules/{schedule_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/searchdata
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `include_sql_query`
-  added the optional property `contents/items/sql_query` to the response with the `200` status


### POST /api/rest/2.0/security/column/rules/fetch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/column/rules/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/assign
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `COLLECTION` enum value to the request property `metadata/items/type`


### POST /api/rest/2.0/security/metadata/fetch-object-privileges
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/fetch-permissions
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/manage-object-privilege
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/publish
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/share
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/unpublish
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/principals/fetch-permissions
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/semantic-integrations/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/semantic-integrations/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/semantic-integrations/{semantic_integration_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/semantic-integrations/{semantic_integration_identifier}/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/system
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/communication-channels/validate
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/system/config
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/system/config-overrides
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/config-update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/preferences/communication-channels/configure
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/preferences/communication-channels/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/security-settings/configure
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/system/security-settings/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/assign
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/unassign
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/{tag_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/tags/{tag_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/template/variables/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the non-success response with the status `409`


### POST /api/rest/2.0/template/variables/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/template/variables/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/template/variables/update-values
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/template/variables/{identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/template/variables/{identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the non-success response with the status `409`


### POST /api/rest/2.0/template/variables/{identifier}/update-values
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/activate
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `last_active_time_in_millis` to the response with the `200` status


### POST /api/rest/2.0/users/change-password
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `last_active_time_in_millis` to the response with the `200` status


### POST /api/rest/2.0/users/deactivate
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/force-logout
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/reset-password
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/last_active_time_in_millis` to the response with the `200` status


### POST /api/rest/2.0/users/{user_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/{user_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/branches/commit
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/branches/validate
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/commits/deploy
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/commits/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/commits/{commit_id}/revert
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/config/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/config/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/config/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/vcs/git/config/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/branch/promote
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/commit
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/commit/restore
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/config/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/config/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/config/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/config/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/deploy
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/version-control/runs/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/webhooks/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/webhooks/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/webhooks/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### GET /api/rest/2.0/webhooks/storage-config
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/webhooks/{webhook_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API




## Components
-  the component security scheme `orgSelector` was added




