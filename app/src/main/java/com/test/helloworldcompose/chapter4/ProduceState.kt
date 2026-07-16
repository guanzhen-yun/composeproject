package com.test.helloworldcompose.chapter4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.produceState
import androidx.core.app.Person
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.android.awaitFrame

@Composable
fun loadNetworkImage(
    url: String,
    imageRepository: ImageRepository
): State<Result<Image>> {
    return produceState<Result<Image>>(initialValue = Result.Loading, url, imageRepository) {
        val image = imageRepository.load(url)
        value = if (image == null) {
            Result.Error
        } else {
            Result.Success(image)
        }
//        awaitDispose {
//
//        }
    }
}

class Image(val name: String)

class ImageRepository {
    fun load(url: String): String {
        return ""
    }
}

sealed class Result<T> {
    companion object {
        fun Success(image: String): Result<Image> {
            TODO("Not yet implemented")
        }
        val Error: Result<Image> = TODO()
        val Loading: Result<Image> = TODO()
    }
}

//awaitDispose

//@Composable
//fun AwaitDispose() {
//    val viewModel = null
//    val currentPerson by produceState<Person?>(null, viewModel) {
//        val disposable = viewModel.registerPersonObserver{ person ->
//            value = person
//        }
//
//        awaitDispose {
//            disposable.dispose()
//        }
//    }
//
//}
