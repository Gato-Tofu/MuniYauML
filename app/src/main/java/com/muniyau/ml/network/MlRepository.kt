package com.muniyau.ml.network

import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.gson.Gson
import com.muniyau.ml.data.ClasificacionResult

import com.google.ai.client.generativeai.type.generationConfig

class MlRepository {

    private val gson = Gson()
    private val tag = "MlRepository"

    private val config = generationConfig {
        responseMimeType = "application/json"
    }

    // Inicializa el modelo Gemini 3.1 Flash Lite (gratuito y ultra rápido)
    private val classifierModel = GenerativeModel(
        modelName = "gemini-3.1-flash-lite",
        apiKey = GEMINI_API_KEY,
        generationConfig = config
    )

    // Modelo para el portal (texto libre)
    private val portalModel = GenerativeModel(
        modelName = "gemini-3.1-flash-lite",
        apiKey = GEMINI_API_KEY
    )

    suspend fun clasificarTramite(texto: String): Result<ClasificacionResult> {
        return try {
            val prompt = """
Eres el sistema ML de la Municipalidad Provincial de Yau, Perú.
Analiza este texto de trámite municipal y responde SOLO con un objeto JSON válido,
sin markdown, sin backticks, sin texto adicional antes o después.

Campos requeridos exactos:
{
  "tipo": "(Licencia de funcionamiento | Partida/Certificado civil | Pago de tributos | Recurso de reclamación | Certificado de posesión | Licencia de construcción | Inscripción civil | Autorización de eventos | Otro)",
  "area": "(área responsable: Desarrollo Económico | Registro Civil | Catastro | Rentas | Asesoría Legal | Obras | Seguridad | Otro)",
  "prioridad": (número entero 1-100 según urgencia legal y tipo de trámite),
  "nivel": "(Crítico si >=80 | Alto si 60-79 | Medio si 40-59 | Bajo si <40)",
  "tiempoEstimado": "(X días hábiles)",
  "documentosFaltantes": "(documentos que podrían faltar, o 'Documentación aparentemente completa')",
  "justificacion": "(2 frases explicando el score asignado)"
}

Texto del trámite:
$texto
            """.trimIndent()

            val response = classifierModel.generateContent(prompt)
            val raw = response.text
                ?.replace("```json", "")
                ?.replace("```", "")
                ?.trim()
                ?: throw Exception("Respuesta vacía del modelo")

            val result = gson.fromJson(raw, ClasificacionResult::class.java)
            Result.success(result)

        } catch (e: Exception) {
            Log.e("MlRepository", "Error en clasificarTramite", e)
            Result.failure(e)
        }
    }

    suspend fun consultarPortalIA(pregunta: String): Result<String> {
        return try {
            val prompt = """
Eres el asistente virtual del portal ciudadano de la Municipalidad Provincial de Yau, Perú.
Responde de forma amable y clara en español, en máximo 5 oraciones.
Si mencionas requisitos o documentos usa guiones para listarlos.
Pregunta del ciudadano: $pregunta
            """.trimIndent()

            val response = portalModel.generateContent(prompt)
            val text = response.text ?: "No se pudo obtener respuesta."
            Result.success(text)

        } catch (e: Exception) {
            Log.e("MlRepository", "Error en consultarPortalIA", e)
            Result.failure(e)
        }
    }
}
