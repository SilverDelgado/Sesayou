package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tr implements ScrollCaptureCallback {
    public final tu1 a;
    public final bm0 b;
    public final or1 c;
    public final b5 d;
    public final ev e;
    public final qg0 f;

    public tr(tu1 tu1Var, bm0 bm0Var, ev evVar, or1 or1Var, b5 b5Var) {
        this.a = tu1Var;
        this.b = bm0Var;
        this.c = or1Var;
        this.d = b5Var;
        this.e = new ev(evVar.f.q(f10.g));
        this.f = new qg0(bm0Var.d - bm0Var.b, new sr(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, bm0 bm0Var, hv hvVar) {
        rr rrVar;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSessionI;
        int i3;
        bm0 bm0Var2;
        int i4;
        int iM;
        int iM2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (hvVar instanceof rr) {
            rrVar = (rr) hvVar;
            int i7 = rrVar.o;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                rrVar.o = i7 - Integer.MIN_VALUE;
            } else {
                rrVar = new rr(this, hvVar);
            }
        } else {
            rrVar = new rr(this, hvVar);
        }
        Object obj = rrVar.m;
        int i8 = rrVar.o;
        qg0 qg0Var = this.f;
        sw swVar = sw.f;
        if (i8 == 0) {
            oa1.s(obj);
            i = bm0Var.b;
            i2 = bm0Var.d;
            rrVar.i = scrollCaptureSession;
            rrVar.j = bm0Var;
            rrVar.k = i;
            rrVar.l = i2;
            rrVar.o = 1;
            int i9 = qg0Var.a;
            if (i > i2) {
                dk.e(hz1.i(i, i2, "Expected min=", " ≤ max="));
                return null;
            }
            int i10 = i2 - i;
            if (i10 > i9) {
                dk.e(hz1.i(i10, i9, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            float f = i;
            float f2 = qg0Var.b;
            Object obj2 = nc2.a;
            if (f < f2 || i2 > i9 + f2) {
                Object objB = qg0Var.b((((i10 / 2) + i) - (i9 / 2)) - f2, rrVar);
                if (objB != swVar) {
                    objB = obj2;
                }
                if (objB == swVar) {
                    obj2 = objB;
                }
            }
            if (obj2 != swVar) {
            }
            return swVar;
        }
        if (i8 == 1) {
            int i11 = rrVar.l;
            int i12 = rrVar.k;
            bm0 bm0Var3 = rrVar.j;
            ScrollCaptureSession scrollCaptureSessionI2 = l5.i(rrVar.i);
            oa1.s(obj);
            i = i12;
            bm0Var = bm0Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSessionI2;
        } else {
            if (i8 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = rrVar.l;
            i4 = rrVar.k;
            bm0Var2 = rrVar.j;
            scrollCaptureSessionI = l5.i(rrVar.i);
            oa1.s(obj);
        }
        iM = za1.m(i4 - vy0.P(qg0Var.b), 0, qg0Var.a);
        iM2 = za1.m(i3 - vy0.P(qg0Var.b), 0, qg0Var.a);
        i5 = bm0Var2.a;
        i6 = bm0Var2.c;
        if (iM == iM2) {
            return bm0.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM);
            bm0 bm0Var4 = this.b;
            canvasLockHardwareCanvas.translate(-bm0Var4.a, -bm0Var4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iP = vy0.P(qg0Var.b);
            return new bm0(i5, iM + iP, i6, iM2 + iP);
        } finally {
            scrollCaptureSessionI.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        u4 u4Var = u4.r;
        rrVar.i = scrollCaptureSession;
        rrVar.j = bm0Var;
        rrVar.k = i;
        rrVar.l = i2;
        rrVar.o = 2;
        iw iwVar = rrVar.g;
        iwVar.getClass();
        if (vy0.x(iwVar).a(rrVar, u4Var) != swVar) {
            scrollCaptureSessionI = scrollCaptureSession;
            i3 = i2;
            bm0Var2 = bm0Var;
            i4 = i;
            iM = za1.m(i4 - vy0.P(qg0Var.b), 0, qg0Var.a);
            iM2 = za1.m(i3 - vy0.P(qg0Var.b), 0, qg0Var.a);
            i5 = bm0Var2.a;
            i6 = bm0Var2.c;
            if (iM == iM2) {
                return bm0.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM);
            bm0 bm0Var5 = this.b;
            canvasLockHardwareCanvas.translate(-bm0Var5.a, -bm0Var5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iP2 = vy0.P(qg0Var.b);
            return new bm0(i5, iM + iP2, i6, iM2 + iP2);
        }
        return swVar;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        wi2.v(this.e, z61.g, new i(this, runnable, null, (byte) 8), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        pz1 pz1VarV = wi2.v(this.e, null, new m7(this, scrollCaptureSession, rect, consumer, null, (byte) 2), 3);
        pz1VarV.D(new u3(cancellationSignal, (byte) 8));
        cancellationSignal.setOnCancelListener(new ur(pz1VarV, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(t61.o(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        this.c.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
