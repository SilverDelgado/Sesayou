package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 extends kw implements lz {
    public final Handler h;
    public final String i;
    public final boolean j;
    public final vf0 k;

    public vf0(Handler handler, String str, boolean z) {
        this.h = handler;
        this.i = str;
        this.j = z;
        this.k = z ? this : new vf0(handler, str, true);
    }

    @Override // defpackage.lz
    public final t10 C(long j, final Runnable runnable, iw iwVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.h.postDelayed(runnable, j)) {
            return new t10() { // from class: uf0
                @Override // defpackage.t10
                public final void a() {
                    this.f.h.removeCallbacks(runnable);
                }
            };
        }
        Y(iwVar, runnable);
        return a71.f;
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        if (this.h.post(runnable)) {
            return;
        }
        Y(iwVar, runnable);
    }

    @Override // defpackage.kw
    public final boolean W(iw iwVar) {
        return (this.j && sm.d(Looper.myLooper(), this.h.getLooper())) ? false : true;
    }

    public final void Y(iw iwVar, Runnable runnable) {
        qk.p(iwVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        uy uyVar = l10.a;
        oy.h.V(iwVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vf0)) {
            return false;
        }
        vf0 vf0Var = (vf0) obj;
        return vf0Var.h == this.h && vf0Var.j == this.j;
    }

    public final int hashCode() {
        return (this.j ? 1231 : 1237) ^ System.identityHashCode(this.h);
    }

    @Override // defpackage.lz
    public final void k(long j, zl zlVar) {
        i2 i2Var = new i2(zlVar, this, (byte) 7, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.h.postDelayed(i2Var, j)) {
            zlVar.x(new h((Object) this, (Object) i2Var, (byte) 8));
        } else {
            Y(zlVar.j, i2Var);
        }
    }

    @Override // defpackage.kw
    public final String toString() {
        vf0 vf0Var;
        String str;
        uy uyVar = l10.a;
        vf0 vf0Var2 = cy0.a;
        if (this == vf0Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                vf0Var = vf0Var2.k;
            } catch (UnsupportedOperationException unused) {
                vf0Var = null;
            }
            str = this == vf0Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.i;
        if (string == null) {
            string = this.h.toString();
        }
        if (!this.j) {
            return string;
        }
        return string + ".immediate";
    }

    public vf0(Handler handler) {
        this(handler, null, false);
    }
}
