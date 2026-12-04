package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import es.uma.seguridad.appbase.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class di1 extends v {
    public bm0 A;
    public final h00 B;
    public final Rect C;
    public final ry1 D;
    public dc E;
    public final jd1 F;
    public boolean G;
    public final int[] H;
    public zc0 o;
    public hi1 p;
    public String q;
    public final View r;
    public final boolean s;
    public final sw0 t;
    public final WindowManager u;
    public final WindowManager.LayoutParams v;
    public gi1 w;
    public mq0 x;
    public final jd1 y;
    public final jd1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(zc0 zc0Var, hi1 hi1Var, String str, View view, yz yzVar, gi1 gi1Var, UUID uuid, boolean z) {
        super(view.getContext());
        int i = Build.VERSION.SDK_INT;
        byte b = 11;
        sw0 fi1Var = i >= 30 ? new fi1(b) : i >= 29 ? new ei1(b) : new sw0(b);
        this.o = zc0Var;
        this.p = hi1Var;
        this.q = str;
        this.r = view;
        this.s = z;
        this.t = fi1Var;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.u = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        hi1 hi1Var2 = this.p;
        boolean zB = r8.b(view);
        boolean z2 = hi1Var2.b;
        int i2 = hi1Var2.a;
        if (z2 && zB) {
            i2 |= 8192;
        } else if (z2 && !zB) {
            i2 &= -8193;
        }
        layoutParams.flags = i2;
        layoutParams.type = this.p.f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.v = layoutParams;
        this.w = gi1Var;
        this.x = mq0.f;
        this.y = u71.m(null);
        this.z = u71.m(null);
        this.B = jy1.b(new g8(this, (byte) 13));
        this.C = new Rect();
        this.D = new ry1(new n8(this, (byte) 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, na1.f(view));
        setTag(R.id.view_tree_view_model_store_owner, qa1.j(view));
        setTag(R.id.view_tree_saved_state_registry_owner, oa1.f(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(yzVar.y(8.0f));
        setOutlineProvider(new a10((byte) 1));
        this.F = u71.m(wq.a);
        this.H = new int[2];
    }

    private final od0 getContent() {
        return (od0) this.F.getValue();
    }

    private final bm0 getDisplayBounds() {
        int i = this.p.a & 512;
        View view = this.r;
        Rect rect = this.C;
        sw0 sw0Var = this.t;
        if (i == 0) {
            sw0Var.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            sw0Var.q(view, rect);
        }
        return new bm0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lq0 getParentLayoutCoordinates() {
        return (lq0) this.z.getValue();
    }

    private final void setContent(od0 od0Var) {
        this.F.setValue(od0Var);
    }

    private final void setParentLayoutCoordinates(lq0 lq0Var) {
        this.z.setValue(lq0Var);
    }

    @Override // defpackage.v
    public final void b(he0 he0Var, int i) {
        he0Var.X(-857613600);
        int i2 = (he0Var.h(this) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            getContent().g(he0Var, 0);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u(this, i, (byte) 6);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.p.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                zc0 zc0Var = this.o;
                if (zc0Var != null) {
                    zc0Var.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.v;
    }

    public final mq0 getParentLayoutDirection() {
        return this.x;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final fm0 m9getPopupContentSizebOM6tXw() {
        return (fm0) this.y.getValue();
    }

    public final gi1 getPositionProvider() {
        return this.w;
    }

    @Override // defpackage.v
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.G;
    }

    public final String getTestTag() {
        return this.q;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // defpackage.v
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        super.h(z, i, i2, i3, i4);
        this.p.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.v;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.t.getClass();
        this.u.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.v
    public final void i(int i, int i2) {
        this.p.getClass();
        bm0 displayBounds = getDisplayBounds();
        super.i(View.MeasureSpec.makeMeasureSpec(displayBounds.c - displayBounds.a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.d - displayBounds.b, Integer.MIN_VALUE));
    }

    public final void n(ns nsVar, od0 od0Var) {
        setParentCompositionContext(nsVar);
        setContent(od0Var);
        this.G = true;
    }

    public final void o(zc0 zc0Var, hi1 hi1Var, String str, mq0 mq0Var) {
        int i;
        this.o = zc0Var;
        this.q = str;
        if (!sm.d(this.p, hi1Var)) {
            hi1Var.getClass();
            this.p = hi1Var;
            boolean zB = r8.b(this.r);
            boolean z = hi1Var.b;
            int i2 = hi1Var.a;
            if (z && zB) {
                i2 |= 8192;
            } else if (z && !zB) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.v;
            layoutParams.flags = i2;
            this.t.getClass();
            this.u.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = mq0Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                dk.n();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    @Override // defpackage.v, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D.d();
        if (!this.p.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        dc dcVar = this.E;
        if (dcVar == null) {
            dc dcVar2 = new dc(this.o, (byte) 0);
            this.E = dcVar2;
            dcVar = dcVar2;
        }
        k1.f(this, dcVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ry1 ry1Var = this.D;
        r81 r81Var = ry1Var.h;
        if (r81Var != null) {
            r81Var.a();
        }
        ry1Var.a();
        if (Build.VERSION.SDK_INT >= 33) {
            k1.g(this, this.E);
        }
        this.E = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.p.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            zc0 zc0Var = this.o;
            if (zc0Var != null) {
                zc0Var.a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            zc0 zc0Var2 = this.o;
            if (zc0Var2 != null) {
                zc0Var2.a();
            }
        }
        return true;
    }

    public final void p() {
        lq0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.B()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jQ = parentLayoutCoordinates.Q();
            long jC = this.s ? parentLayoutCoordinates.c(0L) : parentLayoutCoordinates.i(0L);
            long jRound = (((long) Math.round(Float.intBitsToFloat((int) (jC >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jC & 4294967295L)))) & 4294967295L);
            int i = (int) (jRound >> 32);
            int i2 = (int) (jRound & 4294967295L);
            bm0 bm0Var = new bm0(i, i2, ((int) (jQ >> 32)) + i, ((int) (jQ & 4294967295L)) + i2);
            if (bm0Var.equals(this.A)) {
                return;
            }
            this.A = bm0Var;
            r();
        }
    }

    public final void q(lq0 lq0Var) {
        setParentLayoutCoordinates(lq0Var);
        p();
    }

    public final void r() {
        fm0 fm0VarM9getPopupContentSizebOM6tXw;
        bm0 bm0Var = this.A;
        if (bm0Var == null || (fm0VarM9getPopupContentSizebOM6tXw = m9getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = fm0VarM9getPopupContentSizebOM6tXw.a;
        bm0 displayBounds = getDisplayBounds();
        long j2 = (((long) (displayBounds.d - displayBounds.b)) & 4294967295L) | (((long) (displayBounds.c - displayBounds.a)) << 32);
        xl1 xl1Var = new xl1();
        xl1Var.f = 0L;
        this.D.c(this, rb1.m, new ci1(xl1Var, this, bm0Var, j2, j));
        long j3 = xl1Var.f;
        WindowManager.LayoutParams layoutParams = this.v;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.p.e;
        sw0 sw0Var = this.t;
        if (z) {
            sw0Var.x(this, (int) (j2 >> 32), (int) (j2 & 4294967295L));
        }
        sw0Var.getClass();
        this.u.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(mq0 mq0Var) {
        this.x = mq0Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m10setPopupContentSizefhxjrPA(fm0 fm0Var) {
        this.y.setValue(fm0Var);
    }

    public final void setPositionProvider(gi1 gi1Var) {
        this.w = gi1Var;
    }

    public final void setTestTag(String str) {
        this.q = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public v getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
