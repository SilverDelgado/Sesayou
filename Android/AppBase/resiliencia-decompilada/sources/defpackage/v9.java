package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v9 extends TextPaint {
    public s7 a;
    public r42 b;
    public byte c;
    public gw1 d;
    public vo e;
    public ak f;
    public h00 g;
    public hx1 h;
    public x30 i;

    public final s7 a() {
        s7 s7Var = this.a;
        if (s7Var != null) {
            return s7Var;
        }
        s7 s7Var2 = new s7(this);
        this.a = s7Var2;
        return s7Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().f(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public final void c(ak akVar, long j, float f) {
        if (akVar == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (akVar instanceof xy1) {
            d(ib1.n(f, ((xy1) akVar).a));
            return;
        }
        if (!(akVar instanceof bk)) {
            dk.n();
            return;
        }
        if (sm.d(this.f, akVar)) {
            hx1 hx1Var = this.h;
            if (!(hx1Var == null ? false : hx1.a(hx1Var.a, j))) {
                if (j != 9205357640488583168L) {
                    this.f = akVar;
                    this.h = new hx1(j);
                    this.g = jy1.b(new v8(akVar, j));
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f = akVar;
            this.h = new hx1(j);
            this.g = jy1.b(new v8(akVar, j));
        }
        s7 s7VarA = a();
        h00 h00Var = this.g;
        Shader shader = h00Var != null ? (Shader) h00Var.getValue() : null;
        s7VarA.d = shader;
        ((Paint) s7VarA.c).setShader(shader);
        this.e = null;
        p5.W(this, f);
    }

    public final void d(long j) {
        vo voVar = this.e;
        if ((voVar == null ? false : yb2.a(voVar.a, j)) || j == 16) {
            return;
        }
        this.e = new vo(j);
        setColor(to1.T(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(x30 x30Var) {
        if (x30Var == null || sm.d(this.i, x30Var)) {
            return;
        }
        this.i = x30Var;
        if (x30Var.equals(n70.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(x30Var instanceof x02)) {
            dk.n();
            return;
        }
        a().k(1);
        s7 s7VarA = a();
        x02 x02Var = (x02) x30Var;
        ((Paint) s7VarA.c).setStrokeWidth(x02Var.a);
        s7 s7VarA2 = a();
        ((Paint) s7VarA2.c).setStrokeMiter(x02Var.b);
        a().j(x02Var.d);
        a().i(x02Var.c);
        ((Paint) a().c).setPathEffect(null);
    }

    public final void f(gw1 gw1Var) {
        if (gw1Var == null || sm.d(this.d, gw1Var)) {
            return;
        }
        this.d = gw1Var;
        if (gw1Var.equals(gw1.d)) {
            clearShadowLayer();
            return;
        }
        gw1 gw1Var2 = this.d;
        float f = gw1Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (gw1Var2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), to1.T(this.d.a));
    }

    public final void g(r42 r42Var) {
        if (r42Var == null || sm.d(this.b, r42Var)) {
            return;
        }
        this.b = r42Var;
        int i = r42Var.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
