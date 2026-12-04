package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xe0 extends oz implements v30 {
    public final /* synthetic */ byte v = 1;
    public final t6 w;
    public final q40 x;
    public Object y;

    public xe0(t22 t22Var, t6 t6Var, q40 q40Var, cc1 cc1Var) {
        this.w = t6Var;
        this.x = q40Var;
        this.y = cc1Var;
        E0(t22Var);
    }

    public static boolean H0(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean I0(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public RenderNode J0() {
        RenderNode renderNode = (RenderNode) this.y;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeF = yk0.f();
        this.y = renderNodeF;
        return renderNodeF;
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        boolean zI0;
        long j;
        char c;
        boolean z;
        boolean zH0;
        byte b = this.v;
        t6 t6Var = this.w;
        q40 q40Var = this.x;
        switch (b) {
            case 0:
                cc1 cc1Var = (cc1) this.y;
                hm hmVar = fr0Var.f;
                t6Var.i(hmVar.d());
                if (hx1.c(hmVar.d())) {
                    fr0Var.a();
                    return;
                }
                fr0Var.a();
                t6Var.d.getValue();
                Canvas canvasA = g4.a(hmVar.g.h());
                if (q40.f(q40Var.f)) {
                    zI0 = I0(270.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (hmVar.d() & 4294967295L)))) << 32) | (((long) Float.floatToRawIntBits(fr0Var.y(cc1Var.a(fr0Var.getLayoutDirection())))) & 4294967295L), q40Var.c(), canvasA);
                } else {
                    zI0 = false;
                }
                if (q40.f(q40Var.d)) {
                    EdgeEffect edgeEffectE = q40Var.e();
                    zI0 = I0(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fr0Var.y(cc1Var.b))) & 4294967295L), edgeEffectE, canvasA) || zI0;
                }
                if (q40.f(q40Var.g)) {
                    EdgeEffect edgeEffectD = q40Var.d();
                    zI0 = I0(90.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fr0Var.y(cc1Var.b(fr0Var.getLayoutDirection())) + (-((float) vy0.P(Float.intBitsToFloat((int) (hmVar.d() >> 32))))))) & 4294967295L), edgeEffectD, canvasA) || zI0;
                }
                if (q40.f(q40Var.e)) {
                    EdgeEffect edgeEffectB = q40Var.b();
                    float fY = fr0Var.y(cc1Var.d);
                    zI0 = I0(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (hmVar.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (hmVar.d() & 4294967295L))) + fY)) & 4294967295L), edgeEffectB, canvasA) || zI0;
                }
                if (zI0) {
                    t6Var.d();
                    return;
                }
                return;
            default:
                hm hmVar2 = fr0Var.f;
                t6Var.i(hmVar2.d());
                Canvas canvasA2 = g4.a(hmVar2.g.h());
                t6Var.d.getValue();
                if (hx1.c(hmVar2.d())) {
                    fr0Var.a();
                    return;
                }
                if (!canvasA2.isHardwareAccelerated()) {
                    EdgeEffect edgeEffect = q40Var.d;
                    if (edgeEffect != null) {
                        edgeEffect.finish();
                    }
                    EdgeEffect edgeEffect2 = q40Var.e;
                    if (edgeEffect2 != null) {
                        edgeEffect2.finish();
                    }
                    EdgeEffect edgeEffect3 = q40Var.f;
                    if (edgeEffect3 != null) {
                        edgeEffect3.finish();
                    }
                    EdgeEffect edgeEffect4 = q40Var.g;
                    if (edgeEffect4 != null) {
                        edgeEffect4.finish();
                    }
                    EdgeEffect edgeEffect5 = q40Var.h;
                    if (edgeEffect5 != null) {
                        edgeEffect5.finish();
                    }
                    EdgeEffect edgeEffect6 = q40Var.i;
                    if (edgeEffect6 != null) {
                        edgeEffect6.finish();
                    }
                    EdgeEffect edgeEffect7 = q40Var.j;
                    if (edgeEffect7 != null) {
                        edgeEffect7.finish();
                    }
                    EdgeEffect edgeEffect8 = q40Var.k;
                    if (edgeEffect8 != null) {
                        edgeEffect8.finish();
                    }
                    fr0Var.a();
                    return;
                }
                float fY2 = fr0Var.y(30.0f);
                boolean z2 = q40.f(q40Var.d) || q40.g(q40Var.h) || q40.f(q40Var.e) || q40.g(q40Var.i);
                boolean z3 = q40.f(q40Var.f) || q40.g(q40Var.j) || q40.f(q40Var.g) || q40.g(q40Var.k);
                if (z2 && z3) {
                    j = 4294967295L;
                    c = ' ';
                    J0().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                } else {
                    j = 4294967295L;
                    c = ' ';
                    if (z2) {
                        J0().setPosition(0, 0, (vy0.P(fY2) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                    } else {
                        if (!z3) {
                            fr0Var.a();
                            return;
                        }
                        J0().setPosition(0, 0, canvasA2.getWidth(), (vy0.P(fY2) * 2) + canvasA2.getHeight());
                    }
                }
                RecordingCanvas recordingCanvasBeginRecording = J0().beginRecording();
                boolean zG = q40.g(q40Var.j);
                ua1 ua1Var = ua1.g;
                if (zG) {
                    EdgeEffect edgeEffectA = q40Var.j;
                    if (edgeEffectA == null) {
                        edgeEffectA = q40Var.a(ua1Var);
                        q40Var.j = edgeEffectA;
                    }
                    H0(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                if (q40.f(q40Var.f)) {
                    EdgeEffect edgeEffectC = q40Var.c();
                    zH0 = H0(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (q40.g(q40Var.f)) {
                        z = z3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (t6Var.c() & j));
                        EdgeEffect edgeEffectA2 = q40Var.j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = q40Var.a(ua1Var);
                            q40Var.j = edgeEffectA2;
                        }
                        int i = Build.VERSION.SDK_INT;
                        float fD = i >= 31 ? u5.d(edgeEffectC) : 0.0f;
                        float f = 1.0f - fIntBitsToFloat;
                        if (i >= 31) {
                            u5.f(edgeEffectA2, fD, f);
                        } else {
                            edgeEffectA2.onPull(fD, f);
                        }
                    } else {
                        z = z3;
                    }
                } else {
                    z = z3;
                    zH0 = false;
                }
                boolean zG2 = q40.g(q40Var.h);
                ua1 ua1Var2 = ua1.f;
                if (zG2) {
                    EdgeEffect edgeEffectA3 = q40Var.h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = q40Var.a(ua1Var2);
                        q40Var.h = edgeEffectA3;
                    }
                    H0(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (q40.f(q40Var.d)) {
                    EdgeEffect edgeEffectE2 = q40Var.e();
                    zH0 = H0(0.0f, edgeEffectE2, recordingCanvasBeginRecording) || zH0;
                    if (q40.g(q40Var.d)) {
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (t6Var.c() >> c));
                        EdgeEffect edgeEffectA4 = q40Var.h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = q40Var.a(ua1Var2);
                            q40Var.h = edgeEffectA4;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float fD2 = i2 >= 31 ? u5.d(edgeEffectE2) : 0.0f;
                        if (i2 >= 31) {
                            u5.f(edgeEffectA4, fD2, fIntBitsToFloat2);
                        } else {
                            edgeEffectA4.onPull(fD2, fIntBitsToFloat2);
                        }
                    }
                }
                if (q40.g(q40Var.k)) {
                    EdgeEffect edgeEffectA5 = q40Var.k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = q40Var.a(ua1Var);
                        q40Var.k = edgeEffectA5;
                    }
                    H0(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (q40.f(q40Var.g)) {
                    EdgeEffect edgeEffectD2 = q40Var.d();
                    zH0 = H0(90.0f, edgeEffectD2, recordingCanvasBeginRecording) || zH0;
                    if (q40.g(q40Var.g)) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (t6Var.c() & j));
                        EdgeEffect edgeEffectA6 = q40Var.k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = q40Var.a(ua1Var);
                            q40Var.k = edgeEffectA6;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float fD3 = i3 >= 31 ? u5.d(edgeEffectD2) : 0.0f;
                        if (i3 >= 31) {
                            u5.f(edgeEffectA6, fD3, fIntBitsToFloat3);
                        } else {
                            edgeEffectA6.onPull(fD3, fIntBitsToFloat3);
                        }
                    }
                }
                if (q40.g(q40Var.i)) {
                    EdgeEffect edgeEffectA7 = q40Var.i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = q40Var.a(ua1Var2);
                        q40Var.i = edgeEffectA7;
                    }
                    H0(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                }
                if (q40.f(q40Var.e)) {
                    EdgeEffect edgeEffectB2 = q40Var.b();
                    boolean z4 = H0(180.0f, edgeEffectB2, recordingCanvasBeginRecording) || zH0;
                    if (q40.g(q40Var.e)) {
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (t6Var.c() >> c));
                        EdgeEffect edgeEffectA8 = q40Var.i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = q40Var.a(ua1Var2);
                            q40Var.i = edgeEffectA8;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fD4 = i4 >= 31 ? u5.d(edgeEffectB2) : 0.0f;
                        float f2 = 1.0f - fIntBitsToFloat4;
                        if (i4 >= 31) {
                            u5.f(edgeEffectA8, fD4, f2);
                        } else {
                            edgeEffectA8.onPull(fD4, f2);
                        }
                    }
                    zH0 = z4;
                }
                if (zH0) {
                    t6Var.d();
                }
                float f3 = z ? 0.0f : fY2;
                float f4 = z2 ? 0.0f : fY2;
                mq0 layoutDirection = fr0Var.getLayoutDirection();
                f4 f4Var = new f4();
                f4Var.a = recordingCanvasBeginRecording;
                long jD = hmVar2.d();
                ke keVar = hmVar2.g;
                gm gmVar = ((hm) keVar.i).f;
                yz yzVar = gmVar.a;
                mq0 mq0Var = gmVar.b;
                fm fmVarH = keVar.h();
                long jQ = hmVar2.g.q();
                ke keVar2 = hmVar2.g;
                bf0 bf0Var = (bf0) keVar2.h;
                keVar2.B(fr0Var);
                keVar2.C(layoutDirection);
                keVar2.A(f4Var);
                keVar2.D(jD);
                keVar2.h = null;
                f4Var.l();
                try {
                    ((p1) hmVar2.g.g).B(f3, f4);
                    try {
                        fr0Var.a();
                        float f5 = -f3;
                        float f6 = -f4;
                        ((p1) hmVar2.g.g).B(f5, f6);
                        f4Var.i();
                        ke keVar3 = hmVar2.g;
                        keVar3.B(yzVar);
                        keVar3.C(mq0Var);
                        keVar3.A(fmVarH);
                        keVar3.D(jQ);
                        keVar3.h = bf0Var;
                        J0().endRecording();
                        int iSave = canvasA2.save();
                        canvasA2.translate(f5, f6);
                        canvasA2.drawRenderNode(J0());
                        canvasA2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((p1) hmVar2.g.g).B(-f3, -f4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    f4Var.i();
                    ke keVar4 = hmVar2.g;
                    keVar4.B(yzVar);
                    keVar4.C(mq0Var);
                    keVar4.A(fmVarH);
                    keVar4.D(jQ);
                    keVar4.h = bf0Var;
                    throw th2;
                }
        }
    }

    public xe0(t22 t22Var, t6 t6Var, q40 q40Var) {
        this.w = t6Var;
        this.x = q40Var;
        E0(t22Var);
    }
}
