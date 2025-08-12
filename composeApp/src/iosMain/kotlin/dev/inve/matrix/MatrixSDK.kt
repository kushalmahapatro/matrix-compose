package dev.inve.matrix

/**
 * iOS implementation of MatrixSDK
 * Note: This is a stub implementation since iOS bindings are not yet available
 */
actual class MatrixSDK {
    
    /**
     * Example function showing how to create mentions
     */
    actual fun createMentions(userIds: List<String>, roomMention: Boolean): Any {
        // Stub implementation for iOS
        return mapOf(
            "userIds" to userIds,
            "room" to roomMention
        )
    }
    
    /**
     * Example function showing how to work with room message content
     */
    actual fun createRoomMessageContent(mentions: Any): Any {
        // Stub implementation for iOS
        return mapOf("mentions" to mentions)
    }
    
    /**
     * Example function showing how to process mentions
     */
    actual fun processMentions(mentions: Any): String {
        // Stub implementation for iOS
        return when (mentions) {
            is Map<*, *> -> {
                val userIds = (mentions["userIds"] as? List<*>)?.joinToString(", ") ?: "unknown"
                val roomMention = if (mentions["room"] == true) "room" else "no room"
                "Mentioned users: $userIds, Room mention: $roomMention (iOS stub)"
            }
            else -> "Unknown mentions type: ${mentions::class.simpleName} (iOS stub)"
        }
    }
}
