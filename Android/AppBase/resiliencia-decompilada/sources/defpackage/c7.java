package defpackage;

import android.content.Context;
import android.os.Build;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c7 implements af0 {
    public static boolean f = true;
    public final b5 a;
    public final Object b = new Object();
    public df2 c;
    public boolean d;
    public final a7 e;

    public c7(b5 b5Var) {
        this.a = b5Var;
        a7 a7Var = new a7();
        this.e = a7Var;
        if (b5Var.isAttachedToWindow()) {
            Context context = b5Var.getContext();
            if (!this.d) {
                context.getApplicationContext().registerComponentCallbacks(a7Var);
                this.d = true;
            }
        }
        b5Var.addOnAttachStateChangeListener(new b7(this, (byte) 0));
    }

    @Override // defpackage.af0
    public final void a(bf0 bf0Var) {
        synchronized (this.b) {
            if (!bf0Var.s) {
                bf0Var.s = true;
                bf0Var.b();
            }
        }
    }

    @Override // defpackage.af0
    public final bf0 b() {
        df0 kf0Var;
        df0 if0Var;
        bf0 bf0Var;
        synchronized (this.b) {
            try {
                b5 b5Var = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    b5Var.getUniqueDrawingId();
                }
                if (i >= 29) {
                    if0Var = new if0();
                } else {
                    if (f) {
                        try {
                            kf0Var = new gf0(this.a, new im(), new hm());
                        } catch (Throwable unused) {
                            f = false;
                            kf0Var = new kf0(c(this.a));
                        }
                    } else {
                        kf0Var = new kf0(c(this.a));
                    }
                    if0Var = kf0Var;
                }
                bf0Var = new bf0(if0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bf0Var;
    }

    public final t30 c(b5 b5Var) {
        df2 df2Var = this.c;
        if (df2Var != null) {
            return df2Var;
        }
        df2 df2Var2 = new df2(b5Var.getContext());
        df2Var2.setClipChildren(false);
        df2Var2.setClipToPadding(false);
        df2Var2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        b5Var.addView(df2Var2, -1);
        this.c = df2Var2;
        return df2Var2;
    }
}
