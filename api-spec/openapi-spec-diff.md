# API Changelog - 26.11.0.cl vs. 26.10.0.cl


## API Changes

### POST /api/rest/2.0/ai/agent/analysts/create
- :warning: the `updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`


### POST /api/rest/2.0/ai/agent/analysts/search
- :warning: the `analysts/items/last_accessed_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `analysts/items/last_accessed_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`
- :warning: the `analysts/items/updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `analysts/items/updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`


### POST /api/rest/2.0/ai/agent/analysts/{analyst_identifier}/update
- :warning: the `updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `updated_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/answers/{answer_identifier}/details
-  added the optional property `answer/sub_queries/items/formulas` to the response with the `200` status
-  added the optional property `answer/sub_queries/items/formulas` to the response with the `201` status
-  added the optional property `answer/sub_queries/items/tokens` to the response with the `200` status
-  added the optional property `answer/sub_queries/items/tokens` to the response with the `201` status


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/get-shared-content
- :warning: added `#/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem` to the `messages/items/user_prompt/attachments/items/` response property `oneOf` list for the response status `200`
- :warning: added `#/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem` to the `messages/items/user_prompt/attachments/items/` response property `oneOf` list for the response status `201`
- :warning: added `#/components/schemas/TextResponseItem, #/components/schemas/ToolCallResponseItem, #/components/schemas/ToolResultResponseItem, #/components/schemas/AnswerResponseItem, #/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem, #/components/schemas/SearchDatasetsResponseItem` to the `messages/items/response_items/items/` response property `oneOf` list for the response status `200`
- :warning: added `#/components/schemas/TextResponseItem, #/components/schemas/ToolCallResponseItem, #/components/schemas/ToolResultResponseItem, #/components/schemas/AnswerResponseItem, #/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem, #/components/schemas/SearchDatasetsResponseItem` to the `messages/items/response_items/items/` response property `oneOf` list for the response status `201`
- :warning: the `code_execution_files/items/created_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `code_execution_files/items/created_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`
- :warning: the `messages/items/response_items/items/` response's property `type` changed from `object` to `any` for status `200`
- :warning: the `messages/items/response_items/items/` response's property `type` changed from `object` to `any` for status `201`
- :warning: the `messages/items/timestamp_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `messages/items/timestamp_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`
- :warning: the `messages/items/user_prompt/attachments/items/` response's property `type` changed from `object` to `any` for status `200`
- :warning: the `messages/items/user_prompt/attachments/items/` response's property `type` changed from `object` to `any` for status `201`
-  added discriminator to `messages/items/response_items/items/` response property for the response status `200`
-  added discriminator to `messages/items/response_items/items/` response property for the response status `201`
-  added discriminator to `messages/items/user_prompt/attachments/items/` response property for the response status `200`
-  added discriminator to `messages/items/user_prompt/attachments/items/` response property for the response status `201`


