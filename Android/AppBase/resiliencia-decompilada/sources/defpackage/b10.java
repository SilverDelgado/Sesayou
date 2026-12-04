package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import es.uma.seguridad.appbase.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b10 extends pq {
    public zc0 j;
    public z00 k;
    public final View l;
    public final w00 m;
    public boolean n;

    public b10(zc0 zc0Var, z00 z00Var, View view, mq0 mq0Var, yz yzVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.DialogWindowTheme), 0);
        this.j = zc0Var;
        this.k = z00Var;
        this.l = view;
        Window window = getWindow();
        if (window == null) {
            dk.t("Dialog has no window");
            throw null;
        }
        z00 z00Var2 = this.k;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            z00Var2.getClass();
            attributes.type = 2;
            window2.setAttributes(attributes);
        }
        byte b = 1;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.k.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            j1.e(window);
        } else if (i >= 30) {
            j1.d(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-1793));
        }
        window.setGravity(17);
        this.k.getClass();
        w00 w00Var = new w00(getContext(), window);
        this.k.getClass();
        setTitle("");
        w00Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        w00Var.setClipChildren(false);
        w00Var.setElevation(yzVar.y(8.0f));
        w00Var.setOutlineProvider(new a10((byte) 0));
        this.m = w00Var;
        View decorView2 = window.getDecorView();
        ViewGroup viewGroup = decorView2 instanceof ViewGroup ? (ViewGroup) decorView2 : null;
        if (viewGroup != null) {
            h(viewGroup);
        }
        setContentView(w00Var);
        w00Var.setTag(R.id.view_tree_lifecycle_owner, na1.f(view));
        w00Var.setTag(R.id.view_tree_view_model_store_owner, qa1.j(view));
        w00Var.setTag(R.id.view_tree_saved_state_registry_owner, oa1.f(view));
        i(this.j, this.k, mq0Var);
        u81 u81VarD = d();
        h6 h6Var = new h6(this, b);
        u81VarD.getClass();
        u81VarD.a(new vb0(h6Var), this);
    }

    public static final void h(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof w00) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                h(viewGroup2);
            }
        }
    }

    public final void i(zc0 zc0Var, z00 z00Var, mq0 mq0Var) {
        int i;
        this.j = zc0Var;
        this.k = z00Var;
        gt1 gt1Var = z00Var.a;
        boolean zB = r8.b(this.l);
        int iOrdinal = gt1Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    dk.n();
                    return;
                }
                zB = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = mq0Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                dk.n();
                return;
            }
            i = 1;
        }
        w00 w00Var = this.m;
        w00Var.setLayoutDirection(i);
        Window window2 = w00Var.o;
        boolean z = (w00Var.s && true == w00Var.q && true == w00Var.r) ? false : true;
        w00Var.q = true;
        w00Var.r = true;
        if (z && (-2 != window2.getAttributes().width || !w00Var.s)) {
            window2.setLayout(-2, -2);
            w00Var.s = true;
        }
        setCanceledOnTouchOutside(true);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(0);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.k.getClass();
        if (!keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.j.a();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iP;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.k.getClass();
        w00 w00Var = this.m;
        w00Var.getClass();
        if (Math.abs(motionEvent.getX()) > Float.MAX_VALUE || Math.abs(motionEvent.getY()) > Float.MAX_VALUE || (childAt = w00Var.getChildAt(0)) == null) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                this.n = true;
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    this.n = false;
                    return zOnTouchEvent;
                }
            } else if (this.n) {
                this.j.a();
                this.n = false;
                return true;
            }
        } else {
            int left = childAt.getLeft() + w00Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + w00Var.getTop();
            int height = childAt.getHeight() + top;
            int iP2 = vy0.P(motionEvent.getX());
            if (left > iP2 || iP2 > width || top > (iP = vy0.P(motionEvent.getY())) || iP > height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    this.n = true;
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked == 3) {
                        this.n = false;
                        return zOnTouchEvent;
                    }
                } else if (this.n) {
                    this.j.a();
                    this.n = false;
                    return true;
                }
            } else {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0 || actionMasked2 == 1 || actionMasked2 == 3) {
                    this.n = false;
                    return zOnTouchEvent;
                }
            }
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
