package com.test.helloworldcompose.chapter11.screens.contracts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.github.promeg.pinyinhelper.Pinyin
import com.test.helloworldcompose.R
import com.test.helloworldcompose.chapter11.bean.UserProfileData
import com.test.helloworldcompose.chapter11.screens.home.mock.friends
import com.test.helloworldcompose.chapter11.ui.components.CenterRow
import com.test.helloworldcompose.chapter11.ui.components.CircleShapeImage
import com.test.helloworldcompose.chapter11.ui.components.TopBar
import com.test.helloworldcompose.chapter11.ui.components.AppScreen
import com.test.helloworldcompose.chapter11.ui.utils.LocalNavController
import com.test.helloworldcompose.chapter11.ui.utils.searchLastElementIndex
import com.test.helloworldcompose.chapter11.ui.utils.Comparator
import com.test.helloworldcompose.chapter11.ui.utils.vibrate
import com.test.helloworldcompose.ui.theme.chattyColors
import com.test.helloworldcompose.ui.theme.green
import kotlinx.coroutines.launch

data class AlphaState(
    val alpha: Char,
    var state: MutableState<Boolean>
)

fun fetchLatestFriendsList(): List<UserProfileData> {
    return friends
}

@Preview
@Composable
fun Contracts() {
    val navController = LocalNavController.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var currentSelectedAlphaIndex by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
    ) {
        ContractTopBar()
        val currentFriends = fetchLatestFriendsList()
        val sortedFriends = remember(currentFriends){
            currentFriends.groupBy {
                val firstChar = Pinyin.toPinyin(it.nickname.first()).first()
                if (!firstChar.isLetter()) { '#' }
                else {
                    firstChar.uppercaseChar()
                }
            }.toSortedMap { a: Char, b: Char ->
                when {
                    a == b -> 0
                    a == '#' -> 1
                    b == '#' -> -1
                    else -> a.compareTo(b)
                }
            }.apply {
                for((k, v) in entries) {
                    put(k, v.sortedWith {
                            a, b -> a.nickname.compareTo(b.nickname)
                    })
                }
            }
        }
        val preSumIndexToStateMap = remember(sortedFriends) { mutableMapOf<Int, AlphaState>() }
        val alphaCountPreSumList = remember(sortedFriends) {
            var currentSum = 0
            var index = 0
            val result = mutableListOf<Int>()
            for ((alpha, friendList) in sortedFriends) {
                preSumIndexToStateMap[index] = AlphaState(alpha, mutableStateOf(false))
                result.add(currentSum)
                currentSum += (friendList.size + 1)
                index++
            }
            result
        }
        val lazyListState = rememberLazyListState()
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                state = lazyListState
            ) {
                sortedFriends.forEach {
                    item {
                        Text(
                            text = it.key.toString(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.chattyColors.backgroundColor)
                                .padding(horizontal = 10.dp, vertical = 5.dp),
                            fontWeight = FontWeight.W700,
                            color = Color(0xFF0079D3)
                        )
                    }
                    itemsIndexed(items = it.value) { _, user ->
                        FriendItem(user.avatarRes, user.nickname, user.motto) {
                            navController.navigate("${AppScreen.conversation}/${user.uid}")
                        }
                    }
                }
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterEnd) {
                AlphaGuildBar(preSumIndexToStateMap.values) { selectIndex ->
                    scope.launch {
                        lazyListState.scrollToItem(alphaCountPreSumList[selectIndex])
                        val newestAlphaIndex = alphaCountPreSumList.searchLastElementIndex(object: Comparator<Int> {
                            override fun compare(target: Int): Boolean {
                                return target <= lazyListState.firstVisibleItemIndex
                            }
                        })
                        currentSelectedAlphaIndex = newestAlphaIndex
                        if (newestAlphaIndex == selectIndex) { // 没有出界才震动
                            context.vibrate(50)
                        }
                    }
                }
            }
        }
        val afterFirstVisibleItem by remember { derivedStateOf { lazyListState.firstVisibleItemIndex } }
        LaunchedEffect(afterFirstVisibleItem) {
            currentSelectedAlphaIndex = alphaCountPreSumList.searchLastElementIndex(object: Comparator<Int> {
                override fun compare(target: Int): Boolean {
                    return target <= lazyListState.firstVisibleItemIndex
                }
            })
        }

        LaunchedEffect(currentSelectedAlphaIndex) {
            val alphaState = preSumIndexToStateMap[currentSelectedAlphaIndex]!!
            preSumIndexToStateMap.values.forEach {
                it.state.value = false
            }
            alphaState.state.value = true
        }
    }
}