### GET /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/messages
- :warning: added `#/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem` to the `messages/items/user_prompt/attachments/items/` response property `oneOf` list for the response status `200`
- :warning: added `#/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem` to the `messages/items/user_prompt/attachments/items/` response property `oneOf` list for the response status `201`
- :warning: added `#/components/schemas/TextResponseItem, #/components/schemas/ToolCallResponseItem, #/components/schemas/ToolResultResponseItem, #/components/schemas/AnswerResponseItem, #/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem, #/components/schemas/SearchDatasetsResponseItem` to the `messages/items/response_items/items/` response property `oneOf` list for the response status `200`
- :warning: added `#/components/schemas/TextResponseItem, #/components/schemas/ToolCallResponseItem, #/components/schemas/ToolResultResponseItem, #/components/schemas/AnswerResponseItem, #/components/schemas/FileResponseItem, #/components/schemas/ResourceResponseItem, #/components/schemas/SearchDatasetsResponseItem` to the `messages/items/response_items/items/` response property `oneOf` list for the response status `201`
- :warning: the `code_execution_files/items/created_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `code_execution_files/items/created_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`
- :warning: the `messages/items/response_items/items/` response's property `type` changed from `object` to `any` for status `200`
- :warning: the `messages/items/response_items/items/` response's property `type` changed from `object` to `any` for status `201`
- :warning: the `messages/items/timestamp_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `messages/items/timestamp_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `201`
- :warning: the `messages/items/user_prompt/attachments/items/` response's property `type` changed from `object` to `any` for status `200`
- :warning: the `messages/items/user_prompt/attachments/items/` response's property `type` changed from `object` to `any` for status `201`
-  added discriminator to `messages/items/response_items/items/` response property for the response status `200`
-  added discriminator to `messages/items/response_items/items/` response property for the response status `201`
-  added discriminator to `messages/items/user_prompt/attachments/items/` response property for the response status `200`
-  added discriminator to `messages/items/user_prompt/attachments/items/` response property for the response status `201`


### POST /api/rest/2.0/ai/agent/converse/sse
-  removed the non-success response with the status `401`
-  removed the non-success response with the status `403`


### POST /api/rest/2.0/ai/usage-data/delete
-  endpoint added


### POST /api/rest/2.0/ai/usage-data/search
-  endpoint added


### POST /api/rest/2.0/ai/usage-data/update
-  endpoint added


### GET /api/rest/2.0/ai/usage-data/user
-  endpoint added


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
- :warning: the `incomplete_details` response's property `type` changed from `object` to `array<string>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `extended_properties/displayNameLastUpdatedBy` to the response with the `200` status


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
-  added the optional property `items/features/items/element_config/label` to the response with the `200` status


### POST /api/rest/2.0/configurations/features/values/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `configuration/password` to the response with the `200` status
-  added the optional property `configuration/role` to the response with the `200` status
-  added the optional property `configuration/user` to the response with the `200` status
-  added the optional property `configuration/warehouse` to the response with the `200` status


### POST /api/rest/2.0/connection-configurations/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection-configurations/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/configuration/password` to the response with the `200` status
-  added the optional property `items/configuration/role` to the response with the `200` status
-  added the optional property `items/configuration/user` to the response with the `200` status
-  added the optional property `items/configuration/warehouse` to the response with the `200` status


### POST /api/rest/2.0/connection-configurations/{configuration_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `details/author` to the response with the `200` status
-  added the optional property `details/complete` to the response with the `200` status
-  added the optional property `details/configuration` to the response with the `200` status
-  added the optional property `details/connectionType` to the response with the `200` status
-  added the optional property `details/created` to the response with the `200` status
-  added the optional property `details/description` to the response with the `200` status
-  added the optional property `details/generationNum` to the response with the `200` status
-  added the optional property `details/id` to the response with the `200` status
-  added the optional property `details/indexVersion` to the response with the `200` status
-  added the optional property `details/isDeleted` to the response with the `200` status
-  added the optional property `details/isDeprecated` to the response with the `200` status
-  added the optional property `details/isExternal` to the response with the `200` status
-  added the optional property `details/isHidden` to the response with the `200` status
-  added the optional property `details/modified` to the response with the `200` status
-  added the optional property `details/modifiedBy` to the response with the `200` status
-  added the optional property `details/name` to the response with the `200` status
-  added the optional property `details/owner` to the response with the `200` status
-  added the optional property `details/scheduled` to the response with the `200` status
-  added the optional property `details/tables` to the response with the `200` status
-  added the optional property `details/tags` to the response with the `200` status
-  added the optional property `details/type` to the response with the `200` status


