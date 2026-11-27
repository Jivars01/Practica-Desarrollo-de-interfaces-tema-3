package org.example.project.presentation.views

import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.example.project.presentation.viewModels.ShowViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EmptyView()
{
    Card {
        Text ("Hello Word")
        }
}

