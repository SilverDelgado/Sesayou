package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import es.uma.seguridad.appbase.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rz1 extends uz0 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context g;
    public final mz0 h;
    public final jz0 i;
    public final boolean j;
    public final int k;
    public final int l;
    public final yz0 m;
    public PopupWindow.OnDismissListener p;
    public View q;
    public View r;
    public zz0 s;
    public ViewTreeObserver t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean y;
    public final rd n = new rd(this, 3);
    public final b7 o = new b7(this, 2);
    public int x = 0;

    public rz1(Context context, mz0 mz0Var, View view, int i, boolean z) {
        this.g = context;
        this.h = mz0Var;
        this.j = z;
        this.i = new jz0(mz0Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.l = i;
        Resources resources = context.getResources();
        this.k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.q = view;
        this.m = new yz0(context, null, i);
        mz0Var.b(this, context);
    }

    @Override // defpackage.zw1
    public final boolean a() {
        return !this.u && this.m.D.isShowing();
    }

    @Override // defpackage.a01
    public final void b(mz0 mz0Var, boolean z) {
        if (mz0Var != this.h) {
            return;
        }
        dismiss();
        zz0 zz0Var = this.s;
        if (zz0Var != null) {
            zz0Var.b(mz0Var, z);
        }
    }

    @Override // defpackage.zw1
    public final void c() {
        View view;
        if (a()) {
            return;
        }
        if (this.u || (view = this.q) == null) {
            dk.t("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.r = view;
        yz0 yz0Var = this.m;
        kd kdVar = yz0Var.D;
        kd kdVar2 = yz0Var.D;
        kdVar.setOnDismissListener(this);
        yz0Var.u = this;
        yz0Var.C = true;
        kdVar2.setFocusable(true);
        View view2 = this.r;
        boolean z = this.t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.t = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.n);
        }
        view2.addOnAttachStateChangeListener(this.o);
        yz0Var.t = view2;
        yz0Var.q = this.x;
        boolean z2 = this.v;
        Context context = this.g;
        jz0 jz0Var = this.i;
        if (!z2) {
            this.w = uz0.m(jz0Var, context, this.k);
            this.v = true;
        }
        yz0Var.r(this.w);
        kdVar2.setInputMethodMode(2);
        Rect rect = this.f;
        yz0Var.B = rect != null ? new Rect(rect) : null;
        yz0Var.c();
        e40 e40Var = yz0Var.h;
        e40Var.setOnKeyListener(this);
        if (this.y) {
            mz0 mz0Var = this.h;
            if (mz0Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) e40Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(mz0Var.m);
                }
                frameLayout.setEnabled(false);
                e40Var.addHeaderView(frameLayout, null, false);
            }
        }
        yz0Var.p(jz0Var);
        yz0Var.c();
    }

    @Override // defpackage.zw1
    public final void dismiss() {
        if (a()) {
            this.m.dismiss();
        }
    }

    @Override // defpackage.a01
    public final void e(zz0 zz0Var) {
        this.s = zz0Var;
    }

    @Override // defpackage.a01
    public final void g() {
        this.v = false;
        jz0 jz0Var = this.i;
        if (jz0Var != null) {
            jz0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.zw1
    public final e40 h() {
        return this.m.h;
    }

    @Override // defpackage.a01
    public final boolean j(f12 f12Var) {
        boolean z;
        if (f12Var.hasVisibleItems()) {
            wz0 wz0Var = new wz0(this.g, f12Var, this.r, this.j, this.l, 0);
            zz0 zz0Var = this.s;
            wz0Var.h = zz0Var;
            uz0 uz0Var = wz0Var.i;
            if (uz0Var != null) {
                uz0Var.e(zz0Var);
            }
            int size = f12Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = f12Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            wz0Var.g = z;
            uz0 uz0Var2 = wz0Var.i;
            if (uz0Var2 != null) {
                uz0Var2.o(z);
            }
            wz0Var.j = this.p;
            this.p = null;
            this.h.c(false);
            yz0 yz0Var = this.m;
            int width = yz0Var.k;
            int iN = yz0Var.n();
            int i2 = this.x;
            View view = this.q;
            WeakHashMap weakHashMap = we2.a;
            if ((Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 7) == 5) {
                width += this.q.getWidth();
            }
            if (!wz0Var.b()) {
                if (wz0Var.e != null) {
                    wz0Var.d(width, iN, true, true);
                }
            }
            zz0 zz0Var2 = this.s;
            if (zz0Var2 != null) {
                zz0Var2.l(f12Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.a01
    public final boolean k() {
        return false;
    }

    @Override // defpackage.uz0
    public final void n(View view) {
        this.q = view;
    }

    @Override // defpackage.uz0
    public final void o(boolean z) {
        this.i.h = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.u = true;
        this.h.c(true);
        ViewTreeObserver viewTreeObserver = this.t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.t = this.r.getViewTreeObserver();
            }
            this.t.removeGlobalOnLayoutListener(this.n);
            this.t = null;
        }
        this.r.removeOnAttachStateChangeListener(this.o);
        PopupWindow.OnDismissListener onDismissListener = this.p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.uz0
    public final void p(int i) {
        this.x = i;
    }

    @Override // defpackage.uz0
    public final void q(int i) {
        this.m.k = i;
    }

    @Override // defpackage.uz0
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.p = onDismissListener;
    }

    @Override // defpackage.uz0
    public final void s(boolean z) {
        this.y = z;
    }

    @Override // defpackage.uz0
    public final void t(int i) {
        this.m.j(i);
    }
}
