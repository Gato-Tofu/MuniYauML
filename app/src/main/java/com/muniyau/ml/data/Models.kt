package com.muniyau.ml.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Tramite(
    val id: String,
    val tipo: String,
    val ciudadano: String,
    val dni: String,
    val ingreso: String,
    val score: Int,
    val estado: EstadoTramite,
    val area: String,
    val descripcion: String = ""
) : Parcelable

enum class EstadoTramite(val label: String) {
    RECIBIDO("Recibido"),
    EN_PROCESO("En proceso"),
    OBSERVADO("Observado"),
    APROBADO("Aprobado")
}

data class ClasificacionResult(
    val tipo: String,
    val area: String,
    val prioridad: Int,
    val nivel: String,
    val tiempoEstimado: String,
    val documentosFaltantes: String,
    val justificacion: String
)

data class EstadoPortal(
    val nombre: String,
    val expediente: String,
    val tipo: String,
    val ingreso: String,
    val estados: List<PasoEstado>
)

data class PasoEstado(
    val label: String,
    val fecha: String,
    val done: Boolean,
    val active: Boolean = false
)

data class AlertaItem(
    val tipo: TipoAlerta,
    val titulo: String,
    val descripcion: String,
    val tiempo: String
)

enum class TipoAlerta { CRITICA, VENCIMIENTO, INFO }

// API request/response models
data class AnthropicRequest(
    val model: String = "claude-sonnet-4-6",
    val max_tokens: Int = 1000,
    val messages: List<Message>
)

data class Message(
    val role: String,
    val content: String
)

data class AnthropicResponse(
    val content: List<ContentBlock>
)

data class ContentBlock(
    val type: String,
    val text: String
)

// Sample data repository
object SampleData {

    val tramites = listOf(
        Tramite("YAU-2025-0047","Licencia de funcionamiento","Rosa Mamani C.","70123456","13/06/2025",88,EstadoTramite.EN_PROCESO,"Desarrollo Econ."),
        Tramite("YAU-2025-0046","Partida de nacimiento","Juan Quispe R.","45001122","13/06/2025",72,EstadoTramite.APROBADO,"Registro Civil"),
        Tramite("YAU-2025-0045","Certificado de posesión","María Torres V.","72345678","12/06/2025",91,EstadoTramite.EN_PROCESO,"Catastro"),
        Tramite("YAU-2025-0044","Pago de tributo","Pedro Huanca L.","60112233","12/06/2025",45,EstadoTramite.APROBADO,"Rentas"),
        Tramite("YAU-2025-0043","Recurso de reclamación","Ana Flores M.","45678901","11/06/2025",95,EstadoTramite.OBSERVADO,"Asesoría Legal"),
        Tramite("YAU-2025-0042","Licencia de construcción","Luis Rojas P.","71234567","11/06/2025",79,EstadoTramite.RECIBIDO,"Obras"),
        Tramite("YAU-2025-0041","Partida de defunción","Carmen Salinas B.","40998877","10/06/2025",83,EstadoTramite.APROBADO,"Registro Civil"),
        Tramite("YAU-2025-0040","Certificado de residencia","Miguel Ccari T.","73456789","10/06/2025",60,EstadoTramite.EN_PROCESO,"Rentas"),
        Tramite("YAU-2025-0039","Licencia de funcionamiento","Elena Vargas R.","62334455","09/06/2025",88,EstadoTramite.APROBADO,"Desarrollo Econ."),
        Tramite("YAU-2025-0038","Inscripción matrimonial","Carlos Benites S.","44556677","09/06/2025",55,EstadoTramite.RECIBIDO,"Registro Civil"),
        Tramite("YAU-2025-0037","Autorización de eventos","Jorge Palomino Q.","55667788","08/06/2025",70,EstadoTramite.EN_PROCESO,"Seguridad"),
        Tramite("YAU-2025-0036","Recurso de reclamación","Silvia Mendoza C.","66778899","07/06/2025",93,EstadoTramite.OBSERVADO,"Asesoría Legal"),
        Tramite("YAU-2025-0035","Pago de tributo","Roberto Huillca P.","77889900","06/06/2025",42,EstadoTramite.APROBADO,"Rentas"),
        Tramite("YAU-2025-0034","Certificado de posesión","Irma Castro D.","88990011","05/06/2025",78,EstadoTramite.APROBADO,"Catastro"),
        Tramite("YAU-2025-0031","Licencia de construcción","Félix Núñez A.","99001122","02/06/2025",85,EstadoTramite.EN_PROCESO,"Obras"),
    )

