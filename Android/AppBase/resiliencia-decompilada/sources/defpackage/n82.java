package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n82 implements a01 {
    public mz0 f;
    public pz0 g;
    public final /* synthetic */ Toolbar h;

    public n82(Toolbar toolbar) {
        this.h = toolbar;
    }

    @Override // defpackage.a01
    public final boolean d(pz0 pz0Var) {
        Toolbar toolbar = this.h;
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof lo) {
            ((lo) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.n);
        toolbar.removeView(toolbar.m);
        toolbar.n = null;
        ArrayList arrayList = toolbar.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.g = null;
        toolbar.requestLayout();
        pz0Var.C = false;
        pz0Var.n.p(false);
        return true;
    }

    @Override // defpackage.a01
    public final boolean f(pz0 pz0Var) {
        Toolbar toolbar = this.h;
        toolbar.c();
        ViewParent parent = toolbar.m.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.m);
            }
            toolbar.addView(toolbar.m);
        }
        View actionView = pz0Var.getActionView();
        toolbar.n = actionView;
        this.g = pz0Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.n);
            }
            o82 o82VarH = Toolbar.h();
            o82VarH.a = (toolbar.s & 112) | 8388611;
            o82VarH.b = (byte) 2;
            toolbar.n.setLayoutParams(o82VarH);
            toolbar.addView(toolbar.n);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((o82) childAt.getLayoutParams()).b != 2 && childAt != toolbar.f) {
                toolbar.removeViewAt(childCount);
                toolbar.J.add(childAt);
            }
        }
        toolbar.requestLayout();
        pz0Var.C = true;
        pz0Var.n.p(false);
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof lo) {
            ((lo) callback).onActionViewExpanded();
        }
        return true;
    }

    @Override // defpackage.a01
    public final void g() {
        if (this.g != null) {
            mz0 mz0Var = this.f;
            if (mz0Var != null) {
                int size = mz0Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f.getItem(i) == this.g) {
                        return;
                    }
                }
            }
            d(this.g);
        }
    }

    @Override // defpackage.a01
    public final void i(Context context, mz0 mz0Var) {
        pz0 pz0Var;
        mz0 mz0Var2 = this.f;
        if (mz0Var2 != null && (pz0Var = this.g) != null) {
            mz0Var2.d(pz0Var);
        }
        this.f = mz0Var;
    }

    @Override // defpackage.a01
    public final boolean j(f12 f12Var) {
        return false;
    }

    @Override // defpackage.a01
    public final boolean k() {
        return false;
    }

    @Override // defpackage.a01
    public final void b(mz0 mz0Var, boolean z) {
    }
}