@Composable
fun ContractTopBar() {
    val navController = LocalNavController.current
    TopBar(
        center = {
            Text("通讯录", color = MaterialTheme.chattyColors.textColor)
        },
        end = {
            IconButton(
                onClick = {
                    navController.navigate(AppScreen.addFriends)
                }
            ) {
                Icon(painter = painterResource(id = R.drawable.add_friend), "add_friends", tint = MaterialTheme.chattyColors.iconColor)
            }
        },
        backgroundColor = MaterialTheme.chattyColors.backgroundColor
    )
}

@Composable
fun FriendItem(
    avatarRes: Int,
    friendName: String,
    motto: String,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        color = MaterialTheme.chattyColors.backgroundColor
    ) {
        CenterRow(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp)
        ) {
            CircleShapeImage(60.dp, painter = painterResource(id = avatarRes))
            Spacer(Modifier.padding(horizontal = 10.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = friendName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.chattyColors.textColor
                )
                Spacer(Modifier.padding(vertical = 3.dp))
                Text(
                    text = motto,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.chattyColors.textColor
                )
            }
        }
    }
}

@Composable
fun AlphaGuildBar(alphaStates: MutableCollection<AlphaState>, updateSelectIndex: (Int) -> Unit) {
    val alphaItemHeight = 28.dp
    val density = LocalDensity.current
    var currentIndex by remember { mutableStateOf(-1) }
    var displayBox by remember { mutableStateOf(false) }
    var offsetY by remember { mutableStateOf(0f) }
    Row {
        if (displayBox) HoverBox(alphaStates, currentIndex, offsetY)
        Column(
            modifier = Modifier.pointerInput(Unit) {
                detectVerticalDragGestures(
                    onDragEnd = {
                        displayBox = false
                    },
                    onDragStart = {
                        displayBox = true
                    }
                ) { change, _ ->
                    with(density) {
                        currentIndex = (change.position.y / alphaItemHeight.toPx()).toInt().coerceIn(0, alphaStates.size - 1)
                    }
                }
            }
        ) {
            alphaStates.forEachIndexed { index: Int, alphaState: AlphaState ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(28.dp)
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(if (alphaState.state.value) green else Color.Transparent)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = { currentIndex = index }
                            )
                        }
                ) {
                    Text(text = alphaState.alpha.toString(), color = if (alphaState.state.value || !MaterialTheme.chattyColors.isLight) Color.White else Color.Black)
                }
            }
        }
    }
    LaunchedEffect(currentIndex) {
        if (currentIndex == -1) {
            return@LaunchedEffect
        }
        updateSelectIndex(currentIndex)
        offsetY = currentIndex * alphaItemHeight.value - 15f
    }
}

@Composable
fun HoverBox(
    alphaStates: MutableCollection<AlphaState>,
    currentIndex: Int,
    offsetY: Float
) {
    Box(
        modifier = Modifier.padding(end = 20.dp).offset(y = offsetY.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.size(60.dp)) {
            drawCircle(
                color = Color.Gray
            )
            val trianglePath = Path().let {
                it.moveTo(this.size.width * 1.2f, this.size.height / 2)
                it.lineTo(this.size.width * .9f, this.size.height * .2f)
                it.lineTo(this.size.width * .9f, this.size.height * .8f)
                it.close()
                it
            }
            drawPath(trianglePath, color = Color.Gray)
        }
        Text(
            text = alphaStates.elementAt(currentIndex).alpha.toString(),
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )
    }
}