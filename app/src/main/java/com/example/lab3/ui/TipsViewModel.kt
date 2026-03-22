package com.example.lab3.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.lab3.data.TipRepository
import com.example.lab3.model.Tip

class TipsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TipRepository(application)
    private val _tips = MutableLiveData<List<Tip>>()
    val tips: LiveData<List<Tip>> = _tips

    init {
        _tips.value = repository.getTips()
    }
}