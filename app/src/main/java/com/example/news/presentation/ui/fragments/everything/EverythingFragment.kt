package com.example.news.presentation.ui.fragments.everything

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.news.base.BaseFragment
import com.example.news.databinding.FragmentEverythingBinding
import com.example.news.presentation.ui.activity.MainActivity
import com.example.news.presentation.ui.adapters.NewsAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class EverythingFragment :
    BaseFragment<EverythingViewModel, FragmentEverythingBinding>(FragmentEverythingBinding::inflate) {

    override val viewModel: EverythingViewModel by viewModels()
    private val mAdapter = NewsAdapter()

    override fun setupRecyclers() {
        binding.everythingRecycler.adapter = mAdapter
    }

    override fun setupObservers() {
        subscribeToEverything()
    }

    override fun setupBottomNavItemReselect() {
        (requireActivity() as MainActivity).setOnBottomNavItemReselectListener {
            binding.everythingRecycler.smoothScrollToPosition(0)
        }
    }

    private fun subscribeToEverything() {
        viewModel.newsState.observe(viewLifecycleOwner) {
            viewLifecycleOwner.lifecycleScope.launch {
                mAdapter.submitData(it)
            }
        }
    }
}
