package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l50 implements j50 {
    public final /* synthetic */ byte f;
    public final String g;

    public /* synthetic */ l50(String str, byte b) {
        this.f = b;
        this.g = str;
    }

    @Override // defpackage.j50
    public boolean j(CharSequence charSequence, int i, int i2, eb2 eb2Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.g)) {
            return true;
        }
        eb2Var.c = (eb2Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f) {
            case 1:
                return "<" + this.g + '>';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.j50
    public Object a() {
        return this;
    }
}
