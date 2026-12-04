package defpackage;

import java.util.Arrays;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rt1 extends wr {
    public static final ob r = new ob(0.0f);
    public static final ob s = new ob(1.0f);
    public final jd1 b;
    public final jd1 c;
    public Object d;
    public r92 e;
    public long f;
    public final ht1 g;
    public final fd1 h;
    public zl i;
    public final s31 j;
    public final p31 k;
    public long l;
    public final q21 m;
    public jt1 n;
    public final it1 o;
    public float p;
    public final it1 q;

    /* JADX WARN: Type inference failed for: r4v6, types: [it1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [it1] */
    public rt1(w31 w31Var) {
        super((byte) 2);
        this.b = u71.m(w31Var);
        this.c = u71.m(w31Var);
        this.d = w31Var;
        final byte b = 0;
        this.g = new ht1(this, b);
        this.h = new fd1(0.0f);
        this.j = new s31();
        this.k = new p31();
        this.l = Long.MIN_VALUE;
        this.m = new q21();
        this.o = new kd0(this) { // from class: it1
            public final /* synthetic */ rt1 g;

            {
                this.g = this;
            }

            @Override // defpackage.kd0
            public final Object k(Object obj) {
                byte b2 = b;
                nc2 nc2Var = nc2.a;
                rt1 rt1Var = this.g;
                long jLongValue = ((Long) obj).longValue();
                switch (b2) {
                    case 0:
                        rt1Var.l = jLongValue;
                        break;
                    default:
                        long j = jLongValue - rt1Var.l;
                        rt1Var.l = jLongValue;
                        long jQ = vy0.Q(j / ((double) rt1Var.p));
                        q21 q21Var = rt1Var.m;
                        if (q21Var.i()) {
                            Object[] objArr = q21Var.a;
                            int i = q21Var.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                jt1 jt1Var = (jt1) objArr[i3];
                                rt1.p(jt1Var, jQ);
                                jt1Var.c = true;
                            }
                            r92 r92Var = rt1Var.e;
                            if (r92Var != null) {
                                r92Var.o();
                            }
                            int i4 = q21Var.b;
                            Object[] objArr2 = q21Var.a;
                            am0 am0VarL = za1.L(0, i4);
                            int i5 = am0VarL.f;
                            int i6 = am0VarL.g;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((jt1) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            kf.g0(objArr2, i4 - i2, i4);
                            q21Var.b -= i2;
                        }
                        jt1 jt1Var2 = rt1Var.n;
                        if (jt1Var2 != null) {
                            jt1Var2.g = rt1Var.f;
                            rt1.p(jt1Var2, jQ);
                            rt1Var.t(jt1Var2.d);
                            if (jt1Var2.d == 1.0f) {
                                rt1Var.n = null;
                            }
                            rt1Var.s();
                        }
                        break;
                }
                return nc2Var;
            }
        };
        final byte b2 = 1;
        this.q = new kd0(this) { // from class: it1
            public final /* synthetic */ rt1 g;

            {
                this.g = this;
            }

            @Override // defpackage.kd0
            public final Object k(Object obj) {
                byte b3 = b2;
                nc2 nc2Var = nc2.a;
                rt1 rt1Var = this.g;
                long jLongValue = ((Long) obj).longValue();
                switch (b3) {
                    case 0:
                        rt1Var.l = jLongValue;
                        break;
                    default:
                        long j = jLongValue - rt1Var.l;
                        rt1Var.l = jLongValue;
                        long jQ = vy0.Q(j / ((double) rt1Var.p));
                        q21 q21Var = rt1Var.m;
                        if (q21Var.i()) {
                            Object[] objArr = q21Var.a;
                            int i = q21Var.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                jt1 jt1Var = (jt1) objArr[i3];
                                rt1.p(jt1Var, jQ);
                                jt1Var.c = true;
                            }
                            r92 r92Var = rt1Var.e;
                            if (r92Var != null) {
                                r92Var.o();
                            }
                            int i4 = q21Var.b;
                            Object[] objArr2 = q21Var.a;
                            am0 am0VarL = za1.L(0, i4);
                            int i5 = am0VarL.f;
                            int i6 = am0VarL.g;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((jt1) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            kf.g0(objArr2, i4 - i2, i4);
                            q21Var.b -= i2;
                        }
                        jt1 jt1Var2 = rt1Var.n;
                        if (jt1Var2 != null) {
                            jt1Var2.g = rt1Var.f;
                            rt1.p(jt1Var2, jQ);
                            rt1Var.t(jt1Var2.d);
                            if (jt1Var2.d == 1.0f) {
                                rt1Var.n = null;
                            }
                            rt1Var.s();
                        }
                        break;
                }
                return nc2Var;
            }
        };
    }

    public static void p(jt1 jt1Var, long j) {
        long j2 = jt1Var.a + j;
        jt1Var.a = j2;
        long j3 = jt1Var.h;
        if (j2 >= j3) {
            jt1Var.d = 1.0f;
            return;
        }
        yd2 yd2Var = jt1Var.b;
        ob obVar = jt1Var.e;
        if (yd2Var == null) {
            float f = j2 / j3;
            jt1Var.d = (f * 1.0f) + ((1.0f - f) * obVar.a(0));
            return;
        }
        ob obVar2 = jt1Var.f;
        if (obVar2 == null) {
            obVar2 = r;
        }
        jt1Var.d = za1.l(((ob) yd2Var.p(j2, obVar, s, obVar2)).a(0), 0.0f, 1.0f);
    }

    @Override // defpackage.wr
    public final Object f() {
        return this.c.getValue();
    }

    @Override // defpackage.wr
    public final void j(Object obj) {
        this.c.setValue(obj);
    }

    @Override // defpackage.wr
    public final void k(r92 r92Var) {
        r92 r92Var2 = this.e;
        if (r92Var2 != null && r92Var != r92Var2) {
            ni1.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.e + ", new instance: " + r92Var);
        }
        this.e = r92Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[Catch: all -> 0x009a, LOOP:1: B:14:0x0037->B:26:0x007e, LOOP_END, TryCatch #0 {all -> 0x009a, blocks: (B:4:0x0010, B:8:0x001a, B:27:0x0084, B:29:0x008c, B:34:0x009c, B:31:0x0091, B:11:0x002b, B:14:0x0037, B:16:0x004c, B:18:0x0058, B:20:0x0062, B:22:0x0072, B:26:0x007e, B:35:0x00a1), top: B:40:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0084 A[EDGE_INSN: B:47:0x0084->B:27:0x0084 BREAK  A[LOOP:1: B:14:0x0037->B:26:0x007e], SYNTHETIC] */
    @Override // defpackage.wr
    public final void l() {
        int i;
        this.e = null;
        ry1 ry1Var = (ry1) w92.b.getValue();
        synchronized (ry1Var.g) {
            try {
                f31 f31Var = ry1Var.f;
                int i2 = f31Var.h;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = f31Var.f;
                    if (i3 < i2) {
                        qy1 qy1Var = (qy1) objArr[i3];
                        m21 m21Var = (m21) qy1Var.f.l(this);
                        if (m21Var == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = m21Var.b;
                            int[] iArr = m21Var.c;
                            long[] jArr = m21Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i5 != length) {
                                            break;
                                            break;
                                        } else {
                                            i5++;
                                            i3 = i;
                                        }
                                    } else {
                                        int i6 = 8;
                                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                                        int i8 = 0;
                                        while (i8 < i7) {
                                            if ((j & 255) < 128) {
                                                int i9 = (i5 << 3) + i8;
                                                Object obj = objArr2[i9];
                                                int i10 = iArr[i9];
                                                qy1Var.c(this, obj);
                                            }
                                            j >>= i6;
                                            i8++;
                                            i6 = i6;
                                        }
                                        if (i7 != i6) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!qy1Var.f.j()) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = f31Var.f;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i11 = i2 - i4;
                        Arrays.fill(objArr, i11, i2, (Object) null);
                        f31Var.h = i11;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object m(hv hvVar) {
        float fN = dw1.n(hvVar.f());
        nc2 nc2Var = nc2.a;
        if (fN <= 0.0f) {
            n();
            return nc2Var;
        }
        this.p = fN;
        Object objA = vy0.x(hvVar.f()).a(hvVar, this.q);
        return objA == sw.f ? objA : nc2Var;
    }

    public final void n() {
        r92 r92Var = this.e;
        if (r92Var != null) {
            r92Var.c();
        }
        this.m.d();
        if (this.n != null) {
            this.n = null;
            t(1.0f);
            s();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    public final void o() {
        r92 r92Var = this.e;
        if (r92Var == null) {
            return;
        }
        jt1 jt1Var = this.n;
        if (jt1Var == null) {
            if (this.f > 0) {
                fd1 fd1Var = this.h;
                if (fd1Var.g() == 1.0f || sm.d(this.c.getValue(), this.b.getValue())) {
                    jt1Var = null;
                } else {
                    jt1 jt1Var2 = new jt1();
                    jt1Var2.d = fd1Var.g();
                    long j = this.f;
                    jt1Var2.g = j;
                    jt1Var2.h = vy0.Q((1.0d - ((double) fd1Var.g())) * j);
                    jt1Var2.e.e(0, fd1Var.g());
                    jt1Var = jt1Var2;
                }
            } else {
                jt1Var = null;
            }
        }
        if (jt1Var != null) {
            jt1Var.g = this.f;
            this.m.a(jt1Var);
            r92Var.m(jt1Var);
        }
        this.n = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(hv hvVar) {
        mt1 mt1Var;
        if (hvVar instanceof mt1) {
            mt1Var = (mt1) hvVar;
            int i = mt1Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                mt1Var.k = i - Integer.MIN_VALUE;
            } else {
                mt1Var = new mt1(this, hvVar);
            }
        } else {
            mt1Var = new mt1(this, hvVar);
        }
        iw iwVar = mt1Var.g;
        Object obj = mt1Var.i;
        int i2 = mt1Var.k;
        q21 q21Var = this.m;
        nc2 nc2Var = nc2.a;
        Object obj2 = sw.f;
        if (i2 == 0) {
            oa1.s(obj);
            if (q21Var.h() && this.n == null) {
                return nc2Var;
            }
            iwVar.getClass();
            if (dw1.n(iwVar) == 0.0f) {
                n();
                this.l = Long.MIN_VALUE;
                return nc2Var;
            }
            if (this.l == Long.MIN_VALUE) {
                mt1Var.k = 1;
                iwVar.getClass();
                if (vy0.x(iwVar).a(mt1Var, this.o) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        do {
            if (!q21Var.i() && this.n == null) {
                this.l = Long.MIN_VALUE;
                return nc2Var;
            }
            mt1Var.k = 2;
        } while (m(mt1Var) != obj2);
        return obj2;
    }

    public final Object r(float f, Object obj, m22 m22Var) {
        if (0.0f > f || f > 1.0f) {
            ni1.a("Expecting fraction between 0 and 1. Got " + f);
        }
        r92 r92Var = this.e;
        if (r92Var != null) {
            Object objA = p31.a(this.k, new ot1(obj, this.b.getValue(), this, r92Var, f, null), m22Var);
            if (objA == sw.f) {
                return objA;
            }
        }
        return nc2.a;
    }

    public final void s() {
        r92 r92Var = this.e;
        if (r92Var == null) {
            return;
        }
        r92Var.l(vy0.Q(((double) this.h.g()) * ((Number) r92Var.l.getValue()).longValue()));
    }

    public final void t(float f) {
        this.h.h(f);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(hv hvVar) {
        pt1 pt1Var;
        Object value;
        Object obj;
        if (hvVar instanceof pt1) {
            pt1Var = (pt1) hvVar;
            int i = pt1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                pt1Var.l = i - Integer.MIN_VALUE;
            } else {
                pt1Var = new pt1(this, hvVar);
            }
        } else {
            pt1Var = new pt1(this, hvVar);
        }
        Object obj2 = pt1Var.j;
        int i2 = pt1Var.l;
        s31 s31Var = this.j;
        sw swVar = sw.f;
        if (i2 == 0) {
            oa1.s(obj2);
            value = this.b.getValue();
            pt1Var.i = value;
            pt1Var.l = 1;
            if (s31Var.d(pt1Var) != swVar) {
            }
            return swVar;
        }
        if (i2 == 1) {
            Object obj3 = pt1Var.i;
            oa1.s(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = pt1Var.i;
            oa1.s(obj2);
        }
        if (sm.d(obj2, obj)) {
            return nc2.a;
        }
        this.l = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        pt1Var.i = value;
        pt1Var.l = 2;
        zl zlVar = new zl(1, p5.E(pt1Var));
        zlVar.v();
        this.i = zlVar;
        s31Var.b(null);
        Object objU = zlVar.u();
        if (objU != swVar) {
            obj = value;
            obj2 = objU;
            if (sm.d(obj2, obj)) {
                return nc2.a;
            }
            this.l = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return swVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0084, please report this as an issue */
    public final Object v(hv hvVar) {
        qt1 qt1Var;
        Object value;
        Object obj;
        if (hvVar instanceof qt1) {
            qt1Var = (qt1) hvVar;
            int i = qt1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                qt1Var.l = i - Integer.MIN_VALUE;
            } else {
                qt1Var = new qt1(this, hvVar);
            }
        } else {
            qt1Var = new qt1(this, hvVar);
        }
        Object obj2 = qt1Var.j;
        int i2 = qt1Var.l;
        s31 s31Var = this.j;
        sw swVar = sw.f;
        if (i2 == 0) {
            oa1.s(obj2);
            value = this.b.getValue();
            qt1Var.i = value;
            qt1Var.l = 1;
            if (s31Var.d(qt1Var) != swVar) {
            }
            return swVar;
        }
        if (i2 == 1) {
            Object obj3 = qt1Var.i;
            oa1.s(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = qt1Var.i;
            oa1.s(obj2);
        }
        if (!sm.d(obj2, obj)) {
            this.l = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return nc2.a;
        if (!sm.d(value, this.d)) {
            qt1Var.i = value;
            qt1Var.l = 2;
            zl zlVar = new zl(1, p5.E(qt1Var));
            zlVar.v();
            this.i = zlVar;
            s31Var.b(null);
            Object objU = zlVar.u();
            if (objU != swVar) {
                obj = value;
                obj2 = objU;
                if (!sm.d(obj2, obj)) {
                    this.l = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return swVar;
        }
        s31Var.b(null);
        return nc2.a;
    }
}
