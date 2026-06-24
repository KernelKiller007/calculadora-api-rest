<template>
  <div>
    <NuxtRouteAnnouncer />
    <v-app>
      <v-main>
        <v-container v-if="!mostrarCalculadora" class="d-flex justify-center align-center" style="height: 100vh;">
          <v-card class="pa-6" elevation="4">
            <v-card-title class="text-h4 text-center mb-4">Bienvenido</v-card-title>
            <v-card-text class="text-center">
              <v-btn color="primary" size="x-large" @click="mostrarCalculadora = true">
                VER CALCULADORA
              </v-btn>
            </v-card-text>
          </v-card>
        </v-container>
        <Calculadora v-if="mostrarCalculadora" @regresar="mostrarCalculadora = false" />
      </v-main>
    </v-app>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const mostrarCalculadora = ref(false)
</script>
