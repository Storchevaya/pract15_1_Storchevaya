package com.example.pr15.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pr15.R
import com.example.pr15.recadapters.BlockAdapter
import com.example.pr15.recadapters.BlockItem
import com.example.pr15.recadapters.FeelAdapter
import com.example.pr15.recadapters.FeelItem

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val feelRecycler = view.findViewById<RecyclerView>(R.id.feel_recycler)
        feelRecycler.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        feelRecycler.adapter = FeelAdapter(getFeelList())

        val blockRecycler = view.findViewById<RecyclerView>(R.id.block_recycler)
        blockRecycler.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        blockRecycler.adapter = BlockAdapter(getBlockList())
    }

    private fun getFeelList(): List<FeelItem> = listOf(
        FeelItem(R.drawable.calm, "Спокойный"),
        FeelItem(R.drawable.relaxed, "Расслабленный"),
        FeelItem(R.drawable.focused, "Сосредоточенный"),
        FeelItem(R.drawable.interactive, "Взволнованный")
    )

    private fun getBlockList(): List<BlockItem> = listOf(
        BlockItem(R.drawable.block1, "Заголовок блока", "Кратенькое описание блока с двумя строчками"),
        BlockItem(R.drawable.block2, "Заголовок блока", "Кратенькое описание блока с двумя строчками"),
        BlockItem(R.drawable.block1, "Заголовок блока", "Кратенькое описание блока с двумя строчками"),
    )
}