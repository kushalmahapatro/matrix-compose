package dev.inve.matrix

import org.matrix.rustcomponents.sdk.*

/**
 * Android implementation of MatrixSDK using the generated Rust bindings
 */
actual class MatrixSDK {
    
    /**
     * Example function showing how to create mentions
     */
    actual fun createMentions(userIds: List<String>, roomMention: Boolean): Any {
        return Mentions(
            userIds = userIds,
            room = roomMention
        )
    }
    
    /**
     * Example function showing how to work with room message content
     * Note: This is a simplified example - in practice you'd need to create
     * the content from actual message data
     */
    actual fun createRoomMessageContent(mentions: Any): Any {
        // For now, return the mentions object since we can't create
        // RoomMessageEventContentWithoutRelation without proper initialization
        return mentions
    }
    
    /**
     * Example function showing how to process mentions
     */
    actual fun processMentions(mentions: Any): String {
        return when (mentions) {
            is Mentions -> {
                val userIds = mentions.userIds.joinToString(", ")
                val roomMention = if (mentions.room) "room" else "no room"
                "Mentioned users: $userIds, Room mention: $roomMention"
            }
            else -> "Unknown mentions type: ${mentions::class.simpleName}"
        }
    }
}
