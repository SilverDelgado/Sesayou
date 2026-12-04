package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kf0 implements df0 {
    public static final jf0 w = new jf0();
    public final t30 b;
    public final im c;
    public final cf2 d;
    public final Resources e;
    public final Rect f;
    public Paint g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public byte n;
    public int o;
    public float p;
    public boolean q;
    public float r;
    public float s;
    public float t;
    public long u;
    public long v;

    public kf0(t30 t30Var) {
        im imVar = new im();
        hm hmVar = new hm();
        this.b = t30Var;
        this.c = imVar;
        cf2 cf2Var = new cf2(t30Var, imVar, hmVar);
        this.d = cf2Var;
        this.e = t30Var.getResources();
        this.f = new Rect();
        t30Var.addView(cf2Var);
        cf2Var.setClipBounds(null);
        this.j = 0L;
        View.generateViewId();
        this.n = (byte) 3;
        this.o = 0;
        this.p = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        long j = vo.b;
        this.u = j;
        this.v = j;
    }

    @Override // defpackage.df0
    public final void A(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            this.d.setOutlineSpotShadowColor(to1.T(j));
        }
    }

    @Override // defpackage.df0
    public final void B(float f) {
        this.s = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.df0
    public final Matrix C() {
        return this.d.getMatrix();
    }

    @Override // defpackage.df0
    public final void D(int i, int i2, long j) {
        boolean zA = fm0.a(this.j, j);
        cf2 cf2Var = this.d;
        if (zA) {
            int i3 = this.h;
            if (i3 != i) {
                cf2Var.offsetLeftAndRight(i - i3);
            }
            int i4 = this.i;
            if (i4 != i2) {
                cf2Var.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (this.m || cf2Var.getClipToOutline()) {
                this.k = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            cf2Var.layout(i, i2, i + i5, i2 + i6);
            this.j = j;
            if (this.q) {
                cf2Var.setPivotX(i5 / 2.0f);
                cf2Var.setPivotY(i6 / 2.0f);
            }
        }
        this.h = i;
        this.i = i2;
    }

    @Override // defpackage.df0
    public final float E() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void F(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.df0
    public final float G() {
        return this.t;
    }

    @Override // defpackage.df0
    public final float I() {
        return this.s;
    }

    @Override // defpackage.df0
    public final float J() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final int K() {
        return this.n;
    }

    @Override // defpackage.df0
    public final void L(long j) {
        long j2 = 9223372034707292159L & j;
        cf2 cf2Var = this.d;
        if (j2 != 9205357640488583168L) {
            this.q = false;
            cf2Var.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            cf2Var.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                cf2Var.resetPivot();
                return;
            }
            this.q = true;
            cf2Var.setPivotX(((int) (this.j >> 32)) / 2.0f);
            cf2Var.setPivotY(((int) (this.j & 4294967295L)) / 2.0f);
        }
    }

    @Override // defpackage.df0
    public final long M() {
        return this.u;
    }

    public final void N(int i) {
        Paint paint = this.g;
        cf2 cf2Var = this.d;
        boolean z = true;
        if (i == 1) {
            cf2Var.setLayerType(2, paint);
        } else if (i == 2) {
            cf2Var.setLayerType(0, paint);
            z = false;
        } else {
            cf2Var.setLayerType(0, paint);
        }
        cf2Var.setCanUseCompositingLayer$ui_graphics(z);
    }

    public final void O() {
        int i = this.o;
        if (i != 1 && this.n == 3) {
            N(i);
        } else {
            N(1);
        }
    }

    @Override // defpackage.df0
    public final float a() {
        return this.p;
    }

    @Override // defpackage.df0
    public final void b() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.df0
    public final void c(float f) {
        this.p = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.df0
    public final float d() {
        return this.r;
    }

    @Override // defpackage.df0
    public final void e(float f) {
        this.t = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.df0
    public final float f() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void g() {
        this.d.setTranslationY(0.0f);
    }

    @Override // defpackage.df0
    public final void h() {
        this.d.setRotationY(0.0f);
    }

    @Override // defpackage.df0
    public final long i() {
        return this.v;
    }

    @Override // defpackage.df0
    public final void j(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.u = j;
            this.d.setOutlineAmbientShadowColor(to1.T(j));
        }
    }

    @Override // defpackage.df0
    public final void k(Outline outline, long j) {
        cf2 cf2Var = this.d;
        cf2Var.j = outline;
        cf2Var.invalidateOutline();
        if ((this.m || cf2Var.getClipToOutline()) && outline != null) {
            cf2Var.setClipToOutline(true);
            if (this.m) {
                this.m = false;
                this.k = true;
            }
        }
        this.l = outline != null;
    }

    @Override // defpackage.df0
    public final void l() {
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setColorFilter(null);
        O();
    }

    @Override // defpackage.df0
    public final void m(float f) {
        this.r = f;
        this.d.setScaleX(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.df0
    public final void n(int i) {
        this.n = i;
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(wa2.F(i)));
        O();
    }

    @Override // defpackage.df0
    public final float o() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.df0
    public final void p() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.df0
    public final float q() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void r() {
        this.d.setTranslationX(0.0f);
    }

    @Override // defpackage.df0
    public final void s(fm fmVar) {
        Rect rect;
        boolean z = this.k;
        cf2 cf2Var = this.d;
        if (z) {
            if ((this.m || cf2Var.getClipToOutline()) && !this.l) {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = cf2Var.getWidth();
                rect.bottom = cf2Var.getHeight();
            } else {
                rect = null;
            }
            cf2Var.setClipBounds(rect);
        }
        Canvas canvas = g4.a;
        if (((f4) fmVar).a.isHardwareAccelerated()) {
            this.b.a(fmVar, cf2Var, cf2Var.getDrawingTime());
        }
    }

    @Override // defpackage.df0
    public final void t(boolean z) {
        boolean z2 = false;
        this.m = z && !this.l;
        this.k = true;
        if (z && this.l) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }

    @Override // defpackage.df0
    public final int u() {
        return this.o;
    }

    @Override // defpackage.df0
    public final float v() {
        return 0.0f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.df0
    public final void w(yz yzVar, mq0 mq0Var, bf0 bf0Var, u3 u3Var) {
        cf2 cf2Var = this.d;
        ViewParent parent = cf2Var.getParent();
        t30 t30Var = this.b;
        if (parent == null) {
            t30Var.addView(cf2Var);
        }
        cf2Var.l = yzVar;
        cf2Var.m = mq0Var;
        cf2Var.n = u3Var;
        cf2Var.o = bf0Var;
        if (cf2Var.isAttachedToWindow()) {
            cf2Var.setVisibility(4);
            cf2Var.setVisibility(0);
            try {
                f4 f4Var = this.c.a;
                jf0 jf0Var = w;
                Canvas canvas = f4Var.a;
                f4Var.a = jf0Var;
                t30Var.a(f4Var, cf2Var, cf2Var.getDrawingTime());
                f4Var.a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // defpackage.df0
    public final ii x() {
        return null;
    }

    @Override // defpackage.df0
    public final void y(int i) {
        this.o = i;
        O();
    }

    @Override // defpackage.df0
    public final void z() {
        this.d.setRotation(0.0f);
    }
}
