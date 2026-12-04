package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class c31 extends ux1 {
    public static final int[] n = new int[0];
    public final kd0 e;
    public final kd0 f;
    public int g;
    public y21 h;
    public ArrayList i;
    public ay1 j;
    public int[] k;
    public int l;
    public boolean m;

    public c31(long j, ay1 ay1Var, kd0 kd0Var, kd0 kd0Var2) {
        super(j, ay1Var);
        this.e = kd0Var;
        this.f = kd0Var2;
        this.j = ay1.j;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (dy1.c) {
            this.j = this.j.e(j);
        }
    }

    public void B(y21 y21Var) {
        this.h = y21Var;
    }

    public c31 C(kd0 kd0Var, kd0 kd0Var2) {
        y51 y51Var;
        if (this.c) {
            li1.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            li1.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = dy1.c;
        synchronized (obj) {
            long j = dy1.e;
            dy1.e = j + 1;
            dy1.d = dy1.d.e(j);
            ay1 ay1VarD = d();
            r(ay1VarD.e(j));
            y51Var = new y51(j, dy1.a(ay1VarD, g() + 1, j), dy1.i(kd0Var, e(), true), dy1.j(kd0Var2, i()), this);
        }
        if (this.m || this.c) {
            return y51Var;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = dy1.e;
            dy1.e = j2 + 1;
            s(j2);
            dy1.d = dy1.d.e(g());
        }
        r(dy1.a(d(), jG + 1, g()));
        return y51Var;
    }

    @Override // defpackage.ux1
    public final void b() {
        dy1.d = dy1.d.b(g()).a(this.j);
    }

    @Override // defpackage.ux1
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (dy1.c) {
            o();
        }
        l();
    }

    @Override // defpackage.ux1
    public int h() {
        return this.g;
    }

    @Override // defpackage.ux1
    public kd0 i() {
        return this.f;
    }

    @Override // defpackage.ux1
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // defpackage.ux1
    public void l() {
        if (this.l <= 0) {
            li1.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        y21 y21VarX = x();
        if (y21VarX != null) {
            if (this.m) {
                li1.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = y21VarX.b;
            long[] jArr = y21VarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (e02 e02VarA = ((c02) objArr[(i2 << 3) + i4]).a(); e02VarA != null; e02VarA = e02VarA.b) {
                                    long j2 = e02VarA.a;
                                    if (j2 == jG || oo.e0(this.j, Long.valueOf(j2))) {
                                        xq1 xq1Var = dy1.a;
                                        e02VarA.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.ux1
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.ux1
    public void n(c02 c02Var) {
        y21 y21VarX = x();
        if (y21VarX == null) {
            y21 y21Var = jr1.a;
            y21VarX = new y21();
            B(y21VarX);
        }
        y21VarX.a(c02Var);
    }

    @Override // defpackage.ux1
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            dy1.t(this.k[i]);
        }
        o();
    }

    @Override // defpackage.ux1
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.ux1
    public ux1 u(kd0 kd0Var) {
        z51 z51Var;
        if (this.c) {
            li1.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            li1.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = dy1.c;
        synchronized (obj) {
            long j = dy1.e;
            dy1.e = j + 1;
            dy1.d = dy1.d.e(j);
            z51Var = new z51(j, dy1.a(d(), jG + 1, j), dy1.i(kd0Var, e(), true), this);
        }
        if (this.m || this.c) {
            return z51Var;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = dy1.e;
            dy1.e = j2 + 1;
            s(j2);
            dy1.d = dy1.d.e(g());
        }
        r(dy1.a(d(), jG2 + 1, g()));
        return z51Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (dy1.c) {
            long j = dy1.e;
            dy1.e = j + 1;
            s(j);
            dy1.d = dy1.d.e(g());
        }
        r(dy1.a(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014a A[EDGE_INSN: B:101:0x014a->B:77:0x014a BREAK  A[LOOP:4: B:66:0x011b->B:76:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[Catch: all -> 0x00fe, LOOP:2: B:48:0x00d6->B:60:0x0108, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[Catch: all -> 0x00fe, LOOP:4: B:66:0x011b->B:76:0x0147, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:96:0x010f A[EDGE_INSN: B:96:0x010f->B:62:0x010f BREAK  A[LOOP:2: B:48:0x00d6->B:60:0x0108], SYNTHETIC] */
    public ec1 w() {
        HashMap mapM;
        List list;
        y21 y21Var;
        long j;
        long j2;
        y21 y21VarX = x();
        if (y21VarX != null) {
            long j3 = dy1.j.b;
            mapM = dy1.m(j3, this, dy1.d.b(j3));
        } else {
            mapM = null;
        }
        t50 t50Var = t50.f;
        synchronized (dy1.c) {
            try {
                dy1.v(this);
                if (y21VarX == null || y21VarX.d == 0) {
                    b();
                    ue0 ue0Var = dy1.j;
                    y21 y21Var2 = ue0Var.h;
                    dy1.u(ue0Var, dy1.a);
                    if (y21Var2 == null || !y21Var2.h()) {
                        list = t50Var;
                        y21Var = null;
                    } else {
                        list = dy1.h;
                        y21Var = y21Var2;
                    }
                } else {
                    ue0 ue0Var2 = dy1.j;
                    ec1 ec1VarZ = z(dy1.e, y21VarX, mapM, dy1.d.b(ue0Var2.b));
                    if (!ec1VarZ.equals(xx1.a)) {
                        return ec1VarZ;
                    }
                    b();
                    y21Var = ue0Var2.h;
                    dy1.u(ue0Var2, dy1.a);
                    B(null);
                    ue0Var2.h = null;
                    list = dy1.h;
                }
                this.m = true;
                if (y21Var != null) {
                    kr1 kr1Var = new kr1(y21Var);
                    if (!y21Var.g()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((od0) list.get(i)).g(kr1Var, this);
                        }
                    }
                }
                if (y21VarX != null && y21VarX.h()) {
                    kr1 kr1Var2 = new kr1(y21VarX);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((od0) list.get(i2)).g(kr1Var2, this);
                    }
                }
                synchronized (dy1.c) {
                    try {
                        p();
                        dy1.d();
                        if (y21Var != null) {
                            Object[] objArr = y21Var.b;
                            long[] jArr = y21Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                j = 128;
                                while (true) {
                                    long j4 = jArr[i3];
                                    j2 = 255;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j4 & 255) < 128) {
                                                dy1.p((c02) objArr[(i3 << 3) + i5]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 != length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (y21VarX != null) {
                            Object[] objArr2 = y21VarX.b;
                            long[] jArr2 = y21VarX.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j5 = jArr2[i6];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length2) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j5 & j2) < j) {
                                                dy1.p((c02) objArr2[(i6 << 3) + i8]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                dy1.p((c02) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return xx1.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public y21 x() {
        return this.h;
    }

    @Override // defpackage.ux1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public kd0 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[LOOP:3: B:79:0x01a5->B:80:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final ec1 z(long j, y21 y21Var, HashMap map, ay1 ay1Var) {
        ArrayList arrayList;
        ArrayList arrayListQ0;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        c02 c02Var;
        e02 e02Var;
        ay1 ay1Var2;
        Object[] objArr;
        long[] jArr;
        ay1 ay1Var3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ArrayList arrayList4;
        e02 e02VarB;
        ay1 ay1VarD = d().e(g()).d(this.j);
        Object[] objArr3 = y21Var.b;
        long[] jArr3 = y21Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListQ0 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            c02 c02Var2 = (c02) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            e02 e02VarA = c02Var2.a();
                            i3 = i6;
                            ArrayList arrayList5 = arrayList2;
                            e02 e02VarR = dy1.r(e02VarA, j, ay1Var);
                            if (e02VarR == null) {
                                arrayList4 = arrayListQ0;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayListQ0;
                                j2 = j3;
                                e02 e02VarR2 = dy1.r(e02VarA, g(), ay1VarD);
                                if (e02VarR2 != null && e02VarR2.a != 1 && !e02VarR.equals(e02VarR2)) {
                                    ay1Var3 = ay1VarD;
                                    e02 e02VarR3 = dy1.r(e02VarA, g(), d());
                                    if (e02VarR3 == null) {
                                        dy1.q();
                                        throw null;
                                    }
                                    if (map == null || (e02VarB = (e02) map.get(e02VarR)) == null) {
                                        e02VarB = c02Var2.b(e02VarR2, e02VarR, e02VarR3);
                                    }
                                    if (e02VarB == null) {
                                        return new wx1(this);
                                    }
                                    if (!e02VarB.equals(e02VarR3)) {
                                        if (e02VarB.equals(e02VarR)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new ic1(c02Var2, e02VarR.b(g())));
                                            arrayListQ0 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayListQ0.add(c02Var2);
                                            arrayList2 = arrayList6;
                                        } else {
                                            arrayList2 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList2.add(!e02VarB.equals(e02VarR2) ? new ic1(c02Var2, e02VarB) : new ic1(c02Var2, e02VarR2.b(g())));
                                        }
                                    }
                                    arrayListQ0 = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                arrayListQ0 = arrayList4;
                            }
                            ay1Var3 = ay1VarD;
                            arrayList2 = arrayList5;
                            arrayListQ0 = arrayList4;
                        } else {
                            ay1Var3 = ay1VarD;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        ay1VarD = ay1Var3;
                    }
                    ay1Var2 = ay1VarD;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    ay1Var2 = ay1VarD;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    ay1VarD = ay1Var2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    ic1 ic1Var = (ic1) arrayList2.get(i2);
                    c02Var = (c02) ic1Var.f;
                    e02Var = (e02) ic1Var.g;
                    e02Var.a = j;
                    synchronized (dy1.c) {
                        e02Var.b = c02Var.a();
                        c02Var.c(e02Var);
                    }
                }
            }
            if (arrayListQ0 != null) {
                size = arrayListQ0.size();
                for (i = 0; i < size; i++) {
                    y21Var.l((c02) arrayListQ0.get(i));
                }
                arrayList3 = this.i;
                if (arrayList3 != null) {
                    arrayListQ0 = oo.q0(arrayList3, arrayListQ0);
                }
                this.i = arrayListQ0;
            }
            return xx1.a;
        }
        arrayList = null;
        arrayListQ0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                ic1 ic1Var2 = (ic1) arrayList2.get(i2);
                c02Var = (c02) ic1Var2.f;
                e02Var = (e02) ic1Var2.g;
                e02Var.a = j;
                synchronized (dy1.c) {
                    e02Var.b = c02Var.a();
                    c02Var.c(e02Var);
                }
            }
        }
        if (arrayListQ0 != null) {
            size = arrayListQ0.size();
            while (i < size) {
                y21Var.l((c02) arrayListQ0.get(i));
            }
            arrayList3 = this.i;
            if (arrayList3 != null) {
                arrayListQ0 = oo.q0(arrayList3, arrayListQ0);
            }
            this.i = arrayListQ0;
        }
        return xx1.a;
    }
}
