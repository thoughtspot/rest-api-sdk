/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.thoughtspot.client.model.WebhookLiveboardScheduleExportRequest;
import com.thoughtspot.client.model.WebhookLiveboardScheduleViewInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.Serializable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.thoughtspot.client.JSON;

/**
 * Schedule that ran and the settings of this run. Every field is always sent; text fields that have no value are empty strings.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class WebhookLiveboardScheduleDetails implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_SCHEDULE_ID = "scheduleId";
  @SerializedName(SERIALIZED_NAME_SCHEDULE_ID)
  @javax.annotation.Nonnull
  private String scheduleId;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nonnull
  private String name;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nonnull
  private String description;

  public static final String SERIALIZED_NAME_AUTHOR_ID = "authorId";
  @SerializedName(SERIALIZED_NAME_AUTHOR_ID)
  @javax.annotation.Nonnull
  private String authorId;

  public static final String SERIALIZED_NAME_CREATION_TIME = "creationTime";
  @SerializedName(SERIALIZED_NAME_CREATION_TIME)
  @javax.annotation.Nonnull
  private String creationTime;

  public static final String SERIALIZED_NAME_RUN_ID = "runId";
  @SerializedName(SERIALIZED_NAME_RUN_ID)
  @javax.annotation.Nonnull
  private String runId;

  public static final String SERIALIZED_NAME_FILE_FORMAT = "fileFormat";
  @SerializedName(SERIALIZED_NAME_FILE_FORMAT)
  @javax.annotation.Nonnull
  private String fileFormat;

  public static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @javax.annotation.Nonnull
  private String status;

  public static final String SERIALIZED_NAME_USER_IDS = "userIds";
  @SerializedName(SERIALIZED_NAME_USER_IDS)
  @javax.annotation.Nonnull
  private List<String> userIds;

  public static final String SERIALIZED_NAME_GROUP_IDS = "groupIds";
  @SerializedName(SERIALIZED_NAME_GROUP_IDS)
  @javax.annotation.Nonnull
  private List<String> groupIds;

  public static final String SERIALIZED_NAME_EMAIL_IDS = "emailIds";
  @SerializedName(SERIALIZED_NAME_EMAIL_IDS)
  @javax.annotation.Nonnull
  private List<String> emailIds;

  public static final String SERIALIZED_NAME_EXPORT_REQUEST = "exportRequest";
  @SerializedName(SERIALIZED_NAME_EXPORT_REQUEST)
  @javax.annotation.Nullable
  private WebhookLiveboardScheduleExportRequest exportRequest;

  public static final String SERIALIZED_NAME_VIEW_INFO = "viewInfo";
  @SerializedName(SERIALIZED_NAME_VIEW_INFO)
  @javax.annotation.Nullable
  private WebhookLiveboardScheduleViewInfo viewInfo;

  public WebhookLiveboardScheduleDetails() {
  }

  public WebhookLiveboardScheduleDetails scheduleId(@javax.annotation.Nonnull String scheduleId) {
    this.scheduleId = scheduleId;
    return this;
  }

  /**
   * GUID of the schedule.
   * @return scheduleId
   */
  @javax.annotation.Nonnull
  public String getScheduleId() {
    return scheduleId;
  }

  public void setScheduleId(@javax.annotation.Nonnull String scheduleId) {
    this.scheduleId = scheduleId;
  }


  public WebhookLiveboardScheduleDetails name(@javax.annotation.Nonnull String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the schedule.
   * @return name
   */
  @javax.annotation.Nonnull
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nonnull String name) {
    this.name = name;
  }


  public WebhookLiveboardScheduleDetails description(@javax.annotation.Nonnull String description) {
    this.description = description;
    return this;
  }

  /**
   * Description of the schedule, or an empty string.
   * @return description
   */
  @javax.annotation.Nonnull
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nonnull String description) {
    this.description = description;
  }


  public WebhookLiveboardScheduleDetails authorId(@javax.annotation.Nonnull String authorId) {
    this.authorId = authorId;
    return this;
  }

  /**
   * GUID of the user who created the schedule.
   * @return authorId
   */
  @javax.annotation.Nonnull
  public String getAuthorId() {
    return authorId;
  }

  public void setAuthorId(@javax.annotation.Nonnull String authorId) {
    this.authorId = authorId;
  }


  public WebhookLiveboardScheduleDetails creationTime(@javax.annotation.Nonnull String creationTime) {
    this.creationTime = creationTime;
    return this;
  }

  /**
   * When the schedule was created, as an RFC 3339 string in UTC. Empty when not known.
   * @return creationTime
   */
  @javax.annotation.Nonnull
  public String getCreationTime() {
    return creationTime;
  }

  public void setCreationTime(@javax.annotation.Nonnull String creationTime) {
    this.creationTime = creationTime;
  }


  public WebhookLiveboardScheduleDetails runId(@javax.annotation.Nonnull String runId) {
    this.runId = runId;
    return this;
  }

  /**
   * Identifier of this run of the schedule.
   * @return runId
   */
  @javax.annotation.Nonnull
  public String getRunId() {
    return runId;
  }

  public void setRunId(@javax.annotation.Nonnull String runId) {
    this.runId = runId;
  }


  public WebhookLiveboardScheduleDetails fileFormat(@javax.annotation.Nonnull String fileFormat) {
    this.fileFormat = fileFormat;
    return this;
  }

  /**
   * Format of the exported files as set on the schedule, such as &#x60;pdf&#x60;, &#x60;csv&#x60; or &#x60;xlsx&#x60;.
   * @return fileFormat
   */
  @javax.annotation.Nonnull
  public String getFileFormat() {
    return fileFormat;
  }

  public void setFileFormat(@javax.annotation.Nonnull String fileFormat) {
    this.fileFormat = fileFormat;
  }


  public WebhookLiveboardScheduleDetails status(@javax.annotation.Nonnull String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the schedule. Currently always &#x60;SCHEDULED&#x60;.
   * @return status
   */
  @javax.annotation.Nonnull
  public String getStatus() {
    return status;
  }

  public void setStatus(@javax.annotation.Nonnull String status) {
    this.status = status;
  }


  public WebhookLiveboardScheduleDetails userIds(@javax.annotation.Nonnull List<String> userIds) {
    this.userIds = userIds;
    return this;
  }

  public WebhookLiveboardScheduleDetails addUserIdsItem(String userIdsItem) {
    if (this.userIds == null) {
      this.userIds = new ArrayList<>();
    }
    this.userIds.add(userIdsItem);
    return this;
  }

  /**
   * GUIDs of the users the schedule sends to.
   * @return userIds
   */
  @javax.annotation.Nonnull
  public List<String> getUserIds() {
    return userIds;
  }

  public void setUserIds(@javax.annotation.Nonnull List<String> userIds) {
    this.userIds = userIds;
  }


  public WebhookLiveboardScheduleDetails groupIds(@javax.annotation.Nonnull List<String> groupIds) {
    this.groupIds = groupIds;
    return this;
  }

  public WebhookLiveboardScheduleDetails addGroupIdsItem(String groupIdsItem) {
    if (this.groupIds == null) {
      this.groupIds = new ArrayList<>();
    }
    this.groupIds.add(groupIdsItem);
    return this;
  }

  /**
   * GUIDs of the groups the schedule sends to.
   * @return groupIds
   */
  @javax.annotation.Nonnull
  public List<String> getGroupIds() {
    return groupIds;
  }

  public void setGroupIds(@javax.annotation.Nonnull List<String> groupIds) {
    this.groupIds = groupIds;
  }


  public WebhookLiveboardScheduleDetails emailIds(@javax.annotation.Nonnull List<String> emailIds) {
    this.emailIds = emailIds;
    return this;
  }

  public WebhookLiveboardScheduleDetails addEmailIdsItem(String emailIdsItem) {
    if (this.emailIds == null) {
      this.emailIds = new ArrayList<>();
    }
    this.emailIds.add(emailIdsItem);
    return this;
  }

  /**
   * Email addresses added to the schedule as recipients.
   * @return emailIds
   */
  @javax.annotation.Nonnull
  public List<String> getEmailIds() {
    return emailIds;
  }

  public void setEmailIds(@javax.annotation.Nonnull List<String> emailIds) {
    this.emailIds = emailIds;
  }


  public WebhookLiveboardScheduleDetails exportRequest(@javax.annotation.Nullable WebhookLiveboardScheduleExportRequest exportRequest) {
    this.exportRequest = exportRequest;
    return this;
  }

  /**
   * Export settings used to produce the files, or &#x60;null&#x60; when not available.
   * @return exportRequest
   */
  @javax.annotation.Nullable
  public WebhookLiveboardScheduleExportRequest getExportRequest() {
    return exportRequest;
  }

  public void setExportRequest(@javax.annotation.Nullable WebhookLiveboardScheduleExportRequest exportRequest) {
    this.exportRequest = exportRequest;
  }


  public WebhookLiveboardScheduleDetails viewInfo(@javax.annotation.Nullable WebhookLiveboardScheduleViewInfo viewInfo) {
    this.viewInfo = viewInfo;
    return this;
  }

  /**
   * Personalized view the schedule runs on, or &#x60;null&#x60; for the default view.
   * @return viewInfo
   */
  @javax.annotation.Nullable
  public WebhookLiveboardScheduleViewInfo getViewInfo() {
    return viewInfo;
  }

  public void setViewInfo(@javax.annotation.Nullable WebhookLiveboardScheduleViewInfo viewInfo) {
    this.viewInfo = viewInfo;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the WebhookLiveboardScheduleDetails instance itself
   */
  public WebhookLiveboardScheduleDetails putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WebhookLiveboardScheduleDetails webhookLiveboardScheduleDetails = (WebhookLiveboardScheduleDetails) o;
    return Objects.equals(this.scheduleId, webhookLiveboardScheduleDetails.scheduleId) &&
        Objects.equals(this.name, webhookLiveboardScheduleDetails.name) &&
        Objects.equals(this.description, webhookLiveboardScheduleDetails.description) &&
        Objects.equals(this.authorId, webhookLiveboardScheduleDetails.authorId) &&
        Objects.equals(this.creationTime, webhookLiveboardScheduleDetails.creationTime) &&
        Objects.equals(this.runId, webhookLiveboardScheduleDetails.runId) &&
        Objects.equals(this.fileFormat, webhookLiveboardScheduleDetails.fileFormat) &&
        Objects.equals(this.status, webhookLiveboardScheduleDetails.status) &&
        Objects.equals(this.userIds, webhookLiveboardScheduleDetails.userIds) &&
        Objects.equals(this.groupIds, webhookLiveboardScheduleDetails.groupIds) &&
        Objects.equals(this.emailIds, webhookLiveboardScheduleDetails.emailIds) &&
        Objects.equals(this.exportRequest, webhookLiveboardScheduleDetails.exportRequest) &&
        Objects.equals(this.viewInfo, webhookLiveboardScheduleDetails.viewInfo)&&
        Objects.equals(this.additionalProperties, webhookLiveboardScheduleDetails.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scheduleId, name, description, authorId, creationTime, runId, fileFormat, status, userIds, groupIds, emailIds, exportRequest, viewInfo, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookLiveboardScheduleDetails {\n");
    sb.append("    scheduleId: ").append(toIndentedString(scheduleId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    authorId: ").append(toIndentedString(authorId)).append("\n");
    sb.append("    creationTime: ").append(toIndentedString(creationTime)).append("\n");
    sb.append("    runId: ").append(toIndentedString(runId)).append("\n");
    sb.append("    fileFormat: ").append(toIndentedString(fileFormat)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    userIds: ").append(toIndentedString(userIds)).append("\n");
    sb.append("    groupIds: ").append(toIndentedString(groupIds)).append("\n");
    sb.append("    emailIds: ").append(toIndentedString(emailIds)).append("\n");
    sb.append("    exportRequest: ").append(toIndentedString(exportRequest)).append("\n");
    sb.append("    viewInfo: ").append(toIndentedString(viewInfo)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>();
    openapiFields.add("scheduleId");
    openapiFields.add("name");
    openapiFields.add("description");
    openapiFields.add("authorId");
    openapiFields.add("creationTime");
    openapiFields.add("runId");
    openapiFields.add("fileFormat");
    openapiFields.add("status");
    openapiFields.add("userIds");
    openapiFields.add("groupIds");
    openapiFields.add("emailIds");
    openapiFields.add("exportRequest");
    openapiFields.add("viewInfo");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("scheduleId");
    openapiRequiredFields.add("name");
    openapiRequiredFields.add("description");
    openapiRequiredFields.add("authorId");
    openapiRequiredFields.add("creationTime");
    openapiRequiredFields.add("runId");
    openapiRequiredFields.add("fileFormat");
    openapiRequiredFields.add("status");
    openapiRequiredFields.add("userIds");
    openapiRequiredFields.add("groupIds");
    openapiRequiredFields.add("emailIds");
    openapiRequiredFields.add("exportRequest");
    openapiRequiredFields.add("viewInfo");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WebhookLiveboardScheduleDetails
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WebhookLiveboardScheduleDetails.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in WebhookLiveboardScheduleDetails is not found in the empty JSON string", WebhookLiveboardScheduleDetails.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : WebhookLiveboardScheduleDetails.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("scheduleId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `scheduleId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("scheduleId").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if (!jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if (!jsonObj.get("authorId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `authorId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authorId").toString()));
      }
      if (!jsonObj.get("creationTime").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `creationTime` to be a primitive type in the JSON string but got `%s`", jsonObj.get("creationTime").toString()));
      }
      if (!jsonObj.get("runId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `runId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("runId").toString()));
      }
      if (!jsonObj.get("fileFormat").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `fileFormat` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fileFormat").toString()));
      }
      if (!jsonObj.get("status").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `status` to be a primitive type in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("userIds") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("userIds").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `userIds` to be an array in the JSON string but got `%s`", jsonObj.get("userIds").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("groupIds") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("groupIds").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `groupIds` to be an array in the JSON string but got `%s`", jsonObj.get("groupIds").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("emailIds") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("emailIds").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `emailIds` to be an array in the JSON string but got `%s`", jsonObj.get("emailIds").toString()));
      }
      // validate the required field `exportRequest`
      WebhookLiveboardScheduleExportRequest.validateJsonElement(jsonObj.get("exportRequest"));
      // validate the required field `viewInfo`
      WebhookLiveboardScheduleViewInfo.validateJsonElement(jsonObj.get("viewInfo"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WebhookLiveboardScheduleDetails.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WebhookLiveboardScheduleDetails' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WebhookLiveboardScheduleDetails> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WebhookLiveboardScheduleDetails.class));

       return (TypeAdapter<T>) new TypeAdapter<WebhookLiveboardScheduleDetails>() {
           @Override
           public void write(JsonWriter out, WebhookLiveboardScheduleDetails value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public WebhookLiveboardScheduleDetails read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WebhookLiveboardScheduleDetails instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format("The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of WebhookLiveboardScheduleDetails given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WebhookLiveboardScheduleDetails
   * @throws IOException if the JSON string is invalid with respect to WebhookLiveboardScheduleDetails
   */
  public static WebhookLiveboardScheduleDetails fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WebhookLiveboardScheduleDetails.class);
  }

  /**
   * Convert an instance of WebhookLiveboardScheduleDetails to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

