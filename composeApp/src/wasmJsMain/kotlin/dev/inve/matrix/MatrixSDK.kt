package dev.inve.matrix

/**
 * WasmJS implementation of MatrixSDK
 * Note: This is a stub implementation since WasmJS bindings are not yet available
 */
actual class MatrixSDK {
    
    /**
     * Example function showing how to create mentions
     */
    actual fun createMentions(userIds: List<String>, roomMention: Boolean): Any {
        // Stub implementation for WasmJS
        return mapOf(
            "userIds" to userIds,
            "room" to roomMention
        )
    }
    
    /**
     * Example function showing how to work with room message content
     */
    actual fun createRoomMessageContent(mentions: Any): Any {
        // Stub implementation for WasmJS
        return mapOf("mentions" to mentions)
    }
    
    /**
     * Example function showing how to process mentions
     */
    actual fun processMentions(mentions: Any): String {
        // Stub implementation for WasmJS
        return when (mentions) {
            is Map<*, *> -> {
                val userIds = (mentions["userIds"] as? List<*>)?.joinToString(", ") ?: "unknown"
                val roomMention = if (mentions["room"] == true) "room" else "no room"
                "Mentioned users: $userIds, Room mention: $roomMention (WasmJS stub)"
            }
            else -> "Unknown mentions type: ${mentions::class.simpleName} (WasmJS stub)"
        }
    }
}
