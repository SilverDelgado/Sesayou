/*
 * PASO 5b - El interceptor de registro, solo en depuracion
 *
 * Esto NO es un fichero que se copie: es el trozo que sustituye a lo que ya
 * teneis dentro de ClienteRed.crear(), en
 *
 *     app/src/main/java/es/uma/seguridad/appbase/datos/ApiServicio.kt
 *
 * Recordad lo que dice el comentario que ya traia ese fichero desde P2.2:
 * el cliente de red se configura UNA VEZ y toda la aplicacion lo hereda.
 * Este es ese sitio.
 */

import es.uma.seguridad.appbase.BuildConfig

/*
 * ATENCION: EN VUESTRO FICHERO ESTAS DOS PARTES NO ESTAN JUNTAS.
 *
 * Aqui se ven seguidas para que se entienda el cambio, pero en
 * ApiServicio.kt hay unas treinta lineas entre una y otra, porque en medio
 * esta el bloque que construye el objeto del anclaje. Son DOS ediciones en
 * DOS sitios:
 *
 *   1) Donde ahora pone
 *          val registro = HttpLoggingInterceptor().apply { ... }
 *      va el OkHttpClient.Builder() y el if (BuildConfig.DEBUG).
 *
 *   2) Donde ahora pone
 *          val cliente = OkHttpClient.Builder()
 *              .addInterceptor(registro)
 *              .build()
 *      va solo
 *          val cliente = constructor
 *              .build()
 *      porque el constructor ya se creo arriba.
 *
 * Y el import de BuildConfig, en la cabecera.
 */

object ClienteRed {

    const val BASE_URL = "https://192.168.1.134:8443/"   // LA VUESTRA, la de P3.2

    fun crear(): ApiServicio {

        val constructor = OkHttpClient.Builder()

        // ANTES (P3.1): el interceptor se anadia siempre, con nivel BASIC.
        //
        //     val registro = HttpLoggingInterceptor().apply {
        //         level = HttpLoggingInterceptor.Level.BASIC
        //     }
        //     constructor.addInterceptor(registro)
        //
        // AHORA: solo existe en la variante de depuracion. En la de
        // publicacion ni se anade ni se construye.
        if (BuildConfig.DEBUG) {
            constructor.addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                }
            )
        }

        val cliente = constructor.build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(cliente)
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(ApiServicio::class.java)
    }
}

/*
 * ---------------------------------------------------------------------------
 * Si en P3.2 fuisteis por la via de OkHttp para el anclaje
 * ---------------------------------------------------------------------------
 *
 * La guia de P3.2 terminaba con el anclaje declarado en
 * res/xml/network_security_config.xml, que no toca este fichero. Si
 * ademas, o en su lugar, pusisteis un CertificatePinner aqui, dejadlo
 * donde esta: se anade al mismo constructor, antes del build().
 *
 * ---------------------------------------------------------------------------
 * Y MIRAD ESE BLOQUE AUNQUE ESTE COMENTADO: ES UN HALLAZGO
 * ---------------------------------------------------------------------------
 *
 * Si fuisteis por la via declarativa, lo normal es que en vuestro fichero
 * quede un CertificatePinner construido y una linea .certificatePinner(...)
 * comentada. Es decir, codigo muerto que viaja en el artefacto publicado.
 * Comprobad ademas si la constante HOST sigue teniendo la IP de aquel dia:
 * si la vuestra ha cambiado, no coincide con la de BASE_URL y nadie se ha
 * enterado, porque ese objeto no lo usa nadie.
 *
 * Dos cosas para el documento de diseno:
 *
 *   1. Quien decompile el artefacto vera ese CertificatePinner con sus dos
 *      pines y concluira que hay anclaje en el cliente. No lo hay.
 *
 *   2. Y la trampa: si algun dia alguien quita las barras de esa linea sin
 *      mirar HOST, el anclaje quedaria configurado para un host que la
 *      aplicacion no contacta nunca. CertificatePinner solo se aplica a los
 *      hosts que coinciden, asi que NO FALLARIA NADA: creeriais tener
 *      anclaje y no lo tendriais. Una medida que se rompe sin dar senal.
 *
 * Retirar el codigo muerto o dejarlo con la constante corregida son las dos
 * decisiones defendibles. Dejarlo como esta y no decir nada, no.
 *
 *     constructor.certificatePinner(
 *         CertificatePinner.Builder()
 *             .add(HOST, "sha256/...")
 *             .build()
 *     )
 *
 * Lo que cambia hoy es solo el interceptor de registro.
 */
