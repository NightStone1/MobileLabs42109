package ru.bibko.last4_2109

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class TeamDetailFragment : Fragment(R.layout.fragment_team_detail) {

    companion object {
        private const val ARG_NAME = "arg_name"
        private const val ARG_COUNTRY = "arg_country"
        private const val ARG_SPORT = "arg_sport"
        private const val ARG_DESCRIPTION = "arg_description"

        fun newInstance(team: Team): TeamDetailFragment {
            val fragment = TeamDetailFragment()
            fragment.arguments = Bundle().apply {
                putString(ARG_NAME, team.name)
                putString(ARG_COUNTRY, team.country)
                putString(ARG_SPORT, team.sport)
                putString(ARG_DESCRIPTION, team.description)
            }
            return fragment
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString(ARG_NAME).orEmpty()
        val country = arguments?.getString(ARG_COUNTRY).orEmpty()
        val sport = arguments?.getString(ARG_SPORT).orEmpty()
        val description = arguments?.getString(ARG_DESCRIPTION).orEmpty()

        view.findViewById<TextView>(R.id.tvName).text = name
        view.findViewById<TextView>(R.id.tvCountry).text = "Страна: $country"
        view.findViewById<TextView>(R.id.tvSport).text = "Вид спорта: $sport"
        view.findViewById<TextView>(R.id.tvDescription).text = "Описание: $description"

        val btnFavorite = view.findViewById<Button>(R.id.btnFavorite)
        btnFavorite.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Подтверждение")
                .setMessage("Добавить команду в избранное?")
                .setPositiveButton("Да") { _, _ ->
                    Toast.makeText(
                        requireContext(),
                        "Команда добавлена в избранное",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton("Нет", null)
                .show()
        }
    }
}