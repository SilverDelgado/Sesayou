package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sf1 extends ReplacementSpan {
    public Paint.FontMetricsInt f;
    public boolean g;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        sm.L("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.g) {
            return 0;
        }
        lk0.b("PlaceholderSpan is not laid out yet.");
        return 0;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.g = true;
        paint.getTextSize();
        this.f = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            lk0.a("Invalid fontMetrics: line height can not be negative.");
        }
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
