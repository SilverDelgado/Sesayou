package defpackage;

import android.graphics.Path;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wd1 extends id2 {
    public ak b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public ak g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public x02 q;
    public final a8 r;
    public a8 s;
    public a8 t;
    public final Lazy u;

    public wd1() {
        int i = rd2.a;
        this.d = t50.f;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        a8 a8VarA = c8.a();
        this.r = a8VarA;
        this.s = a8VarA;
        this.u = to1.F(rt0.g, ws.p);
    }

    @Override // defpackage.id2
    public final void a(w30 w30Var) {
        w30 w30Var2;
        x02 x02Var;
        if (this.n) {
            u71.t(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        ak akVar = this.b;
        if (akVar != null) {
            w30Var2 = w30Var;
            w30.t(w30Var2, this.s, akVar, this.c, null, 56);
        } else {
            w30Var2 = w30Var;
        }
        ak akVar2 = this.g;
        if (akVar2 != null) {
            x02 x02Var2 = this.q;
            if (this.o || x02Var2 == null) {
                x02 x02Var3 = new x02(this.f, this.j, this.h, this.i, 16);
                this.q = x02Var3;
                this.o = false;
                x02Var = x02Var3;
            } else {
                x02Var = x02Var2;
            }
            w30.t(w30Var2, this.s, akVar2, this.e, x02Var, 48);
        }
    }

    public final void e() {
        float f = this.k;
        a8 a8Var = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = a8Var;
            return;
        }
        a8 a8Var2 = this.s;
        if (a8Var2 != a8Var) {
            Path.FillType fillType = a8Var2.a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z = fillType == fillType2;
            this.s.a.rewind();
            Path path = this.s.a;
            if (!z) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        } else {
            this.s = c8.a();
        }
        Lazy lazy = this.u;
        ((b8) lazy.getValue()).a.setPath(a8Var.a, false);
        float length = ((b8) lazy.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((b8) lazy.getValue()).a(f4, f5, this.s);
            return;
        }
        a8 a8VarA = this.t;
        if (a8VarA == null) {
            a8VarA = c8.a();
            this.t = a8VarA;
        }
        a8VarA.e();
        ((b8) lazy.getValue()).a(f4, length, a8VarA);
        a8.a(this.s, a8VarA);
        a8VarA.e();
        ((b8) lazy.getValue()).a(0.0f, f5, a8VarA);
        a8.a(this.s, a8VarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
