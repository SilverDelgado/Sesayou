package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qb2 extends bj1 {
    public byte[] a;
    public int b;

    @Override // defpackage.bj1
    public final Object a() {
        return new pb2(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.bj1
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.bj1
    public final int d() {
        return this.b;
    }
}
