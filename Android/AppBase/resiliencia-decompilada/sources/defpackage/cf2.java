package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cf2 extends View {
    public static final a10 p = new a10((byte) 2);
    public final t30 f;
    public final im g;
    public final hm h;
    public boolean i;
    public Outline j;
    public boolean k;
    public yz l;
    public mq0 m;
    public kd0 n;
    public bf0 o;

    public cf2(t30 t30Var, im imVar, hm hmVar) {
        super(t30Var.getContext());
        this.f = t30Var;
        this.g = imVar;
        this.h = hmVar;
        setOutlineProvider(p);
        this.k = true;
        this.l = p5.c;
        this.m = mq0.f;
        df0.a.getClass();
        this.n = u4.D;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        im imVar = this.g;
        f4 f4Var = imVar.a;
        Canvas canvas2 = f4Var.a;
        f4Var.a = canvas;
        yz yzVar = this.l;
        mq0 mq0Var = this.m;
        float width = getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        bf0 bf0Var = this.o;
        kd0 kd0Var = this.n;
        hm hmVar = this.h;
        ke keVar = hmVar.g;
        gm gmVar = ((hm) keVar.i).f;
        yz yzVar2 = gmVar.a;
        mq0 mq0Var2 = gmVar.b;
        fm fmVarH = keVar.h();
        ke keVar2 = hmVar.g;
        long jQ = keVar2.q();
        bf0 bf0Var2 = (bf0) keVar2.h;
        keVar2.B(yzVar);
        keVar2.C(mq0Var);
        keVar2.A(f4Var);
        keVar2.D(jFloatToRawIntBits);
        keVar2.h = bf0Var;
        f4Var.l();
        try {
            kd0Var.k(hmVar);
            f4Var.i();
            keVar2.B(yzVar2);
            keVar2.C(mq0Var2);
            keVar2.A(fmVarH);
            keVar2.D(jQ);
            keVar2.h = bf0Var2;
            imVar.a.a = canvas2;
            this.i = false;
        } catch (Throwable th) {
            f4Var.i();
            keVar2.B(yzVar2);
            keVar2.C(mq0Var2);
            keVar2.A(fmVarH);
            keVar2.D(jQ);
            keVar2.h = bf0Var2;
            throw th;
        }
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.k;
    }

    public final im getCanvasHolder() {
        return this.g;
    }

    public final View getOwnerView() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.k;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.i) {
            return;
        }
        this.i = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.k != z) {
            this.k = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.i = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
