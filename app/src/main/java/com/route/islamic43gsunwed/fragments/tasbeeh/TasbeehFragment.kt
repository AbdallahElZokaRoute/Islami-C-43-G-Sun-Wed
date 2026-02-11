package com.route.islamic43gsunwed.fragments.tasbeeh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.route.islamic43gsunwed.databinding.FragmentTasbeehBinding

class TasbeehFragment : Fragment() {

    var i = 0

    private lateinit var binding: FragmentTasbeehBinding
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

        initClickListner()



    }

    private fun initClickListner() {

        view?.setOnClickListener {

            binding.islamiSebiha.animate().rotationBy(10f).setDuration(200).start()


            var arr : ArrayList<String> = arrayListOf("بسم الله","الحمدالله","اللهم لك الحمد","اللهم لك الشكر","سبحان الله العظيم","سبحان ربي الاعلى")

            var count = Integer.parseInt(binding.tasbihCount.text.toString())

            // When the count is a multiple of 30 (cycle through arr)
            while (count % 30 == 0){


                // If i is still within the bounds of the array  "i is initially equals to  0 "
                if (i < arr.size ){

                    // set the zeikr text to the current text at index i
                    binding.zeikr.setText(arr.get(i))

                    // increment i
                    i++
                }else{

                    //  If 'i' has reached arr.size, we've shown all phrases.
                    // Reset 'i' to 0 to start the cycle from the beginning again,
                    // then show the first phrase and increment i to 1.
                    i = 0
                    binding.zeikr.setText(arr.get(i))
                    i++

                }

                break

            }

            count++

            binding.tasbihCount.setText(count.toString())


        }

    }
}