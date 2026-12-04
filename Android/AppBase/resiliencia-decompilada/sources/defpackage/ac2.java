package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ac2 extends bj1 {
    public long[] a;
    public int b;

    @Override // defpackage.bj1
    public final Object a() {
        return new zb2(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.bj1
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.bj1
    public final int d() {
        return this.b;
    }
}
