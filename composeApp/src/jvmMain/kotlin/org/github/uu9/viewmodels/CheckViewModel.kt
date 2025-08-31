package org.github.uu9.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.serialization.Serializable
import org.github.uu9.org.github.uu9.StorageManager

@Serializable
data class CheckItem(
    val id: Long,
    val text: String,
    val isChecked: Boolean
)

enum class EditType {
    None,
    Add,
    Edit
}

class CheckViewModel : ViewModel() {
    val items = mutableStateListOf<CheckItem>().apply {
        val loadedItems = StorageManager.loadItems()
        if (loadedItems.isNotEmpty()) {
            addAll(loadedItems)
        }
    }

    fun addItem(text: String) {
        val id = System.currentTimeMillis()
        items.add(CheckItem(id, text, false))
        saveToStorage()
    }

    fun moveItem(fromIndex: Int, toIndex: Int) {
        if (fromIndex in items.indices && toIndex in items.indices) {
            val item = items.removeAt(fromIndex)
            items.add(toIndex, item)
            saveToStorage()
        }
    }

    fun toggleItem(id: Long) {
        val index = indexOf(id)
        if (index != -1) {
            items[index] = items[index].copy(isChecked = !items[index].isChecked)
            saveToStorage()
        }
    }

    fun removeItem(id: Long) {
        val index = indexOf(id)
        if (index != -1) {
            items.removeAt(index)
            saveToStorage()
        }
    }

    fun updateItem(id: Long, newText: String) {
        val index = indexOf(id)
        if (index != -1) {
            items[index] = items[index].copy(text = newText)
            saveToStorage()
        }
    }

    fun indexOf(id: Long): Int = items.indexOfFirst { it.id == id }

    private fun saveToStorage() {
        StorageManager.saveItems(items)
    }
}