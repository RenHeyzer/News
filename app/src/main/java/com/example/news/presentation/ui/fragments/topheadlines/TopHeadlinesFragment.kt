package com.example.news.presentation.ui.fragments.topheadlines

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.news.base.BaseFragment
import com.example.news.databinding.FragmentTopHeadlinesBinding
import com.example.news.presentation.ui.activity.MainActivity
import com.example.news.presentation.ui.adapters.NewsAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class TopHeadlinesFragment :
    BaseFragment<TopHeadlinesViewModel, FragmentTopHeadlinesBinding>(FragmentTopHeadlinesBinding::inflate) {

    override val viewModel: TopHeadlinesViewModel by viewModels()
    private val mAdapter = NewsAdapter()

    override fun setupRecyclers() {
        binding.apply {
            topheadlinesRecycler.layoutManager = LinearLayoutManager(requireContext())
            topheadlinesRecycler.adapter = mAdapter
        }
    }

    override fun setupObservers() {
        subscribeToTopHeadlines()
    }

    override fun setupBottomNavItemReselect() {
        (requireActivity() as MainActivity).setOnBottomNavItemReselectListener {
            binding.topheadlinesRecycler.smoothScrollToPosition(0)
        }
    }

    private fun subscribeToTopHeadlines() {
        viewModel.newsState.observe(viewLifecycleOwner) {
            viewLifecycleOwner.lifecycleScope.launch {
                mAdapter.submitData(it)
            }
        }
    }
}