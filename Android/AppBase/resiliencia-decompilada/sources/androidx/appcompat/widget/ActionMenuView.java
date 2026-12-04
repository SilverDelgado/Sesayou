package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import defpackage.c01;
import defpackage.g2;
import defpackage.iv0;
import defpackage.j2;
import defpackage.jv0;
import defpackage.k2;
import defpackage.l2;
import defpackage.lz0;
import defpackage.m2;
import defpackage.mz0;
import defpackage.n2;
import defpackage.pz0;
import defpackage.v01;
import defpackage.vf2;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends jv0 implements lz0, c01 {
    public int A;
    public final int B;
    public final int C;
    public mz0 u;
    public Context v;
    public int w;
    public boolean x;
    public k2 y;
    public boolean z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.B = (int) (56.0f * f);
        this.C = (int) (f * 4.0f);
        this.v = context;
        this.w = 0;
    }

    public static m2 i() {
        m2 m2Var = new m2(-2);
        m2Var.c = false;
        m2Var.b = 16;
        return m2Var;
    }

    public static m2 j(ViewGroup.LayoutParams layoutParams) {
        m2 m2Var;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof m2) {
            m2 m2Var2 = (m2) layoutParams;
            m2Var = new m2(m2Var2);
            m2Var.c = m2Var2.c;
        } else {
            m2Var = new m2(layoutParams);
        }
        if (m2Var.b <= 0) {
            m2Var.b = 16;
        }
        return m2Var;
    }

    @Override // defpackage.lz0
    public final boolean a(pz0 pz0Var) {
        return this.u.q(pz0Var, null, 0);
    }

    @Override // defpackage.c01
    public final void b(mz0 mz0Var) {
        this.u = mz0Var;
    }

    @Override // defpackage.jv0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m2;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.jv0
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ iv0 generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.jv0
    /* JADX INFO: renamed from: f */
    public final iv0 generateLayoutParams(AttributeSet attributeSet) {
        return new m2(getContext(), attributeSet);
    }

    @Override // defpackage.jv0
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ iv0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    @Override // defpackage.jv0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.jv0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m2(getContext(), attributeSet);
    }

    public Menu getMenu() {
        mz0 mz0Var = this.u;
        if (mz0Var != null) {
            return mz0Var;
        }
        Context context = getContext();
        mz0 mz0Var2 = new mz0(context);
        this.u = mz0Var2;
        mz0Var2.e = new v01(this);
        k2 k2Var = new k2(context);
        this.y = k2Var;
        k2Var.q = true;
        k2Var.r = true;
        k2Var.j = new v01((byte) 22);
        this.u.b(k2Var, this.v);
        k2 k2Var2 = this.y;
        k2Var2.m = this;
        mz0 mz0Var3 = k2Var2.h;
        this.u = mz0Var3;
        return mz0Var3;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        k2 k2Var = this.y;
        j2 j2Var = k2Var.n;
        if (j2Var != null) {
            return j2Var.getDrawable();
        }
        if (k2Var.p) {
            return k2Var.o;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean k(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof l2)) {
            zB = ((l2) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof l2)) ? zB : ((l2) childAt2).c() | zB;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k2 k2Var = this.y;
        if (k2Var != null) {
            k2Var.g();
            if (this.y.h()) {
                this.y.c();
                this.y.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k2 k2Var = this.y;
        if (k2Var != null) {
            k2Var.c();
            g2 g2Var = k2Var.y;
            if (g2Var == null || !g2Var.b()) {
                return;
            }
            g2Var.i.dismiss();
        }
    }

    @Override // defpackage.jv0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.z) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zA = vf2.a(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                m2 m2Var = (m2) childAt.getLayoutParams();
                if (m2Var.c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) m2Var).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) m2Var).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) m2Var).leftMargin) + ((ViewGroup.MarginLayoutParams) m2Var).rightMargin;
                    k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                m2 m2Var2 = (m2) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !m2Var2.c) {
                    int i15 = width2 - ((ViewGroup.MarginLayoutParams) m2Var2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) m2Var2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            m2 m2Var3 = (m2) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !m2Var3.c) {
                int i18 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) m2Var3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((ViewGroup.MarginLayoutParams) m2Var3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // defpackage.jv0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        mz0 mz0Var;
        boolean z = this.z;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.z = z2;
        if (z != z2) {
            this.A = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.z && (mz0Var = this.u) != null && size != this.A) {
            this.A = size;
            mz0Var.p(true);
        }
        int childCount = getChildCount();
        if (!this.z || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                m2 m2Var = (m2) getChildAt(i7).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) m2Var).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) m2Var).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.B;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.C;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                m2 m2Var2 = (m2) childAt.getLayoutParams();
                m2Var2.h = false;
                m2Var2.e = 0;
                m2Var2.d = 0;
                m2Var2.f = false;
                ((ViewGroup.MarginLayoutParams) m2Var2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) m2Var2).rightMargin = 0;
                m2Var2.g = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = m2Var2.c ? 1 : i10;
                m2 m2Var3 = (m2) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                m2Var3.f = !m2Var3.c && z6;
                m2Var3.d = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (m2Var2.f) {
                    i15++;
                }
                if (m2Var2.c) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                m2 m2Var4 = (m2) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (m2Var4.f) {
                    int i28 = m2Var4.d;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                m2 m2Var5 = (m2) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && m2Var5.g) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    m2Var5.d += r11;
                    m2Var5.h = r11;
                    i23--;
                } else if (m2Var5.d == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((m2) getChildAt(0).getLayoutParams()).g) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((m2) getChildAt(i31).getLayoutParams()).g) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    m2 m2Var6 = (m2) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        m2Var6.e = i32;
                        m2Var6.h = true;
                        if (i33 == 0 && !m2Var6.g) {
                            ((ViewGroup.MarginLayoutParams) m2Var6).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (m2Var6.c) {
                        m2Var6.e = i32;
                        m2Var6.h = true;
                        ((ViewGroup.MarginLayoutParams) m2Var6).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((ViewGroup.MarginLayoutParams) m2Var6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((ViewGroup.MarginLayoutParams) m2Var6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                m2 m2Var7 = (m2) childAt4.getLayoutParams();
                if (m2Var7.h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((m2Var7.d * i22) + m2Var7.e, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.y.v = z;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        k2 k2Var = this.y;
        j2 j2Var = k2Var.n;
        if (j2Var != null) {
            j2Var.setImageDrawable(drawable);
        } else {
            k2Var.p = true;
            k2Var.o = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.x = z;
    }

    public void setPopupTheme(int i) {
        if (this.w != i) {
            this.w = i;
            if (i == 0) {
                this.v = getContext();
            } else {
                this.v = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(k2 k2Var) {
        this.y = k2Var;
        k2Var.m = this;
        this.u = k2Var.h;
    }

    @Override // defpackage.jv0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public void setOnMenuItemClickListener(n2 n2Var) {
    }
}
