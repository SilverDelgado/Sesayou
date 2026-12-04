package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements a01 {
    public h2 A;
    public final Context f;
    public Context g;
    public mz0 h;
    public final LayoutInflater i;
    public zz0 j;
    public c01 m;
    public j2 n;
    public Drawable o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public g2 x;
    public g2 y;
    public i2 z;
    public final int k = R.layout.abc_action_menu_layout;
    public final int l = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray w = new SparseBooleanArray();
    public final p1 B = new p1((Object) this, (byte) 1);

    public k2(Context context) {
        this.f = context;
        this.i = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(pz0 pz0Var, View view, ViewGroup viewGroup) {
        View actionView = pz0Var.getActionView();
        if (actionView == null || pz0Var.e()) {
            b01 b01Var = view instanceof b01 ? (b01) view : (b01) this.i.inflate(this.l, viewGroup, false);
            b01Var.a(pz0Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) b01Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.m);
            h2 h2Var = this.A;
            if (h2Var == null) {
                h2Var = new h2(this);
                this.A = h2Var;
            }
            actionMenuItemView.setPopupCallback(h2Var);
            actionView = (View) b01Var;
        }
        actionView.setVisibility(pz0Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof m2)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.a01
    public final void b(mz0 mz0Var, boolean z) {
        c();
        g2 g2Var = this.y;
        if (g2Var != null && g2Var.b()) {
            g2Var.i.dismiss();
        }
        zz0 zz0Var = this.j;
        if (zz0Var != null) {
            zz0Var.b(mz0Var, z);
        }
    }

    public final boolean c() {
        Object obj;
        i2 i2Var = this.z;
        if (i2Var != null && (obj = this.m) != null) {
            ((View) obj).removeCallbacks(i2Var);
            this.z = null;
            return true;
        }
        g2 g2Var = this.x;
        if (g2Var == null) {
            return false;
        }
        if (g2Var.b()) {
            g2Var.i.dismiss();
        }
        return true;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a01
    public final void g() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.m;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            mz0 mz0Var = this.h;
            if (mz0Var != null) {
                mz0Var.i();
                ArrayList arrayListL = this.h.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    pz0 pz0Var = (pz0) arrayListL.get(i2);
                    if ((pz0Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        pz0 itemData = childAt instanceof b01 ? ((b01) childAt).getItemData() : null;
                        View viewA = a(pz0Var, childAt, viewGroup);
                        if (pz0Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.m).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.n) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.m).requestLayout();
        mz0 mz0Var2 = this.h;
        if (mz0Var2 != null) {
            mz0Var2.i();
            ArrayList arrayList2 = mz0Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qz0 qz0Var = ((pz0) arrayList2.get(i3)).A;
            }
        }
        mz0 mz0Var3 = this.h;
        if (mz0Var3 != null) {
            mz0Var3.i();
            arrayList = mz0Var3.j;
        }
        if (this.q && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((pz0) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        j2 j2Var = this.n;
        if (z) {
            if (j2Var == null) {
                j2Var = new j2(this, this.f);
                this.n = j2Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) j2Var.getParent();
            if (viewGroup3 != this.m) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.n);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.m;
                j2 j2Var2 = this.n;
                actionMenuView.getClass();
                m2 m2VarI = ActionMenuView.i();
                m2VarI.c = true;
                actionMenuView.addView(j2Var2, m2VarI);
            }
        } else if (j2Var != null) {
            Object parent = j2Var.getParent();
            Object obj = this.m;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.n);
            }
        }
        ((ActionMenuView) this.m).setOverflowReserved(this.q);
    }

    public final boolean h() {
        g2 g2Var = this.x;
        return g2Var != null && g2Var.b();
    }

    @Override // defpackage.a01
    public final void i(Context context, mz0 mz0Var) {
        this.g = context;
        LayoutInflater.from(context);
        this.h = mz0Var;
        Resources resources = context.getResources();
        if (!this.r) {
            this.q = true;
        }
        int i = 2;
        this.s = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.u = i;
        int measuredWidth = this.s;
        if (this.q) {
            if (this.n == null) {
                j2 j2Var = new j2(this, this.f);
                this.n = j2Var;
                if (this.p) {
                    j2Var.setImageDrawable(this.o);
                    this.o = null;
                    this.p = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.n.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.n.getMeasuredWidth();
        } else {
            this.n = null;
        }
        this.t = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a01
    public final boolean j(f12 f12Var) {
        boolean z;
        if (f12Var.hasVisibleItems()) {
            f12 f12Var2 = f12Var;
            while (true) {
                mz0 mz0Var = f12Var2.z;
                if (mz0Var == this.h) {
                    break;
                }
                f12Var2 = (f12) mz0Var;
            }
            pz0 pz0Var = f12Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.m;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof b01) && ((b01) childAt).getItemData() == pz0Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = f12Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = f12Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                g2 g2Var = new g2(this, this.g, f12Var, view);
                this.y = g2Var;
                g2Var.g = z;
                uz0 uz0Var = g2Var.i;
                if (uz0Var != null) {
                    uz0Var.o(z);
                }
                g2 g2Var2 = this.y;
                if (!g2Var2.b()) {
                    if (g2Var2.e == null) {
                        dk.t("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    g2Var2.d(0, 0, false, false);
                }
                zz0 zz0Var = this.j;
                if (zz0Var != null) {
                    zz0Var.l(f12Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a01
    public final boolean k() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        k2 k2Var = this;
        mz0 mz0Var = k2Var.h;
        if (mz0Var != null) {
            arrayListL = mz0Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = k2Var.u;
        int i3 = k2Var.t;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) k2Var.m;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            pz0 pz0Var = (pz0) arrayListL.get(i4);
            int i7 = pz0Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (k2Var.v && pz0Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (k2Var.q && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = k2Var.w;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            pz0 pz0Var2 = (pz0) arrayListL.get(i9);
            int i11 = pz0Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = pz0Var2.b;
            if (z3) {
                View viewA = k2Var.a(pz0Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                pz0Var2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = k2Var.a(pz0Var2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            pz0 pz0Var3 = (pz0) arrayListL.get(i13);
                            if (pz0Var3.b == i12) {
                                if ((pz0Var3.x & 32) == 32) {
                                    i8++;
                                }
                                pz0Var3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    pz0Var2.f(z5);
                } else {
                    pz0Var2.f(false);
                }
                i9++;
                i = 2;
                k2Var = this;
                z = true;
            }
            i9++;
            i = 2;
            k2Var = this;
            z = true;
        }
        return z;
    }

    public final boolean l() {
        mz0 mz0Var;
        if (this.q && !h() && (mz0Var = this.h) != null && this.m != null && this.z == null) {
            mz0Var.i();
            if (!mz0Var.j.isEmpty()) {
                i2 i2Var = new i2(this, new g2(this, this.g, this.h, this.n), (byte) 0);
                this.z = i2Var;
                ((View) this.m).post(i2Var);
                return true;
            }
        }
        return false;
    }
}
