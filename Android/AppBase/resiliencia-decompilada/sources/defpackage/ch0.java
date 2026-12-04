package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ch0 implements zy1 {
    public final kb0 f;
    public boolean g;
    public final /* synthetic */ ih0 h;

    public ch0(ih0 ih0Var) {
        this.h = ih0Var;
        this.f = new kb0(ih0Var.c.a());
    }

    @Override // defpackage.zy1
    public final e82 a() {
        return this.f;
    }

    public final void b() {
        ih0 ih0Var = this.h;
        byte b = ih0Var.e;
        if (b == 6) {
            return;
        }
        if (b != 5) {
            throw new IllegalStateException("state: " + ((int) ih0Var.e));
        }
        kb0 kb0Var = this.f;
        e82 e82Var = kb0Var.e;
        kb0Var.e = e82.d;
        e82Var.a();
        e82Var.b();
        ih0Var.e = (byte) 6;
    }

    @Override // defpackage.zy1
    public long x(ek ekVar, long j) throws IOException {
        ih0 ih0Var = this.h;
        ekVar.getClass();
        try {
            return ih0Var.c.x(ekVar, j);
        } catch (IOException e) {
            ih0Var.b.k();
            b();
            throw e;
        }
    }
}
