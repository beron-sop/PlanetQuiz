package com.example.planetquiz
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.planetquiz.databinding.FragmentAnswersBinding

class AnswersFragment : Fragment() {
    private var _b: FragmentAnswersBinding? = null
    private val b get() = _b!!
    private lateinit var question: QuizData.Question
    private lateinit var selection: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        question = requireArguments().getSerializable(QuizData.KEY_QUESTION) as QuizData.Question
        selection = requireArguments().getString(QuizData.KEY_SELECTION, "")
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _b = FragmentAnswersBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, state: Bundle?) {
        val correct = QuizData.correctAnswerOf(question)
        val isCorrect = selection.equals(correct, ignoreCase = true)

        b.question.text = getString(QuizData.titleOf(question))
        b.userAnswer.text = selection
        b.result.text = if (isCorrect) getString(R.string.result_correct) else getString(R.string.result_incorrect)
        b.explanation.text = getString(QuizData.explanationOf(question))

        b.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
        b.btnRestart.setOnClickListener {
            parentFragmentManager.popBackStack(null, 1) // POP_BACK_STACK_INCLUSIVE equivalent
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, QuestionsFragment.newInstance())
                .commit()
        }
    }

    override fun onDestroyView() {
        _b = null
        super.onDestroyView()
    }

    companion object {
        fun newInstance(q: QuizData.Question, selection: String) = AnswersFragment().apply {
            arguments = bundleOf(
                QuizData.KEY_QUESTION to q,
                QuizData.KEY_SELECTION to selection
            )
        }
    }
}
