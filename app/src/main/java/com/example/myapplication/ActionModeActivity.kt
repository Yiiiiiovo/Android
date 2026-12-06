package com.example.myapplication

import android.os.Bundle
import android.view.ActionMode
import android.view.Menu
import android.view.MenuItem
import android.widget.AbsListView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.ComponentActivity

/** ActionMode 上下文菜单实验：长按列表项进入多选操作模式。 */
class ActionModeActivity : ComponentActivity() {

    private val names = mutableListOf("One", "Two", "Three", "Four", "Five")
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actionmode)

        listView = findViewById(R.id.listAction)
        adapter = ArrayAdapter(this, R.layout.item_robot, R.id.tvRobotName, names)
        listView.adapter = adapter

        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE_MODAL
        listView.setMultiChoiceModeListener(object : AbsListView.MultiChoiceModeListener {
            override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
                menuInflater.inflate(R.menu.menu_actionmode, menu)
                mode.title = "0 selected"
                return true
            }

            override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false

            override fun onItemCheckedStateChanged(
                mode: ActionMode,
                position: Int,
                id: Long,
                checked: Boolean
            ) {
                mode.title = "${listView.checkedItemCount} selected"
            }

            override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
                if (item.itemId == R.id.actionDelete) {
                    val checked = listView.checkedItemPositions
                    for (i in names.indices.reversed()) {
                        if (checked.get(i)) {
                            names.removeAt(i)
                        }
                    }
                    adapter.notifyDataSetChanged()
                    mode.finish()
                }
                return true
            }

            override fun onDestroyActionMode(mode: ActionMode) {}
        })
    }
}
