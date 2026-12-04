package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wd extends bw0 implements yd {
    public CharSequence G;
    public td H;
    public final Rect I;
    public int J;
    public final /* synthetic */ zd K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(zd zdVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.K = zdVar;
        this.I = new Rect();
        this.t = zdVar;
        this.C = true;
        this.D.setFocusable(true);
        this.u = new ud(this, (byte) 0);
    }

    @Override // defpackage.yd
    public final void f(CharSequence charSequence) {
        this.G = charSequence;
    }

    @Override // defpackage.yd
    public final void k(int i) {
        this.J = i;
    }

    @Override // defpackage.yd
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        kd kdVar = this.D;
        boolean zIsShowing = kdVar.isShowing();
        s();
        kdVar.setInputMethodMode(2);
        c();
        e40 e40Var = this.h;
        byte b = 1;
        e40Var.setChoiceMode(1);
        e40Var.setTextDirection(i);
        e40Var.setTextAlignment(i2);
        zd zdVar = this.K;
        int selectedItemPosition = zdVar.getSelectedItemPosition();
        e40 e40Var2 = this.h;
        if (kdVar.isShowing() && e40Var2 != null) {
            e40Var2.setListSelectionHidden(false);
            e40Var2.setSelection(selectedItemPosition);
            if (e40Var2.getChoiceMode() != 0) {
                e40Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = zdVar.getViewTreeObserver()) == null) {
            return;
        }
        rd rdVar = new rd(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(rdVar);
        kdVar.setOnDismissListener(new vd(this, rdVar));
    }

    @Override // defpackage.yd
    public final CharSequence o() {
        return this.G;
    }

    @Override // defpackage.bw0, defpackage.yd
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.H = (td) listAdapter;
    }

    public final void s() {
        int i;
        kd kdVar = this.D;
        Drawable background = kdVar.getBackground();
        zd zdVar = this.K;
        Rect rect = zdVar.m;
        if (background != null) {
            background.getPadding(rect);
            i = vf2.a(zdVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = zdVar.getPaddingLeft();
        int paddingRight = zdVar.getPaddingRight();
        int width = zdVar.getWidth();
        int i2 = zdVar.l;
        if (i2 == -2) {
            int iA = zdVar.a(this.H, kdVar.getBackground());
            int i3 = (zdVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.k = vf2.a(zdVar) ? (((width - paddingRight) - this.j) - this.J) + i : paddingLeft + this.J + i;
    }
}
