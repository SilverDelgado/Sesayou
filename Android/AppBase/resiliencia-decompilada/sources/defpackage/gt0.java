package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements dz0 {
    public final ht0 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final dz0 e;
    public final float f;
    public final boolean g;
    public final rw h;
    public final yz i;
    public final long j;
    public final List k;
    public final int l;
    public final int m;
    public final int n;
    public final ua1 o;
    public final int p;
    public final int q;

    public gt0(ht0 ht0Var, int i, boolean z, float f, dz0 dz0Var, float f2, boolean z2, rw rwVar, yz yzVar, long j, List list, int i2, int i3, int i4, ua1 ua1Var, int i5, int i6) {
        this.a = ht0Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = dz0Var;
        this.f = f2;
        this.g = z2;
        this.h = rwVar;
        this.i = yzVar;
        this.j = j;
        this.k = list;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = ua1Var;
        this.p = i5;
        this.q = i6;
    }

    @Override // defpackage.dz0
    public final Map a() {
        return this.e.a();
    }

    @Override // defpackage.dz0
    public final void b() {
        this.e.b();
    }

    @Override // defpackage.dz0
    public final int c() {
        return this.e.c();
    }

    @Override // defpackage.dz0
    public final kd0 d() {
        return this.e.d();
    }

    @Override // defpackage.dz0
    public final int e() {
        return this.e.e();
    }

    public final gt0 f(int i, boolean z) {
        ht0 ht0Var;
        if (this.g) {
            return null;
        }
        List list = this.k;
        if (list.isEmpty() || (ht0Var = this.a) == null) {
            return null;
        }
        int i2 = ht0Var.l;
        int i3 = this.b - i;
        if (i3 < 0 || i3 >= i2) {
            return null;
        }
        ht0 ht0Var2 = (ht0) oo.g0(list);
        ht0 ht0Var3 = (ht0) oo.m0(list);
        if (ht0Var2.n || ht0Var3.n) {
            return null;
        }
        int i4 = ht0Var2.j;
        int i5 = this.m;
        int i6 = this.l;
        if (i < 0) {
            if (Math.min((i4 + ht0Var2.l) - i6, (ht0Var3.j + ht0Var3.l) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - i4, i5 - ht0Var3.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            ht0 ht0Var4 = (ht0) list.get(i7);
            ht0Var4.getClass();
            int[] iArr = ht0Var4.p;
            if (!ht0Var4.n) {
                ht0Var4.j += i;
                int length = iArr.length;
                for (int i8 = 0; i8 < length; i8++) {
                    if ((i8 & 1) != 0) {
                        iArr[i8] = iArr[i8] + i;
                    }
                }
                if (z) {
                    int size2 = ht0Var4.b.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        hz1.x(((x21) ht0Var4.i.c).g(ht0Var4.g));
                    }
                }
            }
        }
        return new gt0(this.a, i3, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, list, this.l, this.m, this.n, this.o, this.p, this.q);
    }

    public final long g() {
        dz0 dz0Var = this.e;
        return (((long) dz0Var.e()) << 32) | (((long) dz0Var.c()) & 4294967295L);
    }
}