### POST /api/rest/2.0/connection/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/connection/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/data_warehouse_objects/databases/items/schemas/items/tables/items/relationships/items/destDatabase` to the response with the `200` status
-  added the optional property `items/data_warehouse_objects/databases/items/schemas/items/tables/items/relationships/items/destSchema` to the response with the `200` status
-  added the optional property `items/data_warehouse_objects/databases/items/schemas/items/tables/items/relationships/items/destTable` to the response with the `200` status
-  added the optional property `items/data_warehouse_objects/databases/items/schemas/items/tables/items/relationships/items/name` to the response with the `200` status
-  added the optional property `items/data_warehouse_objects/databases/items/schemas/items/tables/items/relationships/items/relationshipKeys` to the response with the `200` status
-  added the optional property `items/details/author` to the response with the `200` status
-  added the optional property `items/details/complete` to the response with the `200` status
-  added the optional property `items/details/configuration` to the response with the `200` status
-  added the optional property `items/details/connectionType` to the response with the `200` status
-  added the optional property `items/details/created` to the response with the `200` status
-  added the optional property `items/details/description` to the response with the `200` status
-  added the optional property `items/details/generationNum` to the response with the `200` status
-  added the optional property `items/details/id` to the response with the `200` status
-  added the optional property `items/details/indexVersion` to the response with the `200` status
-  added the optional property `items/details/isDeleted` to the response with the `200` status
-  added the optional property `items/details/isDeprecated` to the response with the `200` status
-  added the optional property `items/details/isExternal` to the response with the `200` status
-  added the optional property `items/details/isHidden` to the response with the `200` status
-  added the optional property `items/details/modified` to the response with the `200` status
-  added the optional property `items/details/modifiedBy` to the response with the `200` status
-  added the optional property `items/details/name` to the response with the `200` status
-  added the optional property `items/details/owner` to the response with the `200` status
-  added the optional property `items/details/scheduled` to the response with the `200` status
-  added the optional property `items/details/tables` to the response with the `200` status
-  added the optional property `items/details/tags` to the response with the `200` status
-  added the optional property `items/details/type` to the response with the `200` status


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
-  added the optional property `template_properties/company_privacy_policy_url` to the response with the `200` status
-  added the optional property `template_properties/company_website_url` to the response with the `200` status
-  added the optional property `template_properties/contact_support_url` to the response with the `200` status
-  added the optional property `template_properties/cta_button_bg_color` to the response with the `200` status
-  added the optional property `template_properties/cta_text_font_color` to the response with the `200` status
-  added the optional property `template_properties/font_family` to the response with the `200` status
-  added the optional property `template_properties/footer_address` to the response with the `200` status
-  added the optional property `template_properties/footer_phone` to the response with the `200` status
-  added the optional property `template_properties/hide_contact_support_url` to the response with the `200` status
-  added the optional property `template_properties/hide_error_message` to the response with the `200` status
-  added the optional property `template_properties/hide_footer_address` to the response with the `200` status
-  added the optional property `template_properties/hide_footer_phone` to the response with the `200` status
-  added the optional property `template_properties/hide_logo_url` to the response with the `200` status
-  added the optional property `template_properties/hide_manage_notification` to the response with the `200` status
-  added the optional property `template_properties/hide_mobile_app_nudge` to the response with the `200` status
-  added the optional property `template_properties/hide_modify_alert` to the response with the `200` status
-  added the optional property `template_properties/hide_notification_status` to the response with the `200` status
-  added the optional property `template_properties/hide_privacy_policy` to the response with the `200` status
-  added the optional property `template_properties/hide_product_name` to the response with the `200` status
-  added the optional property `template_properties/hide_ts_vocabulary_definitions` to the response with the `200` status
-  added the optional property `template_properties/hide_unsubscribe_link` to the response with the `200` status
-  added the optional property `template_properties/home_url` to the response with the `200` status
-  added the optional property `template_properties/logo_url` to the response with the `200` status
-  added the optional property `template_properties/primary_bg_color` to the response with the `200` status
-  added the optional property `template_properties/product_name` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_answer` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_liveboard` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_spot_iq` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_spotter` to the response with the `200` status


