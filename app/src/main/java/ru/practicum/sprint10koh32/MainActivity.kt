package ru.practicum.sprint10koh32

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import ru.practicum.sprint10koh32.ChatMessage.Companion.CURRENT_USER_ID
import ru.practicum.sprint10koh32.ChatMessage.Companion.OTHER_USER_ID
import java.util.Date

class MainActivity : AppCompatActivity() {

    private val chatMessages: MutableList<ChatMessage> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())

            val paddingBottom = if (ime.bottom > 0) {
                ime.bottom
            } else {
                systemBars.bottom
            }

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                paddingBottom
            )
            insets
        }

        val etMessage = findViewById<EditText>(R.id.et_message)
        val imAction = findViewById<ImageView>(R.id.iv_action)
        etMessage.doAfterTextChanged {
            imAction.setImageResource(
                if (!it.isNullOrBlank()) {
                    R.drawable.ic_send
                } else {
                    R.drawable.ic_audio
                }
            )
        }

        val rvItems = findViewById<RecyclerView>(R.id.rv_items)
        val adapter = ChatMessageAdapter(chatMessages)
        rvItems.adapter = adapter

        imAction.setOnClickListener {
            if(!etMessage.text.isNullOrBlank()) {
                chatMessages.add(
                    ChatMessage(
                        message = etMessage.text.toString(),
                        date = Date(),
                        status = ChatMessage.Status.Sent,
                        userId = CURRENT_USER_ID
                    )
                )
                adapter.notifyItemInserted(chatMessages.size)

                imAction.postDelayed(
                    {
                        chatMessages.add(
                            ChatMessage(
                                message = "Все говорят ${etMessage.text}",
                                date = Date(),
                                status = ChatMessage.Status.Sent,
                                userId = OTHER_USER_ID
                            )
                        )
                        adapter.notifyItemInserted(chatMessages.size)
                    }, 1000
                )
            }
        }

    }
}

data class ChatMessage(
    val message:String,
    val date: Date,
    val status:Status,
    val userId:Int,

) {

    enum class Status {
        Sent, Delivered, Read
    }

    companion object {
        const val CURRENT_USER_ID = 0
        const val OTHER_USER_ID = 1
    }
}