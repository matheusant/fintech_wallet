package com.estudos.fintechwallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estudos.fintechwallet.ui.demo.DemoScreen
import com.estudos.fintechwallet.ui.demo.DemoViewModel
import com.estudos.fintechwallet.ui.theme.FintechWalletTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this)[DemoViewModel::class.java]

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            FintechWalletTheme {
                DemoScreen(
                    uiState = uiState,
                    onAboutClick = viewModel::toggleExplanation,
                )
            }
        }
    }
}
