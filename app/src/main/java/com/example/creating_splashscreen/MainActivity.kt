package com.example.creating_splashscreen

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.creating_splashscreen.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val userLogado = false

    private val binding by lazy {
        ActivityMainBinding.inflate( layoutInflater )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreeen = installSplashScreen()
        //Thread.sleep(1000)  //Apenas para esperar 1seg a mais
        splashScreeen.setKeepOnScreenCondition {

            //Executar algo -> verificar usuário logado
            if( userLogado == false ){
                false //Encerra a SplashScreen
            }else {
                true  //mantém a splashscreen na tela
            }

        }

        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            Toast.makeText(this, "Simulação de Cliente Logado", Toast.LENGTH_SHORT).show()
        }
        binding.textCadastro.setOnClickListener {
            Toast.makeText(this, "Simulação de Cadastrar Cliente", Toast.LENGTH_SHORT).show()
        }


    }
}