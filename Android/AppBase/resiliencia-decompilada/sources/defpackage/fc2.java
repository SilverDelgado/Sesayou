package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fc2 extends bj1 {
    public short[] a;
    public int b;

    @Override // defpackage.bj1
    public final Object a() {
        return new ec2(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.bj1
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.bj1
    public final int d() {
        return this.b;
    }
}
