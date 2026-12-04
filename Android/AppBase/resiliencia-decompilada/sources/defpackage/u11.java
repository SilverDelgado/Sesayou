package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u11 extends wr {
    public final x21 b;
    public final ArrayList c;
    public final y21 d;
    public final x21 e;
    public final r81 f;

    public u11() {
        super((byte) 1);
        this.b = ec1.c();
        this.c = new ArrayList();
        y21 y21Var = jr1.a;
        this.d = new y21();
        this.e = new x21();
        u7 u7Var = new u7(this, (byte) 11);
        dy1.b(dy1.a);
        synchronized (dy1.c) {
            dy1.h = oo.p0(dy1.h, u7Var);
        }
        this.f = new r81(u7Var);
    }

    @Override // defpackage.wr
    public final void c(lv1 lv1Var) {
        this.c.add(new s11(lv1Var));
    }

    @Override // defpackage.wr
    public final void d() {
        synchronized (this.a) {
            try {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    t11 t11Var = (t11) arrayList.get(i);
                    if (t11Var instanceof r11) {
                        ec1.a(this.b, ((r11) t11Var).a, ((r11) t11Var).b);
                    } else {
                        if (!(t11Var instanceof s11)) {
                            throw new aq();
                        }
                        ec1.s(this.b, ((s11) t11Var).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.clear();
    }

    @Override // defpackage.wr
    public final void e() {
        this.f.a();
        this.c.clear();
        this.e.a();
        synchronized (this.a) {
            this.b.a();
        }
    }

    @Override // defpackage.wr
    public final kd0 h(lv1 lv1Var) {
        x21 x21Var = this.e;
        kd0 hVar = (kd0) x21Var.g(lv1Var);
        if (hVar == null) {
            hVar = new h((Object) this, (Object) lv1Var, (byte) 12);
            int iF = x21Var.f(lv1Var);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = x21Var.c;
            Object obj = objArr[iF];
            x21Var.b[iF] = lv1Var;
            objArr[iF] = hVar;
        }
        return hVar;
    }

    @Override // defpackage.wr
    public final void i(um umVar) {
        this.e.l(umVar);
        c(umVar);
        d();
    }
}
