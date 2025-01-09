import com.example.movie.core.ui.RVItem
import com.example.movie.databinding.ListItemHeaderBinding
import com.example.movie.presentation.cast.MoviesCastRVItem
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding


// Делегат для заголовков на экране состава участников
fun movieCastHeaderDelegate() = adapterDelegateViewBinding<MoviesCastRVItem.HeaderItem, RVItem, ListItemHeaderBinding>(
    { layoutInflater, root -> ListItemHeaderBinding.inflate(layoutInflater, root, false) }
) {
    bind {
        binding.headerTextView.text = item.headerText
    }
}
/*     // Подключаем основную библиотеку
    implementation 'com.hannesdorfmann:adapterdelegates4-kotlin-dsl:4.3.2'
    // Подключаем модуль для работы с ViewBinding
    implementation 'com.hannesdorfmann:adapterdelegates4-kotlin-dsl-viewbinding:4.3.2'*/


/*Мы вызвали библиотечную функцию adapterDelegateViewBinding, которую параметризовали тремя типами:
Сначала идёт тип конкретного элемента RecyclerView, для которого мы пишем делегат MoviesCastRVItem.HeaderItem.
Затем общий тип элементов RVItem, который мы будем использовать по всему приложению.
Наконец, тип класса ViewBinding, чтобы мы могли обращаться к UI-элементам вёрстки.
В качестве аргумента функции мы передаём лямбду, реализующую получение объекта ViewBinding с помощью LayoutInflater.
И описываем биндинг данных в блоке bind. В этом блоке нам доступны свойства binding (для доступа к UI-элементам) и item (для доступа к данным).
Логику привязки мы взяли из уже существующего класса MoviesCastHeaderViewHolder. */