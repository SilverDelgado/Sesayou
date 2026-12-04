package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gf0 implements df0 {
    public static final AtomicBoolean w = new AtomicBoolean(true);
    public final im b;
    public final hm c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public long i;
    public int j;
    public byte k;
    public float l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public boolean t;
    public boolean u;
    public boolean v;

    public gf0(b5 b5Var, im imVar, hm hmVar) {
        this.b = imVar;
        this.c = hmVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", b5Var);
        this.d = renderNodeCreate;
        this.e = 0L;
        this.i = 0L;
        if (w.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                pm1.c(renderNodeCreate, pm1.a(renderNodeCreate));
                pm1.d(renderNodeCreate, pm1.b(renderNodeCreate));
            }
            om1.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        O(0);
        this.j = 0;
        this.k = (byte) 3;
        this.l = 1.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        long j = vo.b;
        this.q = j;
        this.r = j;
        this.s = 8.0f;
    }

    @Override // defpackage.df0
    public final void A(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.r = j;
            pm1.d(this.d, to1.T(j));
        }
    }

    @Override // defpackage.df0
    public final void B(float f) {
        this.o = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.df0
    public final Matrix C() {
        Matrix matrix = this.g;
        if (matrix == null) {
            matrix = new Matrix();
            this.g = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.df0
    public final void D(int i, int i2, long j) {
        int i3 = (int) (j >> 32);
        int i4 = (int) (4294967295L & j);
        this.d.setLeftTopRightBottom(i, i2, i + i3, i2 + i4);
        if (fm0.a(this.e, j)) {
            return;
        }
        if (this.m) {
            this.d.setPivotX(i3 / 2.0f);
            this.d.setPivotY(i4 / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.df0
    public final float E() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void F(float f) {
        this.s = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.df0
    public final float G() {
        return this.p;
    }

    @Override // defpackage.df0
    public final boolean H() {
        return this.d.isValid();
    }

    @Override // defpackage.df0
    public final float I() {
        return this.o;
    }

    @Override // defpackage.df0
    public final float J() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final int K() {
        return this.k;
    }

    @Override // defpackage.df0
    public final void L(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.m = true;
            this.d.setPivotX(((int) (this.e >> 32)) / 2.0f);
            this.d.setPivotY(((int) (4294967295L & this.e)) / 2.0f);
        } else {
            this.m = false;
            this.d.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.df0
    public final long M() {
        return this.q;
    }

    public final void N() {
        boolean z = this.t;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.u) {
            this.u = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.v) {
            this.v = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void O(int i) {
        RenderNode renderNode = this.d;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i = this.j;
        if (i != 1 && this.k == 3) {
            O(i);
        } else {
            O(1);
        }
    }

    @Override // defpackage.df0
    public final float a() {
        return this.l;
    }

    @Override // defpackage.df0
    public final void b() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.df0
    public final void c(float f) {
        this.l = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.df0
    public final float d() {
        return this.n;
    }

    @Override // defpackage.df0
    public final void e(float f) {
        this.p = f;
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
        return this.r;
    }

    @Override // defpackage.df0
    public final void j(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.q = j;
            pm1.c(this.d, to1.T(j));
        }
    }

    @Override // defpackage.df0
    public final void k(Outline outline, long j) {
        this.i = j;
        this.d.setOutline(outline);
        this.h = outline != null;
        N();
    }

    @Override // defpackage.df0
    public final void l() {
        P();
    }

    @Override // defpackage.df0
    public final void m(float f) {
        this.n = f;
        this.d.setScaleX(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.df0
    public final void n(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(wa2.F(i)));
        P();
    }

    @Override // defpackage.df0
    public final float o() {
        return this.s;
    }

    @Override // defpackage.df0
    public final void p() {
        om1.a(this.d);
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
        Canvas canvas = g4.a;
        DisplayListCanvas displayListCanvas = ((f4) fmVar).a;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.d);
    }

    @Override // defpackage.df0
    public final void t(boolean z) {
        this.t = z;
        N();
    }

    @Override // defpackage.df0
    public final int u() {
        return this.j;
    }

    @Override // defpackage.df0
    public final float v() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void w(yz yzVar, mq0 mq0Var, bf0 bf0Var, u3 u3Var) {
        Canvas canvasStart = this.d.start(Math.max((int) (this.e >> 32), (int) (this.i >> 32)), Math.max((int) (this.e & 4294967295L), (int) (this.i & 4294967295L)));
        try {
            f4 f4Var = this.b.a;
            Canvas canvas = f4Var.a;
            f4Var.a = canvasStart;
            hm hmVar = this.c;
            ke keVar = hmVar.g;
            long jG = wa2.G(this.e);
            gm gmVar = ((hm) keVar.i).f;
            yz yzVar2 = gmVar.a;
            mq0 mq0Var2 = gmVar.b;
            fm fmVarH = keVar.h();
            long jQ = keVar.q();
            bf0 bf0Var2 = (bf0) keVar.h;
            keVar.B(yzVar);
            keVar.C(mq0Var);
            keVar.A(f4Var);
            keVar.D(jG);
            keVar.h = bf0Var;
            f4Var.l();
            try {
                u3Var.k(hmVar);
                f4Var.i();
                keVar.B(yzVar2);
                keVar.C(mq0Var2);
                keVar.A(fmVarH);
                keVar.D(jQ);
                keVar.h = bf0Var2;
                f4Var.a = canvas;
                this.d.end(canvasStart);
            } catch (Throwable th) {
                f4Var.i();
                ke keVar2 = hmVar.g;
                keVar2.B(yzVar2);
                keVar2.C(mq0Var2);
                keVar2.A(fmVarH);
                keVar2.D(jQ);
                keVar2.h = bf0Var2;
                throw th;
            }
        } catch (Throwable th2) {
            this.d.end(canvasStart);
            throw th2;
        }
    }

    @Override // defpackage.df0
    public final ii x() {
        return null;
    }

    @Override // defpackage.df0
    public final void y(int i) {
        this.j = i;
        P();
    }

    @Override // defpackage.df0
    public final void z() {
        this.d.setRotation(0.0f);
    }
}
