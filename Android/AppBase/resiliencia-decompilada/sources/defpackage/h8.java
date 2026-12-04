package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h8 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h8(Object obj, Object obj2, byte b) {
        super(1);
        this.g = b;
        this.i = obj;
        this.h = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        ol1 ol1Var;
        switch (this.g) {
            case 0:
                return new tk0((cu0) this.i, new g8((i8) this.h, (byte) 0));
            case 1:
                tk0 tk0Var = (tk0) this.i;
                synchronized (tk0Var.c) {
                    try {
                        tk0Var.e = true;
                        f31 f31Var = tk0Var.d;
                        Object[] objArr = f31Var.f;
                        int i = f31Var.h;
                        for (int i2 = 0; i2 < i; i2++) {
                            i71 i71Var = (i71) ((fg2) objArr[i2]).get();
                            if (i71Var != null && (ol1Var = i71Var.b) != null) {
                                ol1Var.closeConnection();
                                i71Var.b = null;
                            }
                        }
                        tk0Var.d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n62 n62Var = ((i8) this.h).g;
                n62Var.b.set(null);
                n62Var.a.g();
                return nc2.a;
            case 2:
                di1 di1Var = (di1) this.i;
                di1Var.setPositionProvider((gi1) this.h);
                di1Var.r();
                return new m8((byte) 0);
            case 3:
                aa aaVar = (aa) this.i;
                ba baVar = (ba) this.h;
                synchronized (aaVar.j) {
                    aaVar.l.remove(baVar);
                }
                return nc2.a;
            case 4:
                ((Choreographer) ((ca) this.i).g).removeFrameCallback((ba) this.h);
                return nc2.a;
            case 5:
                pf1 pf1Var = (pf1) this.i;
                float fG = ((ru) this.h).c.g();
                ((of1) obj).f(pf1Var);
                pf1Var.k0(xl0.c(0L, pf1Var.j), fG, null);
                return nc2.a;
            case 6:
                of1.m((of1) obj, (pf1) this.i, ((ki) this.h).t);
                return nc2.a;
            case 7:
                of1.m((of1) obj, (pf1) this.i, ((bx1) this.h).E);
                return nc2.a;
            default:
                ds dsVar = (ds) obj;
                uq uqVar = (uq) this.h;
                ri2 ri2Var = (ri2) this.i;
                if (!ri2Var.h) {
                    pu0 pu0Var = dsVar.c;
                    View view = dsVar.a;
                    su0 su0VarG = pu0Var.g();
                    ri2Var.j = uqVar;
                    if (ri2Var.i == null) {
                        if (sm.d(Looper.myLooper(), view.getHandler().getLooper())) {
                            ri2Var.i = su0VarG;
                            su0VarG.a(ri2Var);
                        } else {
                            view.post(new t5(ri2Var, su0VarG, (byte) 4));
                        }
                    } else if (su0VarG.h.compareTo(iu0.h) >= 0) {
                        ri2Var.g.A(new uq(-1723985096, true, new j6(ri2Var, dsVar, uqVar)));
                    }
                }
                return nc2.a;
        }
    }
}
