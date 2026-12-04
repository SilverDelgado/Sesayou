package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ko1 extends View {
    public static final int[] k = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] l = new int[0];
    public tc2 f;
    public Boolean g;
    public Long h;
    public t i;
    public v8 j;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.i;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l2 = this.h;
        long jLongValue = jCurrentAnimationTimeMillis - (l2 != null ? l2.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? k : l;
            tc2 tc2Var = this.f;
            if (tc2Var != null) {
                tc2Var.setState(iArr);
            }
        } else {
            t tVar = new t(this, (byte) 10);
            this.i = tVar;
            postDelayed(tVar, 50L);
        }
        this.h = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(ko1 ko1Var) {
        tc2 tc2Var = ko1Var.f;
        if (tc2Var != null) {
            tc2Var.setState(l);
        }
        ko1Var.i = null;
    }

    public final void b(yi1 yi1Var, boolean z, long j, int i, long j2, v8 v8Var) {
        long j3 = yi1Var.a;
        if (this.f == null || !Boolean.valueOf(z).equals(this.g)) {
            tc2 tc2Var = new tc2(z);
            setBackground(tc2Var);
            this.f = tc2Var;
            this.g = Boolean.valueOf(z);
        }
        tc2 tc2Var2 = this.f;
        tc2Var2.getClass();
        this.j = v8Var;
        e(i, j, j2);
        if (z) {
            tc2Var2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (4294967295L & j3)));
        } else {
            tc2Var2.setHotspot(tc2Var2.getBounds().centerX(), tc2Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.j = null;
        t tVar = this.i;
        if (tVar != null) {
            removeCallbacks(tVar);
            t tVar2 = this.i;
            tVar2.getClass();
            tVar2.run();
        } else {
            tc2 tc2Var = this.f;
            if (tc2Var != null) {
                tc2Var.setState(l);
            }
        }
        tc2 tc2Var2 = this.f;
        if (tc2Var2 == null) {
            return;
        }
        tc2Var2.setVisible(false, false);
        unscheduleDrawable(tc2Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(int i, long j, long j2) {
        tc2 tc2Var = this.f;
        if (tc2Var == null) {
            return;
        }
        Integer num = tc2Var.h;
        if (num == null || num.intValue() != i) {
            tc2Var.h = Integer.valueOf(i);
            tc2Var.setRadius(i);
        }
        float f = Build.VERSION.SDK_INT < 28 ? 0.2f : 0.1f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jB = vo.b(f, j2);
        vo voVar = tc2Var.g;
        if (!(voVar == null ? false : yb2.a(voVar.a, jB))) {
            tc2Var.g = new vo(jB);
            tc2Var.setColor(ColorStateList.valueOf(to1.T(jB)));
        }
        Rect rect = new Rect(0, 0, vy0.P(Float.intBitsToFloat((int) (j >> 32))), vy0.P(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        tc2Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        v8 v8Var = this.j;
        if (v8Var != null) {
            v8Var.a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
