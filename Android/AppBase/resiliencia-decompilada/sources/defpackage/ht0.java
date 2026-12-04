package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ht0 {
    public final int a;
    public final List b;
    public final nh c;
    public final mq0 d;
    public final int e;
    public final long f;
    public final Object g;
    public final Object h;
    public final es0 i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public boolean n;
    public int o = Integer.MIN_VALUE;
    public final int[] p;

    public ht0(int i, List list, nh nhVar, mq0 mq0Var, int i2, int i3, int i4, long j, Object obj, Object obj2, es0 es0Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = nhVar;
        this.d = mq0Var;
        this.e = i4;
        this.f = j;
        this.g = obj;
        this.h = obj2;
        this.i = es0Var;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            pf1 pf1Var = (pf1) list.get(i6);
            i5 += pf1Var.g;
            iMax = Math.max(iMax, pf1Var.f);
        }
        this.k = i5;
        int i7 = i5 + this.e;
        this.l = i7 >= 0 ? i7 : 0;
        this.m = iMax;
        this.p = new int[this.b.size() * 2];
    }

    public final long a(int i) {
        if (i == 0 && this.b.size() == 0) {
            return ((long) this.j) & 4294967295L;
        }
        int i2 = i * 2;
        int[] iArr = this.p;
        int i3 = iArr[i2];
        return (((long) iArr[i2 + 1]) & 4294967295L) | (((long) i3) << 32);
    }

    public final void b(of1 of1Var) {
        rb1 rb1Var = rb1.l;
        if (this.o == Integer.MIN_VALUE) {
            nk0.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pf1 pf1Var = (pf1) list.get(i);
            int i2 = pf1Var.g;
            long jA = a(i);
            hz1.x(((x21) this.i.c).g(this.g));
            long jC = xl0.c(jA, this.f);
            int i3 = qf1.b;
            of1Var.f(pf1Var);
            pf1Var.k0(xl0.c(jC, pf1Var.j), 0.0f, rb1Var);
        }
    }

    public final void c(int i, int i2, int i3) {
        this.j = i;
        this.o = i3;
        List list = this.b;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            pf1 pf1Var = (pf1) list.get(i4);
            int i5 = i4 * 2;
            nh nhVar = this.c;
            if (nhVar == null) {
                nk0.b("null horizontalAlignment when isVertical == true");
                dk.d();
                return;
            }
            int iA = nhVar.a(pf1Var.f, i2, this.d);
            int[] iArr = this.p;
            iArr[i5] = iA;
            iArr[i5 + 1] = i;
            i += pf1Var.g;
        }
    }
}
