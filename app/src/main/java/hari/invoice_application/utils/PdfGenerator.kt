package hari.invoice_application.utils

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    fun createInvoicePdf(
        context: Context,
        invoiceId: String,
        customerName: String,
        items: List<Pair<String, Double>>,
        totalAmount: Double
    ): File {

        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)

        val canvas = page.canvas
        val paint = Paint()
        paint.textSize = 18f

        // Title
        canvas.drawText("Invoice #$invoiceId", 40f, 50f, paint)
        canvas.drawText("Customer: $customerName", 40f, 90f, paint)

        var y = 140f
        paint.textSize = 16f

        items.forEach {
            canvas.drawText("${it.first}  -  $${it.second}", 40f, y, paint)
            y += 30
        }

        paint.textSize = 18f
        canvas.drawText("Total: $$totalAmount", 40f, y + 20, paint)

        pdfDocument.finishPage(page)

        // Save to Downloads folder
        val directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val file = File(directory, "Invoice_$invoiceId.pdf")

        pdfDocument.writeTo(FileOutputStream(file))
        pdfDocument.close()

        return file
    }
}
