package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m7 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public /* synthetic */ Object l;
    public Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m7(Object obj, Object obj2, Object obj3, Object obj4, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) throws Throwable {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                ((m7) p((gv) obj2, (i8) obj)).s(nc2Var);
                return sw.f;
            case 1:
                return ((m7) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 2:
                return ((m7) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 3:
                return ((m7) p((gv) obj2, (kd0) obj)).s(nc2Var);
            case 4:
                return ((m7) p((gv) obj2, (tw1) obj)).s(nc2Var);
            case 5:
                return ((m7) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 6:
                return ((m7) p((gv) obj2, (rw) obj)).s(nc2Var);
            default:
                return ((m7) p((gv) obj2, (rw) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.o;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                m7 m7Var = new m7((kd0) this.m, (n7) obj3, (vt0) obj2, gvVar, (byte) 0);
                m7Var.l = obj;
                return m7Var;
            case 1:
                return new m7(this.l, (la) this.m, (d31) obj3, (d31) obj2, gvVar, (byte) 1);
            case 2:
                return new m7((tr) this.l, (ScrollCaptureSession) this.m, (Rect) obj3, (Consumer) obj2, gvVar, (byte) 2);
            case 3:
                m7 m7Var2 = new m7((yl1) obj3, (ms1) obj2, gvVar);
                m7Var2.l = obj;
                return m7Var2;
            case 4:
                m7 m7Var3 = new m7((r80) this.m, (zz1) obj3, (Float) obj2, gvVar, (byte) 4);
                m7Var3.l = obj;
                return m7Var3;
            case 5:
                m7 m7Var4 = new m7((so1) this.m, (zl) obj3, (i) obj2, gvVar, (byte) 5);
                m7Var4.l = obj;
                return m7Var4;
            case 6:
                m7 m7Var5 = new m7((jh1) this.m, (pd0) obj3, (lv) obj2, gvVar, (byte) 6);
                m7Var5.l = obj;
                return m7Var5;
            default:
                return new m7((yl1) this.l, (ll1) this.m, (pu0) obj3, (ii2) obj2, gvVar, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x019a -> B:91:0x019b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x019e -> B:93:0x01a0). Please report as a decompilation issue!!! */
    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        kd0 kd0Var;
        Object obj2;
        yl1 yl1Var;
        y20 y20Var;
        gv gvVar;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        sw swVar = sw.f;
        Object obj3 = this.n;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (z) {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        oa1.s(obj);
                    }
                    return null;
                }
                oa1.s(obj);
                l7 l7Var = new l7((i8) this.l, (kd0) this.m, (n7) obj3, (vt0) obj4, (gv) null);
                this.k = true;
                if (p5.r(l7Var, this) == swVar) {
                    return swVar;
                }
                dk.d();
                return null;
            case 1:
                Object obj5 = this.l;
                la laVar = (la) this.m;
                boolean z2 = this.k;
                if (!z2) {
                    oa1.s(obj);
                    if (sm.d(obj5, laVar.e.getValue())) {
                        return nc2Var;
                    }
                    int i = na.a;
                    mb mbVar = (mb) ((d31) obj3).getValue();
                    this.k = true;
                    if (la.a(laVar, obj5, mbVar, this) == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                int i2 = na.a;
                kd0 kd0Var2 = (kd0) ((d31) obj4).getValue();
                if (kd0Var2 == null) {
                    return nc2Var;
                }
                kd0Var2.k(laVar.d());
                return nc2Var;
            case 2:
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    tr trVar = (tr) this.l;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.m;
                    Rect rect = (Rect) obj3;
                    bm0 bm0Var = new bm0(rect.left, rect.top, rect.right, rect.bottom);
                    this.k = true;
                    obj = trVar.a(scrollCaptureSession, bm0Var, this);
                    if (obj == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z3) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                ((Consumer) obj4).accept(t61.o((bm0) obj));
                return nc2Var;
            case 3:
                yl1 yl1Var2 = (yl1) obj3;
                boolean z4 = this.k;
                if (!z4) {
                    oa1.s(obj);
                    kd0Var = (kd0) this.l;
                    obj2 = yl1Var2.f;
                    if (!(obj2 instanceof x20) || (obj2 instanceof u20)) {
                        return nc2Var;
                    }
                    v20 v20Var = obj2 instanceof v20 ? (v20) obj2 : null;
                    if (v20Var != null) {
                        kd0Var.k(v20Var);
                    }
                    ik ikVar = ((ms1) obj4).z;
                    if (ikVar != null) {
                        this.l = kd0Var;
                        this.m = yl1Var2;
                        this.k = true;
                        obj = ikVar.l(this);
                        if (obj == swVar) {
                            return swVar;
                        }
                        yl1Var = yl1Var2;
                    } else {
                        yl1Var = yl1Var2;
                        y20Var = null;
                    }
                    yl1Var.f = y20Var;
                    obj2 = yl1Var2.f;
                    if (obj2 instanceof x20) {
                        return nc2Var;
                    }
                    return nc2Var;
                }
                if (!z4) {
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yl1Var = (yl1) this.m;
                kd0Var = (kd0) this.l;
                oa1.s(obj);
                y20Var = (y20) obj;
                yl1Var.f = y20Var;
                obj2 = yl1Var2.f;
                if (obj2 instanceof x20) {
                    return nc2Var;
                }
                return nc2Var;
            case 4:
                zz1 zz1Var = (zz1) obj3;
                boolean z5 = this.k;
                if (!z5) {
                    oa1.s(obj);
                    int iOrdinal = ((tw1) this.l).ordinal();
                    if (iOrdinal == 0) {
                        r80 r80Var = (r80) this.m;
                        this.k = true;
                        return r80Var.c(zz1Var, this) == swVar ? swVar : nc2Var;
                    }
                    if (iOrdinal == 1) {
                        return nc2Var;
                    }
                    if (iOrdinal == 2) {
                        Float f = (Float) obj4;
                        if (f == qk.w) {
                            throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                        }
                        zz1Var.h(null, f);
                        return nc2Var;
                    }
                    dk.n();
                } else {
                    if (z5) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 5:
                boolean z6 = this.k;
                if (!z6) {
                    oa1.s(obj);
                    gw gwVarU = ((rw) this.l).k().u(o3.F);
                    gwVarU.getClass();
                    kw kwVar = (kw) gwVarU;
                    so1 so1Var = (so1) this.m;
                    iw iwVarM = d91.M(kwVar, new b92(kwVar));
                    iw iwVarQ = iwVarM.q(new u72(iwVarM, so1Var.h));
                    zl zlVar = (zl) obj3;
                    this.l = zlVar;
                    this.k = true;
                    obj = wi2.G(iwVarQ, (i) obj4, this);
                    if (obj == swVar) {
                        return swVar;
                    }
                    gvVar = zlVar;
                } else {
                    if (!z6) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gvVar = (gv) this.l;
                    oa1.s(obj);
                }
                gvVar.h(obj);
                return nc2Var;
            case 6:
                jh1 jh1Var = (jh1) this.m;
                boolean z7 = this.k;
                if (!z7) {
                    oa1.s(obj);
                    k32 k32Var = new k32((rw) this.l, (pd0) obj3, (lv) obj4, new wi1(jh1Var), null);
                    this.k = true;
                    return vy0.d(jh1Var, k32Var, this) == swVar ? swVar : nc2Var;
                }
                if (z7) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                ii2 ii2Var = (ii2) obj4;
                pu0 pu0Var = (pu0) obj3;
                ll1 ll1Var = (ll1) this.m;
                boolean z8 = this.k;
                try {
                    if (!z8) {
                        oa1.s(obj);
                        x01 x01Var = (x01) ((yl1) this.l).f;
                        if (x01Var != null) {
                            x01Var.g = p5.b(ll1Var.x);
                        }
                        this.k = true;
                        kl1 kl1Var = new kl1(ll1Var, null);
                        iw iwVar = this.g;
                        iwVar.getClass();
                        Object objG = wi2.G(ll1Var.a, new l7(ll1Var, kl1Var, vy0.x(iwVar), null), this);
                        if (objG != swVar) {
                            objG = nc2Var;
                        }
                        if (objG != swVar) {
                            objG = nc2Var;
                        }
                        if (objG == swVar) {
                            return swVar;
                        }
                    } else {
                        if (!z8) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                    }
                    pu0Var.g().f(ii2Var);
                    return nc2Var;
                } catch (Throwable th) {
                    pu0Var.g().f(ii2Var);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m7(Object obj, Object obj2, Object obj3, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(yl1 yl1Var, ms1 ms1Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 3;
        this.n = yl1Var;
        this.o = ms1Var;
    }
}