### POST /api/rest/2.0/customization/email/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/customization/email/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/template_properties/company_privacy_policy_url` to the response with the `200` status
-  added the optional property `items/template_properties/company_website_url` to the response with the `200` status
-  added the optional property `items/template_properties/contact_support_url` to the response with the `200` status
-  added the optional property `items/template_properties/cta_button_bg_color` to the response with the `200` status
-  added the optional property `items/template_properties/cta_text_font_color` to the response with the `200` status
-  added the optional property `items/template_properties/font_family` to the response with the `200` status
-  added the optional property `items/template_properties/footer_address` to the response with the `200` status
-  added the optional property `items/template_properties/footer_phone` to the response with the `200` status
-  added the optional property `items/template_properties/hide_contact_support_url` to the response with the `200` status
-  added the optional property `items/template_properties/hide_error_message` to the response with the `200` status
-  added the optional property `items/template_properties/hide_footer_address` to the response with the `200` status
-  added the optional property `items/template_properties/hide_footer_phone` to the response with the `200` status
-  added the optional property `items/template_properties/hide_logo_url` to the response with the `200` status
-  added the optional property `items/template_properties/hide_manage_notification` to the response with the `200` status
-  added the optional property `items/template_properties/hide_mobile_app_nudge` to the response with the `200` status
-  added the optional property `items/template_properties/hide_modify_alert` to the response with the `200` status
-  added the optional property `items/template_properties/hide_notification_status` to the response with the `200` status
-  added the optional property `items/template_properties/hide_privacy_policy` to the response with the `200` status
-  added the optional property `items/template_properties/hide_product_name` to the response with the `200` status
-  added the optional property `items/template_properties/hide_ts_vocabulary_definitions` to the response with the `200` status
-  added the optional property `items/template_properties/hide_unsubscribe_link` to the response with the `200` status
-  added the optional property `items/template_properties/home_url` to the response with the `200` status
-  added the optional property `items/template_properties/logo_url` to the response with the `200` status
-  added the optional property `items/template_properties/primary_bg_color` to the response with the `200` status
-  added the optional property `items/template_properties/product_name` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_answer` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_liveboard` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_spot_iq` to the response with the `200` status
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
-  endpoint added


### POST /api/rest/2.0/customization/links/update
-  endpoint added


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
-  added the optional property `data` to the response with the `200` status


### POST /api/rest/2.0/dbt/generate-sync-tml
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `failed_table_tmls` to the response with the `200` status
-  added the optional property `semantic_report` to the response with the `200` status
-  added the optional property `table_tmls` to the response with the `200` status
-  added the optional property `worksheet_tmls` to the response with the `200` status


### POST /api/rest/2.0/dbt/generate-tml
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `failed_table_tmls` to the response with the `200` status
-  added the optional property `semantic_report` to the response with the `200` status
-  added the optional property `table_tmls` to the response with the `200` status
-  added the optional property `worksheet_tmls` to the response with the `200` status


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
-  added the optional property `content/schemaVersion` to the response with the `200` status


### POST /api/rest/2.0/groups/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `groups/items/role_identifiers`


### POST /api/rest/2.0/groups/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/content/schemaVersion` to the response with the `200` status


### POST /api/rest/2.0/groups/{group_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/groups/{group_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/input-tables/create
-  endpoint added


### POST /api/rest/2.0/input-tables/{input_table_identifier}/columns/create
-  endpoint added


### POST /api/rest/2.0/input-tables/{input_table_identifier}/columns/{column_identifier}/delete
-  endpoint added


### POST /api/rest/2.0/input-tables/{input_table_identifier}/delete
-  endpoint added


### POST /api/rest/2.0/input-tables/{input_table_identifier}/update
-  endpoint added


### POST /api/rest/2.0/jobs/history/communication-channels/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/localizations/manual-translation/locales/{locale}/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `translations` to the response with the `200` status


