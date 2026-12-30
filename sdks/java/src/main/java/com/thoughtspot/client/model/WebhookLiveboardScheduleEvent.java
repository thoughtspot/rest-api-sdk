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
import com.thoughtspot.client.model.WebhookEventActor;
import com.thoughtspot.client.model.WebhookEventMetadataObject;
import com.thoughtspot.client.model.WebhookEventSource;
import com.thoughtspot.client.model.WebhookLiveboardScheduleData;
import java.io.IOException;
import java.util.Arrays;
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
 * Event that ThoughtSpot sends to a webhook subscribed to &#x60;LIVEBOARD_SCHEDULE&#x60; each time a scheduled Liveboard runs. ThoughtSpot sends one event for each ThoughtSpot user on the schedule and one event for all external email recipients together.  How the event arrives depends on the webhook configuration and the run: - No storage destination, no files: the request body is this object, sent as &#x60;application/json&#x60;. - No storage destination, with files: a &#x60;multipart/form-data&#x60; request. The &#x60;payload&#x60; field holds this object as JSON, and each file is a part named after its extension: &#x60;pdf_files&#x60;, &#x60;csv_files&#x60;, &#x60;xlsx_files&#x60; or &#x60;other_files&#x60;. - Storage destination (AWS S3 or GCP GCS) configured: always a &#x60;multipart/form-data&#x60; request, even when the run has no files. The &#x60;payload&#x60; field holds this object and the &#x60;file_attachments&#x60; field holds a &#x60;WebhookLiveboardScheduleFileAttachments&#x60; object as JSON. The files are written to the bucket and are not in the request.  If signature verification is configured, the request has a header (default &#x60;X-Webhook-Signature&#x60;) with the value &#x60;sha256&#x3D;&lt;signature&gt;,t&#x3D;&lt;timestamp&gt;&#x60;. &#x60;signature&#x60; is the hex-encoded HMAC-SHA256, keyed with the webhook secret, of &#x60;&lt;timestamp&gt;.&#x60; followed by the raw request body.   Version: 10.14.0.cl or later 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class WebhookLiveboardScheduleEvent implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_EVENT_ID = "eventId";
  @SerializedName(SERIALIZED_NAME_EVENT_ID)
  @javax.annotation.Nonnull
  private String eventId;

  public static final String SERIALIZED_NAME_TIMESTAMP = "timestamp";
  @SerializedName(SERIALIZED_NAME_TIMESTAMP)
  @javax.annotation.Nonnull
  private String timestamp;

  /**
   * Type of the event. Always &#x60;LIVEBOARD_SCHEDULE&#x60; for this payload.
   */
  @JsonAdapter(EventTypeEnum.Adapter.class)
  public enum EventTypeEnum {
    LIVEBOARD_SCHEDULE("LIVEBOARD_SCHEDULE");

    private String value;

    EventTypeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static EventTypeEnum fromValue(String value) {
      for (EventTypeEnum b : EventTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<EventTypeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final EventTypeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public EventTypeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return EventTypeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      EventTypeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_EVENT_TYPE = "eventType";
  @SerializedName(SERIALIZED_NAME_EVENT_TYPE)
  @javax.annotation.Nonnull
  private EventTypeEnum eventType;

  public static final String SERIALIZED_NAME_SCHEMA_VERSION = "schemaVersion";
  @SerializedName(SERIALIZED_NAME_SCHEMA_VERSION)
  @javax.annotation.Nonnull
  private String schemaVersion;

  public static final String SERIALIZED_NAME_SOURCE = "source";
  @SerializedName(SERIALIZED_NAME_SOURCE)
  @javax.annotation.Nonnull
  private WebhookEventSource source;

  public static final String SERIALIZED_NAME_ACTOR = "actor";
  @SerializedName(SERIALIZED_NAME_ACTOR)
  @javax.annotation.Nonnull
  private WebhookEventActor actor;

  public static final String SERIALIZED_NAME_METADATA_OBJECT = "metadataObject";
  @SerializedName(SERIALIZED_NAME_METADATA_OBJECT)
  @javax.annotation.Nonnull
  private WebhookEventMetadataObject metadataObject;

  public static final String SERIALIZED_NAME_DATA = "data";
  @SerializedName(SERIALIZED_NAME_DATA)
  @javax.annotation.Nonnull
  private WebhookLiveboardScheduleData data;

  public WebhookLiveboardScheduleEvent() {
  }

  public WebhookLiveboardScheduleEvent eventId(@javax.annotation.Nonnull String eventId) {
    this.eventId = eventId;
    return this;
  }

  /**
   * Unique identifier of the event.
   * @return eventId
   */
  @javax.annotation.Nonnull
  public String getEventId() {
    return eventId;
  }

  public void setEventId(@javax.annotation.Nonnull String eventId) {
    this.eventId = eventId;
  }


  public WebhookLiveboardScheduleEvent timestamp(@javax.annotation.Nonnull String timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Time ThoughtSpot sent the event, as an RFC 3339 string in UTC.
   * @return timestamp
   */
  @javax.annotation.Nonnull
  public String getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(@javax.annotation.Nonnull String timestamp) {
    this.timestamp = timestamp;
  }


  public WebhookLiveboardScheduleEvent eventType(@javax.annotation.Nonnull EventTypeEnum eventType) {
    this.eventType = eventType;
    return this;
  }

  /**
   * Type of the event. Always &#x60;LIVEBOARD_SCHEDULE&#x60; for this payload.
   * @return eventType
   */
  @javax.annotation.Nonnull
  public EventTypeEnum getEventType() {
    return eventType;
  }

  public void setEventType(@javax.annotation.Nonnull EventTypeEnum eventType) {
    this.eventType = eventType;
  }


  public WebhookLiveboardScheduleEvent schemaVersion(@javax.annotation.Nonnull String schemaVersion) {
    this.schemaVersion = schemaVersion;
    return this;
  }

  /**
   * Version of the payload format. Currently &#x60;1.0&#x60;.
   * @return schemaVersion
   */
  @javax.annotation.Nonnull
  public String getSchemaVersion() {
    return schemaVersion;
  }

  public void setSchemaVersion(@javax.annotation.Nonnull String schemaVersion) {
    this.schemaVersion = schemaVersion;
  }


  public WebhookLiveboardScheduleEvent source(@javax.annotation.Nonnull WebhookEventSource source) {
    this.source = source;
    return this;
  }

  /**
   * ThoughtSpot instance and Org that sent the event.
   * @return source
   */
  @javax.annotation.Nonnull
  public WebhookEventSource getSource() {
    return source;
  }

  public void setSource(@javax.annotation.Nonnull WebhookEventSource source) {
    this.source = source;
  }


  public WebhookLiveboardScheduleEvent actor(@javax.annotation.Nonnull WebhookEventActor actor) {
    this.actor = actor;
    return this;
  }

  /**
   * Who triggered the event. Always the system for schedules.
   * @return actor
   */
  @javax.annotation.Nonnull
  public WebhookEventActor getActor() {
    return actor;
  }

  public void setActor(@javax.annotation.Nonnull WebhookEventActor actor) {
    this.actor = actor;
  }


  public WebhookLiveboardScheduleEvent metadataObject(@javax.annotation.Nonnull WebhookEventMetadataObject metadataObject) {
    this.metadataObject = metadataObject;
    return this;
  }

  /**
   * Liveboard the schedule exported.
   * @return metadataObject
   */
  @javax.annotation.Nonnull
  public WebhookEventMetadataObject getMetadataObject() {
    return metadataObject;
  }

  public void setMetadataObject(@javax.annotation.Nonnull WebhookEventMetadataObject metadataObject) {
    this.metadataObject = metadataObject;
  }


  public WebhookLiveboardScheduleEvent data(@javax.annotation.Nonnull WebhookLiveboardScheduleData data) {
    this.data = data;
    return this;
  }

  /**
   * Details of the schedule run and its recipients.
   * @return data
   */
  @javax.annotation.Nonnull
  public WebhookLiveboardScheduleData getData() {
    return data;
  }

  public void setData(@javax.annotation.Nonnull WebhookLiveboardScheduleData data) {
    this.data = data;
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
   * @return the WebhookLiveboardScheduleEvent instance itself
   */
  public WebhookLiveboardScheduleEvent putAdditionalProperty(String key, Object value) {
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
    WebhookLiveboardScheduleEvent webhookLiveboardScheduleEvent = (WebhookLiveboardScheduleEvent) o;
    return Objects.equals(this.eventId, webhookLiveboardScheduleEvent.eventId) &&
        Objects.equals(this.timestamp, webhookLiveboardScheduleEvent.timestamp) &&
        Objects.equals(this.eventType, webhookLiveboardScheduleEvent.eventType) &&
        Objects.equals(this.schemaVersion, webhookLiveboardScheduleEvent.schemaVersion) &&
        Objects.equals(this.source, webhookLiveboardScheduleEvent.source) &&
        Objects.equals(this.actor, webhookLiveboardScheduleEvent.actor) &&
        Objects.equals(this.metadataObject, webhookLiveboardScheduleEvent.metadataObject) &&
        Objects.equals(this.data, webhookLiveboardScheduleEvent.data)&&
        Objects.equals(this.additionalProperties, webhookLiveboardScheduleEvent.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventId, timestamp, eventType, schemaVersion, source, actor, metadataObject, data, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookLiveboardScheduleEvent {\n");
    sb.append("    eventId: ").append(toIndentedString(eventId)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    schemaVersion: ").append(toIndentedString(schemaVersion)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    actor: ").append(toIndentedString(actor)).append("\n");
    sb.append("    metadataObject: ").append(toIndentedString(metadataObject)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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
    openapiFields.add("eventId");
    openapiFields.add("timestamp");
    openapiFields.add("eventType");
    openapiFields.add("schemaVersion");
    openapiFields.add("source");
    openapiFields.add("actor");
    openapiFields.add("metadataObject");
    openapiFields.add("data");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("eventId");
    openapiRequiredFields.add("timestamp");
    openapiRequiredFields.add("eventType");
    openapiRequiredFields.add("schemaVersion");
    openapiRequiredFields.add("source");
    openapiRequiredFields.add("actor");
    openapiRequiredFields.add("metadataObject");
    openapiRequiredFields.add("data");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WebhookLiveboardScheduleEvent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WebhookLiveboardScheduleEvent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in WebhookLiveboardScheduleEvent is not found in the empty JSON string", WebhookLiveboardScheduleEvent.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : WebhookLiveboardScheduleEvent.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("eventId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `eventId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("eventId").toString()));
      }
      if (!jsonObj.get("timestamp").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `timestamp` to be a primitive type in the JSON string but got `%s`", jsonObj.get("timestamp").toString()));
      }
      if (!jsonObj.get("eventType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `eventType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("eventType").toString()));
      }
      // validate the required field `eventType`
      EventTypeEnum.validateJsonElement(jsonObj.get("eventType"));
      if (!jsonObj.get("schemaVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `schemaVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("schemaVersion").toString()));
      }
      // validate the required field `source`
      WebhookEventSource.validateJsonElement(jsonObj.get("source"));
      // validate the required field `actor`
      WebhookEventActor.validateJsonElement(jsonObj.get("actor"));
      // validate the required field `metadataObject`
      WebhookEventMetadataObject.validateJsonElement(jsonObj.get("metadataObject"));
      // validate the required field `data`
      WebhookLiveboardScheduleData.validateJsonElement(jsonObj.get("data"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WebhookLiveboardScheduleEvent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WebhookLiveboardScheduleEvent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WebhookLiveboardScheduleEvent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WebhookLiveboardScheduleEvent.class));

       return (TypeAdapter<T>) new TypeAdapter<WebhookLiveboardScheduleEvent>() {
           @Override
           public void write(JsonWriter out, WebhookLiveboardScheduleEvent value) throws IOException {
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
           public WebhookLiveboardScheduleEvent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WebhookLiveboardScheduleEvent instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of WebhookLiveboardScheduleEvent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WebhookLiveboardScheduleEvent
   * @throws IOException if the JSON string is invalid with respect to WebhookLiveboardScheduleEvent
   */
  public static WebhookLiveboardScheduleEvent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WebhookLiveboardScheduleEvent.class);
  }

  /**
   * Convert an instance of WebhookLiveboardScheduleEvent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

