package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n81 implements OnBackAnimationCallback {
    public final /* synthetic */ m81 a;

    public n81(m81 m81Var) {
        this.a = m81Var;
    }

    public final void onBackCancelled() {
        m81 m81Var = this.a;
        a4 a4Var = m81Var.a;
        if (a4Var == null) {
            dk.t("This input is not added to any dispatcher.");
            return;
        }
        if (!m81Var.b) {
            a4Var.g(m81Var, null);
        }
        r51 r51Var = (r51) a4Var.g;
        if (m81Var.equals(r51Var.h) && -1 == r51Var.g) {
            o51 o51VarC = r51Var.f;
            if (o51VarC == null) {
                o51VarC = r51Var.c(-1);
            }
            r51Var.f = null;
            r51Var.g = 0;
            r51Var.h = null;
            if (o51VarC != null) {
                o51VarC.a();
            }
            r51Var.a.h(null, s51.l);
        }
        m81Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        m51 m51VarW = to1.W(backEvent);
        m81 m81Var = this.a;
        a4 a4Var = m81Var.a;
        if (a4Var == null) {
            dk.t("This input is not added to any dispatcher.");
            return;
        }
        if (m81Var.b) {
            r51 r51Var = (r51) a4Var.g;
            if (m81Var.equals(r51Var.h) && -1 == r51Var.g) {
                o51 o51VarC = r51Var.f;
                if (o51VarC == null) {
                    o51VarC = r51Var.c(-1);
                }
                if (o51VarC != null) {
                    o51VarC.c(m51VarW);
                }
                r51Var.a.h(null, new t51(m51VarW));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        m51 m51VarW = to1.W(backEvent);
        m81 m81Var = this.a;
        a4 a4Var = m81Var.a;
        if (a4Var == null) {
            dk.t("This input is not added to any dispatcher.");
        } else {
            if (m81Var.b) {
                return;
            }
            a4Var.g(m81Var, m51VarW);
            m81Var.b = true;
        }
    }
}
