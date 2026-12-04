package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nl0 implements ol0 {
    public final long a;
    public final int b;

    public nl0(int i, long j) {
        this.a = j;
        this.b = i;
    }

    @Override // defpackage.ol0
    public final ll0 toInstant() {
        ll0 ll0Var = ll0.h;
        ll0 ll0Var2 = ll0.h;
        long j = ll0Var2.f;
        long j2 = this.a;
        if (j2 >= j) {
            ll0 ll0Var3 = ll0.i;
            if (j2 <= ll0Var3.f) {
                long j3 = this.b;
                long j4 = j3 / 1000000000;
                if ((j3 ^ 1000000000) < 0 && j4 * 1000000000 != j3) {
                    j4--;
                }
                long j5 = j2 + j4;
                if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                    return j2 > 0 ? ll0Var3 : ll0Var2;
                }
                if (j5 >= -31557014167219200L) {
                    if (j5 <= 31556889864403199L) {
                        long j6 = j3 % 1000000000;
                        return new ll0((int) (j6 + ((((j6 ^ 1000000000) & ((-j6) | j6)) >> 63) & 1000000000)), j5);
                    }
                }
            }
        }
        throw new ml0("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }
}
