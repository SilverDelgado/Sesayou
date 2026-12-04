package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f12 extends mz0 implements SubMenu {
    public final pz0 A;
    public final mz0 z;

    public f12(Context context, mz0 mz0Var, pz0 pz0Var) {
        super(context);
        this.z = mz0Var;
        this.A = pz0Var;
    }

    @Override // defpackage.mz0
    public final boolean d(pz0 pz0Var) {
        return this.z.d(pz0Var);
    }

    @Override // defpackage.mz0
    public final boolean e(mz0 mz0Var, MenuItem menuItem) {
        return super.e(mz0Var, menuItem) || this.z.e(mz0Var, menuItem);
    }

    @Override // defpackage.mz0
    public final boolean f(pz0 pz0Var) {
        return this.z.f(pz0Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.mz0
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return hz1.k("android:menu:actionviewstates:", i);
    }

    @Override // defpackage.mz0
    public final mz0 k() {
        return this.z.k();
    }

    @Override // defpackage.mz0
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.mz0
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.mz0
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.mz0, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.mz0, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
