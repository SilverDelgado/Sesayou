package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import es.uma.seguridad.appbase.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends ViewGroup {
    public WeakReference f;
    public IBinder g;
    public ri2 h;
    public ns i;
    public ds j;
    public yk1 k;
    public boolean l;
    public boolean m;
    public boolean n;

    public v(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        b7 b7Var = new b7(this, (byte) 3);
        addOnAttachStateChangeListener(b7Var);
        h81 h81Var = new h81((byte) 22);
        rc1.k(this).a.add(h81Var);
        this.k = new yk1(this, b7Var, h81Var, (byte) 1);
    }

    private final void setParentContext(ns nsVar) {
        if (this.i != nsVar) {
            this.i = nsVar;
            if (nsVar != null) {
                this.f = null;
            }
            ri2 ri2Var = this.h;
            if (ri2Var != null) {
                ri2Var.a();
                this.h = null;
                if (isAttachedToWindow()) {
                    g();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.g != iBinder) {
            this.g = iBinder;
            this.f = null;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        d();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public abstract void b(he0 he0Var, int i);

    public final void c() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.j == null) {
                b5 b5Var = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof b5) {
                        b5Var = (b5) childAt;
                    }
                }
                if (b5Var != null) {
                    b5Var.setComposeViewContext(l(d91.v(this), b5Var.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                g();
            }
        }
    }

    public final void d() {
        if (this.m) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void e() {
        ds dsVar;
        if (this.i != null || isAttachedToWindow() || ((dsVar = this.j) != null && dsVar.a.isAttachedToWindow())) {
            g();
        } else {
            dk.t("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void f() {
        View childAt = getChildAt(0);
        b5 b5Var = childAt instanceof b5 ? (b5) childAt : null;
        if (b5Var != null && b5Var.N0) {
            b5Var.getComposeViewContext().b();
            b5Var.N0 = false;
        }
        ri2 ri2Var = this.h;
        if (ri2Var != null) {
            ri2Var.a();
        }
        this.h = null;
        requestLayout();
    }

    public final void g() {
        if (this.h == null) {
            byte b = 0;
            try {
                this.m = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    ds dsVarJ = this.j;
                    if (dsVarJ == null) {
                        dsVarJ = j();
                    }
                    this.h = ti2.a(this, dsVarJ, new uq(1003123809, true, new u(this, b)));
                    Trace.endSection();
                    this.m = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.m = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m12getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        wf wfVar = tag instanceof wf ? (wf) tag : null;
        if (wfVar != null) {
            return wfVar.a;
        }
        return 1;
    }

    public final ds getComposeViewContext$ui() {
        return this.j;
    }

    public final boolean getHasComposition() {
        return this.h != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.l;
    }

    public void h(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void i(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.n || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final ds j() {
        ds composeViewContext;
        lf2 lf2Var;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            b5 b5Var = childAt instanceof b5 ? (b5) childAt : null;
            if (b5Var != null) {
                composeViewContext = b5Var.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewV = d91.v(this);
        ds dsVarX = d91.x(viewV);
        if (dsVarX != null) {
            return l(viewV, dsVarX);
        }
        ns nsVarK = k();
        pu0 pu0VarF = na1.f(viewV);
        if (pu0VarF == null) {
            pu0VarF = composeViewContext != null ? composeViewContext.c : null;
            if (pu0VarF == null) {
                dk.t("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        pu0 pu0Var = pu0VarF;
        nq1 nq1VarF = oa1.f(viewV);
        if (nq1VarF == null) {
            nq1VarF = composeViewContext != null ? composeViewContext.d : null;
            if (nq1VarF == null) {
                dk.t("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        nq1 nq1Var = nq1VarF;
        lf2 lf2VarJ = qa1.j(viewV);
        if (lf2VarJ == null) {
            lf2Var = composeViewContext != null ? composeViewContext.e : null;
        } else {
            lf2Var = lf2VarJ;
        }
        ds dsVar = new ds(d91.x(d91.v(viewV)), viewV, nsVarK, pu0Var, nq1Var, lf2Var);
        viewV.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(dsVar));
        return dsVar;
    }

    public final ns k() {
        ll1 ll1Var;
        iw iwVar;
        ca caVar;
        Object objO;
        ns nsVarA = this.i;
        if (nsVarA == null) {
            nsVarA = ki2.a(this);
            if (nsVarA == null) {
                ViewParent parent = getParent();
                while (true) {
                    if (nsVarA != null || !(objO instanceof View)) {
                        objO = parent;
                        break;
                    }
                    objO = parent;
                    View view = (View) objO;
                    nsVarA = ki2.a(view);
                    objO = dw1.o(view);
                }
            }
            boolean z = false;
            if (nsVarA != null) {
                ns nsVar = (!(nsVarA instanceof ll1) || ((hl1) ((ll1) nsVarA).u.getValue()).compareTo(hl1.g) > 0) ? nsVarA : null;
                if (nsVar != null) {
                    this.f = new WeakReference(nsVar);
                }
            } else {
                nsVarA = null;
            }
            if (nsVarA == null) {
                WeakReference weakReference = this.f;
                if (weakReference == null || (nsVarA = (ns) weakReference.get()) == null || ((nsVarA instanceof ll1) && ((hl1) ((ll1) nsVarA).u.getValue()).compareTo(hl1.g) <= 0)) {
                    nsVarA = null;
                }
                if (nsVarA == null) {
                    if (!isAttachedToWindow()) {
                        kk0.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    View view2 = this;
                    Object parent2 = dw1.o(this);
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    ns nsVarA2 = ki2.a(view2);
                    if (nsVarA2 == null) {
                        ((ei2) fi2.a.get()).getClass();
                        iw iwVar2 = r50.f;
                        u22 u22Var = aa.r;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iwVar = (iw) aa.r.getValue();
                        } else {
                            iwVar = (iw) aa.s.get();
                            if (iwVar == null) {
                                dk.t("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        iw iwVarQ = iwVar.q(iwVar2);
                        ca caVar2 = (ca) iwVarQ.u(o3.Y);
                        if (caVar2 != null) {
                            caVar = new ca(caVar2);
                            gq0 gq0Var = (gq0) caVar.h;
                            synchronized (gq0Var.b) {
                                gq0Var.a = false;
                            }
                        } else {
                            caVar = null;
                        }
                        yl1 yl1Var = new yl1();
                        iw x01Var = (w01) iwVarQ.u(v01.g);
                        if (x01Var == null) {
                            x01Var = new x01(view2.getContext().getApplicationContext());
                            yl1Var.f = x01Var;
                        }
                        if (caVar != null) {
                            iwVar2 = caVar;
                        }
                        iw iwVarQ2 = iwVarQ.q(iwVar2).q(x01Var);
                        ll1Var = new ll1(iwVarQ2);
                        synchronized (ll1Var.c) {
                            ll1Var.t = true;
                        }
                        ev evVarB = p5.b(iwVarQ2);
                        pu0 pu0VarF = na1.f(view2);
                        su0 su0VarG = pu0VarF != null ? pu0VarF.g() : null;
                        if (su0VarG == null) {
                            kk0.c("ViewTreeLifecycleOwner not found from " + view2);
                            dk.d();
                            return null;
                        }
                        view2.addOnAttachStateChangeListener(new gi2(view2, ll1Var));
                        su0VarG.a(new ii2(evVarB, caVar, ll1Var, yl1Var));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, ll1Var);
                        se0 se0Var = se0.f;
                        Handler handler = view2.getHandler();
                        int i = wf0.a;
                        view2.addOnAttachStateChangeListener(new b7(wi2.v(se0Var, new vf0(handler, "windowRecomposer cleanup", false).k, new i(ll1Var, view2, z ? 1 : 0, (byte) 27), 2), (byte) 4));
                    } else {
                        if (!(nsVarA2 instanceof ll1)) {
                            dk.t("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        ll1Var = (ll1) nsVarA2;
                    }
                    ll1 ll1Var2 = ((hl1) ll1Var.u.getValue()).compareTo(hl1.g) > 0 ? ll1Var : null;
                    if (ll1Var2 != null) {
                        this.f = new WeakReference(ll1Var2);
                    }
                    return ll1Var;
                }
            }
        }
        return nsVarA;
    }

    public final ds l(View view, ds dsVar) {
        ns nsVarK = k();
        pu0 pu0VarF = na1.f(view);
        lf2 lf2VarJ = qa1.j(view);
        nq1 nq1VarF = oa1.f(view);
        ns nsVar = dsVar.b;
        nq1 nq1Var = dsVar.d;
        pu0 pu0Var = dsVar.c;
        if (nsVarK == nsVar && pu0VarF == pu0Var && lf2VarJ == dsVar.e && nq1VarF == nq1Var) {
            return dsVar;
        }
        if (nsVarK.j() != dsVar.b.j()) {
            f();
        }
        if (pu0VarF == null) {
            pu0VarF = pu0Var;
        }
        ds dsVar2 = new ds(dsVar, view, nsVarK, pu0VarF, nq1VarF == null ? nq1Var : nq1VarF, lf2VarJ);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(dsVar2));
        return dsVar2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x21 x21Var = ki2.a;
        Object objO = dw1.o(this);
        View view = this;
        while (objO instanceof View) {
            View view2 = (View) objO;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objO = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new t(this, (byte) 0));
        } else {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        g();
        i(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m13setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new wf(i));
    }

    public final void setComposeViewContext$ui(ds dsVar) {
        if (this.j != dsVar) {
            if (dsVar == null) {
                f();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                b5 b5Var = childAt instanceof b5 ? (b5) childAt : null;
                if (b5Var != null) {
                    if (b5Var.getCoroutineContext() != dsVar.b.j()) {
                        f();
                    }
                    b5Var.setComposeViewContext(dsVar);
                }
            }
            this.j = dsVar;
        }
    }

    public final void setParentCompositionContext(ns nsVar) {
        setParentContext(nsVar);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.l = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((b5) ((pb1) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.n = true;
    }

    public final void setViewCompositionStrategy(xe2 xe2Var) {
        yk1 yk1Var = this.k;
        if (yk1Var != null) {
            yk1Var.a();
        }
        ((ec1) xe2Var).getClass();
        b7 b7Var = new b7(this, (byte) 3);
        addOnAttachStateChangeListener(b7Var);
        h81 h81Var = new h81((byte) 22);
        rc1.k(this).a.add(h81Var);
        this.k = new yk1(this, b7Var, h81Var, (byte) 1);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        d();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        d();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        d();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, i, layoutParams);
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
