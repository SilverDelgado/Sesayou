package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements a01, AdapterView.OnItemClickListener {
    public Context f;
    public LayoutInflater g;
    public mz0 h;
    public ExpandedMenuView i;
    public zz0 j;
    public vv0 k;

    public wv0(ContextWrapper contextWrapper) {
        this.f = contextWrapper;
        this.g = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.a01
    public final void b(mz0 mz0Var, boolean z) {
        zz0 zz0Var = this.j;
        if (zz0Var != null) {
            zz0Var.b(mz0Var, z);
        }
    }

    @Override // defpackage.a01
    public final boolean d(pz0 pz0Var) {
        return false;
    }

    @Override // defpackage.a01
    public final void e(zz0 zz0Var) {
        throw null;
    }

    @Override // defpackage.a01
    public final boolean f(pz0 pz0Var) {
        return false;
    }

    @Override // defpackage.a01
    public final void g() {
        vv0 vv0Var = this.k;
        if (vv0Var != null) {
            vv0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.a01
    public final void i(Context context, mz0 mz0Var) {
        if (this.f != null) {
            this.f = context;
            if (this.g == null) {
                this.g = LayoutInflater.from(context);
            }
        }
        this.h = mz0Var;
        vv0 vv0Var = this.k;
        if (vv0Var != null) {
            vv0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.a01
    public final boolean j(f12 f12Var) {
        boolean zHasVisibleItems = f12Var.hasVisibleItems();
        Context context = f12Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        nz0 nz0Var = new nz0();
        nz0Var.f = f12Var;
        m3 m3Var = new m3(context);
        i3 i3Var = (i3) m3Var.c;
        wv0 wv0Var = new wv0(i3Var.a);
        nz0Var.h = wv0Var;
        wv0Var.j = nz0Var;
        f12Var.b(wv0Var, context);
        wv0 wv0Var2 = nz0Var.h;
        vv0 vv0Var = wv0Var2.k;
        if (vv0Var == null) {
            vv0Var = new vv0(wv0Var2);
            wv0Var2.k = vv0Var;
        }
        i3Var.i = vv0Var;
        i3Var.j = nz0Var;
        View view = f12Var.o;
        if (view != null) {
            i3Var.e = view;
        } else {
            i3Var.c = f12Var.n;
            i3Var.d = f12Var.m;
        }
        i3Var.h = nz0Var;
        n3 n3VarC = m3Var.c();
        nz0Var.g = n3VarC;
        n3VarC.setOnDismissListener(nz0Var);
        WindowManager.LayoutParams attributes = nz0Var.g.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        nz0Var.g.show();
        zz0 zz0Var = this.j;
        if (zz0Var == null) {
            return true;
        }
        zz0Var.l(f12Var);
        return true;
    }

    @Override // defpackage.a01
    public final boolean k() {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.h.q(this.k.getItem(i), this, 0);
    }
}
