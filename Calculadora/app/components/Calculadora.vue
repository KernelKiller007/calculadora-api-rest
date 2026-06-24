<template>
  <v-container class="d-flex justify-center align-center" style="height: 100vh;">
    <v-card class="pa-4" elevation="8" width="350">
      <v-card-title class="text-h5 text-center mb-2">Calculadora</v-card-title>
      
      <!-- Display -->
      <v-text-field
        v-model="display"
        readonly
        variant="outlined"
        class="mb-4"
        density="comfortable"
        :color="hayError ? 'error' : 'primary'"
        :bg-color="hayError ? 'error-lighten-4' : undefined"
      />

      <!-- Teclado numérico y operadores -->
      <v-row dense>
        <v-col cols="3" v-for="btn in botones" :key="btn.valor">
          <v-btn
            :color="btn.color"
            size="large"
            block
            @click="presionar(btn)"
          >
            {{ btn.etiqueta }}
          </v-btn>
        </v-col>
      </v-row>

      <!-- Botón para regresar -->
      <v-btn
        color="grey"
        variant="outlined"
        block
        class="mt-4"
        @click="$emit('regresar')"
      >
        Regresar
      </v-btn>
    </v-card>
  </v-container>
</template>

<script setup>
import { ref } from 'vue'

const display = ref('0')
const operacion = ref('')
const valorAnterior = ref(null)
const nuevoNumero = ref(true)
const hayError = ref(false)

const botones = [
  { etiqueta: '7', valor: '7', color: 'default' },
  { etiqueta: '8', valor: '8', color: 'default' },
  { etiqueta: '9', valor: '9', color: 'default' },
  { etiqueta: '/', valor: '/', color: 'primary' },
  { etiqueta: '4', valor: '4', color: 'default' },
  { etiqueta: '5', valor: '5', color: 'default' },
  { etiqueta: '6', valor: '6', color: 'default' },
  { etiqueta: '*', valor: '*', color: 'primary' },
  { etiqueta: '1', valor: '1', color: 'default' },
  { etiqueta: '2', valor: '2', color: 'default' },
  { etiqueta: '3', valor: '3', color: 'default' },
  { etiqueta: '-', valor: '-', color: 'primary' },
  { etiqueta: 'DEL', valor: 'DEL', color: 'warning' },
  { etiqueta: '0', valor: '0', color: 'default' },
  { etiqueta: '=', valor: '=', color: 'success' },
  { etiqueta: '+', valor: '+', color: 'primary' }
]

const presionar = (btn) => {
  if (btn.valor === 'DEL') {
    borrar()
  } else if (btn.valor === '=') {
    calcular()
  } else if (['+', '-', '*', '/'].includes(btn.valor)) {
    seleccionarOperador(btn.valor)
  } else {
    agregarNumero(btn.valor)
  }
}

const agregarNumero = (num) => {
  if (nuevoNumero.value) {
    display.value = num
    nuevoNumero.value = false
  } else {
    if (display.value === '0') {
      display.value = num
    } else {
      display.value += num
    }
  }
}

const seleccionarOperador = (op) => {
  if (valorAnterior.value !== null) {
    calcular()
  }
  operacion.value = op
  valorAnterior.value = parseFloat(display.value)
  nuevoNumero.value = true
}

const calcular = async () => {
  if (valorAnterior.value === null || operacion.value === '') return
  
  const valorActual = parseFloat(display.value)
  
  try {
    const response = await fetch('http://localhost:8080/calcular', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({
        a: valorAnterior.value,
        b: valorActual,
        operador: operacion.value
      })
    })

    if (!response.ok) {
      const errorText = await response.text()
      throw new Error(errorText)
    }

    const resultado = await response.json()
    display.value = resultado.toString()
    valorAnterior.value = null
    operacion.value = ''
    nuevoNumero.value = true
  } catch (error) {
    display.value = 'Error de conexión'
    hayError.value = true
    valorAnterior.value = null
    operacion.value = ''
    nuevoNumero.value = true
  }
}

const borrar = () => {
  display.value = '0'
  valorAnterior.value = null
  operacion.value = ''
  nuevoNumero.value = true
  hayError.value = false
}

defineEmits(['regresar'])
</script>
