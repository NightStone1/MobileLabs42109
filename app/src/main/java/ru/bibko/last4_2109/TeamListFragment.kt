package ru.bibko.last4_2109

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TeamListFragment : Fragment(R.layout.fragment_team_list) {

    private val teams = listOf(
        Team("FC Barcelona", "Испания", "Футбол", "Один из самых известных футбольных клубов Европы."),
        Team("Real Madrid", "Испания", "Футбол", "Многократный победитель национальных и международных турниров."),
        Team("Manchester City", "Англия", "Футбол", "Современный английский футбольный клуб высокого уровня."),
        Team("Bayern Munich", "Германия", "Футбол", "Один из сильнейших футбольных клубов Германии."),
        Team("Juventus", "Италия", "Футбол", "Известный итальянский клуб с богатой историей."),
        Team("PSG", "Франция", "Футбол", "Парижский футбольный клуб, выступающий в высшей лиге Франции."),
        Team("Liverpool", "Англия", "Футбол", "Один из самых титулованных английских клубов."),
        Team("Chelsea", "Англия", "Футбол", "Популярный клуб английской премьер-лиги.")
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewTeams)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = TeamAdapter(teams) { team ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, TeamDetailFragment.newInstance(team))
                .addToBackStack(null)
                .commit()
        }
    }
}