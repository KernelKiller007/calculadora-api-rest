// https://nuxt.com/docs/api/configuration/nuxt-config
export default defineNuxtConfig({
  compatibilityDate: '2025-07-15',
  devtools: { enabled: true },

  modules: [
    ['vuetify-nuxt-module',{
      vuetifyOptions:{
        //configuracion de opciones del paquete mdi
        icons: {
          defaultSet: 'mdi',
        },

      },
    }],
  ],
})
