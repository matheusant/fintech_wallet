package com.estudos.fintechwallet.ui.demo

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DemoViewModelTest {
    @Test
    fun togglesExplanationVisibility() {
        val viewModel = DemoViewModel()
        assertFalse(viewModel.uiState.value.isExplanationVisible)

        viewModel.toggleExplanation()
        assertTrue(viewModel.uiState.value.isExplanationVisible)

        viewModel.toggleExplanation()
        assertFalse(viewModel.uiState.value.isExplanationVisible)
    }
}
