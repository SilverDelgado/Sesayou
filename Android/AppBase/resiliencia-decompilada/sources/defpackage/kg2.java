package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kg2 extends o2 implements kz0 {
    public final Context h;
    public final mz0 i;
    public sk0 j;
    public WeakReference k;
    public final /* synthetic */ lg2 l;

    public kg2(lg2 lg2Var, Context context, sk0 sk0Var) {
        this.l = lg2Var;
        this.h = context;
        this.j = sk0Var;
        mz0 mz0Var = new mz0(context);
        mz0Var.l = true;
        this.i = mz0Var;
        mz0Var.e = this;
    }

    @Override // defpackage.o2
    public final void a() {
        lg2 lg2Var = this.l;
        if (lg2Var.i != this) {
            return;
        }
        if (lg2Var.p) {
            lg2Var.j = this;
            lg2Var.k = this.j;
        } else {
            this.j.J(this);
        }
        this.j = null;
        lg2Var.a(false);
        ActionBarContextView actionBarContextView = lg2Var.f;
        if (actionBarContextView.p == null) {
            actionBarContextView.removeAllViews();
            actionBarContextView.q = null;
            actionBarContextView.h = null;
        }
        ((u82) lg2Var.e).a.sendAccessibilityEvent(32);
        lg2Var.c.setHideOnContentScrollEnabled(lg2Var.t);
        lg2Var.i = null;
    }

    @Override // defpackage.o2
    public final View b() {
        WeakReference weakReference = this.k;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.o2
    public final mz0 c() {
        return this.i;
    }

    @Override // defpackage.o2
    public final w12 d() {
        return new w12(this.h);
    }

    @Override // defpackage.o2
    public final CharSequence e() {
        return this.l.f.getSubtitle();
    }

    @Override // defpackage.o2
    public final CharSequence f() {
        return this.l.f.getTitle();
    }

    @Override // defpackage.kz0
    public final boolean g(mz0 mz0Var, MenuItem menuItem) {
        sk0 sk0Var = this.j;
        if (sk0Var != null) {
            return ((a4) sk0Var.g).z(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.o2
    public final void h() {
        if (this.l.i != this) {
            return;
        }
        mz0 mz0Var = this.i;
        mz0Var.w();
        try {
            this.j.K(this, mz0Var);
        } finally {
            mz0Var.v();
        }
    }

    @Override // defpackage.kz0
    public final void i(mz0 mz0Var) {
        if (this.j == null) {
            return;
        }
        h();
        k2 k2Var = this.l.f.i;
        if (k2Var != null) {
            k2Var.l();
        }
    }

    @Override // defpackage.o2
    public final boolean j() {
        return this.l.f.w;
    }

    @Override // defpackage.o2
    public final void k(View view) {
        this.l.f.setCustomView(view);
        this.k = new WeakReference(view);
    }

    @Override // defpackage.o2
    public final void l(int i) {
        m(this.l.a.getResources().getString(i));
    }

    @Override // defpackage.o2
    public final void m(CharSequence charSequence) {
        this.l.f.setSubtitle(charSequence);
    }

    @Override // defpackage.o2
    public final void n(int i) {
        o(this.l.a.getResources().getString(i));
    }

    @Override // defpackage.o2
    public final void o(CharSequence charSequence) {
        this.l.f.setTitle(charSequence);
    }

    @Override // defpackage.o2
    public final void p(boolean z) {
        this.g = z;
        this.l.f.setTitleOptional(z);
    }
}
