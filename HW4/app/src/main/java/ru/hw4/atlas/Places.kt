package ru.hw4.atlas

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import java.text.Collator
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Place(
    val id: Int,
    val title: String,
    val date: Date,
    @DrawableRes val image: Int
)

enum class SortRule(@StringRes val label: Int) {
    ALPHABET(R.string.by_title),
    ID(R.string.by_id),
    DATE(R.string.by_date);

    fun sort(places: List<Place>): List<Place> = when (this) {
        ALPHABET -> {
            val collator = Collator.getInstance(Locale("ru", "RU"))
            places.sortedWith(compareBy(collator) { it.title })
        }
        ID -> places.sortedBy { it.id }
        DATE -> places.sortedByDescending { it.date }
    }
}

object Places {
    // Дата означает день добавления в подборку. Сравниваем сами даты, а не строки.
    private val format = SimpleDateFormat("dd.MM.yyyy", Locale.ROOT).apply { isLenient = false }

    private fun place(id: Int, title: String, date: String, @DrawableRes image: Int) =
        Place(id, title, requireNotNull(format.parse(date)), image)

    val all = listOf(
        place(1, "Дербент", "18.05.2025", R.drawable.place_derbent),
        place(2, "Сулакский каньон", "12.05.2026", R.drawable.place_sulak),
        place(3, "Камчатка", "19.08.2025", R.drawable.place_kamchatka),
        place(4, "Санкт-Петербург", "03.06.2026", R.drawable.place_petersburg),
        place(5, "Выборг", "01.09.2025", R.drawable.place_vyborg),
        place(6, "Териберка", "21.12.2026", R.drawable.place_teriberka),
        place(7, "Калининград", "03.04.2025", R.drawable.place_kaliningrad),
        place(8, "Рускеала", "08.07.2026", R.drawable.place_ruskeala),
        place(9, "Байкал", "17.02.2026", R.drawable.place_baikal),
        place(10, "Эльбрус", "09.11.2025", R.drawable.place_elbrus),
        place(11, "Кижи", "23.06.2025", R.drawable.place_kizhi),
        place(12, "Сочи", "11.09.2026", R.drawable.place_sochi),
        place(13, "Кисловодск", "28.04.2026", R.drawable.place_kislovodsk),
        place(14, "Алтай", "25.08.2026", R.drawable.place_altai),
        place(15, "Москва", "13.12.2025", R.drawable.place_moscow),
        place(16, "Красная Поляна", "14.01.2026", R.drawable.place_polyana),
        place(17, "Чарские пески", "22.07.2025", R.drawable.place_chara),
        place(18, "Казань", "02.10.2026", R.drawable.place_kazan),
        place(19, "Домбай", "17.03.2026", R.drawable.place_dombay),
        place(20, "Владивосток", "04.11.2026", R.drawable.place_vladivostok)
    )
}
