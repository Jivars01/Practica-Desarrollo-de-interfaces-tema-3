package org.example.project.presentation.views

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.example.project.presentation.viewModels.ScheduleViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ShowView(
    viewModel: ScheduleViewModel = koinViewModel(),
    gotoEmptyView: () -> Unit
    //goToView: (String) -> Unit
) {
    val state = viewModel.uiState.collectAsState().value

    Card {
        Text ("Hello Word")
        Text(state.name)
        Text(state.description)
        Button(onClick = gotoEmptyView) {
            Text(text = "Go to EmptyView")
        }
        /*
        Este ejemplo esta mal porque relaciona el navigate con la vista
        Button(onClick =  { gotoView("ShowView) }) {
            Text(text = "Go to ShowView")
        }

       Button(onClick =  { gotoView("EmptyView) }) {
            Text(text = "Go to EmptyView")
        }
         */
    }
}

