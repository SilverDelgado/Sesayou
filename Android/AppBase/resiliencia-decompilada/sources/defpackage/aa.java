package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class aa extends kw {
    public static final u22 r = new u22(q5.q);
    public static final y9 s = new y9((byte) 0);
    public final Choreographer h;
    public final Handler i;
    public boolean n;
    public boolean o;
    public final ca q;
    public final Object j = new Object();
    public final ze k = new ze();
    public ArrayList l = new ArrayList();
    public ArrayList m = new ArrayList();
    public final z9 p = new z9(this);

    public aa(Choreographer choreographer, Handler handler) {
        this.h = choreographer;
        this.i = handler;
        this.q = new ca(choreographer, this);
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        synchronized (this.j) {
            this.k.addLast(runnable);
            if (!this.n) {
                this.n = true;
                this.i.post(this.p);
                if (!this.o) {
                    this.o = true;
                    this.h.postFrameCallback(this.p);
                }
            }
        }
    }

    public final void Y() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.j) {
                ze zeVar = this.k;
                runnable = (Runnable) (zeVar.isEmpty() ? null : zeVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.j) {
                    ze zeVar2 = this.k;
                    runnable = (Runnable) (zeVar2.isEmpty() ? null : zeVar2.removeFirst());
                }
            }
            synchronized (this.j) {
                if (this.k.isEmpty()) {
                    z = false;
                    this.n = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
