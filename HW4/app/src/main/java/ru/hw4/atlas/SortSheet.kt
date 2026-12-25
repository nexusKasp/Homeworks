package ru.hw4.atlas

import android.os.Bundle
import android.view.View
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ru.hw4.atlas.databinding.SheetSortBinding

class SortSheet : BottomSheetDialogFragment(R.layout.sheet_sort) {
    interface Listener {
        fun onSortSelected(rule: SortRule)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = SheetSortBinding.bind(view)
        val active = Settings(requireContext()).sortRule
        val options = mapOf(
            binding.byTitle to SortRule.ALPHABET,
            binding.byId to SortRule.ID,
            binding.byDate to SortRule.DATE
        )

        for ((button, rule) in options) {
            button.isChecked = rule == active
            button.setOnClickListener {
                (requireActivity() as Listener).onSortSelected(rule)
                dismiss()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val sheet = requireDialog() as BottomSheetDialog
        sheet.setCanceledOnTouchOutside(true)
        sheet.behavior.apply {
            isDraggable = true
            isHideable = true
            skipCollapsed = true
            state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    companion object {
        const val TAG = "sort"
    }
}
