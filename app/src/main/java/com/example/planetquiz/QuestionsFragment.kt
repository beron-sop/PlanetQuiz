package com.example.planetquiz
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.planetquiz.databinding.FragmentQuestionsBinding

class QuestionsFragment : Fragment() {
    private var _b: FragmentQuestionsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _b = FragmentQuestionsBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, state: Bundle?) {
        b.title.text = getString(R.string.choose_question)

        b.btnLargest.setOnClickListener { openOptions(QuizData.Question.LARGEST) }
        b.btnMostMoons.setOnClickListener { openOptions(QuizData.Question.MOST_MOONS) }
        b.btnSpinsSide.setOnClickListener { openOptions(QuizData.Question.SPINS_SIDE) }
    }

    private fun openOptions(q: QuizData.Question) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, OptionsFragment.newInstance(q))
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        _b = null
        super.onDestroyView()
    }

    companion object { fun newInstance() = QuestionsFragment() }
}
