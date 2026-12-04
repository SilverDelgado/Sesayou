package defpackage;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ye0 extends wi2 {
    public final CharSequence s;
    public final TextPaint t;

    public ye0(CharSequence charSequence, TextPaint textPaint) {
        this.s = charSequence;
        this.t = textPaint;
    }

    @Override // defpackage.wi2
    public final int C(int i) {
        CharSequence charSequence = this.s;
        return this.t.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // defpackage.wi2
    public final int x(int i) {
        CharSequence charSequence = this.s;
        return this.t.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }
}
