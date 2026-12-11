package com.demo.sse.gen.api;

import com.demo.sse.gen.model.ErrorDto;
import com.demo.sse.gen.model.TopicDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link SseApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public interface SseApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /api/sse/connect : Open the signed-in user&#39;s SSE stream
     * The first event carries &#x60;{\&quot;type\&quot;: \&quot;emitter:id\&quot;, \&quot;emitterId\&quot;: \&quot;...\&quot;}&#x60;. Send that id in the &#x60;X-Emitter-Id&#x60; header to manage this stream&#39;s topic subscriptions. Later events are &#x60;SseMessage&#x60; objects. 
     *
     * @return Event stream (status code 200)
     *         or Not signed in (status code 401)
     * @see SseApi#connect
     */
    default @Valid ResponseEntity<org.springframework.web.servlet.mvc.method.annotation.SseEmitter> connect() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("text/event-stream"))) {
                    String exampleString = "Custom MIME type example not yet supported: text/event-stream";
                    ApiUtil.setExampleResponse(request, "text/event-stream", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /api/sse/subscriptions : Subscribe one of the caller&#39;s own streams to a topic
     *
     * @param xEmitterId Id from the stream&#39;s first &#x60;emitter:id&#x60; event (required)
     * @param topicDto  (required)
     * @return Subscribed (status code 204)
     *         or Invalid request (status code 400)
     *         or Not signed in (status code 401)
     *         or Unknown emitter id, or one owned by another user (status code 404)
     * @see SseApi#subscribe
     */
    default ResponseEntity<Void> subscribe(String xEmitterId,
        TopicDto topicDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /api/sse/subscriptions : Unsubscribe one of the caller&#39;s own streams from a topic
     *
     * @param xEmitterId Id from the stream&#39;s first &#x60;emitter:id&#x60; event (required)
     * @param topicDto  (required)
     * @return Unsubscribed (status code 204)
     *         or Invalid request (status code 400)
     *         or Not signed in (status code 401)
     *         or Unknown emitter id, or one owned by another user (status code 404)
     * @see SseApi#unsubscribe
     */
    default ResponseEntity<Void> unsubscribe(String xEmitterId,
        TopicDto topicDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
