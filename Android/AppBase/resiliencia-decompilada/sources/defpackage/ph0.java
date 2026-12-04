package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ph0 extends o32 {
    public final /* synthetic */ th0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ek g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph0(String str, th0 th0Var, int i, ek ekVar, int i2, boolean z) {
        super(str, true);
        this.e = th0Var;
        this.f = i;
        this.g = ekVar;
        this.h = i2;
    }

    @Override // defpackage.o32
    public final long a() {
        try {
            v01 v01Var = this.e.p;
            ek ekVar = this.g;
            int i = this.h;
            v01Var.getClass();
            ekVar.skip(i);
            this.e.B.v(this.f, 9);
            synchronized (this.e) {
                this.e.D.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
