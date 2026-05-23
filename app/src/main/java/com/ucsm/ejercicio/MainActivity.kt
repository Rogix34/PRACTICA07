package com.ucsm.ejercicio

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.ucsm.ejercicio.data.AppDatabase
import com.ucsm.ejercicio.data.Articulo
import com.ucsm.ejercicio.data.ArticuloRepository
import com.ucsm.ejercicio.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityMainBinding

    private lateinit var repository:
            ArticuloRepository

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityMainBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        val dao =
            AppDatabase
                .getInstance(this)
                .articuloDao()

        repository =
            ArticuloRepository(dao)

        binding.btnRegistrar.setOnClickListener {
            registrar()
        }

        binding.btnBuscar.setOnClickListener {
            buscar()
        }

        binding.btnModificar.setOnClickListener {
            modificar()
        }

        binding.btnEliminar.setOnClickListener {
            eliminar()
        }

        observarDatos()
    }

    private fun toast(
        mensaje: String
    ) {

        Toast.makeText(
            this,
            mensaje,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun limpiarCampos() {

        binding.txtCodigo.setText("")
        binding.txtDescripcion.setText("")
        binding.txtPrecio.setText("")
    }

    // REGISTRAR

    private fun registrar() {

        val codigo =
            binding.txtCodigo.text
                .toString()

        val descripcion =
            binding.txtDescripcion.text
                .toString()

        val precio =
            binding.txtPrecio.text
                .toString()

        val articulo = Articulo(
            codigo.toInt(),
            descripcion,
            precio.toDouble()
        )

        lifecycleScope.launch {

            repository.insertar(
                articulo
            )

            limpiarCampos()

            toast("Registrado")
        }
    }

    // BUSCAR

    private fun buscar() {

        val codigo =
            binding.txtCodigo.text
                .toString()

        lifecycleScope.launch {

            val articulo =
                repository.buscarPorCodigo(
                    codigo.toInt()
                )

            if (articulo != null) {

                binding.txtDescripcion
                    .setText(
                        articulo.descripcion
                    )

                binding.txtPrecio
                    .setText(
                        articulo.precio.toString()
                    )

            } else {

                toast("No existe")
            }
        }
    }

    // MODIFICAR

    private fun modificar() {

        val articulo = Articulo(

            binding.txtCodigo.text
                .toString().toInt(),

            binding.txtDescripcion.text
                .toString(),

            binding.txtPrecio.text
                .toString().toDouble()
        )

        lifecycleScope.launch {

            repository.actualizar(
                articulo
            )

            toast("Modificado")
        }
    }

    // ELIMINAR

    private fun eliminar() {

        val codigo =
            binding.txtCodigo.text
                .toString()

        lifecycleScope.launch {

            repository.eliminarPorCodigo(
                codigo.toInt()
            )

            limpiarCampos()

            toast("Eliminado")
        }
    }

    // FLOW + repeatOnLifecycle

    private fun observarDatos() {

        lifecycleScope.launch {

            repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                repository
                    .listarTodos()
                    .collect { lista ->

                        lista.forEach {

                            println(
                                it.descripcion
                            )
                        }
                    }
            }
        }
    }
}