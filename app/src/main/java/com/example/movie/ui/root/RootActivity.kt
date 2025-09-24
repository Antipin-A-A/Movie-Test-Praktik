package com.example.movie.ui.root

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.movie.R
import com.example.movie.databinding.ActivityRootBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class RootActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRootBinding
    lateinit var confirmDialog: MaterialAlertDialogBuilder

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRootBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.rootFragmentContainerView) as NavHostFragment
        val navController = navHostFragment.navController

        binding.bottomNavigationView.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.detailsFragment, R.id.moviesCastFragment -> {
                    binding.bottomNavigationView.visibility = View.GONE
                }
                else -> {
                    binding.bottomNavigationView.visibility = View.VISIBLE
                }
            }
        }

        confirmDialog = MaterialAlertDialogBuilder(this)
            .setTitle("Вы действительно хотите выйти из приложения?")
            .setNegativeButton("Нет") { dialog, which ->
                // выходим из окна без сохранения
//                dialog.dismiss()
            }.setPositiveButton("Да") { dialog, which ->
                finish()
                // сохраняем изменения и выходим
                // save()
            }

        // добавление слушателя для обработки нажатия на кнопку Back
//        onBackPressedDispatcher.addCallback(object: OnBackPressedCallback(true) {
//            override fun handleOnBackPressed() {
//                confirmDialog.show()
//            }
//        })
        onBackPressedDispatcher.addCallback{
            confirmDialog.show()
        }
    }
    }


