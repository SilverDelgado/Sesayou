package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 extends o2 implements kz0 {
    public Context h;
    public ActionBarContextView i;
    public sk0 j;
    public WeakReference k;
    public boolean l;
    public mz0 m;

    @Override // defpackage.o2
    public final void a() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.i.sendAccessibilityEvent(32);
        this.j.J(this);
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
        return this.m;
    }

    @Override // defpackage.o2
    public final w12 d() {
        return new w12(this.i.getContext());
    }

    @Override // defpackage.o2
    public final CharSequence e() {
        return this.i.getSubtitle();
    }

    @Override // defpackage.o2
    public final CharSequence f() {
        return this.i.getTitle();
    }

    @Override // defpackage.kz0
    public final boolean g(mz0 mz0Var, MenuItem menuItem) {
        return ((a4) this.j.g).z(this, menuItem);
    }

    @Override // defpackage.o2
    public final void h() {
        this.j.K(this, this.m);
    }

    @Override // defpackage.kz0
    public final void i(mz0 mz0Var) {
        h();
        k2 k2Var = this.i.i;
        if (k2Var != null) {
            k2Var.l();
        }
    }

    @Override // defpackage.o2
    public final boolean j() {
        return this.i.w;
    }

    @Override // defpackage.o2
    public final void k(View view) {
        this.i.setCustomView(view);
        this.k = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.o2
    public final void l(int i) {
        m(this.h.getString(i));
    }

    @Override // defpackage.o2
    public final void m(CharSequence charSequence) {
        this.i.setSubtitle(charSequence);
    }

    @Override // defpackage.o2
    public final void n(int i) {
        o(this.h.getString(i));
    }

    @Override // defpackage.o2
    public final void o(CharSequence charSequence) {
        this.i.setTitle(charSequence);
    }

    @Override // defpackage.o2
    public final void p(boolean z) {
        this.g = z;
        this.i.setTitleOptional(z);
    }
}