### POST /api/rest/2.0/logs/fetch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/answer/data
- :warning: response property `contents/items/data_rows/items/` list-of-types was widened by adding types `array` to media type `application/json` of response `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/answer/sql
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/copyobject
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/headers/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `PERSONALISED_VIEW` enum value to the request property `headers_update/items/type`


### POST /api/rest/2.0/metadata/liveboard/data
- :warning: response property `contents/items/data_rows/items/` list-of-types was widened by adding types `array` to media type `application/json` of response `200`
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
- :warning: added `subschema #1: Dependent Objects Variant 1, subschema #2` to the `items/dependent_objects` response property `oneOf` list for the response status `200`
- :warning: the `items/dependent_objects` response's property `type` changed from `object` to `any` for status `200`
- :warning: added the new `TEMPLATE_VARIABLE` enum value to the `items/metadata_type` response property for the response status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `dependent_objects_record_offset`
-  added the new `TEMPLATE_VARIABLE` enum value to the request property `exclude_objects/items/type`
-  added the new `TEMPLATE_VARIABLE` enum value to the request property `metadata/items/type`
-  added the optional property `items/dependent_objects_is_last_batch` to the response with the `200` status
-  added the optional property `items/incomplete_objects/items/code` to the response with the `200` status
-  added the optional property `items/incomplete_objects/items/codeNumber` to the response with the `200` status
-  added the optional property `items/incomplete_objects/items/header` to the response with the `200` status
-  added the optional property `items/incomplete_objects/items/message` to the response with the `200` status
-  added the optional property `items/incomplete_objects/items/type` to the response with the `200` status
-  added the optional property `items/metadata_detail/assignedEntities` to the response with the `200` status
-  added the optional property `items/metadata_detail/assignedGroups` to the response with the `200` status
-  added the optional property `items/metadata_detail/assignedPinboards` to the response with the `200` status
-  added the optional property `items/metadata_detail/assignedRoles` to the response with the `200` status
-  added the optional property `items/metadata_detail/authenticationType` to the response with the `200` status
-  added the optional property `items/metadata_detail/columns` to the response with the `200` status
-  added the optional property `items/metadata_detail/complete` to the response with the `200` status
-  added the optional property `items/metadata_detail/content` to the response with the `200` status
-  added the optional property `items/metadata_detail/customActionTags` to the response with the `200` status
-  added the optional property `items/metadata_detail/customOrder` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataPanelColumnGroups` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataRecency` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataSourceContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataSourceId` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataSourceTypeEnum` to the response with the `200` status
-  added the optional property `items/metadata_detail/dataType` to the response with the `200` status
-  added the optional property `items/metadata_detail/defaultAggrType` to the response with the `200` status
-  added the optional property `items/metadata_detail/defaultDateBucket` to the response with the `200` status
-  added the optional property `items/metadata_detail/derivationExpr` to the response with the `200` status
-  added the optional property `items/metadata_detail/destinationRelationships` to the response with the `200` status
-  added the optional property `items/metadata_detail/destinationTable` to the response with the `200` status
-  added the optional property `items/metadata_detail/disabled` to the response with the `200` status
-  added the optional property `items/metadata_detail/displayName` to the response with the `200` status
-  added the optional property `items/metadata_detail/entityCategory` to the response with the `200` status
-  added the optional property `items/metadata_detail/folderContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/generationType` to the response with the `200` status
-  added the optional property `items/metadata_detail/granularPrivileges` to the response with the `200` status
-  added the optional property `items/metadata_detail/groupIdx` to the response with the `200` status
-  added the optional property `items/metadata_detail/header` to the response with the `200` status
-  added the optional property `items/metadata_detail/incompleteDetail` to the response with the `200` status
-  added the optional property `items/metadata_detail/indexPriority` to the response with the `200` status
-  added the optional property `items/metadata_detail/indexType` to the response with the `200` status
-  added the optional property `items/metadata_detail/indicateOneToManyOnUI` to the response with the `200` status
-  added the optional property `items/metadata_detail/inheritedFolders` to the response with the `200` status
-  added the optional property `items/metadata_detail/inheritedGroups` to the response with the `200` status
-  added the optional property `items/metadata_detail/injectedInlineValues` to the response with the `200` status
-  added the optional property `items/metadata_detail/isAdditive` to the response with the `200` status
-  added the optional property `items/metadata_detail/isAttributionDimension` to the response with the `200` status
-  added the optional property `items/metadata_detail/isCached` to the response with the `200` status
-  added the optional property `items/metadata_detail/isCyclic` to the response with the `200` status
-  added the optional property `items/metadata_detail/isDerived` to the response with the `200` status
-  added the optional property `items/metadata_detail/isOneToOneJoin` to the response with the `200` status
-  added the optional property `items/metadata_detail/isParameterized` to the response with the `200` status
-  added the optional property `items/metadata_detail/isPrimaryKey` to the response with the `200` status
-  added the optional property `items/metadata_detail/isStrictDateColumn` to the response with the `200` status
-  added the optional property `items/metadata_detail/isSuperUser` to the response with the `200` status
-  added the optional property `items/metadata_detail/isSystemPrincipal` to the response with the `200` status
-  added the optional property `items/metadata_detail/isTimeBucketRestricted` to the response with the `200` status
-  added the optional property `items/metadata_detail/joinType` to the response with the `200` status
-  added the optional property `items/metadata_detail/logicalTableContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/logicalTableList` to the response with the `200` status
-  added the optional property `items/metadata_detail/metadataVersion` to the response with the `200` status
-  added the optional property `items/metadata_detail/ownerName` to the response with the `200` status
-  added the optional property `items/metadata_detail/ownerType` to the response with the `200` status
-  added the optional property `items/metadata_detail/parameters` to the response with the `200` status
-  added the optional property `items/metadata_detail/parenttype` to the response with the `200` status
-  added the optional property `items/metadata_detail/personalised_views` to the response with the `200` status
-  added the optional property `items/metadata_detail/physicalTableGUID` to the response with the `200` status
-  added the optional property `items/metadata_detail/physicalTableVersion` to the response with the `200` status
-  added the optional property `items/metadata_detail/position` to the response with the `200` status
-  added the optional property `items/metadata_detail/precision` to the response with the `200` status
-  added the optional property `items/metadata_detail/privileges` to the response with the `200` status
-  added the optional property `items/metadata_detail/publishAcrossOrgs` to the response with the `200` status
-  added the optional property `items/metadata_detail/relationships` to the response with the `200` status
-  added the optional property `items/metadata_detail/relationshipsWithin` to the response with the `200` status
-  added the optional property `items/metadata_detail/reportContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/scale` to the response with the `200` status
-  added the optional property `items/metadata_detail/sourceColumns` to the response with the `200` status
-  added the optional property `items/metadata_detail/sourceTable` to the response with the `200` status
-  added the optional property `items/metadata_detail/sources` to the response with the `200` status
-  added the optional property `items/metadata_detail/spotiqPreference` to the response with the `200` status
-  added the optional property `items/metadata_detail/state` to the response with the `200` status
-  added the optional property `items/metadata_detail/synonymType` to the response with the `200` status
-  added the optional property `items/metadata_detail/synonyms` to the response with the `200` status
-  added the optional property `items/metadata_detail/tableFilters` to the response with the `200` status
-  added the optional property `items/metadata_detail/targetColumns` to the response with the `200` status
-  added the optional property `items/metadata_detail/tenantId` to the response with the `200` status
-  added the optional property `items/metadata_detail/type` to the response with the `200` status
-  added the optional property `items/metadata_detail/userContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/userGroupContent` to the response with the `200` status
-  added the optional property `items/metadata_detail/valueCasing` to the response with the `200` status
-  added the optional property `items/metadata_detail/visibility` to the response with the `200` status
-  added the optional property `items/metadata_detail/worksheetLevelJoins` to the response with the `200` status
-  added the optional property `items/metadata_header/aiAnswerGenerationDisabled` to the response with the `200` status
-  added the optional property `items/metadata_header/author` to the response with the `200` status
-  added the optional property `items/metadata_header/authorDisplayName` to the response with the `200` status
-  added the optional property `items/metadata_header/authorName` to the response with the `200` status
-  added the optional property `items/metadata_header/belongToAllOrgs` to the response with the `200` status
-  added the optional property `items/metadata_header/cachedDataAsOf` to the response with the `200` status
-  added the optional property `items/metadata_header/chartType` to the response with the `200` status
-  added the optional property `items/metadata_header/clientState` to the response with the `200` status
-  added the optional property `items/metadata_header/configs` to the response with the `200` status
-  added the optional property `items/metadata_header/connectionDisabled` to the response with the `200` status
-  added the optional property `items/metadata_header/contentUpgradeId` to the response with the `200` status
-  added the optional property `items/metadata_header/created` to the response with the `200` status
-  added the optional property `items/metadata_header/csrProtected` to the response with the `200` status
-  added the optional property `items/metadata_header/dataSourceName` to the response with the `200` status
-  added the optional property `items/metadata_header/dataSourceType` to the response with the `200` status
-  added the optional property `items/metadata_header/dataUploadEnabled` to the response with the `200` status
-  added the optional property `items/metadata_header/databaseStripe` to the response with the `200` status
-  added the optional property `items/metadata_header/datasetId` to the response with the `200` status
-  added the optional property `items/metadata_header/description` to the response with the `200` status
-  added the optional property `items/metadata_header/descriptionAutoGenerated` to the response with the `200` status
-  added the optional property `items/metadata_header/displayName` to the response with the `200` status
-  added the optional property `items/metadata_header/generationNum` to the response with the `200` status
-  added the optional property `items/metadata_header/hasLenientDiscoverability` to the response with the `200` status
-  added the optional property `items/metadata_header/hasMandatoryFilter` to the response with the `200` status
-  added the optional property `items/metadata_header/hasTabs` to the response with the `200` status
-  added the optional property `items/metadata_header/headerUpgradeId` to the response with the `200` status
-  added the optional property `items/metadata_header/id` to the response with the `200` status
-  added the optional property `items/metadata_header/indexVersion` to the response with the `200` status
-  added the optional property `items/metadata_header/isAutoCreated` to the response with the `200` status
-  added the optional property `items/metadata_header/isAutoDelete` to the response with the `200` status
-  added the optional property `items/metadata_header/isConnectionConfigurationDisabled` to the response with the `200` status
-  added the optional property `items/metadata_header/isDeleted` to the response with the `200` status
-  added the optional property `items/metadata_header/isDeprecated` to the response with the `200` status
-  added the optional property `items/metadata_header/isExternal` to the response with the `200` status
-  added the optional property `items/metadata_header/isHidden` to the response with the `200` status
-  added the optional property `items/metadata_header/isMandatoryFilterValueSelected` to the response with the `200` status
-  added the optional property `items/metadata_header/isMaterialized` to the response with the `200` status
-  added the optional property `items/metadata_header/isParameterized` to the response with the `200` status
-  added the optional property `items/metadata_header/isPublished` to the response with the `200` status
-  added the optional property `items/metadata_header/isSharedViaConnection` to the response with the `200` status
-  added the optional property `items/metadata_header/isTimeSeriesKPI` to the response with the `200` status
-  added the optional property `items/metadata_header/isVerified` to the response with the `200` status
-  added the optional property `items/metadata_header/isVersioningEnabled` to the response with the `200` status
-  added the optional property `items/metadata_header/modelVersion` to the response with the `200` status
-  added the optional property `items/metadata_header/modified` to the response with the `200` status
-  added the optional property `items/metadata_header/modifiedBy` to the response with the `200` status
-  added the optional property `items/metadata_header/name` to the response with the `200` status
-  added the optional property `items/metadata_header/numDefaultPinboards` to the response with the `200` status
-  added the optional property `items/metadata_header/numInheritedAssignedRoles` to the response with the `200` status
-  added the optional property `items/metadata_header/numMemberUsers` to the response with the `200` status
-  added the optional property `items/metadata_header/objId` to the response with the `200` status
-  added the optional property `items/metadata_header/orgIds` to the response with the `200` status
-  added the optional property `items/metadata_header/owner` to the response with the `200` status
-  added the optional property `items/metadata_header/ownerOrgId` to the response with the `200` status
-  added the optional property `items/metadata_header/parameterizedConnection` to the response with the `200` status
-  added the optional property `items/metadata_header/referencedVizType` to the response with the `200` status
-  added the optional property `items/metadata_header/relationWithUser` to the response with the `200` status
-  added the optional property `items/metadata_header/reportId` to the response with the `200` status
-  added the optional property `items/metadata_header/resolvedObjects` to the response with the `200` status
-  added the optional property `items/metadata_header/rowCount` to the response with the `200` status
-  added the optional property `items/metadata_header/schemaStripe` to the response with the `200` status
-  added the optional property `items/metadata_header/statistics` to the response with the `200` status
-  added the optional property `items/metadata_header/subType` to the response with the `200` status
-  added the optional property `items/metadata_header/syncWithSource` to the response with the `200` status
-  added the optional property `items/metadata_header/tags` to the response with the `200` status
-  added the optional property `items/metadata_header/totalContainerCount` to the response with the `200` status
-  added the optional property `items/metadata_header/type` to the response with the `200` status
-  added the optional property `items/metadata_header/viewId` to the response with the `200` status
-  added the optional property `items/stats/favorites` to the response with the `200` status
-  added the optional property `items/stats/last_accessed` to the response with the `200` status
-  added the optional property `items/stats/views` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/author` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/created` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/id` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/modified` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/modifiedBy` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/name` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/objId` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/owner` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/size` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/title` to the response with the `200` status
-  added the optional property `items/visualization_headers/items/vizType` to the response with the `200` status


