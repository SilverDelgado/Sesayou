package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y30 extends CharacterStyle implements UpdateAppearance {
    public final x30 f;

    public y30(x30 x30Var) {
        this.f = x30Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            n70 n70Var = n70.a;
            x30 x30Var = this.f;
            if (sm.d(x30Var, n70Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(x30Var instanceof x02)) {
                dk.n();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            x02 x02Var = (x02) x30Var;
            textPaint.setStrokeWidth(x02Var.a);
            textPaint.setStrokeMiter(x02Var.b);
            int i = x02Var.d;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = x02Var.c;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            textPaint.setPathEffect(null);
        }
    }
}
