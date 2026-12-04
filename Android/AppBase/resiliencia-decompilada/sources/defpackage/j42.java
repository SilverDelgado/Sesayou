package defpackage;

import android.R;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public enum j42 {
    /* JADX INFO: Fake field, exist only in values array */
    Cut(yi.N, R.string.cut, R.attr.actionModeCutDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Copy(yi.O, R.string.copy, R.attr.actionModeCopyDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Paste(yi.P, R.string.paste, R.attr.actionModePasteDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    SelectAll(yi.Q, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(yi.R, Build.VERSION.SDK_INT <= 26 ? es.uma.seguridad.appbase.R.string.androidx_compose_foundation_autofill : R.string.autofill, 0);

    public final Object f;
    public final int g;
    public final int h;

    j42(Object obj, int i, int i2) {
        this.f = obj;
        this.g = i;
        this.h = i2;
    }
}
