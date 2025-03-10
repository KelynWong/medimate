package com.example.medimate.ui.socials

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SocialsViewModel : ViewModel() {
    private val _text = MutableLiveData<String>().apply {
        value = "This is the Socials Fragment"
    }
    val text: LiveData<String> = _text
}
