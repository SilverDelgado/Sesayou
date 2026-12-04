package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zh0 extends pf {
    public final /* synthetic */ ai0 m;

    public zh0(ai0 ai0Var) {
        this.m = ai0Var;
    }

    @Override // defpackage.pf
    public final void j() {
        this.m.e(9);
        th0 th0Var = this.m.b;
        synchronized (th0Var) {
            long j = th0Var.s;
            long j2 = th0Var.r;
            if (j < j2) {
                return;
            }
            th0Var.r = j2 + 1;
            th0Var.t = System.nanoTime() + 1000000000;
            th0Var.m.c(new rh0(hz1.p(new StringBuilder(), th0Var.h, " ping"), th0Var, (byte) 0), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
