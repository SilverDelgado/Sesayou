package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bw0 implements zw1 {
    public static final Method E;
    public static final Method F;
    public Rect B;
    public boolean C;
    public final kd D;
    public final Context f;
    public ListAdapter g;
    public e40 h;
    public int k;
    public int l;
    public boolean n;
    public boolean o;
    public boolean p;
    public ex s;
    public View t;
    public AdapterView.OnItemClickListener u;
    public final Handler z;
    public final int i = -2;
    public int j = -2;
    public final short m = 1002;
    public int q = 0;
    public final int r = Integer.MAX_VALUE;
    public final yv0 v = new yv0(this, 1);
    public final aw0 w = new aw0(this);
    public final zv0 x = new zv0(this);
    public final yv0 y = new yv0(this, 0);
    public final Rect A = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                E = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                F = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public bw0(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.f = context;
        this.z = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kk1.o, i, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.l = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.n = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        kd kdVar = new kd(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kk1.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            kdVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        kdVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : nd.a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.D = kdVar;
        kdVar.setInputMethodMode(1);
    }

    @Override // defpackage.zw1
    public final boolean a() {
        return this.D.isShowing();
    }

    public final int b() {
        return this.k;
    }

    @Override // defpackage.zw1
    public final void c() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        e40 e40Var;
        e40 e40Var2 = this.h;
        Context context = this.f;
        kd kdVar = this.D;
        if (e40Var2 == null) {
            e40 e40VarQ = q(context, !this.C);
            this.h = e40VarQ;
            e40VarQ.setAdapter(this.g);
            this.h.setOnItemClickListener(this.u);
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            this.h.setOnItemSelectedListener(new xv0(this, (byte) 0));
            this.h.setOnScrollListener(this.x);
            kdVar.setContentView(this.h);
        }
        Drawable background = kdVar.getBackground();
        Rect rect = this.A;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.n) {
                this.l = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = kdVar.getMaxAvailableHeight(this.t, this.l, kdVar.getInputMethodMode() == 2);
        int i3 = this.i;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.j;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA = this.h.a(iMakeMeasureSpec, maxAvailableHeight);
            paddingBottom = iA + (iA > 0 ? this.h.getPaddingBottom() + this.h.getPaddingTop() + i : 0);
        }
        boolean z = kdVar.getInputMethodMode() == 2;
        kdVar.setWindowLayoutType(this.m);
        if (kdVar.isShowing()) {
            View view = this.t;
            WeakHashMap weakHashMap = we2.a;
            if (view.isAttachedToWindow()) {
                int width = this.j;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.t.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.j;
                    if (z) {
                        kdVar.setWidth(i5 == -1 ? -1 : 0);
                        kdVar.setHeight(0);
                    } else {
                        kdVar.setWidth(i5 == -1 ? -1 : 0);
                        kdVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                kdVar.setOutsideTouchable(true);
                View view2 = this.t;
                int i6 = width;
                int i7 = this.k;
                int i8 = this.l;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                kdVar.update(view2, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.j;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.t.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        kdVar.setWidth(width2);
        kdVar.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = E;
            if (method != null) {
                try {
                    method.invoke(kdVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            kdVar.setIsClippedToScreen(true);
        }
        kdVar.setOutsideTouchable(true);
        kdVar.setTouchInterceptor(this.w);
        if (this.p) {
            kdVar.setOverlapAnchor(this.o);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = F;
            if (method2 != null) {
                try {
                    method2.invoke(kdVar, this.B);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            kdVar.setEpicenterBounds(this.B);
        }
        kdVar.showAsDropDown(this.t, this.k, this.l, this.q);
        this.h.setSelection(-1);
        if ((!this.C || this.h.isInTouchMode()) && (e40Var = this.h) != null) {
            e40Var.setListSelectionHidden(true);
            e40Var.requestLayout();
        }
        if (this.C) {
            return;
        }
        this.z.post(this.y);
    }

    public final Drawable d() {
        return this.D.getBackground();
    }

    @Override // defpackage.zw1
    public final void dismiss() {
        kd kdVar = this.D;
        kdVar.dismiss();
        kdVar.setContentView(null);
        this.h = null;
        this.z.removeCallbacks(this.v);
    }

    public final void g(Drawable drawable) {
        this.D.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.zw1
    public final e40 h() {
        return this.h;
    }

    public final void j(int i) {
        this.l = i;
        this.n = true;
    }

    public final void l(int i) {
        this.k = i;
    }

    public final int n() {
        if (this.n) {
            return this.l;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        ex exVar = this.s;
        if (exVar == null) {
            this.s = new ex(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(exVar);
            }
        }
        this.g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.s);
        }
        e40 e40Var = this.h;
        if (e40Var != null) {
            e40Var.setAdapter(this.g);
        }
    }

    public e40 q(Context context, boolean z) {
        return new e40(context, z);
    }

    public final void r(int i) {
        Drawable background = this.D.getBackground();
        if (background == null) {
            this.j = i;
            return;
        }
        Rect rect = this.A;
        background.getPadding(rect);
        this.j = rect.left + rect.right + i;
    }
}