### POST /api/rest/2.0/metadata/tml/async/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `import_response/object` to the response with the `200` status
-  added the optional property `import_response/status` to the response with the `200` status


### POST /api/rest/2.0/metadata/tml/async/status
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `status_list/items/import_response/object` to the response with the `200` status
-  added the optional property `status_list/items/import_response/status` to the response with the `200` status


### POST /api/rest/2.0/metadata/tml/export
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/edoc` to the response with the `200` status
-  added the optional property `items/info` to the response with the `200` status


### POST /api/rest/2.0/metadata/tml/export/batch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `batch_offset` to the response with the `200` status
-  added the optional property `batch_size` to the response with the `200` status
-  added the optional property `isLastBatch` to the response with the `200` status
-  added the optional property `result` to the response with the `200` status


### POST /api/rest/2.0/metadata/tml/import
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/guid` to the response with the `200` status
-  added the optional property `items/name` to the response with the `200` status
-  added the optional property `items/request_index` to the response with the `200` status
-  added the optional property `items/response` to the response with the `200` status


### POST /api/rest/2.0/metadata/unparameterize
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/metadata/update-obj-id
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `PERSONALISED_VIEW` enum value to the request property `metadata/items/type`


### POST /api/rest/2.0/metadata/worksheets/convert
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/orgs/create
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/orgs/search
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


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
- :warning: the `creation_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `modification_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/search
- :warning: the `items/creation_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `items/modification_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/{role_identifier}/delete
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/roles/{role_identifier}/update
- :warning: the `creation_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
- :warning: the `modification_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/schedules/create
- :warning: the `creation_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/schedules/run
-  endpoint added


### POST /api/rest/2.0/schedules/search
- :warning: the `items/creation_time_in_millis` response's property `type/format` changed from `object` to `integer/int64` for status `200`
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
- :warning: response property `contents/items/data_rows/items/` list-of-types was widened by adding types `array` to media type `application/json` of response `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/column/rules/fetch
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/column/rules/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/assign
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/fetch-object-privileges
- :warning: the `metadata_object_privileges` response's property `type` changed from `object` to `array<object>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/fetch-permissions
- :warning: the `metadata_permission_details` response's property `type` changed from `object` to `array<object>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `PERSONALISED_VIEW` enum value to the request property `metadata/items/type`


