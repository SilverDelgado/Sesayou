package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fw1 extends CharacterStyle implements UpdateAppearance {
    public final bk f;
    public final float g;
    public final jd1 h = u71.m(new hx1(9205357640488583168L));
    public final h00 i = jy1.b(new ht1(this, 3));

    public fw1(bk bkVar, float f) {
        this.f = bkVar;
        this.g = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        p5.W(textPaint, this.g);
        textPaint.setShader((Shader) this.i.getValue());
    }
}
