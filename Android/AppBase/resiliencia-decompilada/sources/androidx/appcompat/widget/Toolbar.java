package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import defpackage.ce;
import defpackage.hd;
import defpackage.id;
import defpackage.jp1;
import defpackage.k2;
import defpackage.ke;
import defpackage.kk1;
import defpackage.mz0;
import defpackage.n82;
import defpackage.nd;
import defpackage.o82;
import defpackage.p82;
import defpackage.pz0;
import defpackage.q82;
import defpackage.s82;
import defpackage.u82;
import defpackage.v22;
import defpackage.vf2;
import defpackage.w12;
import defpackage.we2;
import defpackage.xx;
import defpackage.y1;
import defpackage.y4;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public int A;
    public final int B;
    public CharSequence C;
    public CharSequence D;
    public ColorStateList E;
    public ColorStateList F;
    public boolean G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public final int[] K;
    public final v22 L;
    public u82 M;
    public k2 N;
    public n82 O;
    public boolean P;
    public final y4 Q;
    public ActionMenuView f;
    public ce g;
    public ce h;
    public hd i;
    public id j;
    public final Drawable k;
    public final CharSequence l;
    public hd m;
    public View n;
    public Context o;
    public int p;
    public int q;
    public int r;
    public final int s;
    public final int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public jp1 y;
    public int z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.B = 8388627;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new int[2];
        this.L = new v22(this, (byte) 3);
        this.Q = new y4(this, (byte) 10);
        Context context2 = getContext();
        int[] iArr = kk1.x;
        ke keVarV = ke.v(context2, attributeSet, iArr, R.attr.toolbarStyle);
        we2.e(this, context, iArr, attributeSet, (TypedArray) keVarV.g, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) keVarV.g;
        this.q = typedArray.getResourceId(28, 0);
        this.r = typedArray.getResourceId(19, 0);
        this.B = typedArray.getInteger(0, 8388627);
        this.s = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.x = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        this.v = dimensionPixelOffset;
        this.u = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.u = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.v = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.w = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.x = dimensionPixelOffset5;
        }
        this.t = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        jp1 jp1Var = this.y;
        jp1Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            jp1Var.e = dimensionPixelSize;
            jp1Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            jp1Var.f = dimensionPixelSize2;
            jp1Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            jp1Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.z = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.A = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.k = keVarV.k(4);
        this.l = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.o = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableK = keVarV.k(16);
        if (drawableK != null) {
            setNavigationIcon(drawableK);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableK2 = keVarV.k(11);
        if (drawableK2 != null) {
            setLogo(drawableK2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(keVarV.i(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(keVarV.i(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        keVarV.x();
    }

    private MenuInflater getMenuInflater() {
        return new w12(getContext());
    }

    public static o82 h() {
        o82 o82Var = new o82(-2, -2);
        o82Var.b = (byte) 0;
        o82Var.a = 8388627;
        return o82Var;
    }

    public static o82 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof o82;
        if (z) {
            o82 o82Var = (o82) layoutParams;
            o82 o82Var2 = new o82(o82Var);
            o82Var2.b = (byte) 0;
            o82Var2.b = o82Var.b;
            return o82Var2;
        }
        if (z) {
            o82 o82Var3 = new o82((o82) layoutParams);
            o82Var3.b = (byte) 0;
            return o82Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            o82 o82Var4 = new o82(layoutParams);
            o82Var4.b = (byte) 0;
            return o82Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        o82 o82Var5 = new o82(marginLayoutParams);
        o82Var5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) o82Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) o82Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) o82Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) o82Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return o82Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        WeakHashMap weakHashMap = we2.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                o82 o82Var = (o82) childAt.getLayoutParams();
                if (o82Var.b == 0 && r(childAt)) {
                    int i3 = o82Var.a;
                    WeakHashMap weakHashMap2 = we2.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            o82 o82Var2 = (o82) childAt2.getLayoutParams();
            if (o82Var2.b == 0 && r(childAt2)) {
                int i5 = o82Var2.a;
                WeakHashMap weakHashMap3 = we2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        o82 o82VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            o82VarI = h();
        } else {
            o82VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (o82) layoutParams;
        }
        o82VarI.b = (byte) 1;
        if (!z || this.n == null) {
            addView(view, o82VarI);
        } else {
            view.setLayoutParams(o82VarI);
            this.J.add(view);
        }
    }

    public final void c() {
        if (this.m == null) {
            hd hdVar = new hd(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.m = hdVar;
            hdVar.setImageDrawable(this.k);
            this.m.setContentDescription(this.l);
            o82 o82VarH = h();
            o82VarH.a = (this.s & 112) | 8388611;
            o82VarH.b = (byte) 2;
            this.m.setLayoutParams(o82VarH);
            this.m.setOnClickListener(new y1(this, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof o82);
    }

    public final void d() {
        if (this.y == null) {
            jp1 jp1Var = new jp1();
            jp1Var.a = 0;
            jp1Var.b = 0;
            jp1Var.c = Integer.MIN_VALUE;
            jp1Var.d = Integer.MIN_VALUE;
            jp1Var.e = 0;
            jp1Var.f = 0;
            jp1Var.g = false;
            jp1Var.h = false;
            this.y = jp1Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f;
        if (actionMenuView.u == null) {
            mz0 mz0Var = (mz0) actionMenuView.getMenu();
            if (this.O == null) {
                this.O = new n82(this);
            }
            this.f.setExpandedActionViewsExclusive(true);
            mz0Var.b(this.O, this.o);
        }
    }

    public final void f() {
        if (this.f == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f = actionMenuView;
            actionMenuView.setPopupTheme(this.p);
            this.f.setOnMenuItemClickListener(this.L);
            this.f.getClass();
            o82 o82VarH = h();
            o82VarH.a = (this.s & 112) | 8388613;
            this.f.setLayoutParams(o82VarH);
            b(this.f, false);
        }
    }

    public final void g() {
        if (this.i == null) {
            this.i = new hd(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            o82 o82VarH = h();
            o82VarH.a = (this.s & 112) | 8388611;
            this.i.setLayoutParams(o82VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        o82 o82Var = new o82(context, attributeSet);
        o82Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kk1.b);
        o82Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        o82Var.b = (byte) 0;
        return o82Var;
    }

    public CharSequence getCollapseContentDescription() {
        hd hdVar = this.m;
        if (hdVar != null) {
            return hdVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        hd hdVar = this.m;
        if (hdVar != null) {
            return hdVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        jp1 jp1Var = this.y;
        if (jp1Var != null) {
            return jp1Var.g ? jp1Var.a : jp1Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.A;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        jp1 jp1Var = this.y;
        if (jp1Var != null) {
            return jp1Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        jp1 jp1Var = this.y;
        if (jp1Var != null) {
            return jp1Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        jp1 jp1Var = this.y;
        if (jp1Var != null) {
            return jp1Var.g ? jp1Var.b : jp1Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.z;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        mz0 mz0Var;
        ActionMenuView actionMenuView = this.f;
        return (actionMenuView == null || (mz0Var = actionMenuView.u) == null || !mz0Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.A, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = we2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = we2.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.z, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        id idVar = this.j;
        if (idVar != null) {
            return idVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        id idVar = this.j;
        if (idVar != null) {
            return idVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        hd hdVar = this.i;
        if (hdVar != null) {
            return hdVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        hd hdVar = this.i;
        if (hdVar != null) {
            return hdVar.getDrawable();
        }
        return null;
    }

    public k2 getOuterActionMenuPresenter() {
        return this.N;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.o;
    }

    public int getPopupTheme() {
        return this.p;
    }

    public CharSequence getSubtitle() {
        return this.D;
    }

    public final TextView getSubtitleTextView() {
        return this.h;
    }

    public CharSequence getTitle() {
        return this.C;
    }

    public int getTitleMarginBottom() {
        return this.x;
    }

    public int getTitleMarginEnd() {
        return this.v;
    }

    public int getTitleMarginStart() {
        return this.u;
    }

    public int getTitleMarginTop() {
        return this.w;
    }

    public final TextView getTitleTextView() {
        return this.g;
    }

    public xx getWrapper() {
        Drawable drawable;
        u82 u82Var = this.M;
        if (u82Var == null) {
            u82Var = new u82();
            u82Var.n = 0;
            u82Var.a = this;
            u82Var.h = getTitle();
            u82Var.i = getSubtitle();
            u82Var.g = u82Var.h != null;
            u82Var.f = getNavigationIcon();
            ke keVarV = ke.v(getContext(), null, kk1.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) keVarV.g;
            u82Var.o = keVarV.k(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                u82Var.g = true;
                u82Var.h = text;
                if ((u82Var.b & 8) != 0) {
                    setTitle(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                u82Var.i = text2;
                if ((u82Var.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableK = keVarV.k(20);
            if (drawableK != null) {
                u82Var.e = drawableK;
                u82Var.c();
            }
            Drawable drawableK2 = keVarV.k(17);
            if (drawableK2 != null) {
                u82Var.d = drawableK2;
                u82Var.c();
            }
            if (u82Var.f == null && (drawable = u82Var.o) != null) {
                u82Var.f = drawable;
                if ((u82Var.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            u82Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = u82Var.c;
                if (view != null && (u82Var.b & 16) != 0) {
                    removeView(view);
                }
                u82Var.c = viewInflate;
                if (viewInflate != null && (u82Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                u82Var.a(u82Var.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.y.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.q = resourceId2;
                ce ceVar = this.g;
                if (ceVar != null) {
                    ceVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.r = resourceId3;
                ce ceVar2 = this.h;
                if (ceVar2 != null) {
                    ceVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            keVarV.x();
            if (R.string.abc_action_bar_up_description != u82Var.n) {
                u82Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = u82Var.n;
                    u82Var.j = i != 0 ? getContext().getString(i) : null;
                    u82Var.b();
                }
            }
            u82Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new s82(u82Var));
            this.M = u82Var;
        }
        return u82Var;
    }

    public final int j(View view, int i) {
        o82 o82Var = (o82) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = o82Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.B & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) o82Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) o82Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) o82Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.J.contains(view);
    }

    public final int n(View view, int i, int i2, int[] iArr) {
        o82 o82Var = (o82) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) o82Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) o82Var).rightMargin + iMax;
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        o82 o82Var = (o82) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) o82Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) o82Var).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.Q);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.H = false;
        }
        if (!this.H) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.H = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.H = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        ce ceVar;
        ce ceVar2;
        o82 o82Var;
        o82 o82Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iN2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        id idVar;
        View view;
        ActionMenuView actionMenuView;
        hd hdVar;
        WeakHashMap weakHashMap = we2.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.K;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (r(this.i)) {
            hd hdVar2 = this.i;
            if (z3) {
                iO = o(hdVar2, i26, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(hdVar2, paddingLeft, iMin2, iArr);
            }
            if (r(this.m)) {
                hdVar = this.m;
                if (z3) {
                    iO = o(hdVar, iO, iMin2, iArr);
                } else {
                    iN = n(hdVar, iN, iMin2, iArr);
                }
            }
            if (r(this.f)) {
                actionMenuView = this.f;
                if (z3) {
                    iN = n(actionMenuView, iN, iMin2, iArr);
                } else {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i26 - currentContentInsetRight);
            if (r(this.n)) {
                view = this.n;
                if (z3) {
                    iMin = o(view, iMin, iMin2, iArr);
                } else {
                    iMax = n(view, iMax, iMin2, iArr);
                }
            }
            if (r(this.j)) {
                idVar = this.j;
                if (z3) {
                    iMin = o(idVar, iMin, iMin2, iArr);
                } else {
                    iMax = n(idVar, iMax, iMin2, iArr);
                }
            }
            zR = r(this.g);
            zR2 = r(this.h);
            if (zR) {
                o82 o82Var3 = (o82) this.g.getLayoutParams();
                measuredHeight = this.g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) o82Var3).topMargin + ((ViewGroup.MarginLayoutParams) o82Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                o82 o82Var4 = (o82) this.h.getLayoutParams();
                measuredHeight = this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) o82Var4).topMargin + ((ViewGroup.MarginLayoutParams) o82Var4).bottomMargin + measuredHeight;
            }
            if (zR || zR2) {
                if (zR) {
                    ceVar = this.g;
                } else {
                    ceVar = this.h;
                }
                if (zR2) {
                    ceVar2 = this.h;
                } else {
                    ceVar2 = this.g;
                }
                o82Var = (o82) ceVar.getLayoutParams();
                o82Var2 = (o82) ceVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zR && this.g.getMeasuredWidth() > 0) || (zR2 && this.h.getMeasuredWidth() > 0);
                i6 = this.B & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) o82Var).bottomMargin;
                        i17 = this.x;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin) - this.x) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.u;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zR) {
                        o82 o82Var5 = (o82) this.g.getLayoutParams();
                        int measuredWidth2 = iMin - this.g.getMeasuredWidth();
                        int measuredHeight2 = this.g.getMeasuredHeight() + paddingTop;
                        this.g.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.v;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) o82Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zR2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                        this.h.layout(iMin - this.h.getMeasuredWidth(), i28, iMin, this.h.getMeasuredHeight() + i28);
                        i13 = iMin - this.v;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.u;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zR) {
                        o82 o82Var6 = (o82) this.g.getLayoutParams();
                        int measuredWidth3 = this.g.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.g.getMeasuredHeight() + paddingTop;
                        this.g.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.v;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) o82Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zR2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.h.getMeasuredWidth() + iMax;
                        this.h.layout(iMax, i30, measuredWidth4, this.h.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.v;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.I;
            a(3, arrayList);
            size = arrayList.size();
            iN2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iN2 = n((View) arrayList.get(i18), iN2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = o((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                o82 o82Var7 = (o82) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) o82Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) o82Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iN2) {
                if (i25 > iMin) {
                    iN2 = i24 - (i25 - iMin);
                } else {
                    iN2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iN2 = n((View) arrayList.get(i23), iN2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i26;
        if (r(this.m)) {
            hdVar = this.m;
            if (z3) {
                iO = o(hdVar, iO, iMin2, iArr);
            } else {
                iN = n(hdVar, iN, iMin2, iArr);
            }
        }
        if (r(this.f)) {
            actionMenuView = this.f;
            if (z3) {
                iN = n(actionMenuView, iN, iMin2, iArr);
            } else {
                iO = o(actionMenuView, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i26 - currentContentInsetRight2);
        if (r(this.n)) {
            view = this.n;
            if (z3) {
                iMin = o(view, iMin, iMin2, iArr);
            } else {
                iMax = n(view, iMax, iMin2, iArr);
            }
        }
        if (r(this.j)) {
            idVar = this.j;
            if (z3) {
                iMin = o(idVar, iMin, iMin2, iArr);
            } else {
                iMax = n(idVar, iMax, iMin2, iArr);
            }
        }
        zR = r(this.g);
        zR2 = r(this.h);
        if (zR) {
            o82 o82Var8 = (o82) this.g.getLayoutParams();
            measuredHeight = this.g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) o82Var8).topMargin + ((ViewGroup.MarginLayoutParams) o82Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            o82 o82Var9 = (o82) this.h.getLayoutParams();
            measuredHeight = this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) o82Var9).topMargin + ((ViewGroup.MarginLayoutParams) o82Var9).bottomMargin + measuredHeight;
        }
        if (zR) {
            if (zR) {
                ceVar = this.g;
            } else {
                ceVar = this.h;
            }
            if (zR2) {
                ceVar2 = this.h;
            } else {
                ceVar2 = this.g;
            }
            o82Var = (o82) ceVar.getLayoutParams();
            o82Var2 = (o82) ceVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zR) {
            }
            i6 = this.B & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) o82Var).bottomMargin;
                    i17 = this.x;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin) - this.x) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.u;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zR) {
                    o82 o82Var10 = (o82) this.g.getLayoutParams();
                    int measuredWidth5 = iMin - this.g.getMeasuredWidth();
                    int measuredHeight4 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.v;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) o82Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zR2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                    this.h.layout(iMin - this.h.getMeasuredWidth(), i211, iMin, this.h.getMeasuredHeight() + i211);
                    i13 = iMin - this.v;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.u;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zR) {
                    o82 o82Var11 = (o82) this.g.getLayoutParams();
                    int measuredWidth6 = this.g.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.v;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) o82Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zR2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.h.getMeasuredWidth() + iMax;
                    this.h.layout(iMax, i35, measuredWidth7, this.h.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.v;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zR) {
                ceVar = this.g;
            } else {
                ceVar = this.h;
            }
            if (zR2) {
                ceVar2 = this.h;
            } else {
                ceVar2 = this.g;
            }
            o82Var = (o82) ceVar.getLayoutParams();
            o82Var2 = (o82) ceVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zR) {
            }
            i6 = this.B & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) o82Var).topMargin + this.w;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) o82Var).bottomMargin;
                    i17 = this.x;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) o82Var2).bottomMargin) - this.x) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.u;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zR) {
                    o82 o82Var12 = (o82) this.g.getLayoutParams();
                    int measuredWidth8 = iMin - this.g.getMeasuredWidth();
                    int measuredHeight6 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.v;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) o82Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zR2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                    this.h.layout(iMin - this.h.getMeasuredWidth(), i214, iMin, this.h.getMeasuredHeight() + i214);
                    i13 = iMin - this.v;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.u;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zR) {
                    o82 o82Var13 = (o82) this.g.getLayoutParams();
                    int measuredWidth9 = this.g.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.g.getMeasuredHeight() + paddingTop;
                    this.g.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.v;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) o82Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zR2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((o82) this.h.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.h.getMeasuredWidth() + iMax;
                    this.h.layout(iMax, i36, measuredWidth10, this.h.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.v;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.I;
        a(3, arrayList);
        size = arrayList.size();
        iN2 = iMax;
        while (i18 < size) {
            iN2 = n((View) arrayList.get(i18), iN2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = o((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            o82 o82Var14 = (o82) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) o82Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) o82Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iN2) {
            if (i25 > iMin) {
                iN2 = i24 - (i25 - iMin);
            } else {
                iN2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iN2 = n((View) arrayList.get(i23), iN2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = vf2.a(this);
        int i3 = !zA ? 1 : 0;
        int i4 = 0;
        if (r(this.i)) {
            q(this.i, i, 0, i2, this.t);
            iK = k(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(0, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.i.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.m)) {
            q(this.m, i, 0, i2, this.t);
            iK = k(this.m) + this.m.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.m) + this.m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.m.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.K;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.f)) {
            q(this.f, i, iMax3, i2, this.t);
            iK2 = k(this.f) + this.f.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - iK2);
        if (r(this.n)) {
            iMax5 += p(this.n, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.n) + this.n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.n.getMeasuredState());
        }
        if (r(this.j)) {
            iMax5 += p(this.j, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((o82) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                iMax5 += p(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i6 = iMax5;
        int i7 = this.w + this.x;
        int i8 = this.u + this.v;
        if (r(this.g)) {
            p(this.g, i, i6 + i8, i2, i7, iArr);
            int iK3 = k(this.g) + this.g.getMeasuredWidth();
            iL = l(this.g) + this.g.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.g.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.h)) {
            iMax2 = Math.max(iMax2, p(this.h, i, i6 + i8, i2, i7 + iL, iArr));
            iL += l(this.h) + this.h.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.h.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i6 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.P) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = getChildAt(i9);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof q82)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        q82 q82Var = (q82) parcelable;
        super.onRestoreInstanceState(q82Var.f);
        ActionMenuView actionMenuView = this.f;
        mz0 mz0Var = actionMenuView != null ? actionMenuView.u : null;
        int i = q82Var.h;
        if (i != 0 && this.O != null && mz0Var != null && (menuItemFindItem = mz0Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (q82Var.i) {
            y4 y4Var = this.Q;
            removeCallbacks(y4Var);
            post(y4Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        jp1 jp1Var = this.y;
        boolean z = i == 1;
        if (z == jp1Var.g) {
            return;
        }
        jp1Var.g = z;
        if (!jp1Var.h) {
            jp1Var.a = jp1Var.e;
            jp1Var.b = jp1Var.f;
            return;
        }
        if (z) {
            int i2 = jp1Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = jp1Var.e;
            }
            jp1Var.a = i2;
            int i3 = jp1Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = jp1Var.f;
            }
            jp1Var.b = i3;
            return;
        }
        int i4 = jp1Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = jp1Var.e;
        }
        jp1Var.a = i4;
        int i5 = jp1Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = jp1Var.f;
        }
        jp1Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        k2 k2Var;
        pz0 pz0Var;
        q82 q82Var = new q82(super.onSaveInstanceState());
        n82 n82Var = this.O;
        if (n82Var != null && (pz0Var = n82Var.g) != null) {
            q82Var.h = pz0Var.a;
        }
        ActionMenuView actionMenuView = this.f;
        q82Var.i = (actionMenuView == null || (k2Var = actionMenuView.y) == null || !k2Var.h()) ? false : true;
        return q82Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G = false;
        }
        if (!this.G) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.G = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.G = false;
        return true;
    }

    public final int p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        hd hdVar = this.m;
        if (hdVar != null) {
            hdVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.m.setImageDrawable(drawable);
        } else {
            hd hdVar = this.m;
            if (hdVar != null) {
                hdVar.setImageDrawable(this.k);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.P = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.A) {
            this.A = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.z) {
            this.z = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        id idVar = this.j;
        if (drawable != null) {
            if (idVar == null) {
                idVar = new id(getContext(), null, 0);
                this.j = idVar;
            }
            if (!m(idVar)) {
                b(this.j, true);
            }
        } else if (idVar != null && m(idVar)) {
            removeView(this.j);
            this.J.remove(this.j);
        }
        id idVar2 = this.j;
        if (idVar2 != null) {
            idVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.j == null) {
            this.j = new id(getContext(), null, 0);
        }
        id idVar = this.j;
        if (idVar != null) {
            idVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        hd hdVar = this.i;
        if (hdVar != null) {
            hdVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!m(this.i)) {
                b(this.i, true);
            }
        } else {
            hd hdVar = this.i;
            if (hdVar != null && m(hdVar)) {
                removeView(this.i);
                this.J.remove(this.i);
            }
        }
        hd hdVar2 = this.i;
        if (hdVar2 != null) {
            hdVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.i.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.p != i) {
            this.p = i;
            if (i == 0) {
                this.o = getContext();
            } else {
                this.o = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        ce ceVar = this.h;
        if (!zIsEmpty) {
            if (ceVar == null) {
                Context context = getContext();
                ce ceVar2 = new ce(context, null);
                this.h = ceVar2;
                ceVar2.setSingleLine();
                this.h.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.r;
                if (i != 0) {
                    this.h.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.h.setTextColor(colorStateList);
                }
            }
            if (!m(this.h)) {
                b(this.h, true);
            }
        } else if (ceVar != null && m(ceVar)) {
            removeView(this.h);
            this.J.remove(this.h);
        }
        ce ceVar3 = this.h;
        if (ceVar3 != null) {
            ceVar3.setText(charSequence);
        }
        this.D = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        ce ceVar = this.h;
        if (ceVar != null) {
            ceVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        ce ceVar = this.g;
        if (!zIsEmpty) {
            if (ceVar == null) {
                Context context = getContext();
                ce ceVar2 = new ce(context, null);
                this.g = ceVar2;
                ceVar2.setSingleLine();
                this.g.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.q;
                if (i != 0) {
                    this.g.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.E;
                if (colorStateList != null) {
                    this.g.setTextColor(colorStateList);
                }
            }
            if (!m(this.g)) {
                b(this.g, true);
            }
        } else if (ceVar != null && m(ceVar)) {
            removeView(this.g);
            this.J.remove(this.g);
        }
        ce ceVar3 = this.g;
        if (ceVar3 != null) {
            ceVar3.setText(charSequence);
        }
        this.C = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.x = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.v = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.u = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.w = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.E = colorStateList;
        ce ceVar = this.g;
        if (ceVar != null) {
            ceVar.setTextColor(colorStateList);
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(nd.a(getContext(), i));
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(nd.a(getContext(), i));
    }

    public void setOnMenuItemClickListener(p82 p82Var) {
    }

    public void setLogo(int i) {
        setLogo(nd.a(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