### POST /api/rest/2.0/security/metadata/manage-object-privilege
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/publish
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/metadata/share
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `PERSONALISED_VIEW` enum value to the request property `metadata/items/type`
-  added the new `PERSONALISED_VIEW` enum value to the request property `metadata_type`


### POST /api/rest/2.0/security/metadata/unpublish
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/security/principals/fetch-permissions
- :warning: the `principal_permission_details` response's property `type` changed from `object` to `array<object>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new `PERSONALISED_VIEW` enum value to the request property `default_metadata_type`
-  added the new `PERSONALISED_VIEW` enum value to the request property `metadata/items/type`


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
-  added the optional property `maintenance_schedule` to the response with the `200` status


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


### POST /api/rest/2.0/template/variables/{identifier}/update-values
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/activate
- :warning: the `incomplete_details` response's property `type` changed from `object` to `array<string>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `extended_properties/displayNameLastUpdatedBy` to the response with the `200` status


### POST /api/rest/2.0/users/change-password
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API


### POST /api/rest/2.0/users/create
- :warning: the `incomplete_details` response's property `type` changed from `object` to `array<string>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `extended_properties/displayNameLastUpdatedBy` to the response with the `200` status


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
- :warning: the `items/incomplete_details` response's property `type` changed from `object` to `array<string>` for status `200`
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the optional property `items/extended_properties/displayNameLastUpdatedBy` to the response with the `200` status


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
-  added the optional property `items/config/trust_policy_template/Statement` to the response with the `200` status
-  added the optional property `items/config/trust_policy_template/Version` to the response with the `200` status


### POST /api/rest/2.0/webhooks/{webhook_identifier}/update
-  the endpoint scheme security `bearerAuth` was added to the API
-  the endpoint scheme security `bearerAuth AND orgSelector` was added to the API
-  added the new optional request property `operation`




## Components
-  the component security scheme `orgSelector` was added




