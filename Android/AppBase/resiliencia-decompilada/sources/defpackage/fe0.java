package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fe0 extends ns {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final y21 e;
    public final jd1 f;
    public final /* synthetic */ he0 g;

    public fe0(he0 he0Var, long j, boolean z, boolean z2, p1 p1Var) {
        this.g = he0Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        y21 y21Var = jr1.a;
        this.e = new y21();
        this.f = new jd1(xe1.i, v01.o);
    }

    @Override // defpackage.ns
    public final void a(ss ssVar, od0 od0Var) {
        this.g.b.a(ssVar, od0Var);
    }

    @Override // defpackage.ns
    public final y21 b(ss ssVar, yw1 yw1Var, od0 od0Var) {
        return this.g.b.b(ssVar, yw1Var, od0Var);
    }

    @Override // defpackage.ns
    public final void c() {
        this.g.A--;
    }

    @Override // defpackage.ns
    public final boolean d() {
        return this.g.b.d();
    }

    @Override // defpackage.ns
    public final boolean e() {
        return this.b;
    }

    @Override // defpackage.ns
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.ns
    public final long g() {
        return this.a;
    }

    @Override // defpackage.ns
    public final ms h() {
        return this.g.h;
    }

    @Override // defpackage.ns
    public final xe1 i() {
        return (xe1) this.f.getValue();
    }

    @Override // defpackage.ns
    public final iw j() {
        return this.g.b.j();
    }

    @Override // defpackage.ns
    public final boolean k() {
        return this.g.b.k();
    }

    @Override // defpackage.ns
    public final void l(ss ssVar) {
        he0 he0Var = this.g;
        ns nsVar = he0Var.b;
        nsVar.l(he0Var.h);
        nsVar.l(ssVar);
    }

    @Override // defpackage.ns
    public final l11 m(m11 m11Var) {
        return this.g.b.m(m11Var);
    }

    @Override // defpackage.ns
    public final y21 n(ss ssVar, yw1 yw1Var, y21 y21Var) {
        return this.g.b.n(ssVar, yw1Var, y21Var);
    }

    @Override // defpackage.ns
    public final void o(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.ns
    public final void p(he0 he0Var) {
        this.e.a(he0Var);
    }

    @Override // defpackage.ns
    public final void q(el1 el1Var) {
        this.g.b.q(el1Var);
    }

    @Override // defpackage.ns
    public final void r(ss ssVar) {
        this.g.b.r(ssVar);
    }

    @Override // defpackage.ns
    public final am s(g8 g8Var) {
        return this.g.b.s(g8Var);
    }

    @Override // defpackage.ns
    public final void t() {
        this.g.A++;
    }

    @Override // defpackage.ns
    public final void u(he0 he0Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                he0Var.getClass();
                set.remove(he0Var.w());
            }
        }
        if (he0Var != null) {
            this.e.l(he0Var);
        }
    }

    @Override // defpackage.ns
    public final void v(ss ssVar) {
        this.g.b.v(ssVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void w() {
        y21 y21Var = this.e;
        if (y21Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = y21Var.b;
                long[] jArr = y21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    he0 he0Var = (he0) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(he0Var.w());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            y21Var.b();
        }
    }
}
