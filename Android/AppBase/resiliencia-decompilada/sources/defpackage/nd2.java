package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nd2 extends id2 {
    public final lf0 b;
    public boolean c;
    public final s30 d;
    public zc0 e;
    public final jd1 f;
    public ii g;
    public final jd1 h;
    public long i;
    public float j;
    public float k;
    public final md2 l;

    public nd2(lf0 lf0Var) {
        this.b = lf0Var;
        lf0Var.i = new md2(this, (byte) 0);
        this.c = true;
        this.d = new s30();
        this.e = ws.s;
        this.f = u71.m(null);
        this.h = u71.m(new hx1(0L));
        this.i = 9205357640488583168L;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = new md2(this, (byte) 1);
    }

    @Override // defpackage.id2
    public final void a(w30 w30Var) {
        e(w30Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    public final void e(w30 w30Var, float f, ii iiVar) {
        int i;
        ii iiVar2;
        d7 d7VarD;
        char c;
        long j;
        long jB;
        ii iiVar3;
        int i2;
        int i3;
        lf0 lf0Var = this.b;
        boolean z = lf0Var.d;
        jd1 jd1Var = this.f;
        if (!z || lf0Var.e == 16) {
            i = 0;
        } else {
            ii iiVar4 = (ii) jd1Var.getValue();
            int i4 = rd2.a;
            if (!(iiVar4 instanceof ii) ? iiVar4 == null : (i3 = iiVar4.c) == 5 || i3 == 3) {
                i = 0;
            } else if (!(iiVar instanceof ii) ? iiVar == null : (i2 = iiVar.c) == 5 || i2 == 3) {
                i = 0;
            } else {
                i = 1;
            }
        }
        boolean z2 = this.c;
        s30 s30Var = this.d;
        if (z2 || !hx1.a(this.i, w30Var.d())) {
            if (i == 1) {
                jB = lf0Var.e;
                int i5 = rd2.a;
                if (vo.c(jB) != 1.0f) {
                    jB = vo.b(1.0f, jB);
                }
                iiVar2 = new ii(5, jB);
            } else {
                iiVar2 = null;
            }
            this.g = iiVar2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (w30Var.d() >> 32));
            jd1 jd1Var2 = this.h;
            this.j = fIntBitsToFloat / Float.intBitsToFloat((int) (((hx1) jd1Var2.getValue()).a >> 32));
            this.k = Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)) / Float.intBitsToFloat((int) (((hx1) jd1Var2.getValue()).a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (w30Var.d() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (w30Var.d() & 4294967295L))))) & 4294967295L);
            mq0 layoutDirection = w30Var.getLayoutDirection();
            d7VarD = s30Var.a;
            f4 f4Var = s30Var.b;
            if (d7VarD != null || f4Var == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i6 = (int) (jCeil >> 32);
                Bitmap bitmap = d7VarD.a;
                c = ' ';
                j = 4294967295L;
                if (i6 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || s30Var.d != i) {
                }
                s30Var.c = jCeil;
                hm hmVar = s30Var.e;
                gm gmVar = hmVar.f;
                long jG = wa2.G(jCeil);
                yz yzVar = gmVar.a;
                mq0 mq0Var = gmVar.b;
                fm fmVar = gmVar.c;
                f4 f4Var2 = f4Var;
                long j2 = gmVar.d;
                gmVar.a = w30Var;
                gmVar.b = layoutDirection;
                gmVar.c = f4Var2;
                gmVar.d = jG;
                f4Var2.l();
                w30.E(hmVar, vo.b, 0L, 62);
                this.l.k(hmVar);
                f4Var2.i();
                gmVar.a = yzVar;
                gmVar.b = mq0Var;
                gmVar.c = fmVar;
                gmVar.d = j2;
                d7VarD.a.prepareToDraw();
                this.c = false;
                this.i = w30Var.d();
            }
            d7VarD = p5.d((int) (jCeil >> c), (int) (jCeil & j), i);
            Canvas canvas = g4.a;
            f4Var = new f4();
            f4Var.a = new Canvas(sm.e(d7VarD));
            s30Var.a = d7VarD;
            s30Var.b = f4Var;
            s30Var.d = i;
            s30Var.c = jCeil;
            hm hmVar2 = s30Var.e;
            gm gmVar2 = hmVar2.f;
            long jG2 = wa2.G(jCeil);
            yz yzVar2 = gmVar2.a;
            mq0 mq0Var2 = gmVar2.b;
            fm fmVar2 = gmVar2.c;
            f4 f4Var3 = f4Var;
            long j3 = gmVar2.d;
            gmVar2.a = w30Var;
            gmVar2.b = layoutDirection;
            gmVar2.c = f4Var3;
            gmVar2.d = jG2;
            f4Var3.l();
            w30.E(hmVar2, vo.b, 0L, 62);
            this.l.k(hmVar2);
            f4Var3.i();
            gmVar2.a = yzVar2;
            gmVar2.b = mq0Var2;
            gmVar2.c = fmVar2;
            gmVar2.d = j3;
            d7VarD.a.prepareToDraw();
            this.c = false;
            this.i = w30Var.d();
        } else {
            d7 d7Var = s30Var.a;
            if (i != (d7Var != null ? d7Var.a() : 0)) {
                if (i == 1) {
                    jB = lf0Var.e;
                    int i7 = rd2.a;
                    if (vo.c(jB) != 1.0f) {
                        jB = vo.b(1.0f, jB);
                    }
                    iiVar2 = new ii(5, jB);
                } else {
                    iiVar2 = null;
                }
                this.g = iiVar2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (w30Var.d() >> 32));
                jd1 jd1Var3 = this.h;
                this.j = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((hx1) jd1Var3.getValue()).a >> 32));
                this.k = Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)) / Float.intBitsToFloat((int) (((hx1) jd1Var3.getValue()).a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (w30Var.d() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (w30Var.d() & 4294967295L))))) & 4294967295L);
                mq0 layoutDirection2 = w30Var.getLayoutDirection();
                d7VarD = s30Var.a;
                f4 f4Var4 = s30Var.b;
                if (d7VarD != null) {
                    c = ' ';
                    j = 4294967295L;
                    d7VarD = p5.d((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    Canvas canvas2 = g4.a;
                    f4Var4 = new f4();
                    f4Var4.a = new Canvas(sm.e(d7VarD));
                    s30Var.a = d7VarD;
                    s30Var.b = f4Var4;
                    s30Var.d = i;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    d7VarD = p5.d((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    Canvas canvas3 = g4.a;
                    f4Var4 = new f4();
                    f4Var4.a = new Canvas(sm.e(d7VarD));
                    s30Var.a = d7VarD;
                    s30Var.b = f4Var4;
                    s30Var.d = i;
                }
                s30Var.c = jCeil2;
                hm hmVar3 = s30Var.e;
                gm gmVar3 = hmVar3.f;
                long jG3 = wa2.G(jCeil2);
                yz yzVar3 = gmVar3.a;
                mq0 mq0Var3 = gmVar3.b;
                fm fmVar3 = gmVar3.c;
                f4 f4Var5 = f4Var4;
                long j4 = gmVar3.d;
                gmVar3.a = w30Var;
                gmVar3.b = layoutDirection2;
                gmVar3.c = f4Var5;
                gmVar3.d = jG3;
                f4Var5.l();
                w30.E(hmVar3, vo.b, 0L, 62);
                this.l.k(hmVar3);
                f4Var5.i();
                gmVar3.a = yzVar3;
                gmVar3.b = mq0Var3;
                gmVar3.c = fmVar3;
                gmVar3.d = j4;
                d7VarD.a.prepareToDraw();
                this.c = false;
                this.i = w30Var.d();
            }
        }
        if (iiVar != null) {
            iiVar3 = iiVar;
        } else {
            iiVar3 = ((ii) jd1Var.getValue()) != null ? (ii) jd1Var.getValue() : this.g;
        }
        d7 d7Var2 = s30Var.a;
        if (d7Var2 == null) {
            kk0.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        w30.R(w30Var, d7Var2, s30Var.c, 0L, f, iiVar3, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: \n\tviewportWidth: ");
        jd1 jd1Var = this.h;
        sb.append(Float.intBitsToFloat((int) (((hx1) jd1Var.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((hx1) jd1Var.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
