package defpackage;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements eo {
    public final j4 a;

    public i4(j4 j4Var) {
        this.a = j4Var;
    }

    public final void a(co coVar) {
        j4 j4Var = this.a;
        if (coVar != null) {
            j4Var.a().setPrimaryClip(coVar.a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            j4Var.a().clearPrimaryClip();
        } else {
            j4Var.a().setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
