package org.github.uu9.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class CheckItem(
    val id: Long,
    val text: String,
    val isChecked: Boolean
)
class CheckViewModel : ViewModel() {
    val items = mutableStateListOf<CheckItem>()


    init {
        items.addAll(
            listOf(
                CheckItem(1, "学习 Kotlin", false),
                CheckItem(2, "学习 Jetpack Compose", true),
                CheckItem(3, "写一个项目", false),
                CheckItem(4, "发布应用", false)
            )
        )
    }

    fun toggleItem(id: Long) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            items[index] = items[index].copy(isChecked = !items[index].isChecked)
        }
    }

    fun moveItem(fromIndex: Int, toIndex: Int) {
        if (fromIndex in items.indices && toIndex in items.indices) {
            val item = items.removeAt(fromIndex)
            items.add(toIndex, item)
        }
    }

    fun indexOf(id: Long): Int = items.indexOfFirst { it.id == id }
}