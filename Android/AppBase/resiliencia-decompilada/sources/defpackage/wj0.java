package defpackage;

import android.content.Context;
import android.view.GestureDetector;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wj0 {
    public final v4 a;
    public int b = 0;
    public boolean c;
    public final GestureDetector d;

    public wj0(Context context, v4 v4Var) {
        this.a = v4Var;
        this.d = new GestureDetector(context, new vj0(this));
    }
}
