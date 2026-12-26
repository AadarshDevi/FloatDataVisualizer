package com.alphagen.studio.FloatDataVisualizer.comms;

import lombok.Builder;

@Builder
public record Response(String message, int processCode, Object attachment) {
}
