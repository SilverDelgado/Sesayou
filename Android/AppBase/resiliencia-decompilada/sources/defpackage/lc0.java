package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lc0 {
    public static final kc0 a = kc0.a;

    public static kc0 a(ob0 ob0Var) {
        while (ob0Var != null) {
            if (ob0Var.p()) {
                ob0Var.l();
            }
            ob0Var = ob0Var.B;
        }
        return a;
    }

    public static void b(hc0 hc0Var) {
        if (dc0.J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hc0Var.f.getClass().getName()), hc0Var);
        }
    }

    public static final void c(ob0 ob0Var, String str) {
        str.getClass();
        b(new hc0(ob0Var, "Attempting to reuse fragment " + ob0Var + " with previous ID " + str));
        a(ob0Var).getClass();
    }
}
