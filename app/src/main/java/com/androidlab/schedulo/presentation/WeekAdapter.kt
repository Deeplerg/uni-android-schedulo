package com.androidlab.schedulo.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.androidlab.schedulo.databinding.DayItemBinding
import com.androidlab.schedulo.databinding.SessionItemBinding
import com.androidlab.schedulo.domain.ClassSession
import com.androidlab.schedulo.domain.Day
import com.androidlab.schedulo.domain.ScheduleItem
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle


class WeekAdapter(items: List<Day>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    var items: List<ScheduleItem> = items.flatMap { listOf(it) + it.sessions }

    enum class ItemType() {
        Day, ClassSession
    }


    override fun getItemViewType(position: Int): Int {
        val item = items[position]
        return when (item) {
            is Day -> ItemType.Day.ordinal
            is ClassSession -> ItemType.ClassSession.ordinal
            else -> throw IllegalArgumentException("Unsupported type: ${item}")
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val viewHolder: RecyclerView.ViewHolder;

        when (viewType) {
            ItemType.Day.ordinal -> {
                val binding = DayItemBinding.inflate(inflater, parent, false)
                viewHolder = DayViewHolder(binding)
            }
            ItemType.ClassSession.ordinal -> {
                val binding = SessionItemBinding.inflate(inflater, parent, false)
                viewHolder = SessionViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Unsupported view type: ${viewType}")
        }

        return viewHolder;
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        val item = items[position]
        when (holder) {
            is DayViewHolder -> holder.bind(item as Day)
            is SessionViewHolder -> holder.bind(item as ClassSession)
            else -> throw IllegalArgumentException("Unsupported view holder type: ${holder}")
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    class DayViewHolder(private val binding: DayItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: Day) {
            val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)
            val formattedDate = model.date.format(formatter);

            binding.dayOfWeek.text = model.date.dayOfWeek.toString();
            binding.weekMultiplicity.text = model.weekMultiplicity.toString()
            binding.date.text = formattedDate
        }
    }

    class SessionViewHolder(private val binding: SessionItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: ClassSession) {
            val formatter = DateTimeFormatter.ofPattern("HH:mm")

            binding.position.text = model.position.toString()
            binding.startTime.text = formatter.format(model.startTime)
            binding.endTime.text = formatter.format(model.endTime)
            binding.subjectName.text = model.name
            binding.instructor.text = model.instructor
            binding.location.text = model.location
        }
    }
}