package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sh0 extends o32 {
    public final /* synthetic */ th0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh0(String str, th0 th0Var, int i, long j) {
        super(str, true);
        this.e = th0Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.o32
    public final long a() {
        th0 th0Var = this.e;
        try {
            th0Var.B.w(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            th0Var.b(2, 2, e);
            return -1L;
        }
    }
}
