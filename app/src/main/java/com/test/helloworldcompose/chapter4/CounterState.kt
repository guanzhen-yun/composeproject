package com.test.helloworldcompose.chapter4

import android.content.res.Resources
import android.icu.number.Precision.increment
import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material.Text
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.test.helloworldcompose.ui.theme.MyTheme
import kotlinx.coroutines.launch

class CounterState {
    val counter: State<Int> get() = _counter
    private val _counter = mutableStateOf(0)
    fun increment() {
        _counter.value += 1
    }

    fun decrement() {
        if (_counter.value > 1) {
            _counter.value -= 1
        }
    }
}

@Composable
fun rememberCounterState() = remember {
    CounterState()
}

@Preview
@Composable
fun counterScreen2() {
    val counterState: CounterState = rememberCounterState()
    CounterComponent2(counterState.counter.value, counterState::increment, counterState::decrement)
}

//使用Stateful管理状态
//简单的UI状态以及配套逻辑适合在Composable中直接管理
@Preview
@Composable
fun MyApp() {
    MyTheme {
        val scaffoldState = rememberScaffoldState()
        val coroutineScope = rememberCoroutineScope()
        Scaffold(scaffoldState = scaffoldState) { paddingValues ->
            Log.e("", paddingValues.toString())
            MyContent(
                showSnackbar = { message ->
                    coroutineScope.launch {
                        scaffoldState.snackbarHostState.showSnackbar(message)
                    }
                }
            )
        }
    }
}

@Composable
fun MyContent(showSnackbar: (String) -> Unit) {
    showSnackbar("abs")
}

//使用StateHolder管理状态
//状态会产生逻辑，随着UI状态的增多，UI逻辑也越发复杂，此时可以多个状态连同相关逻辑一起放进专门的StateHolder进行管理

class MyAppState(
    val scaffoldState: ScaffoldState,
    val navController: NavHostController,
    private val resources: Resources
) {
    val bottomBarTabs = listOf("")
    val shouldShowBottomBar: Boolean
        get() = true
    fun navigateToBottomBarRoute(router: String) {

    }

    fun showSnackbar(message: String) {

    }
}

@Composable
fun rememberMyAppState(
    scaffoldState: ScaffoldState = rememberScaffoldState(),
    navController: NavHostController = rememberNavController(),
    resources: Resources = LocalContext.current.resources
) = remember(scaffoldState, navController, resources) {
    MyAppState(scaffoldState, navController, resources)
}

@Composable
fun BottomBar(tabs: List<String>, navigateToRoute: (String) -> Unit) {

}

@Composable
fun MyApp2() {
    MyTheme {
        val myAppState = rememberMyAppState()
        Scaffold (
            scaffoldState = myAppState.scaffoldState,
            bottomBar = {
                if (myAppState.shouldShowBottomBar) {
                    BottomBar(
                        tabs = myAppState.bottomBarTabs,
                        navigateToRoute = {
                            myAppState.navigateToBottomBarRoute(it)
                        }
                    )
                }
            }
        ) { paddingValues ->
            Log.e("", paddingValues.toString())
            NavHost(navController = myAppState.navController, "initial") {

            }
        }
    }
}

//使用ViewModel管理状态
//存活范围大，可以脱离Composition存在，被所有Composable共享访问
//存活时间长，不会因为横竖屏后者进程被杀死等情况丢失状态
data class ExampleUiState(
    val dataToDisplayOnScreen: Int,
    val userMessage: List<Message> = emptyList(),
    val loading: Boolean = false
)
data class Example(val name: String)
data class Message(val msg: String)
class MyRepository
class ExampleViewModel(
    private val repository: MyRepository,
    private val savedState: SavedStateHandle
): ViewModel() {
    var uiState by mutableStateOf<ExampleUiState>(ExampleUiState(3))
        private set

    fun somethingRelatedToBusinessLogic(){}

}

@Composable
fun ExampleScreen(viewModel: ExampleViewModel = viewModel()) {
    val uiState = viewModel.uiState

    Button(onClick = { viewModel.somethingRelatedToBusinessLogic()}) {
        Text("Do something")
    }
}

class Item

//ViewModel 与 StateHolder并存
private class ExampleState(
    val lazyListState: LazyListState,
    private val resources: Resources,
    private val expandedItems: List<Item> = emptyList()
) {
    fun isExpandedItem(index: Int): Boolean { return true }
}

@Composable
private fun rememberExampleState(
    lazyListState: LazyListState = rememberLazyListState(),
    resources: Resources = LocalContext.current.resources,
    expandedItems: List<Item> = emptyList()
) = remember(lazyListState, resources, expandedItems) {
    ExampleState(lazyListState, resources, expandedItems)
}

@Composable
fun ExampleScreen2(viewModel: ExampleViewModel = viewModel()) {
    val uiState = viewModel.uiState
    val exampleState = rememberExampleState()
    LazyColumn(state = exampleState.lazyListState) {
        items(uiState.dataToDisplayOnScreen) { item ->
            if (exampleState.isExpandedItem(item)) {

            }
        }
    }
}




