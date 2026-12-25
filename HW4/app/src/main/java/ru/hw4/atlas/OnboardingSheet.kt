package ru.hw4.atlas

import android.os.Bundle
import android.view.View
import android.view.ViewGroup.LayoutParams
import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ru.hw4.atlas.databinding.SheetOnboardingBinding

class OnboardingSheet : BottomSheetDialogFragment(R.layout.sheet_onboarding) {
    private data class Page(
        @DrawableRes val image: Int,
        @StringRes val alt: Int,
        @StringRes val title: Int,
        @StringRes val description: Int
    )

    private val pages = listOf(
        Page(R.drawable.intro_peaks, R.string.art_peaks, R.string.intro_1_title, R.string.intro_1_body),
        Page(R.drawable.intro_lake, R.string.art_lake, R.string.intro_2_title, R.string.intro_2_body),
        Page(R.drawable.intro_lighthouse, R.string.art_lighthouse, R.string.intro_3_title, R.string.intro_3_body),
        Page(R.drawable.intro_city, R.string.art_city, R.string.intro_4_title, R.string.intro_4_body),
        Page(R.drawable.intro_aurora, R.string.art_aurora, R.string.intro_5_title, R.string.intro_5_body)
    )
    private var page = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isCancelable = false
        page = savedInstanceState?.getInt(KEY_PAGE) ?: 0
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = SheetOnboardingBinding.bind(view)
        binding.images.clipToOutline = true
        for (item in pages) {
            val image = ImageView(requireContext()).apply {
                setImageResource(item.image)
                contentDescription = getString(item.alt)
                adjustViewBounds = true
                maxHeight = resources.getDimensionPixelSize(R.dimen.intro_image_limit)
                scaleType = ImageView.ScaleType.CENTER_CROP
            }
            binding.images.addView(image, LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
        }
        showPage(binding, page)

        binding.back.setOnClickListener {
            if (page > 0) showPage(binding, page - 1)
        }
        binding.next.setOnClickListener {
            if (page == pages.lastIndex) {
                // Дойти до пятой картинки недостаточно. Ждём нажатия «Завершить».
                Settings(requireContext()).completeOnboarding()
                dismiss()
            } else {
                showPage(binding, page + 1)
            }
        }
    }

    private fun showPage(binding: SheetOnboardingBinding, target: Int) = with(binding) {
        if (target != page) {
            val forward = target > page
            val enter = if (forward) R.anim.slide_in_right else R.anim.slide_in_left
            val exit = if (forward) R.anim.slide_out_left else R.anim.slide_out_right
            images.setInAnimation(requireContext(), enter)
            images.setOutAnimation(requireContext(), exit)
        }
        page = target
        images.displayedChild = page
        heading.setText(pages[page].title)
        description.setText(pages[page].description)
        dots.showStep(page, pages.size)
        back.isEnabled = page > 0
        val last = page == pages.lastIndex
        next.setText(if (last) R.string.finish else R.string.next)
        next.setIconResource(if (last) R.drawable.ic_done else R.drawable.ic_forward)
        pageContent.scrollTo(0, 0)
    }

    override fun onStart() {
        super.onStart()
        val sheet = requireDialog() as BottomSheetDialog
        sheet.setCanceledOnTouchOutside(false)
        sheet.behavior.apply {
            isDraggable = false
            isHideable = false
            state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // Номер страницы нужен при повороте. В настройки он не записывается.
        outState.putInt(KEY_PAGE, page)
    }

    companion object {
        const val TAG = "onboarding"
        private const val KEY_PAGE = "page_index"
    }
}
