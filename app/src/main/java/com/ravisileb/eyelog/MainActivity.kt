package com.ravisileb.eyelog

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ravisileb.eyelog.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.protocolTitle.text = getString(R.string.app_name)
        binding.protocolSummary.text = getString(R.string.self_mode_summary)
        binding.primaryAction.text = getString(R.string.start_measurement)
        binding.primaryAction.setOnClickListener {
            binding.protocolSummary.text = getString(R.string.measurement_started)
        }
    }
}
