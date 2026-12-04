package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 extends FrameLayout {
    public final ArrayList f;
    public final ArrayList g;
    public View.OnApplyWindowInsetsListener h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb0(Context context, AttributeSet attributeSet, dc0 dc0Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jk1.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        ob0 ob0VarB = dc0Var.B(id);
        if (classAttribute != null && ob0VarB == null) {
            if (id == -1) {
                dk.t(hz1.m("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            xb0 xb0VarG = dc0Var.G();
            context.getClassLoader();
            ob0 ob0VarA = xb0VarG.a(classAttribute);
            ob0VarA.getClass();
            ob0VarA.C = id;
            ob0VarA.D = id;
            ob0VarA.E = string;
            ob0VarA.y = dc0Var;
            qb0 qb0Var = dc0Var.w;
            ob0VarA.z = qb0Var;
            ob0VarA.J = true;
            if ((qb0Var == null ? null : qb0Var.F) != null) {
                ob0VarA.J = true;
            }
            pg pgVar = new pg(dc0Var);
            pgVar.o = true;
            ob0VarA.K = this;
            ob0VarA.u = true;
            pgVar.f(getId(), ob0VarA, string);
            if (pgVar.g) {
                dk.t("This transaction is already being added to the back stack");
                throw null;
            }
            dc0 dc0Var2 = pgVar.q;
            if (dc0Var2.w != null && !dc0Var2.J) {
                dc0Var2.y(true);
                pg pgVar2 = dc0Var2.h;
                if (pgVar2 != null) {
                    pgVar2.r = false;
                    pgVar2.d();
                    if (dc0.J(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + dc0Var2.h + " as part of execSingleAction for action " + pgVar);
                    }
                    dc0Var2.h.e(false, false);
                    dc0Var2.h.a(dc0Var2.L, dc0Var2.M);
                    ArrayList arrayList = dc0Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ob0 ob0Var = ((mc0) obj).b;
                        if (ob0Var != null) {
                            ob0Var.r = false;
                        }
                    }
                    dc0Var2.h = null;
                }
                pgVar.a(dc0Var2.L, dc0Var2.M);
                dc0Var2.b = true;
                try {
                    dc0Var2.V(dc0Var2.L, dc0Var2.M);
                    dc0Var2.d();
                    dc0Var2.g0();
                    if (dc0Var2.K) {
                        dc0Var2.K = false;
                        dc0Var2.e0();
                    }
                    ((HashMap) dc0Var2.c.g).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    dc0Var2.d();
                    throw th;
                }
            }
        }
        ArrayList arrayListS = dc0Var.c.s();
        int size2 = arrayListS.size();
        while (i < size2) {
            Object obj2 = arrayListS.get(i);
            i++;
            ob0 ob0Var2 = ((jc0) obj2).c;
            getId();
        }
    }

    public final void a(View view) {
        if (this.g.contains(view)) {
            this.f.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof ob0 ? (ob0) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            dk.o(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        th2 th2VarC;
        windowInsets.getClass();
        th2 th2VarC2 = th2.c(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.h;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            th2VarC = th2.c(windowInsetsOnApplyWindowInsets, null);
        } else {
            WeakHashMap weakHashMap = we2.a;
            WindowInsets windowInsetsB = th2VarC2.b();
            if (windowInsetsB != null && !windowInsetsB.equals(windowInsetsB)) {
                th2VarC2 = th2.c(windowInsetsB, this);
            }
            th2VarC = th2VarC2;
        }
        if (!th2VarC.a.r()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                we2.b(getChildAt(i), th2VarC);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.i) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.i) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.g.remove(view);
        if (this.f.remove(view)) {
            this.i = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends ob0> F getFragment() {
        ob0 ob0Var;
        MainActivity mainActivity;
        dc0 dc0VarI;
        View view = this;
        while (true) {
            if (view == null) {
                ob0Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            ob0Var = tag instanceof ob0 ? (ob0) tag : null;
            if (ob0Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (ob0Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    mainActivity = null;
                    break;
                }
                if (context instanceof MainActivity) {
                    mainActivity = (MainActivity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (mainActivity == null) {
                dk.g(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            dc0VarI = ((qb0) mainActivity.z.g).I;
        } else {
            if (!ob0Var.p()) {
                throw new IllegalStateException("The Fragment " + ob0Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            dc0VarI = ob0Var.i();
        }
        return (F) dc0VarI.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.i = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.h = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.g.add(view);
        }
        super.startViewTransition(view);
    }
}
