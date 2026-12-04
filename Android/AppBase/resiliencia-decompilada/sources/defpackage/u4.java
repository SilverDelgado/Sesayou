package defpackage;

import android.content.Context;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends fq0 implements kd0 {
    public static final u4 A;
    public static final u4 B;
    public static final u4 C;
    public static final u4 D;
    public static final u4 E;
    public static final u4 F;
    public static final u4 G;
    public static final u4 H;
    public static final u4 I;
    public static final u4 J;
    public static final u4 K;
    public static final u4 h;
    public static final u4 i;
    public static final u4 j;
    public static final u4 k;
    public static final u4 l;
    public static final u4 m;
    public static final u4 n;
    public static final u4 o;
    public static final u4 p;
    public static final u4 q;
    public static final u4 r;
    public static final u4 s;
    public static final u4 t;
    public static final u4 u;
    public static final u4 v;
    public static final u4 w;
    public static final u4 x;
    public static final u4 y;
    public static final u4 z;
    public final /* synthetic */ byte g;

    static {
        int i2 = 1;
        h = new u4(i2, (byte) 0);
        i = new u4(i2, (byte) 1);
        j = new u4(i2, (byte) 2);
        k = new u4(i2, (byte) 3);
        l = new u4(i2, (byte) 4);
        m = new u4(i2, (byte) 5);
        n = new u4(i2, (byte) 6);
        o = new u4(i2, (byte) 7);
        p = new u4(i2, (byte) 8);
        q = new u4(i2, (byte) 9);
        r = new u4(i2, (byte) 10);
        s = new u4(i2, (byte) 11);
        t = new u4(i2, (byte) 12);
        u = new u4(i2, (byte) 13);
        v = new u4(i2, (byte) 14);
        w = new u4(i2, (byte) 15);
        x = new u4(i2, (byte) 16);
        y = new u4(i2, (byte) 17);
        z = new u4(i2, (byte) 18);
        A = new u4(i2, (byte) 19);
        B = new u4(i2, (byte) 20);
        C = new u4(i2, (byte) 21);
        D = new u4(i2, (byte) 22);
        E = new u4(i2, (byte) 23);
        F = new u4(i2, (byte) 24);
        G = new u4(i2, (byte) 25);
        H = new u4(i2, (byte) 26);
        I = new u4(i2, (byte) 27);
        J = new u4(i2, (byte) 28);
        K = new u4(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4(int i2, byte b) {
        super(i2);
        this.g = b;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0 A[LOOP:0: B:45:0x009a->B:55:0x00d0, LOOP_END] */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return Boolean.valueOf(((tu1) obj).k().f.c(xu1.B));
            case 2:
                xe1 xe1Var = (xe1) obj;
                k40 k40Var = r5.a;
                xe1Var.getClass();
                p5.T(xe1Var, k40Var);
                return ((Context) p5.T(xe1Var, r5.b)).getResources();
            case 3:
                return Boolean.valueOf(((tu1) obj).k().f.c(xu1.B));
            case 4:
                hp0[] hp0VarArr = zu1.a;
                ((bv1) obj).a(xu1.y, nc2Var);
                return nc2Var;
            case 5:
                ((Number) obj).longValue();
                return nc2Var;
            case 6:
                return nc2Var;
            case 7:
                hp0[] hp0VarArr2 = zu1.a;
                ((bv1) obj).a(xu1.x, nc2Var);
                return nc2Var;
            case EstadoUi.Error.$stable /* 8 */:
                return nc2Var;
            case 9:
                long jA = vo.a(((vo) obj).a, fp.x);
                return new rb(vo.c(jA), vo.g(jA), vo.f(jA), vo.d(jA));
            case 10:
                ((Number) obj).longValue();
                return nc2Var;
            case 11:
                zr zrVar = (zr) obj;
                dr0 dr0Var = zrVar instanceof dr0 ? (dr0) zrVar : null;
                if (dr0Var != null && dr0Var.S) {
                    kk0.b("Apply is called on deactivated node " + zrVar);
                }
                return nc2Var;
            case 12:
                return Boolean.valueOf(!(((n01) obj) instanceof es));
            case 13:
                float[] fArr = ((wy0) obj).a;
                return nc2Var;
            case 14:
                float[] fArr2 = ((wy0) obj).a;
                return nc2Var;
            case ab1.f /* 15 */:
                return Boolean.valueOf(wi2.k(obj));
            case 16:
                long j2 = ((g92) obj).a;
                return new pb(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            case 17:
                pb pbVar = (pb) obj;
                return new g92((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
            case 18:
                return qk.S(0.0f, 0.0f, null, 7);
            case 19:
                return nc2Var;
            case 20:
                return nc2Var;
            case 21:
                return nc2Var;
            case 22:
                w30.E((w30) obj, vo.f, 0L, 126);
                return nc2Var;
            case 23:
                rf1 rf1Var = (rf1) obj;
                if (rf1Var.z()) {
                    ox0 ox0Var = rf1Var.g;
                    if (!ox0Var.p) {
                        kd0 kd0VarD = rf1Var.f.d();
                        x21 x21Var = ox0Var.s;
                        if (kd0VarD != null) {
                            ox0Var.t0(rf1Var, 9223372034707292159L, 0L);
                            ox0Var.l = kd0VarD;
                        } else if (x21Var != null) {
                            Object[] objArr = x21Var.c;
                            long[] jArr = x21Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j3 = jArr[i2];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            if ((255 & j3) < 128) {
                                                ox0Var.E0((y21) objArr[(i2 << 3) + i4]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i3 == 8) {
                                            if (i2 != length) {
                                                i2++;
                                            }
                                        }
                                    } else if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                            x21Var.a();
                        }
                    }
                }
                return nc2Var;
            case 24:
                ob1 ob1Var = ((s61) obj).Q;
                if (ob1Var != null) {
                    ((ef0) ob1Var).c();
                }
                return nc2Var;
            case 25:
                s61 s61Var = (s61) obj;
                dr0 dr0Var2 = s61Var.t;
                try {
                    if (s61Var.z()) {
                        s61Var.r1(true);
                        break;
                    }
                    return nc2Var;
                } catch (Throwable th) {
                    dr0Var2.Y(th);
                    throw null;
                }
            case 26:
                v71 v71Var = (v71) obj;
                if (v71Var.z()) {
                    v71Var.f.J();
                }
                return nc2Var;
            case 27:
                dr0 dr0Var3 = (dr0) obj;
                if (dr0Var3.H()) {
                    dr0Var3.U(false);
                }
                return nc2Var;
            case 28:
                dr0 dr0Var4 = (dr0) obj;
                if (dr0Var4.H()) {
                    dr0Var4.U(false);
                }
                return nc2Var;
            default:
                dr0 dr0Var5 = (dr0) obj;
                if (dr0Var5.H()) {
                    dr0Var5.S(false);
                }
                return nc2Var;
        }
    }
}
