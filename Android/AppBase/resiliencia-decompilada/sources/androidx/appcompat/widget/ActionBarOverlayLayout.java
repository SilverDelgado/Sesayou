package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import defpackage.a2;
import defpackage.ah2;
import defpackage.b2;
import defpackage.bh2;
import defpackage.c2;
import defpackage.ch2;
import defpackage.dh2;
import defpackage.dk;
import defpackage.e70;
import defpackage.eh2;
import defpackage.fh2;
import defpackage.gh2;
import defpackage.i61;
import defpackage.j61;
import defpackage.k2;
import defpackage.lg2;
import defpackage.mz0;
import defpackage.n82;
import defpackage.nd;
import defpackage.qe2;
import defpackage.qh2;
import defpackage.rf2;
import defpackage.th2;
import defpackage.u82;
import defpackage.we2;
import defpackage.xx;
import defpackage.yg2;
import defpackage.z1;
import defpackage.zk0;
import defpackage.zz0;
import es.uma.seguridad.appbase.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements i61, j61 {
    public static final int[] G = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public OverScroller A;
    public ViewPropertyAnimator B;
    public final z1 C;
    public final a2 D;
    public final a2 E;
    public final e70 F;
    public int f;
    public int g;
    public ContentFrameLayout h;
    public ActionBarContainer i;
    public xx j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public final Rect s;
    public final Rect t;
    public final Rect u;
    public th2 v;
    public th2 w;
    public th2 x;
    public th2 y;
    public b2 z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0;
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        th2 th2Var = th2.b;
        this.v = th2Var;
        this.w = th2Var;
        this.x = th2Var;
        this.y = th2Var;
        this.C = new z1(this);
        this.D = new a2(this, (byte) 0);
        this.E = new a2(this, (byte) 1);
        i(context);
        this.F = new e70();
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        c2 c2Var = (c2) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c2Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c2Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c2Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c2Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c2Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c2Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c2Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c2Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.i61
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.i61
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.j61
    public final void c(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(nestedScrollView, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c2;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.k == null || this.l) {
            return;
        }
        if (this.i.getVisibility() == 0) {
            translationY = (int) (this.i.getTranslationY() + this.i.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.k.setBounds(0, translationY, getWidth(), this.k.getIntrinsicHeight() + translationY);
        this.k.draw(canvas);
    }

    @Override // defpackage.i61
    public final void e(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    @Override // defpackage.i61
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c2(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c2(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.i;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        e70 e70Var = this.F;
        return e70Var.b | e70Var.a;
    }

    public CharSequence getTitle() {
        k();
        return ((u82) this.j).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.D);
        removeCallbacks(this.E);
        ViewPropertyAnimator viewPropertyAnimator = this.B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(G);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.k = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.l = context.getApplicationInfo().targetSdkVersion < 19;
        this.A = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((u82) this.j).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((u82) this.j).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        xx wrapper;
        if (this.h == null) {
            this.h = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.i = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof xx) {
                wrapper = (xx) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    dk.t("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.j = wrapper;
        }
    }

    public final void l(mz0 mz0Var, zz0 zz0Var) {
        k();
        u82 u82Var = (u82) this.j;
        Toolbar toolbar = u82Var.a;
        k2 k2Var = u82Var.m;
        if (k2Var == null) {
            k2Var = new k2(toolbar.getContext());
            u82Var.m = k2Var;
        }
        k2Var.j = zz0Var;
        if (mz0Var == null && toolbar.f == null) {
            return;
        }
        toolbar.f();
        mz0 mz0Var2 = toolbar.f.u;
        if (mz0Var2 == mz0Var) {
            return;
        }
        if (mz0Var2 != null) {
            mz0Var2.r(toolbar.N);
            mz0Var2.r(toolbar.O);
        }
        if (toolbar.O == null) {
            toolbar.O = new n82(toolbar);
        }
        k2Var.v = true;
        Context context = toolbar.o;
        if (mz0Var != null) {
            mz0Var.b(k2Var, context);
            mz0Var.b(toolbar.O, toolbar.o);
        } else {
            k2Var.i(context, null);
            toolbar.O.i(toolbar.o, null);
            k2Var.g();
            toolbar.O.g();
        }
        toolbar.f.setPopupTheme(toolbar.p);
        toolbar.f.setPresenter(k2Var);
        toolbar.N = k2Var;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        th2 th2VarC = th2.c(windowInsets, null);
        qh2 qh2Var = th2VarC.a;
        boolean zG = g(this.i, new Rect(qh2Var.m().a, qh2Var.m().b, qh2Var.m().c, qh2Var.m().d), false);
        WeakHashMap weakHashMap = we2.a;
        Rect rect = this.s;
        qe2.b(this, th2VarC, rect);
        th2 th2VarQ = qh2Var.q(rect.left, rect.top, rect.right, rect.bottom);
        this.v = th2VarQ;
        boolean z = true;
        if (!this.w.equals(th2VarQ)) {
            this.w = this.v;
            zG = true;
        }
        Rect rect2 = this.t;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return qh2Var.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = we2.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                c2 c2Var = (c2) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c2Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c2Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        gh2 ah2Var;
        k();
        measureChildWithMargins(this.i, i, 0, i2, 0);
        c2 c2Var = (c2) this.i.getLayoutParams();
        int iMax = Math.max(0, this.i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2Var).leftMargin + ((ViewGroup.MarginLayoutParams) c2Var).rightMargin);
        int iMax2 = Math.max(0, this.i.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2Var).topMargin + ((ViewGroup.MarginLayoutParams) c2Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.i.getMeasuredState());
        WeakHashMap weakHashMap = we2.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.f;
            if (this.n && this.i.getTabContainer() != null) {
                measuredHeight += this.f;
            }
        } else {
            measuredHeight = this.i.getVisibility() != 8 ? this.i.getMeasuredHeight() : 0;
        }
        Rect rect = this.s;
        Rect rect2 = this.u;
        rect2.set(rect);
        th2 th2Var = this.v;
        this.x = th2Var;
        if (this.m || z) {
            zk0 zk0VarB = zk0.b(th2Var.a.m().a, this.x.a.m().b + measuredHeight, this.x.a.m().c, this.x.a.m().d);
            th2 th2Var2 = this.x;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                ah2Var = new fh2(th2Var2);
            } else if (i3 >= 35) {
                ah2Var = new eh2(th2Var2);
            } else if (i3 >= 34) {
                ah2Var = new dh2(th2Var2);
            } else if (i3 >= 31) {
                ah2Var = new ch2(th2Var2);
            } else if (i3 >= 30) {
                ah2Var = new bh2(th2Var2);
            } else {
                ah2Var = i3 >= 29 ? new ah2(th2Var2) : new yg2(th2Var2);
            }
            ah2Var.h(zk0VarB);
            this.x = ah2Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.x = th2Var.a.q(0, measuredHeight, 0, 0);
        }
        g(this.h, rect2, true);
        if (!this.y.equals(this.x)) {
            th2 th2Var3 = this.x;
            this.y = th2Var3;
            we2.b(this.h, th2Var3);
        }
        measureChildWithMargins(this.h, i, 0, i2, 0);
        c2 c2Var2 = (c2) this.h.getLayoutParams();
        int iMax3 = Math.max(iMax, this.h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c2Var2).leftMargin + ((ViewGroup.MarginLayoutParams) c2Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c2Var2).topMargin + ((ViewGroup.MarginLayoutParams) c2Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.o || !z) {
            return false;
        }
        this.A.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.A.getFinalY() > this.i.getHeight()) {
            h();
            this.E.run();
        } else {
            h();
            this.D.run();
        }
        this.p = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.q + i2;
        this.q = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        lg2 lg2Var;
        rf2 rf2Var;
        this.F.a = i;
        this.q = getActionBarHideOffset();
        h();
        b2 b2Var = this.z;
        if (b2Var == null || (rf2Var = (lg2Var = (lg2) b2Var).s) == null) {
            return;
        }
        rf2Var.a();
        lg2Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.i.getVisibility() != 0) {
            return false;
        }
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.o || this.p) {
            return;
        }
        if (this.q <= this.i.getHeight()) {
            h();
            postDelayed(this.D, 600L);
        } else {
            h();
            postDelayed(this.E, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.r ^ i;
        this.r = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        b2 b2Var = this.z;
        if (b2Var != null) {
            lg2 lg2Var = (lg2) b2Var;
            lg2Var.o = !z2;
            if (z || !z2) {
                if (lg2Var.p) {
                    lg2Var.p = false;
                    lg2Var.d(true);
                }
            } else if (!lg2Var.p) {
                lg2Var.p = true;
                lg2Var.d(true);
            }
        }
        if ((i2 & 256) == 0 || this.z == null) {
            return;
        }
        WeakHashMap weakHashMap = we2.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.g = i;
        b2 b2Var = this.z;
        if (b2Var != null) {
            ((lg2) b2Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.i.setTranslationY(-Math.max(0, Math.min(i, this.i.getHeight())));
    }

    public void setActionBarVisibilityCallback(b2 b2Var) {
        this.z = b2Var;
        if (getWindowToken() != null) {
            ((lg2) this.z).n = this.g;
            int i = this.r;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = we2.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.n = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.o) {
            this.o = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        u82 u82Var = (u82) this.j;
        u82Var.d = i != 0 ? nd.a(u82Var.a.getContext(), i) : null;
        u82Var.c();
    }

    public void setLogo(int i) {
        k();
        u82 u82Var = (u82) this.j;
        u82Var.e = i != 0 ? nd.a(u82Var.a.getContext(), i) : null;
        u82Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.m = z;
        this.l = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((u82) this.j).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        u82 u82Var = (u82) this.j;
        if (u82Var.g) {
            return;
        }
        u82Var.h = charSequence;
        if ((u82Var.b & 8) != 0) {
            u82Var.a.setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c2(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        u82 u82Var = (u82) this.j;
        u82Var.d = drawable;
        u82Var.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // defpackage.i61
    public final void d(int i, int i2, int[] iArr, int i3) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
