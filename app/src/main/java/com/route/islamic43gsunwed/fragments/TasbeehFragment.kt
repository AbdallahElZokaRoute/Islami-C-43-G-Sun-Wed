package com.route.islamic43gsunwed.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.route.islamic43gsunwed.databinding.FragmentHadethBinding
import com.route.islamic43gsunwed.databinding.FragmentQuranBinding
import com.route.islamic43gsunwed.databinding.FragmentTasbeehBinding

class TasbeehFragment : Fragment() {
    private lateinit var binding: FragmentTasbeehBinding
    var counter = 0
    val azkarList = listOf<String>("سبحان الله", "الحمد لله", "الله اكبر")
    var index = 0
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTasbeehBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.sebhaText.text = azkarList[0]
        binding.sebhaBody.setOnClickListener {
            binding.sebhaBody.animate().rotationBy(15f).start()
            if(counter < 33){
                counter++
            } else {
                binding.sebhaText.text = azkarList[checkAzkarInRange()]
                counter = 0
            }
            binding.sebhaCounter.text = counter.toString()
        }
    }

    fun checkAzkarInRange(): Int {
        if (index + 1 < 4) {
            index++
            return index
        } else {
            index = 0
            return index
        }
    }
}