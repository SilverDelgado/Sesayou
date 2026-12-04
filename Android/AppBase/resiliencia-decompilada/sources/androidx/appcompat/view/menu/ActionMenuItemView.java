package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.b01;
import defpackage.ce;
import defpackage.e2;
import defpackage.f2;
import defpackage.kk1;
import defpackage.l2;
import defpackage.lz0;
import defpackage.mz0;
import defpackage.pz0;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends ce implements b01, View.OnClickListener, l2 {
    public pz0 j;
    public CharSequence k;
    public Drawable l;
    public lz0 m;
    public e2 n;
    public f2 o;
    public boolean p;
    public boolean q;
    public final int r;
    public int s;
    public final int t;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.p = d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kk1.c, 0, 0);
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.s = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.b01
    public final void a(pz0 pz0Var) {
        this.j = pz0Var;
        setIcon(pz0Var.getIcon());
        setTitle(pz0Var.getTitleCondensed());
        setId(pz0Var.a);
        setVisibility(pz0Var.isVisible() ? 0 : 8);
        setEnabled(pz0Var.isEnabled());
        if (pz0Var.hasSubMenu() && this.n == null) {
            this.n = new e2(this);
        }
    }

    @Override // defpackage.l2
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.l2
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.j.getIcon() == null;
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void e() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.k);
        if (this.l != null && ((this.j.y & 4) != 4 || (!this.p && !this.q))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.k : null);
        CharSequence charSequence = this.j.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.j.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.j.r;
        if (TextUtils.isEmpty(charSequence2)) {
            setTooltipText(z3 ? null : this.j.e);
        } else {
            setTooltipText(charSequence2);
        }
    }

    @Override // defpackage.b01
    public pz0 getItemData() {
        return this.j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lz0 lz0Var = this.m;
        if (lz0Var != null) {
            lz0Var.a(this.j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.p = d();
        e();
    }

    @Override // defpackage.ce, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.s) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.r;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e2 e2Var;
        if (this.j.hasSubMenu() && (e2Var = this.n) != null && e2Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.q != z) {
            this.q = z;
            pz0 pz0Var = this.j;
            if (pz0Var != null) {
                mz0 mz0Var = pz0Var.n;
                mz0Var.k = true;
                mz0Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.t;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        e();
    }

    public void setItemInvoker(lz0 lz0Var) {
        this.m = lz0Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.s = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(f2 f2Var) {
        this.o = f2Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.k = charSequence;
        e();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }
}
