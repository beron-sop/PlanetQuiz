package com.example.planetquiz
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.planetquiz.databinding.FragmentOptionsBinding

class OptionsFragment : Fragment() {
    private var _b: FragmentOptionsBinding? = null
    private val b get() = _b!!
    private lateinit var question: QuizData.Question

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        question = requireArguments().getSerializable(QuizData.KEY_QUESTION) as QuizData.Question
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _b = FragmentOptionsBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, state: Bundle?) {
        b.title.text = getString(QuizData.titleOf(question))
        b.subtitle.text = getString(R.string.choose_answer)

        val items = resources.getStringArray(R.array.planets).toList()
        val adapter = PlanetAdapter(items) { selected ->
            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fragment_container,
                    AnswersFragment.newInstance(question, selected)
                )
                .addToBackStack(null)
                .commit()
        }

        b.recycler.layoutManager = LinearLayoutManager(requireContext())
        b.recycler.adapter = adapter

        b.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
    }

    override fun onDestroyView() {
        _b = null
        super.onDestroyView()
    }

    companion object {
        fun newInstance(q: QuizData.Question) = OptionsFragment().apply {
            arguments = bundleOf(QuizData.KEY_QUESTION to q)
        }
    }
}
