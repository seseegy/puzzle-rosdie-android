package id.rosdie.puzzle.ui.game

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import id.rosdie.puzzle.domain.model.ShareCard
import id.rosdie.puzzle.domain.model.TileTheme
import id.rosdie.puzzle.domain.model.TileThemes
import java.io.File
import java.io.FileOutputStream

/** Menggambar kartu bagikan 1080x1080 (papan + statistik) ke berkas PNG di cache. */
object ShareCardRenderer {

    fun render(
        context: Context,
        tiles: List<Int>,
        size: Int,
        tileTheme: TileTheme,
        image: Bitmap?,
        title: String,
        subtitle: String,
        statLines: List<String>,
        footer: String,
    ): File {
        val bitmap = Bitmap.createBitmap(ShareCard.CANVAS, ShareCard.CANVAS, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val bgPaint = Paint().apply {
            shader = LinearGradient(
                0f, 0f, 0f, ShareCard.CANVAS.toFloat(),
                0xFF0F172A.toInt(), 0xFF1E3A8A.toInt(), Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRect(0f, 0f, ShareCard.CANVAS.toFloat(), ShareCard.CANVAS.toFloat(), bgPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFFFFFF.toInt()
            textSize = 72f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(title, ShareCard.CANVAS / 2f, 105f, titlePaint)

        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFBFDBFE.toInt()
            textSize = 40f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(subtitle, ShareCard.CANVAS / 2f, 160f, subPaint)

        val board = ShareCard.boardRect()
        val boardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0x33FFFFFF }
        canvas.drawRoundRect(
            RectF(board.left - 12f, board.top - 12f, board.right + 12f, board.bottom + 12f),
            28f, 28f, boardPaint,
        )

        val tilePaint = Paint(Paint.ANTI_ALIAS_FLAG)
        val numberPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val bitmapPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        for (index in tiles.indices) {
            val value = tiles[index]
            val rect = ShareCard.tileRect(index, size)
            val dst = RectF(rect.left.toFloat(), rect.top.toFloat(), rect.right.toFloat(), rect.bottom.toFloat())
            if (value == 0) {
                tilePaint.color = 0x22FFFFFF
                canvas.drawRoundRect(dst, 16f, 16f, tilePaint)
                continue
            }
            if (image != null) {
                val srcCellW = image.width / size
                val srcCellH = image.height / size
                val srcCol = (value - 1) % size
                val srcRow = (value - 1) / size
                val src = Rect(srcCol * srcCellW, srcRow * srcCellH, (srcCol + 1) * srcCellW, (srcRow + 1) * srcCellH)
                canvas.drawBitmap(image, src, dst, bitmapPaint)
            } else {
                tilePaint.color = TileThemes.tileArgbForTile(tileTheme, dark = true, tileValue = value).toInt()
                canvas.drawRoundRect(dst, 16f, 16f, tilePaint)
                numberPaint.color = TileThemes.textArgbForTile(tileTheme, dark = true, tileValue = value).toInt()
                numberPaint.textSize = rect.width * 0.45f
                val baseline = rect.top + rect.height / 2f - (numberPaint.descent() + numberPaint.ascent()) / 2f
                canvas.drawText(value.toString(), rect.left + rect.width / 2f, baseline, numberPaint)
            }
        }

        val statPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFFFFFF.toInt()
            textSize = 44f
            textAlign = Paint.Align.CENTER
        }
        var y = board.bottom + 90f
        for (line in statLines) {
            canvas.drawText(line, ShareCard.CANVAS / 2f, y, statPaint)
            y += 58f
        }

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFF93C5FD.toInt()
            textSize = 32f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(footer, ShareCard.CANVAS / 2f, ShareCard.CANVAS - 36f, footerPaint)

        val dir = File(context.cacheDir, "shared").apply { mkdirs() }
        val file = File(dir, "share_card.png")
        FileOutputStream(file).use { out -> bitmap.compress(Bitmap.CompressFormat.PNG, 100, out) }
        bitmap.recycle()
        return file
    }
}
