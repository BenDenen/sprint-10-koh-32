package ru.practicum.sprint10koh32

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class ChatMessageAdapter(
    val items: List<ChatMessage>
) : RecyclerView.Adapter<ChatMessageViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChatMessageViewHolder {
        when(viewType) {
            ChatMessage.CURRENT_USER_ID -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.current_user_chat_message_item, parent, false)
                return CurrentUserChatMessageViewHolder(view)
            }
            ChatMessage.OTHER_USER_ID -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.other_user_chat_message_item, parent, false)
                return OtherUserChatMessageViewHolder(view)
            }
            else ->  {
                throw IllegalArgumentException("Да мы не знаем что это")
            }
        }

    }

    override fun onBindViewHolder(
        holder: ChatMessageViewHolder,
        position: Int
    ) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    override fun getItemViewType(position: Int): Int {
        return items[position].userId
    }

}


abstract class ChatMessageViewHolder(
    itemView: View
):RecyclerView.ViewHolder(itemView) {

    abstract fun bind(item: ChatMessage)

}

class CurrentUserChatMessageViewHolder(
    itemView: View
) : ChatMessageViewHolder(itemView) {

    private val dataFormater = SimpleDateFormat("h:mm", Locale.getDefault())

    private val tvMessage = itemView.findViewById<TextView>(R.id.tv_message)
    private val tvDate = itemView.findViewById<TextView>(R.id.tv_date)
    private val ivStatus = itemView.findViewById<ImageView>(R.id.iv_status)

    override fun bind(item: ChatMessage) {
        tvMessage.text = item.message
        tvDate.text = dataFormater.format(item.date)
        ivStatus.setImageResource(
            when(item.status) {
                ChatMessage.Status.Sent -> R.drawable.ic_sent
                ChatMessage.Status.Delivered -> R.drawable.ic_delivered
                ChatMessage.Status.Read -> R.drawable.ic_read
            }
        )

    }
}

class OtherUserChatMessageViewHolder(
    itemView: View
) : ChatMessageViewHolder(itemView) {

    private val dataFormater = SimpleDateFormat("h:mm", Locale.getDefault())

    private val tvMessage = itemView.findViewById<TextView>(R.id.tv_message)
    private val tvDate = itemView.findViewById<TextView>(R.id.tv_date)

    override fun bind(item: ChatMessage) {
        tvMessage.text = item.message
        tvDate.text = dataFormater.format(item.date)

    }

}