package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fd {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fd c;
    public jn1 a;

    public static synchronized fd a() {
        try {
            if (c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            fd fdVar = new fd();
            c = fdVar;
            fdVar.a = jn1.c();
            jn1 jn1Var = c.a;
            ed edVar = new ed();
            synchronized (jn1Var) {
                jn1Var.e = edVar;
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}