    val alertas = listOf(
        AlertaItem(TipoAlerta.CRITICA,"Trámite vencido sin resolver",
            "Expediente YAU-2025-0036 (Silvia Mendoza) lleva 6 días sin respuesta. Plazo legal: 5 días hábiles.","hace 2h"),
        AlertaItem(TipoAlerta.CRITICA,"Trámite crítico observado",
            "Expediente YAU-2025-0043 (Ana Flores) tiene score 95/100. Requiere atención inmediata del área legal.","hace 3h"),
        AlertaItem(TipoAlerta.VENCIMIENTO,"Próximo a vencer",
            "Expediente YAU-2025-0047 (Rosa Mamani) vence en 2 días hábiles. Área: Desarrollo Económico.","hace 5h"),
        AlertaItem(TipoAlerta.VENCIMIENTO,"Recordatorio de plazo",
            "4 licencias de funcionamiento vencen esta semana. Revisar módulo de trámites.","hace 8h"),
        AlertaItem(TipoAlerta.INFO,"Modelo ML reentrenado",
            "Clasificador NLP reentrenado con 47 nuevos registros. Accuracy: 89% → 91%.","hace 2 días"),
        AlertaItem(TipoAlerta.INFO,"Notificaciones enviadas",
            "23 ciudadanos notificados por SMS sobre cambios de estado en sus trámites.","hace 6h"),
    )

    val portalData = mapOf(
        "70123456" to EstadoPortal(
            "Rosa Mamani Ccallata","YAU-2025-0047","Licencia de funcionamiento","13/06/2025",
            listOf(
                PasoEstado("Recibido","13/06/2025 09:15",true),
                PasoEstado("Verificación documental","13/06/2025 11:30",true),
                PasoEstado("Evaluación técnica","En curso",false,true),
                PasoEstado("Aprobación final","Pendiente",false),
                PasoEstado("Listo para recojo","Pendiente",false),
            )
        ),
        "45678901" to EstadoPortal(
            "Ana Flores Mamani","YAU-2025-0043","Recurso de reclamación","11/06/2025",
            listOf(
                PasoEstado("Recibido","11/06/2025 08:00",true),
                PasoEstado("Revisión inicial","11/06/2025 14:00",true),
                PasoEstado("Asesoría legal","Observado — se requiere doc. adicional",false,true),
                PasoEstado("Resolución","Pendiente",false),
                PasoEstado("Notificación al ciudadano","Pendiente",false),
            )
        ),
        "YAU-2025-0031" to EstadoPortal(
            "Félix Núñez Ataulluco","YAU-2025-0031","Licencia de construcción","02/06/2025",
            listOf(
                PasoEstado("Recibido","02/06/2025 10:00",true),
                PasoEstado("Verificación predial","03/06/2025",true),
                PasoEstado("Inspección técnica","05/06/2025",true),
                PasoEstado("Evaluación de planos","En proceso",false,true),
                PasoEstado("Emisión de licencia","Pendiente",false),
            )
        )
    )

    val ejemplos = listOf(
        "Solicito licencia de funcionamiento para bodega y abarrotes en Jr. Tacna 456, Yau. Adjunto DNI, RUC activo 20601234567, plano de distribución, certificado de defensa civil vigente y comprobante de pago de tasa municipal.",
        "Ciudadana María Ramos solicita partida de nacimiento de su hijo Julio Ramos Torres, nacido el 15 de marzo de 2020 en el Hospital de Yau. DNI de la madre: 45678901.",
        "Recurso de reclamación contra resolución de cobranza coactiva N° 002-2025-RY por deuda de arbitrios municipales del año 2023. Adjunto comprobantes de pago y pruebas de exoneración."
    )
}
