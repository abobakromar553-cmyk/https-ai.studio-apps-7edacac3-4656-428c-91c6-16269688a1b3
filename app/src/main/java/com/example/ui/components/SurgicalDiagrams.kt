package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.data.DiseaseDiagramType
import com.example.ui.theme.Amber100
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber500
import com.example.ui.theme.Amber600
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Medical100
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.Pink100
import com.example.ui.theme.Pink600
import com.example.ui.theme.Purple100
import com.example.ui.theme.Purple50
import com.example.ui.theme.Rose100
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.SkyCare100
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200

private data class DiagramColors(val bg: Color, val border: Color)

private fun diagramColorsFor(type: DiseaseDiagramType): DiagramColors = when (type) {
    DiseaseDiagramType.ESOPHAGEAL_ATRESIA, DiseaseDiagramType.JEJUNOILEAL_ATRESIA,
    DiseaseDiagramType.CYSTIC_HYGROMA -> DiagramColors(Indigo50, Indigo100)
    DiseaseDiagramType.TEF, DiseaseDiagramType.OMPHALOCELE,
    DiseaseDiagramType.CHOANAL_ATRESIA, DiseaseDiagramType.CHOLEDOCHAL_CLE -> DiagramColors(SkyCare50, SkyCare100)
    DiseaseDiagramType.CDH, DiseaseDiagramType.MENINGOMYELOCELE,
    DiseaseDiagramType.SURGICAL_NEC, DiseaseDiagramType.TESTIS_TORSION,
    DiseaseDiagramType.BLADDER_EXSTROPHY -> DiagramColors(Rose50, Rose100)
    DiseaseDiagramType.INGUINAL_HERNIA, DiseaseDiagramType.HIRSCHSPRUNG,
    DiseaseDiagramType.MEGACOLON -> DiagramColors(Emerald50, Medical100)
    DiseaseDiagramType.GASTROSCHISIS, DiseaseDiagramType.INTUSSUSCEPTION,
    DiseaseDiagramType.BILIARY_ATRESIA, DiseaseDiagramType.SCT -> DiagramColors(Amber50, Amber100)
    DiseaseDiagramType.PYLORIC_STENOSIS -> DiagramColors(Medical50, Medical100)
    DiseaseDiagramType.IMPERFORATE_ANUS -> DiagramColors(Slate100, Slate200)
    DiseaseDiagramType.MALROTATION, DiseaseDiagramType.DUODENAL_ATRESIA -> DiagramColors(Purple50, Purple100)
    DiseaseDiagramType.CLOACAL_ANOMALY -> DiagramColors(Color(0xFFFDF2F8), Pink100)
}

