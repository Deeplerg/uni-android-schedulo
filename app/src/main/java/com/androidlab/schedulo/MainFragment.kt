package com.androidlab.schedulo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.androidlab.schedulo.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    // https://developer.android.com/topic/libraries/view-binding#fragments
    private var _binding: FragmentMainBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.navigation.setOnItemSelectedListener { item ->
            val fragment = when(item.itemId) {
                R.id.today -> TodayFragment()
                R.id.week -> WeekFragment()
                else -> TodayFragment()
            }

            childFragmentManager
                .beginTransaction()
                .replace(R.id.frame_container, fragment)
                .commit()

            true
        }

        if(savedInstanceState == null)
            binding.navigation.selectedItemId = R.id.today;

        Toast.makeText(context,
            "'Today' - случайный день! Может быть пустой.",
            15).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}