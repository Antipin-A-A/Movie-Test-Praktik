package com.example.movie.ui.movies

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.movie.R
import com.example.movie.databinding.FragmentMoviesBinding
import com.example.movie.domain.modeles.Movie
import com.example.movie.ui.detalis.DetailsFragment
import com.example.movie.presentation.movies.MoviesState
import com.example.movie.presentation.movies.MoviesSearchViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


class MoviesFragment : Fragment() {

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 1000L
    }

    //    private lateinit var adapter: MoviesAdapter
    private lateinit var queryInput: EditText
    private lateinit var placeholderMessage: TextView
    private lateinit var moviesList: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var textWatcher: TextWatcher

    private var isClickAllowed = true
    private val viewModel by viewModel<MoviesSearchViewModel>()

    private var _binding: FragmentMoviesBinding? = null
    private val binding get() = _binding!!

    private val adapter = MoviesAdapter(
        object : MoviesAdapter.MovieClickListener {
            override fun onMovieClick(movie: Movie) {
                if (clickDebounce()) {
                    findNavController().navigate(
                        R.id.action_moviesFragment_to_detailsFragment,
                        DetailsFragment.createArgs(movieId = movie.id, posterUrl = movie.image),
                    )
                    Log.i("Log Click 1", "click = $isClickAllowed")
//               isClickAllowed = true
                }
             }

            override fun onFavoriteToggleClick(movie: Movie) {
                // 1
                viewModel.toggleFavorite(movie)
            }
        })


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i("LogClick 1", "click = $isClickAllowed")

        setupObservers()
        setupRecyclerView()
        setupTextWatcher()
    }

    private fun setupObservers() {
        viewModel.observeState().observe(viewLifecycleOwner) { render(it) }

        viewModel.observeShowToast().observe(viewLifecycleOwner) { showToast(it.toString()) }

        viewModel.observeMediaState().observe(viewLifecycleOwner) {}
    }

    private fun setupRecyclerView() {
        placeholderMessage = binding.placeholderMessage
        queryInput = binding.queryInput
        moviesList = binding.locations
        progressBar = binding.progressBar

        moviesList.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        moviesList.adapter = adapter
    }

    private fun setupTextWatcher() {
        textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchDebounce(changedText = s?.toString() ?: "")
                Log.i("log 1", "$textWatcher")
            }

            override fun afterTextChanged(s: Editable?) {}
        }
        queryInput.addTextChangedListener(textWatcher)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        queryInput.removeTextChangedListener(textWatcher)
        _binding = null
    }

    private fun showToast(additionalMessage: String) {
        Toast.makeText(requireContext(), additionalMessage, Toast.LENGTH_LONG).show()
    }

    private fun render(state: MoviesState) {
        when (state) {
            is MoviesState.Loading -> showLoading()
            is MoviesState.Content -> showContent(state.movies)
            is MoviesState.Error -> showError(state.errorMessage)
            is MoviesState.Empty -> showEmpty(state.message)
        }
    }

    private fun showLoading() {
        moviesList.visibility = View.GONE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.VISIBLE
        Log.i("log 2", "Loading")
    }

    private fun showError(errorMessage: String) {
        moviesList.visibility = View.GONE
        placeholderMessage.visibility = View.VISIBLE
        progressBar.visibility = View.GONE
        placeholderMessage.text = errorMessage
        Log.i("log 3", "Error")
    }

    private fun showEmpty(emptyMessage: String) {
        showError(emptyMessage)
        Log.i("log 4", "showEmpty")
    }

    private fun showContent(movies: List<Movie>) {
        moviesList.visibility = View.VISIBLE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.GONE
        adapter.movies.clear()
        adapter.movies.addAll(movies)
        adapter.notifyDataSetChanged()
        Log.i("log 5", "content")
    }

    private fun clickDebounce(): Boolean {
        val current = isClickAllowed
        Log.i("log1 click", "current=$current")
        if (isClickAllowed) {
            isClickAllowed = false
            lifecycleScope.launch {
                delay(CLICK_DEBOUNCE_DELAY)
                isClickAllowed = true
                Log.i("log2 click", "current=$current")
            }
            Log.i("log3 click", "current=$current")
        }
        /*        if (isClickAllowed) {
                    isClickAllowed = false
                    Log.i("log1 click", "clik=$isClickAllowed")
                    viewLifecycleOwner.lifecycleScope.launch {
                        delay(CLICK_DEBOUNCE_DELAY)
                        isClickAllowed = true
                        Log.i("log2 click", "clik=$isClickAllowed")
                    }
                    Log.i("log3 click", "clik=$isClickAllowed")
                }*/
        Log.i("log3 click", "clik=$current")
        return current
    }
}