@Composable
fun SurgicalDiseaseDiagram(
    type: DiseaseDiagramType,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    val colors = diagramColorsFor(type)
    Surface(
        modifier = modifier
            .size(78.dp)
            .semantics { contentDescription = contentDescriptionText },
        shape = RoundedCornerShape(16.dp),
        color = colors.bg,
        border = BorderStroke(1.dp, colors.border)
    ) {
        Box(modifier = Modifier.padding(6.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val sx = size.width / 100f
                val sy = size.height / 100f
                val sw = minOf(sx, sy)
                fun pt(x: Float, y: Float) = Offset(x * sx, y * sy)
                fun sz(w: Float, h: Float) = Size(w * sx, h * sy)

                when (type) {
                    DiseaseDiagramType.ESOPHAGEAL_ATRESIA -> {
                        val upper = Path().apply {
                            moveTo(50 * sx, 10 * sy)
                            lineTo(50 * sx, 42 * sy)
                            cubicTo(50 * sx, 50 * sy, 40 * sx, 50 * sy, 40 * sx, 42 * sy)
                        }
                        drawPath(upper, Rose600, style = Stroke(5.5f * sw, cap = StrokeCap.Round))
                        drawLine(SkyCare600, pt(50f, 90f), pt(50f, 62f), strokeWidth = 5.5f * sw, cap = StrokeCap.Round)
                        drawCircle(Rose600, radius = 4.5f * sw, center = pt(50f, 44f))
                    }
                    DiseaseDiagramType.TEF -> {
                        drawLine(SkyCare600, pt(38f, 12f), pt(38f, 88f), strokeWidth = 6f * sw, cap = StrokeCap.Round)
                        drawLine(Rose600, pt(62f, 12f), pt(62f, 88f), strokeWidth = 6f * sw, cap = StrokeCap.Round)
                        drawLine(Amber500, pt(38f, 52f), pt(62f, 52f), strokeWidth = 5f * sw)
                    }
                    DiseaseDiagramType.CDH -> {
                        drawOval(Color.White, pt(16f, 12f), sz(68f, 76f))
                        drawOval(Medical700, pt(16f, 12f), sz(68f, 76f), style = Stroke(3f * sw))
                        val dash = Path().apply {
                            moveTo(18 * sx, 55 * sy)
                            quadraticTo(50 * sx, 45 * sy, 82 * sx, 55 * sy)
                        }
                        drawPath(
                            dash,
                            Medical700,
                            style = Stroke(3f * sw, pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f * sw, 3f * sw)))
                        )
                        drawCircle(Rose600.copy(alpha = 0.65f), 9f * sw, pt(62f, 44f))
                        drawCircle(Rose600.copy(alpha = 0.55f), 7f * sw, pt(52f, 52f))
                    }
                    DiseaseDiagramType.INGUINAL_HERNIA -> {
                        val body = Path().apply {
                            moveTo(30 * sx, 20 * sy)
                            lineTo(70 * sx, 20 * sy)
                            lineTo(70 * sx, 65 * sy)
                            lineTo(58 * sx, 88 * sy)
                            lineTo(50 * sx, 68 * sy)
                            lineTo(42 * sx, 88 * sy)
                            lineTo(30 * sx, 65 * sy)
                            close()
                        }
                        drawPath(body, Color.White)
                        drawPath(body, Medical700, style = Stroke(3f * sw))
                        drawCircle(Amber500.copy(alpha = 0.88f), 7.5f * sw, pt(62f, 68f))
                    }
                    DiseaseDiagramType.GASTROSCHISIS -> {
                        drawOval(Color.White, pt(20f, 18f), sz(60f, 64f))
                        drawOval(Medical700, pt(20f, 18f), sz(60f, 64f), style = Stroke(3f * sw))
                        val loop = Path().apply {
                            moveTo(44 * sx, 45 * sy)
                            cubicTo(32 * sx, 32 * sy, 26 * sx, 60 * sy, 44 * sx, 65 * sy)
                            cubicTo(58 * sx, 70 * sy, 70 * sx, 55 * sy, 56 * sx, 42 * sy)
                        }
                        drawPath(loop, Rose600, style = Stroke(5.5f * sw, cap = StrokeCap.Round))
                    }
                    DiseaseDiagramType.OMPHALOCELE -> {
                        drawOval(Color.White, pt(20f, 18f), sz(60f, 64f))
                        drawOval(Medical700, pt(20f, 18f), sz(60f, 64f), style = Stroke(3f * sw))
                        drawCircle(SkyCare600.copy(alpha = 0.22f), 16f * sw, pt(50f, 50f))
                        drawCircle(SkyCare600, 16f * sw, pt(50f, 50f), style = Stroke(3f * sw))
                    }
                    DiseaseDiagramType.PYLORIC_STENOSIS -> {
                        val stomach = Path().apply {
                            moveTo(30 * sx, 20 * sy)
                            cubicTo(20 * sx, 40 * sy, 28 * sx, 65 * sy, 55 * sx, 65 * sy)
                        }
                        drawPath(stomach, SkyCare600, style = Stroke(9f * sw, cap = StrokeCap.Round))
                        drawRoundRect(
                            Rose600.copy(alpha = 0.8f),
                            pt(52f, 55f),
                            sz(18f, 18f),
                            CornerRadius(5f * sw, 5f * sw)
                        )
                    }
                    DiseaseDiagramType.INTUSSUSCEPTION -> {
                        drawRoundRect(SkyCare600.copy(alpha = 0.3f), pt(16f, 38f), sz(38f, 24f), CornerRadius(6f * sw))
                        drawRoundRect(SkyCare600, pt(16f, 38f), sz(38f, 24f), CornerRadius(6f * sw), style = Stroke(2.5f * sw))
                        drawRoundRect(Rose600.copy(alpha = 0.55f), pt(44f, 42f), sz(40f, 16f), CornerRadius(5f * sw))
                        drawRoundRect(Rose600, pt(44f, 42f), sz(40f, 16f), CornerRadius(5f * sw), style = Stroke(2.5f * sw))
                    }
                    DiseaseDiagramType.IMPERFORATE_ANUS -> {
                        val p = Path().apply {
                            moveTo(30 * sx, 22 * sy)
                            quadraticTo(50 * sx, 14 * sy, 70 * sx, 22 * sy)
                            lineTo(70 * sx, 72 * sy)
                            quadraticTo(50 * sx, 86 * sy, 30 * sx, 72 * sy)
                            close()
                        }
                        drawPath(p, Color.White)
                        drawPath(p, Medical700, style = Stroke(3f * sw))
                        drawLine(Rose600, pt(40f, 74f), pt(60f, 74f), strokeWidth = 4.5f * sw, cap = StrokeCap.Round)
                    }
                    DiseaseDiagramType.HIRSCHSPRUNG -> {
                        val colon = Path().apply {
                            moveTo(30 * sx, 72 * sy)
                            lineTo(30 * sx, 32 * sy)
                            quadraticTo(50 * sx, 18 * sy, 70 * sx, 32 * sy)
                            lineTo(70 * sx, 52 * sy)
                        }
                        drawPath(colon, Medical700, style = Stroke(9.5f * sw, cap = StrokeCap.Round))
                        val narrow = Path().apply {
                            moveTo(70 * sx, 52 * sy)
                            lineTo(70 * sx, 82 * sy)
                        }
                        drawPath(
                            narrow,
                            Rose600,
                            style = Stroke(4f * sw, pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f * sw, 3f * sw)))
                        )
                    }
                    DiseaseDiagramType.MENINGOMYELOCELE -> {
                        drawRoundRect(Color.White, pt(34f, 16f), sz(32f, 68f), CornerRadius(8f * sw))
                        drawRoundRect(Medical700, pt(34f, 16f), sz(32f, 68f), CornerRadius(8f * sw), style = Stroke(3f * sw))
                        drawCircle(Rose600.copy(alpha = 0.72f), 12f * sw, pt(50f, 58f))
                    }
                    DiseaseDiagramType.SURGICAL_NEC -> {
                        val bowel = Path().apply {
                            moveTo(25 * sx, 50 * sy)
                            quadraticTo(40 * sx, 25 * sy, 50 * sx, 50 * sy)
                            quadraticTo(60 * sx, 75 * sy, 75 * sx, 50 * sy)
                        }
                        drawPath(bowel, Rose600, style = Stroke(7f * sw, cap = StrokeCap.Round))
                        drawCircle(Medical700, 6f * sw, pt(50f, 50f))
                    }
                    DiseaseDiagramType.MALROTATION -> {
                        val twist = Path().apply {
                            moveTo(30 * sx, 30 * sy)
                            cubicTo(70 * sx, 30 * sy, 30 * sx, 70 * sy, 70 * sx, 70 * sy)
                        }
                        drawPath(twist, Rose600, style = Stroke(6f * sw, cap = StrokeCap.Round))
                        drawCircle(SkyCare600.copy(alpha = 0.45f), 8f * sw, pt(50f, 50f))
                    }
                    DiseaseDiagramType.DUODENAL_ATRESIA -> {
                        drawCircle(SkyCare600.copy(alpha = 0.25f), 18f * sw, pt(35f, 50f))
                        drawCircle(SkyCare600, 18f * sw, pt(35f, 50f), style = Stroke(3f * sw))
                        drawCircle(Rose600.copy(alpha = 0.25f), 12f * sw, pt(66f, 50f))
                        drawCircle(Rose600, 12f * sw, pt(66f, 50f), style = Stroke(3f * sw))
                    }
                    DiseaseDiagramType.JEJUNOILEAL_ATRESIA -> {
                        val p1 = Path().apply {
                            moveTo(22 * sx, 36 * sy)
                            quadraticTo(42 * sx, 26 * sy, 52 * sx, 44 * sy)
                        }
                        val p2 = Path().apply {
                            moveTo(58 * sx, 62 * sy)
                            quadraticTo(72 * sx, 78 * sy, 84 * sx, 64 * sy)
                        }
                        drawPath(p1, SkyCare600, style = Stroke(6f * sw, cap = StrokeCap.Round))
                        drawPath(p2, Rose600, style = Stroke(6f * sw, cap = StrokeCap.Round))
                    }
                    DiseaseDiagramType.BILIARY_ATRESIA -> {
                        val liver = Path().apply {
                            moveTo(25 * sx, 35 * sy)
                            quadraticTo(50 * sx, 20 * sy, 75 * sx, 35 * sy)
                            quadraticTo(70 * sx, 72 * sy, 50 * sx, 75 * sy)
                            quadraticTo(25 * sx, 70 * sy, 25 * sx, 35 * sy)
                            close()
                        }
                        drawPath(liver, Amber500.copy(alpha = 0.35f))
                        drawPath(liver, Amber600, style = Stroke(3f * sw))
                        drawLine(Rose600, pt(50f, 62f), pt(50f, 85 * sy / sy), strokeWidth = 4f * sw)
                    }
                    DiseaseDiagramType.TESTIS_TORSION -> {
                        drawLine(Medical700, pt(50f, 18f), pt(50f, 48f), strokeWidth = 5f * sw, cap = StrokeCap.Round)
                        drawOval(Rose600.copy(alpha = 0.25f), pt(32f, 42f), sz(36f, 44f))
                        drawOval(Rose600, pt(32f, 42f), sz(36f, 44f), style = Stroke(3f * sw))
                        val line = Path().apply {
                            moveTo(40 * sx, 58 * sy)
                            quadraticTo(50 * sx, 72 * sy, 60 * sx, 58 * sy)
                        }
                        drawPath(line, Rose600, style = Stroke(3f * sw))
                    }
                    DiseaseDiagramType.CHOANAL_ATRESIA -> {
                        val nose = Path().apply {
                            moveTo(25 * sx, 65 * sy)
                            lineTo(45 * sx, 25 * sy)
                            lineTo(75 * sx, 65 * sy)
                            close()
                        }
                        drawPath(nose, Color.White)
                        drawPath(nose, SkyCare600, style = Stroke(3f * sw))
                        drawLine(Rose600, pt(35f, 52f), pt(65f, 52f), strokeWidth = 5f * sw)
                    }
                    DiseaseDiagramType.CYSTIC_HYGROMA -> {
                        drawRoundRect(Color.White, pt(38f, 18f), sz(24f, 28f), CornerRadius(8f * sw))
                        drawRoundRect(Medical700, pt(38f, 18f), sz(24f, 28f), CornerRadius(8f * sw), style = Stroke(3f * sw))
                        drawCircle(Indigo600.copy(alpha = 0.3f), 14f * sw, pt(62f, 54f))
                        drawCircle(Indigo600, 14f * sw, pt(62f, 54f), style = Stroke(2.5f * sw))
                        drawCircle(SkyCare600.copy(alpha = 0.25f), 12f * sw, pt(48f, 66f))
                        drawCircle(SkyCare600, 12f * sw, pt(48f, 66f), style = Stroke(2.5f * sw))
                    }
                    DiseaseDiagramType.SCT -> {
                        val pelvis = Path().apply {
                            moveTo(30 * sx, 22 * sy)
                            lineTo(70 * sx, 22 * sy)
                            lineTo(65 * sx, 56 * sy)
                            lineTo(35 * sx, 56 * sy)
                            close()
                        }
                        drawPath(pelvis, Color.White)
                        drawPath(pelvis, Medical700, style = Stroke(3f * sw))
                        drawCircle(Amber500.copy(alpha = 0.38f), 18f * sw, pt(50f, 72f))
                        drawCircle(Amber600, 18f * sw, pt(50f, 72f), style = Stroke(3f * sw))
                    }
                    DiseaseDiagramType.BLADDER_EXSTROPHY -> {
                        drawOval(Color.White, pt(22f, 20f), sz(56f, 64f))
                        drawOval(Medical700, pt(22f, 20f), sz(56f, 64f), style = Stroke(3f * sw))
                        drawOval(Rose600.copy(alpha = 0.45f), pt(35f, 37f), sz(30f, 36f))
                        drawOval(Rose600, pt(35f, 37f), sz(30f, 36f), style = Stroke(2.5f * sw))
                    }
                    DiseaseDiagramType.MEGACOLON -> {
                        val p = Path().apply {
                            moveTo(26 * sx, 36 * sy)
                            quadraticTo(50 * sx, 18 * sy, 74 * sx, 36 * sy)
                            quadraticTo(78 * sx, 66 * sy, 50 * sx, 76 * sy)
                            quadraticTo(22 * sx, 66 * sy, 26 * sx, 36 * sy)
                            close()
                        }
                        drawPath(p, Medical600.copy(alpha = 0.25f))
                        drawPath(p, Medical700, style = Stroke(4f * sw))
                    }
                    DiseaseDiagramType.CLOACAL_ANOMALY -> {
                        drawCircle(Color.White, 28f * sw, pt(50f, 50f))
                        drawCircle(Pink600, 28f * sw, pt(50f, 50f), style = Stroke(3f * sw))
                        drawCircle(Pink100, 10f * sw, pt(50f, 50f))
                        drawCircle(Pink600, 10f * sw, pt(50f, 50f), style = Stroke(2.5f * sw))
                    }
                    DiseaseDiagramType.CHOLEDOCHAL_CLE -> {
                        drawCircle(SkyCare600.copy(alpha = 0.24f), 16f * sw, pt(38f, 50f))
                        drawCircle(SkyCare600, 16f * sw, pt(38f, 50f), style = Stroke(3f * sw))
                        drawCircle(Amber500.copy(alpha = 0.32f), 14f * sw, pt(66f, 50f))
                        drawCircle(Amber600, 14f * sw, pt(66f, 50f), style = Stroke(3f * sw))
                    }
                }
            }
        }
    }
}
