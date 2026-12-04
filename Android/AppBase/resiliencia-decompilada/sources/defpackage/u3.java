package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.CancellationSignal;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u3 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u3(Object obj, byte b) {
        super(1);
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) throws IllegalAccessException, InvocationTargetException {
        byte b = this.g;
        int i = 0;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                v3 v3Var = (v3) obj;
                er0 er0Var = (er0) obj2;
                if (v3Var.X() != Integer.MAX_VALUE) {
                    if (v3Var.a().b) {
                        v3Var.r();
                    }
                    for (Map.Entry entry : v3Var.a().i.entrySet()) {
                        er0Var.a((q3) entry.getKey(), ((Number) entry.getValue()).intValue(), v3Var.o());
                    }
                    s61 s61Var = v3Var.o().v;
                    s61Var.getClass();
                    while (!s61Var.equals(er0Var.a.o())) {
                        for (q3 q3Var : er0Var.b(s61Var).keySet()) {
                            er0Var.a(q3Var, er0Var.c(s61Var, q3Var), s61Var);
                        }
                        s61Var = s61Var.v;
                        s61Var.getClass();
                    }
                }
                return nc2Var;
            case 1:
                return Boolean.valueOf(((t90) obj).L0(((c90) obj2).a));
            case 2:
                lx0 lx0Var = (lx0) obj;
                b5 b5Var = ((o4) obj2).u;
                if (b5Var.getInsetsListener().l.g() > 0) {
                    d21 d21Var = yh2.a;
                    lx0Var.f = true;
                    ox0 ox0Var = lx0Var.i;
                    lq0 lq0VarW0 = ox0Var.w0();
                    if (xl0.a(lx0Var.g, 9223372034707292159L)) {
                        lx0Var.g = d91.P(lq0VarW0.c(0L));
                        lx0Var.h = lq0VarW0.Q();
                    }
                    ox0Var.y0().K.b();
                    long jQ = lq0VarW0.Q();
                    x21 x21Var = b5Var.getInsetsListener().k;
                    int i2 = (int) (jQ >> 32);
                    int i3 = (int) (jQ & 4294967295L);
                    for (wh2 wh2Var : yh2.b) {
                        Object objG = x21Var.g(wh2Var);
                        objG.getClass();
                        li2 li2Var = (li2) objG;
                        yh2.a(lx0Var, ((xh2) wh2Var).c, li2Var.h, i2, i3);
                        if (((Boolean) li2Var.b.getValue()).booleanValue()) {
                            yh2.a(lx0Var, li2Var.f, li2Var.j, i2, i3);
                            yh2.a(lx0Var, li2Var.g, li2Var.k, i2, i3);
                        }
                        yh2.a(lx0Var, ((xh2) wh2Var).d, li2Var.i, i2, i3);
                    }
                    q21 q21Var = b5Var.getInsetsListener().m;
                    if (q21Var.i()) {
                        py1 py1Var = b5Var.getInsetsListener().n;
                        Object[] objArr = q21Var.a;
                        int i4 = q21Var.b;
                        while (i < i4) {
                            d31 d31Var = (d31) objArr[i];
                            rk0 rk0Var = (rk0) py1Var.get(i);
                            Rect rect = (Rect) d31Var.getValue();
                            lx0Var.a(rk0Var.b(), rect.left);
                            lx0Var.a(rk0Var.d(), rect.top);
                            lx0Var.a(rk0Var.c(), rect.right);
                            lx0Var.a(rk0Var.a(), rect.bottom);
                            i++;
                        }
                    }
                }
                return nc2Var;
            case 3:
                return Boolean.valueOf(((vl0) obj2).a(((tu1) obj).f));
            case 4:
                return Boolean.valueOf(yi.G((tu1) obj, (Resources) obj2));
            case 5:
                return Boolean.valueOf(sm.d(obj, obj2));
            case 6:
                fr0 fr0Var = (fr0) obj;
                ((h) obj2).k(fr0Var);
                fr0Var.a();
                return nc2Var;
            case 7:
                rb rbVar = (rb) obj;
                float f = rbVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = rbVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = rbVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = rbVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new vo(vo.a(to1.a(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, fp.x), (dp) obj2));
            case EstadoUi.Error.$stable /* 8 */:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) obj2).cancel();
                }
                return nc2Var;
            case 9:
                return new g6((u10) obj2, (byte) 4);
            case 10:
                o20 o20Var = (o20) obj;
                if (!o20Var.f.s) {
                    return z92.g;
                }
                o20 o20Var2 = o20Var.u;
                z92 z92Var = z92.f;
                if (o20Var2 != null) {
                    u3 u3Var = new u3((p1) obj2, (byte) 10);
                    if (u3Var.k(o20Var2) == z92Var) {
                        qa1.o(o20Var2, u3Var);
                    }
                }
                o20Var.u = null;
                o20Var.t = null;
                return z92Var;
            case 11:
                if (ve0.b.compareAndSet(false, true)) {
                    ((ik) obj2).c(nc2Var);
                }
                return nc2Var;
            case 12:
                w30 w30Var = (w30) obj;
                bf0 bf0Var = (bf0) obj2;
                a8 a8Var = bf0Var.l;
                if (bf0Var.n && bf0Var.w && a8Var != null) {
                    ke keVarC = w30Var.C();
                    long jQ2 = keVarC.q();
                    keVarC.h().l();
                    try {
                        ((ke) ((p1) keVarC.g).g).h().s(a8Var);
                        bf0Var.c(w30Var);
                    } finally {
                        hz1.u(keVarC, jQ2);
                    }
                } else {
                    bf0Var.c(w30Var);
                }
                return nc2Var;
            case 13:
                w30 w30Var2 = (w30) obj;
                fm fmVarH = w30Var2.C().h();
                od0 od0Var = ((ef0) obj2).i;
                if (od0Var != null) {
                    od0Var.g(fmVarH, (bf0) w30Var2.C().h);
                }
                return nc2Var;
            case 14:
                id2 id2Var = (id2) obj;
                lf0 lf0Var = (lf0) obj2;
                lf0Var.g(id2Var);
                kd0 kd0Var = lf0Var.i;
                if (kd0Var != null) {
                    kd0Var.k(id2Var);
                }
                return nc2Var;
            case ab1.f /* 15 */:
                i71 i71Var = (i71) obj;
                ol1 ol1Var = i71Var.b;
                if (ol1Var != null) {
                    ol1Var.closeConnection();
                    i71Var.b = null;
                }
                tk0 tk0Var = (tk0) obj2;
                f31 f31Var = tk0Var.d;
                Object[] objArr2 = f31Var.f;
                int i5 = f31Var.h;
                while (true) {
                    if (i >= i5) {
                        i = -1;
                    } else if (!sm.d((fg2) objArr2[i], i71Var)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    f31Var.k(i);
                }
                if (f31Var.h == 0) {
                    tk0Var.b.a();
                }
                return nc2Var;
            case 16:
                ((f31) obj2).b((n01) obj);
                return Boolean.TRUE;
            case 17:
                hp0[] hp0VarArr = zu1.a;
                ((bv1) obj).a(xu1.a, d91.C((String) obj2));
                return nc2Var;
            case 18:
                ((List) obj).add((Float) ((vs0) obj2).a());
                return true;
            case 19:
                yn1 yn1Var = (yn1) obj;
                hw1 hw1Var = (hw1) obj2;
                yn1Var.j(yn1Var.r.b() * 3.0f);
                yn1Var.k(hw1Var.a);
                yn1Var.f(hw1Var.b);
                yn1Var.e(hw1Var.c);
                yn1Var.m(hw1Var.d);
                return nc2Var;
            case 20:
                yn1 yn1Var2 = (yn1) obj;
                bx1 bx1Var = (bx1) obj2;
                yn1Var2.h(bx1Var.t);
                yn1Var2.i(bx1Var.u);
                yn1Var2.c(bx1Var.v);
                yn1Var2.j(bx1Var.w);
                float f8 = bx1Var.x;
                if (yn1Var2.m != f8) {
                    yn1Var2.f |= 2048;
                    yn1Var2.m = f8;
                }
                yn1Var2.n(bx1Var.y);
                yn1Var2.k(bx1Var.z);
                yn1Var2.f(bx1Var.A);
                yn1Var2.e(bx1Var.B);
                yn1Var2.m(bx1Var.C);
                byte b2 = bx1Var.D;
                if (yn1Var2.t != b2) {
                    yn1Var2.f |= 524288;
                    yn1Var2.t = b2;
                }
                return nc2Var;
            default:
                Throwable th = (Throwable) obj;
                s22 s22Var = (s22) obj2;
                zl zlVar = s22Var.h;
                if (zlVar != null) {
                    zlVar.m(th);
                }
                s22Var.h = null;
                return nc2Var;
        }
    }
}
