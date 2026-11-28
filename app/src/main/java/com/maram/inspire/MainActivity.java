
package com.maram.inspire;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.maram.inspire.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    String[] quotes = {
            "Believe in yourself. Every small step brings you closer to your dreams.",
            "You are capable of amazing things.",
            "Every day is a new chance to grow.",
            "Don't give up. Great things take time.",
            "Your only limit is your mind.",
            "Start where you are. Use what you have. Do what you can."
    };

    int quoteIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnNewQuote.setOnClickListener(v -> {

            quoteIndex++;

            if (quoteIndex == quotes.length) {
                quoteIndex = 0;
            }

            binding.tvQuote.setText(quotes[quoteIndex]);

        });
    }
}

