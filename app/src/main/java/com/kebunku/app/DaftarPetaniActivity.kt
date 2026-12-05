package com.kebunku.app

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.OnUserEarnedRewardListener
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

class DaftarPetaniActivity : AppCompatActivity() {

    private var rewardedAd: RewardedAd? = null

    // ID IKLAN REWARD KEBUNKU LU
    private val AD_UNIT_ID = "ca-app-pub-7323040896053175/7353840747"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar)

        MobileAds.initialize(this)
        loadRewardedAd()

        val btnAktifkan = findViewById<Button>(R.id.btnTontonIklan)
        btnAktifkan.setOnClickListener {
            if (rewardedAd != null) {
                rewardedAd?.show(this, OnUserEarnedRewardListener {
                    // USER UDAH NONTON, KASIH REWARD
                    Toast.makeText(this, "Terima kasih bos! Akun Aktif + Bonus 3x Posting Gratis!", Toast.LENGTH_LONG).show()
                    // Di sini nanti akun jadi aktif
                })
            } else {
                Toast.makeText(this, "Iklan lagi dimuat, coba lagi bentar ya bos...", Toast.LENGTH_SHORT).show()
                loadRewardedAd()
            }
        }
    }

    private fun loadRewardedAd() {
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(this, AD_UNIT_ID, adRequest, object : RewardedAdLoadCallback() {
            override fun onAdLoaded(ad: RewardedAd) {
                rewardedAd = ad
            }
            override fun onAdFailedToLoad(adError: LoadAdError) {
                rewardedAd = null
            }
        })
    }
}
