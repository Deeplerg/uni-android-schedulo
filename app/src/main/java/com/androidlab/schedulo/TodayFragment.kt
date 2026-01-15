package com.androidlab.schedulo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.androidlab.schedulo.application.PlaceholderScheduleService
import com.androidlab.schedulo.application.ScheduleService
import com.androidlab.schedulo.databinding.FragmentTodayBinding
import com.androidlab.schedulo.presentation.WeekAdapter

class TodayFragment : Fragment(R.layout.fragment_today) {
    private var _binding: FragmentTodayBinding? = null

    private val binding get() = _binding!!

    private val scheduleService : ScheduleService = PlaceholderScheduleService()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodayBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val schedule = scheduleService.getDay()
        val adapter = WeekAdapter(listOf(schedule))

        binding.scheduleRecycler.adapter = adapter
        binding.scheduleRecycler.layoutManager = LinearLayoutManager(requireContext())
    }
}