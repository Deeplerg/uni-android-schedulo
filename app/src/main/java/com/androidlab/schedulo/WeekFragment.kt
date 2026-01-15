package com.androidlab.schedulo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.androidlab.schedulo.application.PlaceholderScheduleService
import com.androidlab.schedulo.application.ScheduleService
import com.androidlab.schedulo.databinding.FragmentWeekBinding
import com.androidlab.schedulo.presentation.WeekAdapter
import java.time.LocalDate

class WeekFragment : Fragment(R.layout.fragment_week) {

    private var _binding: FragmentWeekBinding? = null

    private val binding get() = _binding!!

    private val scheduleService : ScheduleService = PlaceholderScheduleService()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeekBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val schedule = scheduleService.getWeek()
        val adapter = WeekAdapter(schedule)

        binding.scheduleRecycler.adapter = adapter
        binding.scheduleRecycler.layoutManager = LinearLayoutManager(requireContext())
    }
}