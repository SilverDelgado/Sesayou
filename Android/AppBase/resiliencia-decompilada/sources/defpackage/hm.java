package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hm implements w30 {
    public final gm f;
    public final ke g;
    public s7 h;
    public s7 i;

    public hm() {
        b00 b00Var = p5.c;
        gm gmVar = new gm();
        gmVar.a = b00Var;
        gmVar.b = mq0.f;
        gmVar.c = q50.a;
        gmVar.d = 0L;
        this.f = gmVar;
        this.g = new ke(this);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public static s7 a(hm hmVar, long j, x30 x30Var, int i) {
        s7 s7VarE = hmVar.e(x30Var);
        Paint paint = (Paint) s7VarE.c;
        long jB = to1.b(paint.getColor());
        int i2 = vo.h;
        if (!yb2.a(jB, j)) {
            s7VarE.g(j);
        }
        if (((Shader) s7VarE.d) != null) {
            s7VarE.d = null;
            paint.setShader(null);
        }
        if (!sm.d((ii) s7VarE.e, null)) {
            s7VarE.h(null);
        }
        if (s7VarE.b != i) {
            s7VarE.f(i);
        }
        if (paint.isFilterBitmap()) {
            return s7VarE;
        }
        paint.setFilterBitmap(true);
        return s7VarE;
    }

    @Override // defpackage.w30
    public final ke C() {
        return this.g;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    @Override // defpackage.w30
    public final void L(long j, long j2, long j3, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.f.c.p(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), a(this, j, n70.a, i));
    }

    @Override // defpackage.w30
    public final void N(d7 d7Var, long j, long j2, long j3, float f, ii iiVar, int i) {
        this.f.c.e(d7Var, j, j2, j3, c(null, n70.a, f, iiVar, 3, i));
    }

    @Override // defpackage.w30
    public final void W(a8 a8Var, long j, x30 x30Var) {
        this.f.c.h(a8Var, a(this, j, x30Var, 3));
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.a.b();
    }

    public final s7 c(ak akVar, x30 x30Var, float f, ii iiVar, int i, int i2) {
        s7 s7VarE = e(x30Var);
        Paint paint = (Paint) s7VarE.c;
        if (akVar != null) {
            akVar.a(f, d(), s7VarE);
        } else {
            if (((Shader) s7VarE.d) != null) {
                s7VarE.d = null;
                paint.setShader(null);
            }
            long jB = to1.b(paint.getColor());
            long j = vo.b;
            if (!yb2.a(jB, j)) {
                s7VarE.g(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                s7VarE.e(f);
            }
        }
        if (!sm.d((ii) s7VarE.e, iiVar)) {
            s7VarE.h(iiVar);
        }
        if (s7VarE.b != i) {
            s7VarE.f(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return s7VarE;
        }
        paint.setFilterBitmap(true ^ (i2 == 0));
        return s7VarE;
    }

    public final s7 e(x30 x30Var) {
        if (sm.d(x30Var, n70.a)) {
            s7 s7Var = this.h;
            if (s7Var != null) {
                return s7Var;
            }
            s7 s7VarH = d91.h();
            s7VarH.k(0);
            this.h = s7VarH;
            return s7VarH;
        }
        if (!(x30Var instanceof x02)) {
            dk.n();
            return null;
        }
        s7 s7VarH2 = this.i;
        if (s7VarH2 == null) {
            s7VarH2 = d91.h();
            s7VarH2.k(1);
            this.i = s7VarH2;
        }
        Paint paint = (Paint) s7VarH2.c;
        float strokeWidth = paint.getStrokeWidth();
        x02 x02Var = (x02) x30Var;
        float f = x02Var.a;
        if (strokeWidth != f) {
            paint.setStrokeWidth(f);
        }
        int iB = s7VarH2.b();
        int i = x02Var.c;
        if (iB != i) {
            s7VarH2.i(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = x02Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iC = s7VarH2.c();
        int i2 = x02Var.d;
        if (iC == i2) {
            return s7VarH2;
        }
        s7VarH2.j(i2);
        return s7VarH2;
    }

    @Override // defpackage.w30
    public final void g(a8 a8Var, ak akVar, float f, x30 x30Var, int i) {
        this.f.c.h(a8Var, c(akVar, x30Var, f, null, i, 1));
    }

    @Override // defpackage.w30
    public final mq0 getLayoutDirection() {
        return this.f.b;
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.a.l();
    }

    @Override // defpackage.w30
    public final void q(float f, long j, long j2) {
        this.f.c.d(f, j2, a(this, j, n70.a, 3));
    }

    @Override // defpackage.w30
    public final void q0(long j, float f, float f2, long j2, long j3, x30 x30Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f.c.t(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, a(this, j, x30Var, 3));
    }

    @Override // defpackage.w30
    public final void v(long j, long j2, long j3, long j4) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f.c.j(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, n70.a, 3));
    }
}
