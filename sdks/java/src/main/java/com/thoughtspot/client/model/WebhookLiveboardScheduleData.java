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
import com.thoughtspot.client.model.WebhookLiveboardScheduleDetails;
import com.thoughtspot.client.model.WebhookLiveboardScheduleRecipient;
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
 * Details of a scheduled Liveboard run, sent in the &#x60;data&#x60; field of the event.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class WebhookLiveboardScheduleData implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_SCHEDULE_DETAILS = "scheduleDetails";
  @SerializedName(SERIALIZED_NAME_SCHEDULE_DETAILS)
  @javax.annotation.Nonnull
  private WebhookLiveboardScheduleDetails scheduleDetails;

  public static final String SERIALIZED_NAME_RECIPIENTS = "recipients";
  @SerializedName(SERIALIZED_NAME_RECIPIENTS)
  @javax.annotation.Nonnull
  private List<WebhookLiveboardScheduleRecipient> recipients;

  public static final String SERIALIZED_NAME_AI_HIGHLIGHTS = "aiHighlights";
  @SerializedName(SERIALIZED_NAME_AI_HIGHLIGHTS)
  @javax.annotation.Nonnull
  private String aiHighlights;

  public static final String SERIALIZED_NAME_MSG_UNIQUE_ID = "msgUniqueId";
  @SerializedName(SERIALIZED_NAME_MSG_UNIQUE_ID)
  @javax.annotation.Nonnull
  private String msgUniqueId;

  public static final String SERIALIZED_NAME_CHANNEL_I_D = "channelID";
  @SerializedName(SERIALIZED_NAME_CHANNEL_I_D)
  @javax.annotation.Nonnull
  private String channelID;

  public static final String SERIALIZED_NAME_CHANNEL_TYPE = "channelType";
  @SerializedName(SERIALIZED_NAME_CHANNEL_TYPE)
  @javax.annotation.Nonnull
  private String channelType;

  public static final String SERIALIZED_NAME_COMMUNICATION_TYPE = "communicationType";
  @SerializedName(SERIALIZED_NAME_COMMUNICATION_TYPE)
  @javax.annotation.Nonnull
  private String communicationType;

  public static final String SERIALIZED_NAME_VIEW_INFO = "viewInfo";
  @SerializedName(SERIALIZED_NAME_VIEW_INFO)
  @javax.annotation.Nullable
  private WebhookLiveboardScheduleViewInfo viewInfo;

  public WebhookLiveboardScheduleData() {
  }

  public WebhookLiveboardScheduleData scheduleDetails(@javax.annotation.Nonnull WebhookLiveboardScheduleDetails scheduleDetails) {
    this.scheduleDetails = scheduleDetails;
    return this;
  }

  /**
   * Schedule that ran and the settings of this run.
   * @return scheduleDetails
   */
  @javax.annotation.Nonnull
  public WebhookLiveboardScheduleDetails getScheduleDetails() {
    return scheduleDetails;
  }

  public void setScheduleDetails(@javax.annotation.Nonnull WebhookLiveboardScheduleDetails scheduleDetails) {
    this.scheduleDetails = scheduleDetails;
  }


  public WebhookLiveboardScheduleData recipients(@javax.annotation.Nonnull List<WebhookLiveboardScheduleRecipient> recipients) {
    this.recipients = recipients;
    return this;
  }

  public WebhookLiveboardScheduleData addRecipientsItem(WebhookLiveboardScheduleRecipient recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  /**
   * Recipients this event is for.
   * @return recipients
   */
  @javax.annotation.Nonnull
  public List<WebhookLiveboardScheduleRecipient> getRecipients() {
    return recipients;
  }

  public void setRecipients(@javax.annotation.Nonnull List<WebhookLiveboardScheduleRecipient> recipients) {
    this.recipients = recipients;
  }


  public WebhookLiveboardScheduleData aiHighlights(@javax.annotation.Nonnull String aiHighlights) {
    this.aiHighlights = aiHighlights;
    return this;
  }

  /**
   * AI-generated highlights of the Liveboard, when AI highlights are enabled for the schedule. Otherwise an empty string.
   * @return aiHighlights
   */
  @javax.annotation.Nonnull
  public String getAiHighlights() {
    return aiHighlights;
  }

  public void setAiHighlights(@javax.annotation.Nonnull String aiHighlights) {
    this.aiHighlights = aiHighlights;
  }


  public WebhookLiveboardScheduleData msgUniqueId(@javax.annotation.Nonnull String msgUniqueId) {
    this.msgUniqueId = msgUniqueId;
    return this;
  }

  /**
   * Unique identifier of the message, for tracing and de-duplicating deliveries.
   * @return msgUniqueId
   */
  @javax.annotation.Nonnull
  public String getMsgUniqueId() {
    return msgUniqueId;
  }

  public void setMsgUniqueId(@javax.annotation.Nonnull String msgUniqueId) {
    this.msgUniqueId = msgUniqueId;
  }


  public WebhookLiveboardScheduleData channelID(@javax.annotation.Nonnull String channelID) {
    this.channelID = channelID;
    return this;
  }

  /**
   * Identifier of the webhook configuration that received the event.
   * @return channelID
   */
  @javax.annotation.Nonnull
  public String getChannelID() {
    return channelID;
  }

  public void setChannelID(@javax.annotation.Nonnull String channelID) {
    this.channelID = channelID;
  }


  public WebhookLiveboardScheduleData channelType(@javax.annotation.Nonnull String channelType) {
    this.channelType = channelType;
    return this;
  }

  /**
   * Delivery channel. Always &#x60;webhook&#x60;.
   * @return channelType
   */
  @javax.annotation.Nonnull
  public String getChannelType() {
    return channelType;
  }

  public void setChannelType(@javax.annotation.Nonnull String channelType) {
    this.channelType = channelType;
  }


  public WebhookLiveboardScheduleData communicationType(@javax.annotation.Nonnull String communicationType) {
    this.communicationType = communicationType;
    return this;
  }

  /**
   * Internal notification type. Always &#x60;LiveboardSchedules&#x60; for this event.
   * @return communicationType
   */
  @javax.annotation.Nonnull
  public String getCommunicationType() {
    return communicationType;
  }

  public void setCommunicationType(@javax.annotation.Nonnull String communicationType) {
    this.communicationType = communicationType;
  }


  public WebhookLiveboardScheduleData viewInfo(@javax.annotation.Nullable WebhookLiveboardScheduleViewInfo viewInfo) {
    this.viewInfo = viewInfo;
    return this;
  }

  /**
   * Personalized view the schedule runs on. Usually not sent here; read &#x60;scheduleDetails.viewInfo&#x60; instead, which is always present.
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
   * @return the WebhookLiveboardScheduleData instance itself
   */
  public WebhookLiveboardScheduleData putAdditionalProperty(String key, Object value) {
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
    WebhookLiveboardScheduleData webhookLiveboardScheduleData = (WebhookLiveboardScheduleData) o;
    return Objects.equals(this.scheduleDetails, webhookLiveboardScheduleData.scheduleDetails) &&
        Objects.equals(this.recipients, webhookLiveboardScheduleData.recipients) &&
        Objects.equals(this.aiHighlights, webhookLiveboardScheduleData.aiHighlights) &&
        Objects.equals(this.msgUniqueId, webhookLiveboardScheduleData.msgUniqueId) &&
        Objects.equals(this.channelID, webhookLiveboardScheduleData.channelID) &&
        Objects.equals(this.channelType, webhookLiveboardScheduleData.channelType) &&
        Objects.equals(this.communicationType, webhookLiveboardScheduleData.communicationType) &&
        Objects.equals(this.viewInfo, webhookLiveboardScheduleData.viewInfo)&&
        Objects.equals(this.additionalProperties, webhookLiveboardScheduleData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scheduleDetails, recipients, aiHighlights, msgUniqueId, channelID, channelType, communicationType, viewInfo, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookLiveboardScheduleData {\n");
    sb.append("    scheduleDetails: ").append(toIndentedString(scheduleDetails)).append("\n");
    sb.append("    recipients: ").append(toIndentedString(recipients)).append("\n");
    sb.append("    aiHighlights: ").append(toIndentedString(aiHighlights)).append("\n");
    sb.append("    msgUniqueId: ").append(toIndentedString(msgUniqueId)).append("\n");
    sb.append("    channelID: ").append(toIndentedString(channelID)).append("\n");
    sb.append("    channelType: ").append(toIndentedString(channelType)).append("\n");
    sb.append("    communicationType: ").append(toIndentedString(communicationType)).append("\n");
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
    openapiFields.add("scheduleDetails");
    openapiFields.add("recipients");
    openapiFields.add("aiHighlights");
    openapiFields.add("msgUniqueId");
    openapiFields.add("channelID");
    openapiFields.add("channelType");
    openapiFields.add("communicationType");
    openapiFields.add("viewInfo");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("scheduleDetails");
    openapiRequiredFields.add("recipients");
    openapiRequiredFields.add("aiHighlights");
    openapiRequiredFields.add("msgUniqueId");
    openapiRequiredFields.add("channelID");
    openapiRequiredFields.add("channelType");
    openapiRequiredFields.add("communicationType");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WebhookLiveboardScheduleData
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WebhookLiveboardScheduleData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in WebhookLiveboardScheduleData is not found in the empty JSON string", WebhookLiveboardScheduleData.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : WebhookLiveboardScheduleData.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `scheduleDetails`
      WebhookLiveboardScheduleDetails.validateJsonElement(jsonObj.get("scheduleDetails"));
      // ensure the json data is an array
      if (!jsonObj.get("recipients").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `recipients` to be an array in the JSON string but got `%s`", jsonObj.get("recipients").toString()));
      }

      JsonArray jsonArrayrecipients = jsonObj.getAsJsonArray("recipients");
      // validate the required field `recipients` (array)
      for (int i = 0; i < jsonArrayrecipients.size(); i++) {
        WebhookLiveboardScheduleRecipient.validateJsonElement(jsonArrayrecipients.get(i));
      };
      if (!jsonObj.get("aiHighlights").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `aiHighlights` to be a primitive type in the JSON string but got `%s`", jsonObj.get("aiHighlights").toString()));
      }
      if (!jsonObj.get("msgUniqueId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `msgUniqueId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("msgUniqueId").toString()));
      }
      if (!jsonObj.get("channelID").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `channelID` to be a primitive type in the JSON string but got `%s`", jsonObj.get("channelID").toString()));
      }
      if (!jsonObj.get("channelType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `channelType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("channelType").toString()));
      }
      if (!jsonObj.get("communicationType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `communicationType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("communicationType").toString()));
      }
      // validate the optional field `viewInfo`
      if (jsonObj.get("viewInfo") != null && !jsonObj.get("viewInfo").isJsonNull()) {
        WebhookLiveboardScheduleViewInfo.validateJsonElement(jsonObj.get("viewInfo"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WebhookLiveboardScheduleData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WebhookLiveboardScheduleData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WebhookLiveboardScheduleData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WebhookLiveboardScheduleData.class));

       return (TypeAdapter<T>) new TypeAdapter<WebhookLiveboardScheduleData>() {
           @Override
           public void write(JsonWriter out, WebhookLiveboardScheduleData value) throws IOException {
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
           public WebhookLiveboardScheduleData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WebhookLiveboardScheduleData instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of WebhookLiveboardScheduleData given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WebhookLiveboardScheduleData
   * @throws IOException if the JSON string is invalid with respect to WebhookLiveboardScheduleData
   */
  public static WebhookLiveboardScheduleData fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WebhookLiveboardScheduleData.class);
  }

  /**
   * Convert an instance of WebhookLiveboardScheduleData to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

