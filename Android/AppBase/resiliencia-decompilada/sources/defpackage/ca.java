package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ca implements gw {
    public final /* synthetic */ byte f;
    public final Object g;
    public final Object h;

    public ca(fl1 fl1Var) {
        this.f = (byte) 1;
        this.g = fl1Var;
        this.h = new mg((byte) 0);
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return d91.E(this, hwVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    public final Object a(gv gvVar, kd0 kd0Var) {
        re1 re1Var;
        boolean z;
        Object objU;
        switch (this.f) {
            case 0:
                aa aaVar = (aa) this.h;
                zl zlVar = new zl(1, p5.E(gvVar));
                zlVar.v();
                ba baVar = new ba(zlVar, this, kd0Var);
                if (sm.d(aaVar.h, (Choreographer) this.g)) {
                    synchronized (aaVar.j) {
                        aaVar.l.add(baVar);
                        if (!aaVar.o) {
                            aaVar.o = true;
                            aaVar.h.postFrameCallback(aaVar.p);
                        }
                        break;
                    }
                    zlVar.x(new h8(aaVar, baVar, (byte) 3));
                } else {
                    ((Choreographer) this.g).postFrameCallback(baVar);
                    zlVar.x(new h8(this, baVar, (byte) 4));
                }
                return zlVar.u();
            case 1:
                zl zlVar2 = new zl(1, p5.E(gvVar));
                zlVar2.v();
                mg mgVar = (mg) this.h;
                yj yjVar = new yj();
                yjVar.a = zlVar2;
                yjVar.b = kd0Var;
                zlVar2.x(new zj(mgVar.d(yjVar, (fl1) this.g), (byte) 0));
                return zlVar2.u();
            default:
                if (gvVar instanceof re1) {
                    re1Var = (re1) gvVar;
                    int i = re1Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        re1Var.l = i - Integer.MIN_VALUE;
                    } else {
                        re1Var = new re1(this, gvVar);
                    }
                } else {
                    re1Var = new re1(this, gvVar);
                }
                Object obj = re1Var.j;
                sw swVar = sw.f;
                int i2 = re1Var.l;
                byte b = 2;
                if (i2 == 0) {
                    oa1.s(obj);
                    gq0 gq0Var = (gq0) this.h;
                    re1Var.i = kd0Var;
                    re1Var.l = 1;
                    synchronized (gq0Var.b) {
                        z = gq0Var.a;
                    }
                    if (z) {
                        objU = nc2.a;
                    } else {
                        zl zlVar3 = new zl(1, p5.E(re1Var));
                        zlVar3.v();
                        synchronized (gq0Var.b) {
                            ((ArrayList) gq0Var.c).add(zlVar3);
                        }
                        zlVar3.x(new aw(gq0Var, zlVar3, b));
                        objU = zlVar3.u();
                        if (objU != swVar) {
                            objU = nc2.a;
                        }
                    }
                    if (objU != swVar) {
                    }
                    return swVar;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        oa1.s(obj);
                        return obj;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kd0Var = re1Var.i;
                oa1.s(obj);
                ca caVar = (ca) this.g;
                re1Var.i = null;
                re1Var.l = 2;
                Object objA = caVar.a(re1Var, kd0Var);
                if (objA != swVar) {
                    return objA;
                }
                return swVar;
        }
    }

    @Override // defpackage.gw
    public hw getKey() {
        return o3.Y;
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return d91.M(this, iwVar);
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return d91.w(this, hwVar);
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return od0Var.g(obj, this);
    }

    public ca(ca caVar) {
        this.f = (byte) 2;
        this.g = caVar;
        this.h = new gq0();
    }

    public ca(Choreographer choreographer, aa aaVar) {
        this.f = (byte) 0;
        this.g = choreographer;
        this.h = aaVar;
    }
}
