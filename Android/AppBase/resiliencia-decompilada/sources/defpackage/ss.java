package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ss implements ms {
    public final he0 A;
    public byte B;
    public final ns f;
    public final ic2 g;
    public final AtomicReference h = new AtomicReference(null);
    public final Object i = new Object();
    public final a31 j;
    public final px1 k;
    public final x21 l;
    public final y21 m;
    public final y21 n;
    public final x21 o;
    public final sm p;
    public final sm q;
    public final x21 r;
    public x21 s;
    public boolean t;
    public yw1 u;
    public se1 v;
    public ss w;
    public int x;
    public final p1 y;
    public final im1 z;

    public ss(ns nsVar, ic2 ic2Var) {
        this.f = nsVar;
        this.g = ic2Var;
        a31 a31Var = new a31(new y21());
        this.j = a31Var;
        px1 px1Var = new px1();
        if (nsVar.d()) {
            px1Var.p = new d21();
        }
        if (nsVar.f()) {
            px1Var.b();
        }
        this.k = px1Var;
        this.l = ec1.c();
        this.m = new y21();
        this.n = new y21();
        this.o = ec1.c();
        sm smVar = new sm();
        this.p = smVar;
        sm smVar2 = new sm();
        this.q = smVar2;
        this.r = ec1.c();
        this.s = ec1.c();
        p1 p1Var = new p1((Object) nsVar, (byte) 7);
        this.y = p1Var;
        this.z = new im1();
        he0 he0Var = new he0(ic2Var, nsVar, rx1.a(px1Var), a31Var, smVar, smVar2, p1Var, this);
        nsVar.p(he0Var);
        this.A = he0Var;
    }

    public final void A(od0 od0Var) {
        boolean zI = i();
        q();
        ns nsVar = this.f;
        if (!zI) {
            nsVar.a(this, od0Var);
            return;
        }
        he0 he0Var = this.A;
        he0Var.z = 0;
        he0Var.y = true;
        nsVar.a(this, od0Var);
        he0Var.s();
    }

    public final void a() {
        this.h.set(null);
        this.p.a.q();
        this.q.a.q();
        a31 a31Var = this.j;
        if (a31Var.f.g()) {
            return;
        }
        im1 im1Var = this.z;
        try {
            im1Var.g(a31Var, this.A.z());
            im1Var.b();
        } finally {
            im1Var.a();
        }
    }

    public final void b(Object obj, boolean z) {
        Object objG = this.l.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof y21;
        cn0 cn0Var = cn0.f;
        y21 y21Var = this.m;
        y21 y21Var2 = this.n;
        x21 x21Var = this.r;
        if (!z2) {
            el1 el1Var = (el1) objG;
            if (ec1.q(x21Var, obj, el1Var) || el1Var.b(obj) == cn0Var) {
                return;
            }
            if (el1Var.g == null || z) {
                y21Var.a(el1Var);
                return;
            } else {
                y21Var2.a(el1Var);
                return;
            }
        }
        y21 y21Var3 = (y21) objG;
        Object[] objArr = y21Var3.b;
        long[] jArr = y21Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        el1 el1Var2 = (el1) objArr[(i << 3) + i3];
                        if (!ec1.q(x21Var, obj, el1Var2) && el1Var2.b(obj) != cn0Var) {
                            if (el1Var2.g == null || z) {
                                y21Var.a(el1Var2);
                            } else {
                                y21Var2.a(el1Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0122 A[EDGE_INSN: B:220:0x0122->B:215:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof kr1;
        x21 x21Var = this.o;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            y21 y21Var = ((kr1) set).f;
            Object[] objArr = y21Var.b;
            long[] jArr9 = y21Var.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof el1) {
                                    ((el1) obj2).b(obj);
                                } else {
                                    b(obj2, z);
                                    Object objG = x21Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof y21) {
                                            y21 y21Var2 = (y21) objG;
                                            Object[] objArr2 = y21Var2.b;
                                            long[] jArr10 = y21Var2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                b((h00) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            b((h00) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof el1) {
                    ((el1) obj3).b(null);
                } else {
                    b(obj3, z);
                    Object objG2 = x21Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof y21) {
                            y21 y21Var3 = (y21) objG2;
                            Object[] objArr3 = y21Var3.b;
                            long[] jArr12 = y21Var3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                b((h00) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((h00) objG2, z);
                        }
                    }
                }
            }
        }
        x21 x21Var2 = this.l;
        y21 y21Var4 = this.m;
        if (z) {
            y21 y21Var5 = this.n;
            if (y21Var5.h()) {
                long[] jArr13 = x21Var2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = x21Var2.b[i18];
                                    Object obj5 = x21Var2.c[i18];
                                    if (obj5 instanceof y21) {
                                        y21 y21Var6 = (y21) obj5;
                                        Object[] objArr4 = y21Var6.b;
                                        long[] jArr14 = y21Var6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            el1 el1Var = (el1) objArr5[i22];
                                                            if (y21Var5.c(el1Var) || y21Var4.c(el1Var)) {
                                                                y21Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = y21Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        el1 el1Var2 = (el1) obj5;
                                        zG = y21Var5.c(el1Var2) || y21Var4.c(el1Var2);
                                    }
                                    if (zG) {
                                        x21Var2.m(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                y21Var5.b();
                h();
                return;
            }
        }
        if (y21Var4.h()) {
            long[] jArr16 = x21Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = x21Var2.b[i26];
                                Object obj7 = x21Var2.c[i26];
                                if (obj7 instanceof y21) {
                                    y21 y21Var7 = (y21) obj7;
                                    Object[] objArr6 = y21Var7.b;
                                    long[] jArr17 = y21Var7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (y21Var4.c((el1) objArr7[i30])) {
                                                            y21Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = y21Var7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = y21Var4.c((el1) obj7);
                                }
                                if (zC) {
                                    x21Var2.m(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            h();
            y21Var4.b();
        }
    }

    public final void d() {
        synchronized (this.i) {
            try {
                e(this.p);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.j.f.g()) {
                        im1 im1Var = this.z;
                        try {
                            im1Var.g(this.j, this.A.z());
                            im1Var.b();
                        } finally {
                            im1Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0136 A[EDGE_INSN: B:160:0x0136->B:78:0x0136 BREAK  A[LOOP:2: B:146:0x00e9->B:76:0x012c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x012c A[Catch: all -> 0x011c, LOOP:2: B:146:0x00e9->B:76:0x012c, LOOP_END, TryCatch #6 {all -> 0x011c, blocks: (B:60:0x00e9, B:62:0x00f8, B:64:0x0102, B:66:0x0108, B:68:0x0118, B:72:0x0121, B:78:0x0136, B:86:0x0158, B:89:0x016b, B:76:0x012c, B:81:0x0140, B:95:0x0189, B:97:0x0195), top: B:146:0x00e9 }] */
    public final void e(sm smVar) throws Throwable {
        im1 im1Var;
        long[] jArr;
        int i;
        long[] jArr2;
        im1 im1Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        sm smVar2 = this.q;
        he0 he0Var = this.A;
        qs qsVarZ = he0Var.z();
        im1 im1Var3 = this.z;
        im1Var3.g(this.j, qsVarZ);
        try {
            if (smVar.a.s()) {
                try {
                    if (smVar2.a.s() && this.v == null) {
                        im1Var3.b();
                    }
                    return;
                } finally {
                    im1Var3.a();
                }
            }
            se1 se1Var = this.v;
            ne neVar = se1Var != null ? se1Var.l : this.g;
            try {
                Trace.beginSection(neVar.equals(se1Var != null ? se1Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    se1 se1Var2 = this.v;
                    im1 im1Var4 = se1Var2 != null ? se1Var2.k : im1Var3;
                    px1 px1Var = this.k;
                    qs qsVarZ2 = he0Var.z();
                    sx1 sx1VarD = rx1.a(px1Var).d();
                    int i3 = 0;
                    try {
                        smVar.m(neVar, sx1VarD, im1Var4, qsVarZ2);
                        sx1VarD.e(true);
                        neVar.g();
                        Trace.endSection();
                        im1Var3.c();
                        im1Var3.d();
                        if (this.t) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.t = false;
                                x21 x21Var = this.l;
                                long[] jArr3 = x21Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = x21Var.b[i8];
                                                    Object obj2 = x21Var.c[i8];
                                                    if (obj2 instanceof y21) {
                                                        y21 y21Var = (y21) obj2;
                                                        Object[] objArr = y21Var.b;
                                                        long[] jArr4 = y21Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        im1Var2 = im1Var3;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) == j2) {
                                                                        if (i10 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    } else {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((el1) objArr[i13]).a()) {
                                                                                    y21Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 != length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = y21Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        im1Var2 = im1Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((el1) obj2).a();
                                                    }
                                                    if (zG) {
                                                        x21Var.m(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    im1Var2 = im1Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                im1Var3 = im1Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            im1Var = im1Var3;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            im1Var = im1Var3;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        im1Var3 = im1Var;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    im1Var = im1Var3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            im1Var = im1Var3;
                        }
                        try {
                            if (smVar2.a.s() && this.v == null) {
                                im1Var.b();
                            }
                            return;
                        } finally {
                            im1Var.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            sx1VarD.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (smVar2.a.s() && this.v == null) {
                im1Var3.b();
            }
            throw th;
        } finally {
            im1Var3.a();
        }
    }

    public final void f() {
        synchronized (this.i) {
            try {
                sm smVar = this.q;
                smVar.getClass();
                if (!smVar.a.s()) {
                    e(this.q);
                }
            } catch (Throwable th) {
                try {
                    if (!this.j.f.g()) {
                        im1 im1Var = this.z;
                        try {
                            im1Var.g(this.j, this.A.z());
                            im1Var.b();
                        } finally {
                            im1Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.i) {
            try {
                this.A.v = null;
                if (!this.j.f.g()) {
                    im1 im1Var = this.z;
                    try {
                        im1Var.g(this.j, this.A.z());
                        im1Var.b();
                        im1Var.a();
                    } catch (Throwable th) {
                        im1Var.a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.j.f.g()) {
                        im1 im1Var2 = this.z;
                        try {
                            im1Var2.g(this.j, this.A.z());
                            im1Var2.b();
                        } finally {
                            im1Var2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    public final void h() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        x21 x21Var = this.o;
        long[] jArr3 = x21Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = x21Var.b[i10];
                            Object obj2 = x21Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof y21;
                            j5 = j8;
                            x21 x21Var2 = this.l;
                            if (z) {
                                y21 y21Var = (y21) obj2;
                                Object[] objArr = y21Var.b;
                                long[] jArr4 = y21Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!x21Var2.c((h00) objArr[i15])) {
                                                        y21Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = y21Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !x21Var2.c((h00) obj2);
                            }
                            if (zG) {
                                x21Var.m(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        y21 y21Var2 = this.n;
        if (!y21Var2.h()) {
            return;
        }
        Object[] objArr2 = y21Var2.b;
        long[] jArr5 = y21Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((el1) objArr2[i20]).g == null) {
                            y21Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean i() {
        boolean z;
        synchronized (this.i) {
            z = true;
            if (this.B != 1) {
                z = false;
            }
            if (z) {
                this.B = (byte) 0;
            }
        }
        return z;
    }

    public final void j(od0 od0Var) {
        try {
            synchronized (this.i) {
                n();
                x21 x21Var = this.s;
                this.s = ec1.c();
                try {
                    he0 he0Var = this.A;
                    yw1 yw1Var = this.u;
                    if (!he0Var.e.a.s()) {
                        ks.a("Expected applyChanges() to have been called");
                    }
                    he0Var.P = yw1Var;
                    try {
                        he0Var.n(x21Var, od0Var);
                        he0Var.P = null;
                    } catch (Throwable th) {
                        he0Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.s = x21Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.j.f.g()) {
                    im1 im1Var = this.z;
                    try {
                        im1Var.g(this.j, this.A.z());
                        im1Var.b();
                    } finally {
                        im1Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final se1 k(boolean z, od0 od0Var) {
        if (this.v != null) {
            li1.b("A pausable composition is in progress");
        }
        se1 se1Var = new se1(this, this.f, this.A, this.j, od0Var, z, this.g, this.i);
        this.v = se1Var;
        return se1Var;
    }

    public final void l() {
        synchronized (this.i) {
            try {
                if (this.v != null) {
                    li1.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.k.g == 0;
                if (!z || !this.j.f.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        im1 im1Var = this.z;
                        try {
                            im1Var.g(this.j, this.A.z());
                            if (!z) {
                                px1 px1Var = this.k;
                                im1 im1Var2 = this.z;
                                sx1 sx1VarD = px1Var.d();
                                try {
                                    sx1VarD.m(sx1VarD.t, new jm(im1Var2, sx1VarD, (byte) 7));
                                    sx1VarD.e(true);
                                    this.g.g();
                                    im1Var.c();
                                } catch (Throwable th) {
                                    sx1VarD.e(false);
                                    throw th;
                                }
                            }
                            im1Var.b();
                            im1Var.a();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            im1Var.a();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.l.a();
                this.o.a();
                this.s.a();
                this.p.a.q();
                this.q.a.q();
                he0 he0Var = this.A;
                he0Var.E.clear();
                he0Var.s.clear();
                he0Var.e.a.q();
                he0Var.v = null;
                this.B = (byte) 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void m() {
        synchronized (this.i) {
            try {
                if (this.A.F) {
                    li1.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.B != 3) {
                    this.B = (byte) 3;
                    sm smVar = this.A.L;
                    if (smVar != null) {
                        e(smVar);
                    }
                    boolean z = this.k.g == 0;
                    if (!z || !this.j.f.g()) {
                        im1 im1Var = this.z;
                        try {
                            im1Var.g(this.j, this.A.z());
                            if (!z) {
                                px1 px1Var = this.k;
                                im1 im1Var2 = this.z;
                                sx1 sx1VarD = px1Var.d();
                                try {
                                    sx1VarD.m(sx1VarD.t, new u7(im1Var2, (byte) 2));
                                    sx1VarD.G();
                                    sx1VarD.e(true);
                                    this.g.a();
                                    this.g.g();
                                    im1Var.c();
                                } catch (Throwable th) {
                                    sx1VarD.e(false);
                                    throw th;
                                }
                            }
                            im1Var.b();
                            im1Var.a();
                        } catch (Throwable th2) {
                            im1Var.a();
                            throw th2;
                        }
                    }
                    he0 he0Var = this.A;
                    he0Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        he0Var.b.u(he0Var);
                        he0Var.E.clear();
                        he0Var.s.clear();
                        he0Var.e.a.q();
                        he0Var.v = null;
                        he0Var.a.a();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f.v(this);
    }

    public final void n() {
        Object obj = tx.i;
        AtomicReference atomicReference = this.h;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ks.b("pending composition has not been applied");
                dk.d();
                return;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ks.b("corrupt pendingModifications drain: " + atomicReference);
                dk.d();
                return;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.h;
        Object andSet = atomicReference.getAndSet(null);
        if (sm.d(andSet, tx.i)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.v == null) {
                ks.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            ks.b("corrupt pendingModifications drain: " + atomicReference);
            dk.d();
        }
    }

    public final void p() {
        x50 x50Var = x50.f;
        AtomicReference atomicReference = this.h;
        Object andSet = atomicReference.getAndSet(x50Var);
        if (sm.d(andSet, tx.i) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            ks.b("corrupt pendingModifications drain: " + atomicReference);
            dk.d();
            return;
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void q() {
        String str;
        byte b = this.B;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            li1.b(str);
        }
        if (this.v == null) {
            return;
        }
        li1.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        a31 a31Var = this.j;
        he0 he0Var = this.A;
        if (arrayList.size() > 0) {
            ((m11) ((ic1) arrayList.get(0)).f).getClass();
            ks.a("Check failed");
        }
        try {
            he0Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    he0Var.B(arrayList);
                    he0Var.i();
                    Trace.endSection();
                } catch (Throwable th) {
                    he0Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!a31Var.f.g()) {
                    im1 im1Var = this.z;
                    try {
                        im1Var.g(a31Var, he0Var.z());
                        im1Var.b();
                    } finally {
                        im1Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final cn0 s(el1 el1Var, Object obj) {
        ss ssVar;
        int i = el1Var.b;
        if ((i & 2) != 0) {
            el1Var.b = i | 4;
        }
        be0 be0Var = el1Var.c;
        if (be0Var == null || !be0Var.a()) {
            return cn0.f;
        }
        px1 px1Var = this.k;
        px1Var.getClass();
        be0 be0Var2 = el1Var.c;
        if (be0Var2 != null && px1Var.e(to1.k(be0Var2))) {
            if (el1Var.d == null) {
                return cn0.f;
            }
            cn0 cn0VarT = t(el1Var, be0Var, obj);
            if (cn0VarT != cn0.f) {
                this.y.p();
            }
            return cn0VarT;
        }
        synchronized (this.i) {
            ssVar = this.w;
        }
        if (ssVar != null) {
            he0 he0Var = ssVar.A;
            if (he0Var.F && he0Var.b0(el1Var, obj)) {
                return cn0.i;
            }
        }
        return cn0.f;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final cn0 t(el1 el1Var, be0 be0Var, Object obj) {
        synchronized (this.i) {
            try {
                ss ssVar = this.w;
                ss ssVar2 = null;
                if (ssVar != null) {
                    px1 px1Var = this.k;
                    int i = this.x;
                    if (px1Var.l) {
                        ks.a("Writer is active");
                    }
                    if (i < 0 || i >= px1Var.g) {
                        ks.a("Invalid group index");
                    }
                    be0 be0VarK = to1.k(be0Var);
                    if (px1Var.e(be0VarK)) {
                        int i2 = px1Var.f[(i * 5) + 3] + i;
                        int i3 = be0VarK.a;
                        if (i > i3 || i3 >= i2) {
                            ssVar = null;
                        }
                    } else {
                        ssVar = null;
                    }
                    ssVar2 = ssVar;
                }
                if (ssVar2 == null) {
                    he0 he0Var = this.A;
                    if (he0Var.F && he0Var.b0(el1Var, obj)) {
                        return cn0.i;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof h00;
                        x21 x21Var = this.s;
                        if (z) {
                            Object objG = x21Var.g(el1Var);
                            if (objG == null) {
                                ec1.a(this.s, el1Var, obj);
                                break;
                            }
                            if (objG instanceof y21) {
                                y21 y21Var = (y21) objG;
                                Object[] objArr = y21Var.b;
                                long[] jArr = y21Var.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    ec1.a(this.s, el1Var, obj);
                                    break;
                                }
                                int i4 = 0;
                                loop0: while (true) {
                                    long j = jArr[i4];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == v01.p) {
                                                break loop0;
                                            }
                                            j >>= 8;
                                        }
                                        if (i5 == 8) {
                                            if (i4 == length) {
                                                i4++;
                                            }
                                        }
                                        ec1.a(this.s, el1Var, obj);
                                        break;
                                    }
                                    if (i4 == length) {
                                        ec1.a(this.s, el1Var, obj);
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                if (objG != v01.p) {
                                    ec1.a(this.s, el1Var, obj);
                                    break;
                                }
                            }
                        } else {
                            x21Var.n(el1Var, v01.p);
                        }
                    } else {
                        this.s.n(el1Var, v01.p);
                    }
                }
                if (ssVar2 != null) {
                    return ssVar2.t(el1Var, be0Var, obj);
                }
                this.f.l(this);
                return this.A.F ? cn0.h : cn0.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.l.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof y21;
        cn0 cn0Var = cn0.i;
        x21 x21Var = this.r;
        if (!z) {
            el1 el1Var = (el1) objG;
            if (el1Var.b(obj) == cn0Var) {
                ec1.a(x21Var, obj, el1Var);
                return;
            }
            return;
        }
        y21 y21Var = (y21) objG;
        Object[] objArr = y21Var.b;
        long[] jArr = y21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        el1 el1Var2 = (el1) objArr[(i << 3) + i3];
                        if (el1Var2.b(obj) == cn0Var) {
                            ec1.a(x21Var, obj, el1Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof kr1;
        x21 x21Var = this.o;
        x21 x21Var2 = this.l;
        if (z) {
            y21 y21Var = ((kr1) set).f;
            Object[] objArr = y21Var.b;
            long[] jArr = y21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (x21Var2.c(obj) || x21Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (x21Var2.c(obj2) || x21Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.i) {
            se1 se1Var = this.v;
            boolean z = false;
            if (se1Var != null && (se1Var.h.get() != ue1.j || se1Var.i != ec1.e())) {
                AtomicReference atomicReference = se1Var.h;
                ue1 ue1Var = ue1.k;
                ue1 ue1Var2 = ue1.i;
                while (!atomicReference.compareAndSet(ue1Var, ue1Var2) && atomicReference.get() == ue1Var) {
                }
                se1Var.l.f.a(9);
                return false;
            }
            n();
            try {
                x21 x21Var = this.s;
                this.s = ec1.c();
                try {
                    he0 he0Var = this.A;
                    yw1 yw1Var = this.u;
                    pa1 pa1Var = he0Var.e.a;
                    if (!pa1Var.s()) {
                        ks.a("Expected applyChanges() to have been called");
                    }
                    if (x21Var.e > 0 || !he0Var.s.isEmpty()) {
                        he0Var.P = yw1Var;
                        try {
                            he0Var.n(x21Var, null);
                            he0Var.P = null;
                            z = !pa1Var.s();
                        } catch (Throwable th) {
                            he0Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.s = x21Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.j.f.g()) {
                        im1 im1Var = this.z;
                        try {
                            im1Var.g(this.j, this.A.z());
                            im1Var.b();
                        } finally {
                            im1Var.a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(kr1 kr1Var) {
        Object obj;
        while (true) {
            Object obj2 = this.h.get();
            if (obj2 == null || obj2.equals(tx.i)) {
                obj = kr1Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, kr1Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    h81.n(this.h, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = kr1Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.h;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.i) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void y(Object obj) {
        el1 el1VarX;
        int i;
        boolean z;
        he0 he0Var = this.A;
        if (he0Var.A <= 0 && (el1VarX = he0Var.x()) != null) {
            int i2 = el1VarX.b | 1;
            el1VarX.b = i2;
            if ((i2 & 32) == 0) {
                m21 m21Var = el1VarX.f;
                if (m21Var == null) {
                    m21Var = new m21();
                    el1VarX.f = m21Var;
                }
                int i3 = el1VarX.e;
                int iC = m21Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = m21Var.c[iC];
                }
                m21Var.b[iC] = obj;
                m21Var.c[iC] = i3;
                if (i == el1VarX.e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.y.p();
            if (z) {
                return;
            }
            if (obj instanceof d02) {
                ((d02) obj).f(1);
            }
            ec1.a(this.l, obj, el1VarX);
            if (obj instanceof h00) {
                h00 h00Var = (h00) obj;
                g00 g00VarH = h00Var.h();
                x21 x21Var = this.o;
                ec1.s(x21Var, obj);
                m21 m21Var2 = g00VarH.e;
                Object[] objArr = m21Var2.b;
                long[] jArr = m21Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    c02 c02Var = (c02) objArr[(i4 << 3) + i7];
                                    if (c02Var instanceof d02) {
                                        ((d02) c02Var).f(1);
                                    }
                                    ec1.a(x21Var, c02Var, obj);
                                }
                                j >>= i5;
                                i7++;
                                i5 = i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = g00VarH.f;
                x21 x21Var2 = el1VarX.g;
                if (x21Var2 == null) {
                    x21Var2 = new x21();
                    el1VarX.g = x21Var2;
                }
                x21Var2.n(h00Var, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.i) {
            try {
                u(obj);
                Object objG = this.o.g(obj);
                if (objG != null) {
                    if (objG instanceof y21) {
                        y21 y21Var = (y21) objG;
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
                                            u((h00) objArr[(i << 3) + i3]);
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
                    } else {
                        u((h00) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
