package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h00 extends d02 implements wz1 {
    public final zc0 g;
    public final v01 h;
    public g00 i = new g00(dy1.h().g());

    public h00(zc0 zc0Var, v01 v01Var) {
        this.g = zc0Var;
        this.h = v01Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.i;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        this.i = (g00) e02Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final g00 g(g00 g00Var, ux1 ux1Var, boolean z, zc0 zc0Var) {
        g00 g00Var2;
        v01 v01Var;
        int i;
        if (g00Var.c(this, ux1Var)) {
            if (z) {
                f31 f31VarA = jy1.a();
                Object[] objArr = f31VarA.f;
                int i2 = f31VarA.h;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((ge0) objArr[i3]).b();
                }
                try {
                    m21 m21Var = g00Var.e;
                    ke keVar = jy1.a;
                    cm0 cm0Var = (cm0) keVar.f();
                    if (cm0Var == null) {
                        cm0Var = new cm0();
                        keVar.z(cm0Var);
                    }
                    int i4 = cm0Var.a;
                    Object[] objArr2 = m21Var.b;
                    int[] iArr = m21Var.c;
                    long[] jArr = m21Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        c02 c02Var = (c02) objArr2[i9];
                                        i = i6;
                                        cm0Var.a = i4 + iArr[i9];
                                        kd0 kd0VarE = ux1Var.e();
                                        if (kd0VarE != null) {
                                            kd0VarE.k(c02Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    cm0Var.a = i4;
                } finally {
                    Object[] objArr3 = f31VarA.f;
                    int i10 = f31VarA.h;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((ge0) objArr3[i11]).a();
                    }
                }
            }
            return g00Var;
        }
        m21 m21Var2 = new m21();
        ke keVar2 = jy1.a;
        cm0 cm0Var2 = (cm0) keVar2.f();
        if (cm0Var2 == null) {
            cm0Var2 = new cm0();
            keVar2.z(cm0Var2);
        }
        int i12 = cm0Var2.a;
        f31 f31VarA2 = jy1.a();
        Object[] objArr4 = f31VarA2.f;
        int i13 = f31VarA2.h;
        for (int i14 = 0; i14 < i13; i14++) {
            ((ge0) objArr4[i14]).b();
        }
        try {
            cm0Var2.a = i12 + 1;
            Object objO = ib1.o(new f00(this, cm0Var2, m21Var2, i12, (byte) 0), zc0Var);
            cm0Var2.a = i12;
            Object[] objArr5 = f31VarA2.f;
            int i15 = f31VarA2.h;
            for (int i16 = 0; i16 < i15; i16++) {
                ((ge0) objArr5[i16]).a();
            }
            Object obj = dy1.c;
            synchronized (obj) {
                try {
                    ux1 ux1VarH = dy1.h();
                    Object obj2 = g00Var.f;
                    if (obj2 == g00.h || (v01Var = this.h) == null || !v01Var.r(objO, obj2)) {
                        g00 g00Var3 = this.i;
                        synchronized (obj) {
                            e02 e02VarK = dy1.k(g00Var3, this);
                            e02VarK.a(g00Var3);
                            e02VarK.a = ux1VarH.g();
                            g00Var2 = (g00) e02VarK;
                            g00Var2.e = m21Var2;
                            g00Var2.g = g00Var2.d(this, ux1VarH);
                            g00Var2.f = objO;
                        }
                        return g00Var2;
                    }
                    g00Var.e = m21Var2;
                    g00Var.g = g00Var.d(this, ux1VarH);
                    g00Var2 = g00Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            cm0 cm0Var3 = (cm0) jy1.a.f();
            if (cm0Var3 == null || cm0Var3.a != 0) {
                return g00Var2;
            }
            dy1.h().m();
            synchronized (obj) {
                ux1 ux1VarH2 = dy1.h();
                g00Var2.c = ux1VarH2.g();
                g00Var2.d = ux1VarH2.h();
                return g00Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = f31VarA2.f;
            int i17 = f31VarA2.h;
            for (int i18 = 0; i18 < i17; i18++) {
                ((ge0) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        kd0 kd0VarE = dy1.h().e();
        if (kd0VarE != null) {
            kd0VarE.k(this);
        }
        ux1 ux1VarH = dy1.h();
        return g((g00) dy1.g(this.i, ux1VarH), ux1VarH, true, this.g).f;
    }

    public final g00 h() {
        ux1 ux1VarH = dy1.h();
        return g((g00) dy1.g(this.i, ux1VarH), ux1VarH, false, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        g00 g00Var = (g00) dy1.f(this.i);
        sb.append(g00Var.c(this, dy1.h()) ? String.valueOf(g00Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
