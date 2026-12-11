package com.demo.sse.gen.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/**
 * TopicDto
 */

@JsonTypeName("Topic")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class TopicDto {

  private String eventName;

  private @Nullable String resourceId = null;

  public TopicDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public TopicDto(String eventName) {
    this.eventName = eventName;
  }

  public TopicDto eventName(String eventName) {
    this.eventName = eventName;
    return this;
  }

  /**
   * Kind of event stream, e.g. \"folder\" or \"notifications\"
   * @return eventName
   */
  @NotNull 
  @JsonProperty("eventName")
  public String getEventName() {
    return eventName;
  }

  @JsonProperty("eventName")
  public void setEventName(String eventName) {
    this.eventName = eventName;
  }

  public TopicDto resourceId(@Nullable String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  /**
   * Resource the stream is about, e.g. a folder id
   * @return resourceId
   */
  
  @JsonProperty("resourceId")
  public @Nullable String getResourceId() {
    return resourceId;
  }

  @JsonProperty("resourceId")
  public void setResourceId(@Nullable String resourceId) {
    this.resourceId = resourceId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TopicDto topic = (TopicDto) o;
    return Objects.equals(this.eventName, topic.eventName) &&
        Objects.equals(this.resourceId, topic.resourceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventName, resourceId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TopicDto {\n");
    sb.append("    eventName: ").append(toIndentedString(eventName)).append("\n");
    sb.append("    resourceId: ").append(toIndentedString(resourceId)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

