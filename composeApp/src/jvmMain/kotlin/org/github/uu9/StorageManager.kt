package org.github.uu9.org.github.uu9

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.github.uu9.viewmodels.CheckItem
import java.io.File
import kotlin.collections.emptyList

@Serializable
data class TodoListData(
    val items: List<CheckItem>
)

object StorageManager {
    private val json = Json { prettyPrint = true }
    private val file = File(System.getProperty("user.home"), ".todolist/data.json")

    init {
        file.parentFile?.let {
            if (!it.exists()) {
                it.mkdirs()
            }
        }
    }

    fun saveItems(items: List<CheckItem>) {
        val data = TodoListData(
            items = items
        )
        file.writeText(json.encodeToString<TodoListData>(data))
    }

    fun loadItems(): List<CheckItem> {
        return if (file.exists()) {
            val data = json.decodeFromString<TodoListData>(file.readText())
            data.items
        } else {
            emptyList()
        }
    }
}
