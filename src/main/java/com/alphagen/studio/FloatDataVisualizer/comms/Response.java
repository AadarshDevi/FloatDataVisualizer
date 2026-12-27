package com.alphagen.studio.FloatDataVisualizer.comms;

import lombok.Builder;

/**
 * Response is used to return information that may have multiple objects to return
 *
 * @param message     the message to return
 * @param processCode the code to return. Tells whether a process was successful or not
 * @param attachment  any objects that need to be sent over back. Most of the time, there is type casting involved.
 */
@Builder
public record Response(String message, ProcessCode processCode, Object attachment) {
}
