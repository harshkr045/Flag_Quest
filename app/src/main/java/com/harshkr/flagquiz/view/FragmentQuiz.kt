package com.harshkr.flagquiz.view

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.harshkr.flagquiz.R
import com.harshkr.flagquiz.database.DatabaseCopyHelper
import com.harshkr.flagquiz.database.FlagsDao
import com.harshkr.flagquiz.databinding.FragmentQuizBinding
import com.harshkr.flagquiz.model.FlagsModel


class FragmentQuiz : Fragment() {

    lateinit var fragmentQuizBinding: FragmentQuizBinding
    var flagList = ArrayList<FlagsModel>()

    var correctNumber = 0
    var wrongNumber = 0
    var emptyNumber = 0
    var questionNumber = 0

    lateinit var correctFlag : FlagsModel
    var wrongFlags = ArrayList<FlagsModel>()
    val dao = FlagsDao()
    var optionControl = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        fragmentQuizBinding = FragmentQuizBinding.inflate(inflater, container, false)

        flagList = dao.getRandomTenRecords(DatabaseCopyHelper(requireActivity()))

        for (flag in flagList){

            Log.d("flags",flag.id.toString())
            Log.d("flags",flag.countryName)
            Log.d("flags",flag.flagName)
            Log.d("flags","****************************")
        }

        showData()

        fragmentQuizBinding.buttonA.setOnClickListener {
            answerControl(fragmentQuizBinding.buttonA)
        }
        fragmentQuizBinding.buttonB.setOnClickListener {
            answerControl(fragmentQuizBinding.buttonB)
        }
        fragmentQuizBinding.buttonC.setOnClickListener {
            answerControl(fragmentQuizBinding.buttonC)
        }
        fragmentQuizBinding.buttonD.setOnClickListener {
            answerControl(fragmentQuizBinding.buttonD)
        }
        fragmentQuizBinding.buttonNext.setOnClickListener {

            questionNumber++
            if (questionNumber == 10){

                if(!optionControl){
                    emptyNumber++
                }
                //Toast.makeText(requireActivity(),"The quiz is finished",Toast.LENGTH_SHORT).show()

                //Using Bundle
                val bundle = Bundle().apply {
                    putInt("correct",correctNumber)
                    putInt("wrong",wrongNumber)
                    putInt("empty",emptyNumber)
                }

                this.findNavController().navigate(
                    R.id.action_fragmentQuiz_to_fragmentResult,
                    bundle,
                    NavOptions.Builder().setPopUpTo(R.id.fragmentHome,false).build())

                // Using Direction
                /*
                val direction = FragmentQuizDirections.actionFragmentQuizToFragmentResult().apply {
                    correct = correctNumber
                    wrong = wrongNumber
                    empty = emptyNumber

                }

                this.findNavController().navigate(
                    R.id.action_fragmentQuiz_to_fragmentResult,
                    direction.arguments,
                    NavOptions.Builder().setPopUpTo(R.id.fragmentHome,false).build())

                */
            }
            else{
                showData()
                if(!optionControl){
                    emptyNumber++
                    fragmentQuizBinding.textViewEmpty.text = emptyNumber.toString()
                }
                else{
                    setButtonToInitialProperties()
                }
            }

            optionControl = false
        }

        return fragmentQuizBinding.root

    }

    @SuppressLint("DiscouragedApi")
    private fun showData(){

        fragmentQuizBinding.textViewQuestion.text = resources.getString(R.string.question_number).plus("").plus(questionNumber + 1)

        correctFlag = flagList[questionNumber]
        fragmentQuizBinding.imageViewFlag.setImageResource(resources.getIdentifier(correctFlag.flagName,"drawable",requireActivity().packageName))

        wrongFlags = dao.getRandomThreeRecords(DatabaseCopyHelper(requireActivity()),correctFlag.id)

        val mixOptions = HashSet<FlagsModel>()
        mixOptions.clear()

        mixOptions.add(correctFlag)
        mixOptions.add(wrongFlags[0])
        mixOptions.add(wrongFlags[1])
        mixOptions.add(wrongFlags[2])

        val options = ArrayList<FlagsModel>()
        options.clear()

        for (eachFlag in mixOptions) {
            options.add(eachFlag)
        }

        fragmentQuizBinding.buttonA.text = options[0].countryName
        fragmentQuizBinding.buttonB.text = options[1].countryName
        fragmentQuizBinding.buttonC.text = options[2].countryName
        fragmentQuizBinding.buttonD.text = options[3].countryName
    }

    private fun answerControl(button : Button){

        val clickedOption = button.text.toString()
        val correctAnswer = correctFlag.countryName

        if (clickedOption == correctAnswer) {

            correctNumber++
            fragmentQuizBinding.textViewCorrect.text = correctNumber.toString()
            button.setBackgroundColor(Color.GREEN)
            button.setTextColor(Color.WHITE)
        }
        else {

            wrongNumber++
            fragmentQuizBinding.textViewWrong.text = wrongNumber.toString()
            button.setBackgroundColor(Color.RED)
            button.setTextColor(Color.WHITE)

            when(correctAnswer){

                fragmentQuizBinding.buttonA.text -> fragmentQuizBinding.buttonA.setBackgroundColor(Color.GREEN)
                fragmentQuizBinding.buttonB.text -> fragmentQuizBinding.buttonB.setBackgroundColor(Color.GREEN)
                fragmentQuizBinding.buttonC.text -> fragmentQuizBinding.buttonC.setBackgroundColor(Color.GREEN)
                fragmentQuizBinding.buttonD.text -> fragmentQuizBinding.buttonD.setBackgroundColor(Color.GREEN)

            }
        }
        fragmentQuizBinding.buttonA.isClickable = false
        fragmentQuizBinding.buttonB.isClickable = false
        fragmentQuizBinding.buttonC.isClickable = false
        fragmentQuizBinding.buttonD.isClickable = false

        optionControl = true
    }

    private fun setButtonToInitialProperties(){

        fragmentQuizBinding.buttonA.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
            isClickable = true
        }
        fragmentQuizBinding.buttonB.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
            isClickable = true
        }
        fragmentQuizBinding.buttonC.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
            isClickable = true
        }
        fragmentQuizBinding.buttonD.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
            isClickable = true
        }
    }

}