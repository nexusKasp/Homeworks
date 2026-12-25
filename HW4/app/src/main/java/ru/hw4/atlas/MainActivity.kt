package ru.hw4.atlas

import android.os.Bundle
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import ru.hw4.atlas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), SortSheet.Listener {
    private lateinit var binding: ActivityMainBinding
    private val settings by lazy { Settings(this) }
    private val adapter = PlaceAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()

        // При смене порядка сразу показываем начало списка без перелёта карточек.
        binding.places.itemAnimator = null
        binding.places.adapter = adapter
        val count = Places.all.size
        binding.count.text = resources.getQuantityString(R.plurals.place_count, count, count)
        displayPlaces(settings.sortRule)
        binding.sortFab.setOnClickListener { showSortSheet() }
        binding.currentSort.setOnClickListener { showSortSheet() }

        // При повороте FragmentManager сам восстанавливает уже открытый диалог.
        if (!settings.onboardingDone &&
            supportFragmentManager.findFragmentByTag(OnboardingSheet.TAG) == null
        ) {
            OnboardingSheet().show(supportFragmentManager, OnboardingSheet.TAG)
        }
    }

    private fun showSortSheet() {
        if (supportFragmentManager.findFragmentByTag(SortSheet.TAG) == null) {
            SortSheet().showNow(supportFragmentManager, SortSheet.TAG)
        }
    }

    override fun onSortSelected(rule: SortRule) {
        if (rule == settings.sortRule) return
        settings.sortRule = rule
        displayPlaces(rule, scrollToTop = true)
    }

    private fun displayPlaces(rule: SortRule, scrollToTop: Boolean = false) {
        binding.currentSort.setText(rule.label)
        adapter.submitList(rule.sort(Places.all)) {
            if (scrollToTop) {
                val manager = binding.places.layoutManager as LinearLayoutManager
                manager.scrollToPositionWithOffset(0, 0)
            }
        }
    }

    private fun applySystemInsets() {
        val top = binding.header.paddingTop
        val bottom = binding.places.paddingBottom
        val fabMargin = (binding.sortFab.layoutParams as ViewGroup.MarginLayoutParams).bottomMargin
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.updatePadding(left = bars.left, right = bars.right)
            binding.header.updatePadding(top = top + bars.top)
            binding.places.updatePadding(bottom = bottom + bars.bottom)
            binding.sortFab.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                bottomMargin = fabMargin + bars.bottom
            }
            insets
        }
    }
}
