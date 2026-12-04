package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 implements df0 {
    public final im b;
    public final hm c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public float i;
    public byte j;
    public float k;
    public float l;
    public float m;
    public long n;
    public long o;
    public float p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;

    public if0() {
        im imVar = new im();
        hm hmVar = new hm();
        this.b = imVar;
        this.c = hmVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.d = renderNode;
        this.e = 0L;
        renderNode.setClipToBounds(false);
        O(renderNode, 0);
        this.i = 1.0f;
        this.j = (byte) 3;
        this.k = 1.0f;
        this.l = 1.0f;
        long j = vo.b;
        this.n = j;
        this.o = j;
        this.p = 8.0f;
        this.t = 0;
    }

    @Override // defpackage.df0
    public final void A(long j) {
        this.o = j;
        this.d.setSpotShadowColor(to1.T(j));
    }

    @Override // defpackage.df0
    public final void B(float f) {
        this.l = f;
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
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = wa2.G(j);
    }

    @Override // defpackage.df0
    public final float E() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void F(float f) {
        this.p = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.df0
    public final float G() {
        return this.m;
    }

    @Override // defpackage.df0
    public final boolean H() {
        return this.d.hasDisplayList();
    }

    @Override // defpackage.df0
    public final float I() {
        return this.l;
    }

    @Override // defpackage.df0
    public final float J() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final int K() {
        return this.j;
    }

    @Override // defpackage.df0
    public final void L(long j) {
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.d;
        if (j2 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.df0
    public final long M() {
        return this.n;
    }

    public final void N() {
        boolean z = this.q;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.r) {
            this.r = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.s) {
            this.s = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void O(RenderNode renderNode, int i) {
        Paint paint = this.f;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i = this.t;
        if (i != 1 && this.j == 3) {
            O(this.d, i);
        } else {
            O(this.d, 1);
        }
    }

    @Override // defpackage.df0
    public final float a() {
        return this.i;
    }

    @Override // defpackage.df0
    public final void b() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.df0
    public final void c(float f) {
        this.i = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.df0
    public final float d() {
        return this.k;
    }

    @Override // defpackage.df0
    public final void e(float f) {
        this.m = f;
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
        return this.o;
    }

    @Override // defpackage.df0
    public final void j(long j) {
        this.n = j;
        this.d.setAmbientShadowColor(to1.T(j));
    }

    @Override // defpackage.df0
    public final void k(Outline outline, long j) {
        this.d.setOutline(outline);
        this.h = outline != null;
        N();
    }

    @Override // defpackage.df0
    public final void l() {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setColorFilter(null);
        P();
    }

    @Override // defpackage.df0
    public final void m(float f) {
        this.k = f;
        this.d.setScaleX(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.df0
    public final void n(int i) {
        this.j = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setBlendMode(wa2.E(i));
        P();
    }

    @Override // defpackage.df0
    public final float o() {
        return this.p;
    }

    @Override // defpackage.df0
    public final void p() {
        this.d.discardDisplayList();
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
        ((f4) fmVar).a.drawRenderNode(this.d);
    }

    @Override // defpackage.df0
    public final void t(boolean z) {
        this.q = z;
        N();
    }

    @Override // defpackage.df0
    public final int u() {
        return this.t;
    }

    @Override // defpackage.df0
    public final float v() {
        return 0.0f;
    }

    @Override // defpackage.df0
    public final void w(yz yzVar, mq0 mq0Var, bf0 bf0Var, u3 u3Var) {
        hm hmVar = this.c;
        RecordingCanvas recordingCanvasBeginRecording = this.d.beginRecording();
        try {
            im imVar = this.b;
            f4 f4Var = imVar.a;
            Canvas canvas = f4Var.a;
            f4Var.a = recordingCanvasBeginRecording;
            ke keVar = hmVar.g;
            keVar.B(yzVar);
            keVar.C(mq0Var);
            keVar.h = bf0Var;
            keVar.D(this.e);
            keVar.A(f4Var);
            u3Var.k(hmVar);
            imVar.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.df0
    public final ii x() {
        return null;
    }

    @Override // defpackage.df0
    public final void y(int i) {
        this.t = i;
        P();
    }

    @Override // defpackage.df0
    public final void z() {
        this.d.setRotationZ(0.0f);
    }
}
