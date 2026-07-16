package com.test.helloworldcompose.chapter4

import android.os.Bundle
import android.os.Parcelable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.parcelize.Parcelize

@Parcelize
data class City(val name: String, val country: String) : Parcelable

@Composable
fun CityScreen() {
    var selectedCity = rememberSaveable {
        mutableStateOf(City("Madrid", "Spain"))
    }
}

object CitySaver : Saver<City, Bundle>{
    override fun restore(value: Bundle): City? {
        return value.getString("name")?.let { name ->
            value.getString("country")?.let { country ->
                City(name, country)
            }
        }
    }

    override fun SaverScope.save(value: City): Bundle? {
        return Bundle().apply {
            putString("name", value.name)
            putString("country", value.country)
        }
    }
}

//City 不可以Parcelable时 使用Saver
@Composable
fun CityScreen2() {
    var selectedCity = rememberSaveable(stateSaver = CitySaver) {
        mutableStateOf(City("Madrid", "Spain"))
    }
}

//使用mapSaver
val CitySaver1 = run {
    val nameKey = "Name"
    val countryKey = "Country"
    mapSaver(
        save = { mapOf(nameKey to it.name, countryKey to it.country) },
        restore = {City(it[nameKey] as String, it[countryKey] as String)}
    )
}

@Composable
fun CityScreen3() {
    var selectedCity = rememberSaveable(stateSaver = CitySaver1) {
        mutableStateOf(City("Madrid", "Spain"))
    }
}

//使用listSaver
val CitySaver2 = listSaver<City, Any>(
    save = { listOf(it.name, it.country) },
    restore = { City(it[0] as String, it[1] as String)}
)

@Composable
fun CityScreen4() {
    var selectedCity = rememberSaveable(stateSaver = CitySaver2) {
        mutableStateOf(City("Madrid", "Spain"))
    }
}
