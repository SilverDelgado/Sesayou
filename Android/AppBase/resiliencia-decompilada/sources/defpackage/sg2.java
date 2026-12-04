package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import es.uma.seguridad.appbase.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sg2 implements View.OnApplyWindowInsetsListener {
    public final pg2 a;
    public th2 b;

    public sg2(View view, pg2 pg2Var) {
        th2 th2VarB;
        this.a = pg2Var;
        WeakHashMap weakHashMap = we2.a;
        th2 th2VarA = re2.a(view);
        if (th2VarA != null) {
            int i = Build.VERSION.SDK_INT;
            th2VarB = (i >= 36 ? new fh2(th2VarA) : i >= 35 ? new eh2(th2VarA) : i >= 34 ? new dh2(th2VarA) : i >= 31 ? new ch2(th2VarA) : i >= 30 ? new bh2(th2VarA) : i >= 29 ? new ah2(th2VarA) : new yg2(th2VarA)).b();
        } else {
            th2VarB = null;
        }
        this.b = th2VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = th2.c(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        th2 th2VarC = th2.c(windowInsets, view);
        qh2 qh2Var = th2VarC.a;
        th2 th2VarA = this.b;
        if (th2VarA == null) {
            WeakHashMap weakHashMap = we2.a;
            th2VarA = re2.a(view);
            this.b = th2VarA;
        }
        if (th2VarA == null) {
            this.b = th2VarC;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            pg2 pg2VarJ = tg2.j(view);
            if (pg2VarJ == null || !Objects.equals(pg2VarJ.f, th2VarC)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                th2 th2Var = this.b;
                int i = 1;
                while (i <= 512) {
                    zk0 zk0VarH = qh2Var.h(i);
                    zk0 zk0VarH2 = th2Var.a.h(i);
                    int i2 = zk0VarH.a;
                    int i3 = zk0VarH.d;
                    int i4 = zk0VarH.c;
                    int i5 = zk0VarH.b;
                    int i6 = zk0VarH2.a;
                    int i7 = zk0VarH2.d;
                    int[] iArr3 = iArr;
                    int i8 = zk0VarH2.c;
                    int i9 = zk0VarH2.b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr3[0] = iArr3[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr3;
                    iArr2 = iArr2;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = th2VarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    th2 th2Var2 = this.b;
                    if ((i10 & 8) != 0) {
                        interpolator = tg2.e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = tg2.f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = tg2.g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? tg2.h : null;
                    }
                    xg2 xg2Var = new xg2(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    xg2Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(xg2Var.a.b());
                    zk0 zk0VarH3 = qh2Var.h(i12);
                    zk0 zk0VarH4 = th2Var2.a.h(i12);
                    int iMin = Math.min(zk0VarH3.a, zk0VarH4.a);
                    int i13 = zk0VarH3.b;
                    int i14 = zk0VarH4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = zk0VarH3.c;
                    int i16 = zk0VarH4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = zk0VarH3.d;
                    int i18 = zk0VarH4.d;
                    c81 c81Var = new c81(zk0.b(iMin, iMin2, iMin3, Math.min(i17, i18)), zk0.b(Math.max(zk0VarH3.a, zk0VarH4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)), (byte) 14);
                    tg2.g(view, xg2Var, th2VarC, false);
                    duration.addUpdateListener(new qg2(xg2Var, th2VarC, th2Var2, i12, view));
                    duration.addListener(new rg2(xg2Var, view));
                    om omVar = new om(view, xg2Var, c81Var, duration);
                    if (view == null) {
                        throw new NullPointerException("view == null");
                    }
                    b91 b91Var = new b91(view, omVar);
                    view.getViewTreeObserver().addOnPreDrawListener(b91Var);
                    view.addOnAttachStateChangeListener(b91Var);
                    this.b = th2VarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
