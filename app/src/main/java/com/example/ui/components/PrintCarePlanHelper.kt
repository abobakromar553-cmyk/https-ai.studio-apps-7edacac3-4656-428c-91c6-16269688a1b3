package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.print.PrintAttributes
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextDirectionHeuristics
import android.text.TextPaint
import android.text.TextUtils
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.NursingCarePlan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CarePlanActionsHelper {
    private const val A4_WIDTH_PT = 595
    private const val A4_HEIGHT_PT = 842
    private const val MARGIN_PT = 36f
    private const val BOTTOM_FOOTER_RESERVE_PT = 44f

    fun suggestedPdfFileName(plan: NursingCarePlan): String {
        val safeEng = plan.enTitle
            .replace(Regex("[^A-Za-z0-9]+"), "_")
            .trim('_')
            .take(40)
            .ifBlank { "Plan_${plan.id}" }
        val dateStamp = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
        return "AlMajd_NCP_${safeEng}_$dateStamp.pdf"
    }

    fun openPdfUri(context: Context, uri: Uri, onError: () -> Unit) {
        try {
            val viewIntent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(viewIntent, "فتح ملف PDF"))
        } catch (_: Exception) {
            onError()
        }
    }

    suspend fun exportCarePlanToPdf(
        context: Context,
        outputUri: Uri,
        plan: NursingCarePlan,
        patientName: String,
        patientBed: String,
        patientNotes: String
    ): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val cairoBase = ResourcesCompat.getFont(context, R.font.cairo) ?: Typeface.SANS_SERIF
            val cairoBold = Typeface.create(cairoBase, Typeface.BOLD)
            val cairoNormal = Typeface.create(cairoBase, Typeface.NORMAL)

            val contentWidth = A4_WIDTH_PT - (MARGIN_PT * 2f)
            val cardPaddingX = 14f
            val cardPaddingY = 12f
            val innerTextWidth = (contentWidth - cardPaddingX * 2f).toInt()
            val usableBottomY = A4_HEIGHT_PT - BOTTOM_FOOTER_RESERVE_PT

            val headerBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#0F766E") }
            val metaBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#F1F5F9") }
            val metaBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#CBD5E1")
                style = Paint.Style.STROKE
                strokeWidth = 1f
            }
            val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#E2E8F0")
                strokeWidth = 0.9f
            }

            val specPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = cairoBold
                textSize = 10.5f
                color = Color.parseColor("#CCFBF1")
            }
            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = cairoBold
                textSize = 15.5f
                color = Color.WHITE
            }
            val metaPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = cairoNormal
                textSize = 10.5f
                color = Color.parseColor("#1E293B")
            }
            val footerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = cairoBold
                textSize = 9.5f
                color = Color.parseColor("#0F766E")
            }
            val pageNumPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = cairoNormal
                textSize = 9f
                color = Color.parseColor("#64748B")
            }

            fun makeLayout(
                text: String,
                paint: TextPaint,
                width: Int,
                isLtr: Boolean = false,
                alignment: Layout.Alignment = Layout.Alignment.ALIGN_NORMAL
            ): StaticLayout {
                val dir = if (isLtr) TextDirectionHeuristics.LTR else TextDirectionHeuristics.RTL
                return StaticLayout.Builder.obtain(text, 0, text.length, paint, width.coerceAtLeast(10))
                    .setAlignment(alignment)
                    .setTextDirection(dir)
                    .setLineSpacing(2.5f, 1.18f)
                    .setIncludePad(true)
                    .build()
            }

            val document = PdfDocument()
            var pageIndex = 1
            var page = document.startPage(
                PdfDocument.PageInfo.Builder(A4_WIDTH_PT, A4_HEIGHT_PT, pageIndex).create()
            )
            var canvas: Canvas = page.canvas
            var y = MARGIN_PT

            fun drawFooter(targetCanvas: Canvas, currentPageNum: Int) {
                val lineY = A4_HEIGHT_PT - 34f
                targetCanvas.drawLine(MARGIN_PT, lineY, A4_WIDTH_PT - MARGIN_PT, lineY, dividerPaint)

                val footerText = "تمريض المجد • BakrOmar"
                val footerLayout = makeLayout(
                    text = footerText,
                    paint = footerPaint,
                    width = contentWidth.toInt(),
                    alignment = Layout.Alignment.ALIGN_CENTER
                )
                targetCanvas.save()
                targetCanvas.translate(MARGIN_PT, lineY + 6f)
                footerLayout.draw(targetCanvas)
                targetCanvas.restore()

                val pageLabel = "$currentPageNum"
                targetCanvas.drawText(pageLabel, MARGIN_PT, lineY + 19f, pageNumPaint)

                val dateLabel = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                val dateWidth = pageNumPaint.measureText(dateLabel)
                targetCanvas.drawText(
                    dateLabel,
                    A4_WIDTH_PT - MARGIN_PT - dateWidth,
                    lineY + 19f,
                    pageNumPaint
                )
            }

            fun startNewPage() {
                drawFooter(canvas, pageIndex)
                document.finishPage(page)
                pageIndex += 1
                page = document.startPage(
                    PdfDocument.PageInfo.Builder(A4_WIDTH_PT, A4_HEIGHT_PT, pageIndex).create()
                )
                canvas = page.canvas
                y = MARGIN_PT
            }

            // 1. Header Banner
            val specLayout = makeLayout(plan.specialty, specPaint, innerTextWidth)
            val fullTitle = "${plan.arTitle} (${plan.enTitle})"
            val titleLayout = makeLayout(fullTitle, titlePaint, innerTextWidth)
            val headerHeight = cardPaddingY + specLayout.height + 4f + titleLayout.height + cardPaddingY
            val headerRect = RectF(MARGIN_PT, y, A4_WIDTH_PT - MARGIN_PT, y + headerHeight)
            canvas.drawRoundRect(headerRect, 12f, 12f, headerBgPaint)

            canvas.save()
            canvas.translate(MARGIN_PT + cardPaddingX, y + cardPaddingY)
            specLayout.draw(canvas)
            canvas.translate(0f, specLayout.height + 4f)
            titleLayout.draw(canvas)
            canvas.restore()

            y += headerHeight + 12f

            // 2. Patient Metadata Box
            val metaText = buildString {
                append("المريض: ${patientName.ifBlank { "---" }}")
                append("   |   ")
                append("العمر / رقم السرير: ${patientBed.ifBlank { "---" }}")
                if (patientNotes.isNotBlank()) {
                    append("\nملاحظات إضافية: $patientNotes")
                } else {
                    append("\nملاحظات إضافية: ---")
                }
            }
            val metaLayout = makeLayout(metaText, metaPaint, innerTextWidth)
            val metaHeight = metaLayout.height + 16f
            val metaRect = RectF(MARGIN_PT, y, A4_WIDTH_PT - MARGIN_PT, y + metaHeight)
            canvas.drawRoundRect(metaRect, 10f, 10f, metaBgPaint)
            canvas.drawRoundRect(metaRect, 10f, 10f, metaBorderPaint)

            canvas.save()
            canvas.translate(MARGIN_PT + cardPaddingX, y + 8f)
            metaLayout.draw(canvas)
            canvas.restore()

            y += metaHeight + 14f

            // 3. Section Cards
            data class PdfSection(
                val heading: String,
                val body: String,
                val bgHex: String,
                val borderHex: String,
                val headingHex: String,
                val isLtrBody: Boolean = false
            )

            val sections = listOf(
                PdfSection(
                    heading = "التشخيص التمريضي (NANDA Diagnosis)",
                    body = plan.nandaStatement,
                    bgHex = "#F8FAFC",
                    borderHex = "#CBD5E1",
                    headingHex = "#0F766E",
                    isLtrBody = true
                ),
                PdfSection(
                    heading = "1. التقييم (Assessment)",
                    body = plan.assessment,
                    bgHex = "#F0F9FF",
                    borderHex = "#BAE6FD",
                    headingHex = "#075985"
                ),
                PdfSection(
                    heading = "2. الأهداف المتوقعة (Expected Outcomes / Goals)",
                    body = plan.goals,
                    bgHex = "#EEF2FF",
                    borderHex = "#C7D2FE",
                    headingHex = "#3730A3"
                ),
                PdfSection(
                    heading = "3. التدخلات التمريضية (Nursing Interventions)",
                    body = plan.interventions,
                    bgHex = "#F0FDFA",
                    borderHex = "#99F6E4",
                    headingHex = "#115E59"
                ),
                PdfSection(
                    heading = "4. التقييم النهائي (Evaluation)",
                    body = plan.evaluation,
                    bgHex = "#ECFDF5",
                    borderHex = "#A7F3D0",
                    headingHex = "#065F46"
                )
            )

            for (section in sections) {
                val headingPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                    typeface = cairoBold
                    textSize = 11.5f
                    color = Color.parseColor(section.headingHex)
                }
                val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                    typeface = if (section.isLtrBody) cairoBold else cairoNormal
                    textSize = 10.5f
                    color = Color.parseColor("#1E293B")
                }
                val cardBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor(section.bgHex)
                }
                val cardBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor(section.borderHex)
                    style = Paint.Style.STROKE
                    strokeWidth = 1f
                }

                val headingLayout = makeLayout(section.heading, headingPaint, innerTextWidth)
                val bodyLayout = makeLayout(
                    text = section.body,
                    paint = bodyPaint,
                    width = innerTextWidth,
                    isLtr = section.isLtrBody,
                    alignment = if (section.isLtrBody) Layout.Alignment.ALIGN_OPPOSITE else Layout.Alignment.ALIGN_NORMAL
                )
                val cardHeight = cardPaddingY + headingLayout.height + 6f + bodyLayout.height + cardPaddingY

                if (y + cardHeight > usableBottomY && y > MARGIN_PT) {
                    startNewPage()
                }

                val rect = RectF(MARGIN_PT, y, A4_WIDTH_PT - MARGIN_PT, y + cardHeight)
                canvas.drawRoundRect(rect, 10f, 10f, cardBgPaint)
                canvas.drawRoundRect(rect, 10f, 10f, cardBorderPaint)

                canvas.save()
                canvas.translate(MARGIN_PT + cardPaddingX, y + cardPaddingY)
                headingLayout.draw(canvas)
                canvas.translate(0f, headingLayout.height + 6f)
                bodyLayout.draw(canvas)
                canvas.restore()

                y += cardHeight + 11f
            }

            drawFooter(canvas, pageIndex)
            document.finishPage(page)

            try {
                val stream = context.contentResolver.openOutputStream(outputUri)
                    ?: throw IOException("Unable to open output stream for PDF URI")
                stream.use { out ->
                    document.writeTo(out)
                }
            } finally {
                document.close()
            }
        }
    }

    fun shareCarePlan(context: Context, text: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            type = "text/plain"
        }
        val chooser = Intent.createChooser(sendIntent, "مشاركة الخطة التمريضية")
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(chooser)
    }

    fun printCarePlan(
        context: Context,
        plan: NursingCarePlan,
        patientName: String,
        patientBed: String,
        patientNotes: String,
        onError: () -> Unit
    ) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
        if (printManager == null) {
            onError()
            return
        }

        val esc: (String) -> String = { TextUtils.htmlEncode(it).replace("\n", "<br/>") }
        val html = """
            <!DOCTYPE html>
            <html lang="ar" dir="rtl">
            <head>
              <meta charset="utf-8"/>
              <style>
                body { font-family: sans-serif; color: #1e293b; padding: 20px; line-height: 1.65; }
                .header { background: #0f766e; color: #ffffff; padding: 14px 18px; border-radius: 10px; }
                .header small { opacity: 0.85; font-size: 12px; display: block; }
                .header h2 { margin: 4px 0 0 0; font-size: 18px; }
                .meta { display: flex; gap: 16px; background: #f1f5f9; padding: 10px 14px; border-radius: 8px; margin: 14px 0; font-size: 13px; }
                .box { border: 1px solid #cbd5e1; border-radius: 10px; padding: 12px 14px; margin-bottom: 12px; }
                .box h4 { margin: 0 0 6px 0; color: #0f766e; font-size: 13px; }
                .ltr { direction: ltr; text-align: right; font-weight: bold; }
                .footer { text-align: center; margin-top: 20px; font-size: 12px; color: #0f766e; font-weight: bold; }
              </style>
            </head>
            <body>
              <div class="header">
                <small>${esc(plan.specialty)}</small>
                <h2>${esc(plan.arTitle)} (${esc(plan.enTitle)})</h2>
              </div>
              <div class="meta">
                <div><strong>المريض:</strong> ${esc(patientName.ifBlank { "---" })}</div>
                <div><strong>العمر / السرير:</strong> ${esc(patientBed.ifBlank { "---" })}</div>
                <div><strong>ملاحظات:</strong> ${esc(patientNotes.ifBlank { "---" })}</div>
              </div>
              <div class="box">
                <h4>التشخيص التمريضي (NANDA Diagnosis)</h4>
                <div class="ltr">${esc(plan.nandaStatement)}</div>
              </div>
              <div class="box">
                <h4>1. التقييم (Assessment)</h4>
                <div>${esc(plan.assessment)}</div>
              </div>
              <div class="box">
                <h4>2. الأهداف المتوقعة (Expected Outcomes / Goals)</h4>
                <div>${esc(plan.goals)}</div>
              </div>
              <div class="box">
                <h4>3. التدخلات التمريضية (Nursing Interventions)</h4>
                <div>${esc(plan.interventions)}</div>
              </div>
              <div class="box">
                <h4>4. التقييم النهائي (Evaluation)</h4>
                <div>${esc(plan.evaluation)}</div>
              </div>
              <div class="footer">تمريض المجد • BakrOmar</div>
            </body>
            </html>
        """.trimIndent()

        try {
            val webView = WebView(context)
            webView.webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean = false
                override fun onPageFinished(view: WebView, url: String) {
                    val jobName = "AlMajd_NCP_${plan.id}"
                    val adapter = view.createPrintDocumentAdapter(jobName)
                    printManager.print(
                        jobName,
                        adapter,
                        PrintAttributes.Builder().build()
                    )
                }
            }
            webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
        } catch (_: Exception) {
            onError()
        }
    }
}
