package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import es.uma.seguridad.appbase.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b5 extends ViewGroup implements pb1, wo1, ry, va1, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, i90 {
    public static Class R0;
    public static Method S0;
    public static Method T0;
    public static final q21 U0 = new q21();
    public static m4 V0;
    public static Method W0;
    public final dr0 A;
    public MotionEvent A0;
    public final d21 B;
    public long B0;
    public final tl1 C;
    public final c81 C0;
    public final wu1 D;
    public final q21 D0;
    public final h5 E;
    public float E0;
    public x5 F;
    public float F0;
    public final z3 G;
    public final y4 G0;
    public final c7 H;
    public final k4 H0;
    public final gg I;
    public boolean I0;
    public final q21 J;
    public final wj0 J0;
    public q21 K;
    public final r4 K0;
    public boolean L;
    public final jl L0;
    public final z01 M;
    public boolean M0;
    public final nn N;
    public boolean N0;
    public final jd1 O;
    public final or1 O0;
    public final h00 P;
    public View P0;
    public final a4 Q;
    public final w4 Q0;
    public final d4 R;
    public boolean S;
    public final j4 T;
    public final i4 U;
    public final sb1 V;
    public boolean W;
    public ga a0;
    public du b0;
    public boolean c0;
    public final zy0 d0;
    public long e0;
    public final jd1 f;
    public final int[] f0;
    public long g;
    public final float[] g0;
    public final boolean h;
    public final float[] h0;
    public kj0 i;
    public final float[] i0;
    public final fr0 j;
    public long j0;
    public tu0 k;
    public boolean k0;
    public uu0 l;
    public long l0;
    public vn1 m;
    public final jd1 m0;
    public final ze n;
    public final h00 n0;
    public final k4 o;
    public kd0 o0;
    public final jd1 p;
    public p62 p0;
    public final View q;
    public n62 q0;
    public final m90 r;
    public final AtomicReference r0;
    public iw s;
    public qz s0;
    public final p6 t;
    public final z90 t0;
    public final tt0 u;
    public final d31 u0;
    public final jd1 v;
    public final jd1 v0;
    public final h00 w;
    public final ag0 w0;
    public final im x;
    public final wk0 x0;
    public final ea y;
    public final q01 y0;
    public final cl0 z;
    public final w9 z0;

    public b5(Context context, ds dsVar) {
        mq0 mq0Var;
        super(context);
        this.f = u71.m(dsVar);
        this.g = 9205357640488583168L;
        byte b = 1;
        this.h = true;
        this.j = dsVar.r;
        this.m = o3.S;
        this.n = new ze();
        byte b2 = 0;
        this.o = new k4(this, b2);
        this.p = new jd1(qk.b(context), v01.o);
        this.r = new m90(this, this);
        this.s = dsVar.b.j();
        this.t = new p6();
        this.u = new tt0();
        this.v = u71.m(Boolean.FALSE);
        this.w = jy1.b(new r4(this, b2));
        this.x = dsVar.t;
        this.y = dsVar.q;
        this.z = new cl0();
        byte b3 = 3;
        dr0 dr0Var = new dr0(3);
        dr0Var.c0(xo1.c);
        dr0Var.Z(getDensity());
        dr0Var.e0(getViewConfiguration());
        dr0Var.d0(new z4(this).c(((m90) getFocusOwner()).e).c(getDragAndDropManager().c));
        this.A = dr0Var;
        d21 d21Var = wl0.a;
        this.B = new d21();
        m7getLayoutNodes();
        this.C = new tl1(this);
        this.D = new wu1(getRoot(), new v50(), m7getLayoutNodes());
        h5 h5Var = new h5(this);
        this.E = h5Var;
        this.F = new x5(this, new q4(0, this, p5.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 0));
        this.G = dsVar.j;
        this.H = new c7(this);
        this.I = new gg();
        this.J = new q21();
        this.M = new z01();
        dr0 root = getRoot();
        nn nnVar = new nn();
        nnVar.b = root;
        nnVar.c = new lg0((qk0) root.J.d);
        nnVar.d = new gh1((byte) 0);
        nnVar.e = new og0();
        this.N = nnVar;
        this.O = u71.m(new Configuration(context.getResources().getConfiguration()));
        this.P = jy1.b(new r4(this, b));
        gg autofillTree = getAutofillTree();
        a4 a4Var = new a4();
        a4Var.f = this;
        a4Var.g = autofillTree;
        AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            dk.t("Autofill service could not be located.");
            throw null;
        }
        a4Var.h = autofillManager;
        setImportantForAutofill(1);
        AutofillId autofillId = getAutofillId();
        if (autofillId == null) {
            throw hz1.h("Required value was null.");
        }
        a4Var.i = autofillId;
        this.Q = a4Var;
        AutofillManager autofillManager2 = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager2 == null) {
            throw hz1.h("Autofill service could not be located.");
        }
        this.R = new d4(new p1((Object) autofillManager2, (byte) 28), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.T = dsVar.l;
        this.U = dsVar.m;
        this.V = new sb1(new v4(this, b));
        this.d0 = new zy0(getRoot());
        this.e0 = 9223372034707292159L;
        this.f0 = new int[]{0, 0};
        float[] fArrA = wy0.a();
        this.g0 = fArrA;
        this.h0 = wy0.a();
        this.i0 = wy0.a();
        this.j0 = -1L;
        this.l0 = 9187343241974906880L;
        this.m0 = u71.m(null);
        this.n0 = jy1.b(new r4(this, b3));
        this.r0 = new AtomicReference(null);
        this.t0 = dsVar.n;
        this.u0 = dsVar.o;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = g90.a;
        mq0 mq0Var2 = mq0.f;
        if (layoutDirection != 0) {
            mq0Var = layoutDirection != 1 ? null : mq0.g;
        } else {
            mq0Var = mq0Var2;
        }
        this.v0 = u71.m(mq0Var != null ? mq0Var : mq0Var2);
        this.w0 = dsVar.p;
        byte b4 = 2;
        this.x0 = new wk0(isInTouchMode() ? 1 : 2);
        q01 q01Var = new q01();
        new f31(new ug[16]);
        new f31(new np0[16]);
        new f31(new dr0[16]);
        new f31(new np0[16]);
        this.y0 = q01Var;
        w9 w9Var = new w9();
        new v22(new g8(w9Var, b), b4);
        this.z0 = w9Var;
        this.C0 = new c81((byte) 13);
        this.D0 = new q21();
        this.G0 = new y4(this, b2);
        this.H0 = new k4(this, b);
        this.J0 = new wj0(context, new v4(this, b2));
        this.K0 = new r4(this, b4);
        int i = Build.VERSION.SDK_INT;
        this.L0 = i < 29 ? new kl(fArrA) : new ll();
        addOnAttachStateChangeListener(this.F);
        setWillNotDraw(false);
        setFocusable(true);
        o5.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        we2.f(this, h5Var);
        setOnDragListener(getDragAndDropManager());
        getRoot().d(this);
        if (i >= 29) {
            j5.a.a(this);
        }
        if (n()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.q = view;
            addView(view, -1);
        }
        this.O0 = i >= 31 ? new or1() : null;
        this.Q0 = new w4(this);
    }

    public static void f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof b5) {
                ((b5) childAt).w();
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    public static long g(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.w.getValue()).booleanValue();
    }

    private final p62 getLegacyTextInputServiceAndroid() {
        p62 p62Var = this.p0;
        if (p62Var != null) {
            return p62Var;
        }
        p62 p62Var2 = new p62(getView(), this);
        this.p0 = p62Var2;
        return p62Var2;
    }

    private final ds get_composeViewContext() {
        return (ds) this.f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p4 get_viewTreeOwners() {
        hz1.x(this.m0.getValue());
        return null;
    }

    public static View h(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (sm.d(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewH = h(viewGroup.getChildAt(i2), i);
                    if (viewH != null) {
                        return viewH;
                    }
                }
            }
        }
        return null;
    }

    public static void l(dr0 dr0Var) {
        dr0Var.D();
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            l((dr0) objArr[i2]);
        }
    }

    public static boolean n() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean o(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !a11.a.a(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.v.setValue(Boolean.valueOf(z));
    }

    private void setDensity(yz yzVar) {
        this.p.setValue(yzVar);
    }

    private void setFontFamilyResolver(aa0 aa0Var) {
        this.u0.setValue(aa0Var);
    }

    private void setLayoutDirection(mq0 mq0Var) {
        this.v0.setValue(mq0Var);
    }

    private final void set_composeViewContext(ds dsVar) {
        this.f.setValue(dsVar);
    }

    private final void set_viewTreeOwners(p4 p4Var) {
        this.m0.setValue(p4Var);
    }

    public final void A() {
        h5 h5Var = this.E;
        h5Var.C = true;
        Handler handler = h5Var.i.getHandler();
        if (h5Var.q() && !h5Var.N && handler != null) {
            h5Var.N = true;
            handler.post(h5Var.P);
        }
        x5 x5Var = this.F;
        x5Var.k = true;
        Handler handler2 = x5Var.f.getHandler();
        if (!x5Var.f() || x5Var.q || handler2 == null) {
            return;
        }
        x5Var.q = true;
        handler2.post(x5Var.r);
    }

    public final void B() {
        if (this.k0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.j0) {
            this.j0 = jCurrentAnimationTimeMillis;
            jl jlVar = this.L0;
            float[] fArr = this.h0;
            jlVar.a(this, fArr);
            yi.E(fArr, this.i0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f0;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.l0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void C(MotionEvent motionEvent) {
        this.j0 = AnimationUtils.currentAnimationTimeMillis();
        jl jlVar = this.L0;
        float[] fArr = this.h0;
        jlVar.a(this, fArr);
        yi.E(fArr, this.i0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = wy0.b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.l0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean D() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void E(dr0 dr0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (dr0Var != null) {
            while (dr0Var != null && dr0Var.r() == br0.f) {
                if (!this.c0) {
                    dr0 dr0VarU = dr0Var.u();
                    if (dr0VarU == null) {
                        break;
                    }
                    long j = ((qk0) dr0VarU.J.d).i;
                    if (du.f(j) && du.e(j)) {
                        break;
                    }
                }
                dr0Var = dr0Var.u();
            }
            if (dr0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j) {
        B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.l0 >> 32));
        return wy0.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.l0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.i0);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        if (this.M0) {
            this.M0 = false;
            tt0 tt0Var = getComposeViewContext().s;
            ng2.a.setValue(new kh1(motionEvent.getMetaState()));
        }
        z01 z01Var = this.M;
        c81 c81VarC = z01Var.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        nn nnVar = this.N;
        if (c81VarC == null) {
            if (!nnVar.a) {
                ((kx0) ((gh1) nnVar.d).g).a();
                ((lg0) nnVar.c).c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) c81VarC.g;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (((hh1) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i < 0) {
                obj = null;
                break;
            }
            size = i;
        }
        hh1 hh1Var = (hh1) obj;
        if (hh1Var != null) {
            this.g = hh1Var.d;
        }
        int iD = nnVar.d(c81VarC, this, q(motionEvent));
        c81VarC.h = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iD & 1) != 0) {
            return iD;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        z01Var.c.delete(pointerId);
        z01Var.b.delete(pointerId);
        return iD;
    }

    public final void H(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jT = t((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jT >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jT & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        c81 c81VarC = this.M.c(motionEventObtain, this);
        c81VarC.getClass();
        this.N.d(c81VarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(od0 od0Var, hv hvVar) {
        a5 a5Var;
        if (hvVar instanceof a5) {
            a5Var = (a5) hvVar;
            int i = a5Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                a5Var.k = i - Integer.MIN_VALUE;
            } else {
                a5Var = new a5(this, hvVar);
            }
        } else {
            a5Var = new a5(this, hvVar);
        }
        Object obj = a5Var.i;
        int i2 = a5Var.k;
        if (i2 == 0) {
            oa1.s(obj);
            v4 v4Var = new v4(this, (byte) 2);
            a5Var.k = 1;
            if (p5.r(new k30((Object) v4Var, (Object) this.r0, (Object) od0Var, (gv) null, (byte) 5), a5Var) == sw.f) {
                return;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            oa1.s(obj);
        }
        dk.d();
    }

    public final void J(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (sm.d(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(qk.b(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) != 0) {
            this.u.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void K() {
        boolean z;
        int i;
        int[] iArr = this.f0;
        getLocationOnScreen(iArr);
        long j = this.e0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.j0 >= 0) {
            z = false;
        } else {
            this.e0 = (4294967295L & ((long) iArr[1])) | (((long) i4) << 32);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                f31 f31VarY = getRoot().y();
                Object[] objArr = f31VarY.f;
                int i5 = f31VarY.h;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((dr0) objArr[i6]).K.p.y0();
                }
                z = true;
            }
        }
        B();
        View rootView = this.P0;
        if (rootView == null) {
            rootView = getRootView();
            this.P0 = rootView;
        }
        tl1 rectManager = getRectManager();
        long j2 = this.e0;
        long jP = d91.P(this.l0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.h0;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = (((fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) ? 1 : 0);
        }
        c82 c82Var = rectManager.c;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.f = c82Var.b(j2, jP, fArr, width, height) || rectManager.f;
        this.d0.c(z);
        getRectManager().a();
    }

    public final void L(float f) {
        if (n()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.E0) || f > this.E0) {
                    this.E0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.F0) || f < this.F0) {
                    this.F0 = f;
                }
            }
        }
    }

    @Override // defpackage.i90
    public final void a(t90 t90Var, t90 t90Var2) {
        o61 o61Var;
        boolean z;
        o61 o61Var2;
        boolean z2;
        if (t90Var != null) {
            t90 t90Var3 = t90Var;
            if (!t90Var3.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = t90Var3.f;
            dr0 dr0VarQ = to1.Q(t90Var);
            y21 y21Var = null;
            ArrayList arrayList = null;
            while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 2097152) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 2097152) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof uj0) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(o01VarM);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (o01VarM.h & 2097152) != 0 && (o01VarM instanceof oz)) {
                                    int i = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var = o01Var.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var2 = dr0VarQ.J) == null) ? null : (d32) o61Var2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (t90Var2 != null) {
                if (!t90Var2.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var3 = t90Var2.f;
                dr0 dr0VarQ2 = to1.Q(t90Var2);
                y21 y21Var2 = null;
                while (dr0VarQ2 != null) {
                    if ((((o01) dr0VarQ2.J.g).i & 2097152) != 0) {
                        while (o01Var3 != null) {
                            if ((o01Var3.h & 2097152) != 0) {
                                o01 o01VarM2 = o01Var3;
                                f31 f31Var2 = null;
                                while (o01VarM2 != null) {
                                    if (o01VarM2 instanceof uj0) {
                                        if (y21Var2 == null) {
                                            y21 y21Var3 = jr1.a;
                                            y21Var2 = new y21();
                                        }
                                        y21Var2.a(o01VarM2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (o01VarM2.h & 2097152) != 0 && (o01VarM2 instanceof oz)) {
                                        int i2 = 0;
                                        for (o01 o01Var4 = ((oz) o01VarM2).u; o01Var4 != null; o01Var4 = o01Var4.k) {
                                            if ((o01Var4.h & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    o01VarM2 = o01Var4;
                                                } else {
                                                    if (f31Var2 == null) {
                                                        f31Var2 = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM2 != null) {
                                                        f31Var2.b(o01VarM2);
                                                        o01VarM2 = null;
                                                    }
                                                    f31Var2.b(o01Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    o01VarM2 = to1.M(f31Var2);
                                }
                            }
                            o01Var3 = o01Var3.j;
                        }
                    }
                    dr0VarQ2 = dr0VarQ2.u();
                    o01Var3 = (dr0VarQ2 == null || (o61Var = dr0VarQ2.J) == null) ? null : (d32) o61Var.f;
                }
                y21Var = y21Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                uj0 uj0Var = (uj0) arrayList.get(i3);
                if (!(y21Var != null ? y21Var.c(uj0Var) : false)) {
                    uj0Var.A();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        t90 t90Var = ((m90) getFocusOwner()).c;
        if (!t90Var.s) {
            return;
        }
        if (!t90Var.f.s) {
            kk0.b("visitSubtreeIf called on an unattached node");
        }
        f31 f31Var = new f31(new o01[16]);
        o01 o01Var = t90Var.f;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 == null) {
            to1.i(f31Var, o01Var);
        } else {
            f31Var.b(o01Var2);
        }
        while (true) {
            int i3 = f31Var.h;
            if (i3 == 0) {
                return;
            }
            o01 o01Var3 = (o01) f31Var.k(i3 - 1);
            if ((o01Var3.i & 1024) != 0) {
                for (o01 o01Var4 = o01Var3; o01Var4 != null && o01Var4.s; o01Var4 = o01Var4.k) {
                    if ((o01Var4.h & 1024) != 0) {
                        o01 o01VarM = o01Var4;
                        f31 f31Var2 = null;
                        while (o01VarM != null) {
                            int i4 = 0;
                            if (o01VarM instanceof t90) {
                                t90 t90Var2 = (t90) o01VarM;
                                if (t90Var2.s && t90Var2.G0().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    t90 t90Var3 = ((m90) getFocusOwner()).c;
                                    if (t90Var3.s) {
                                        if (!t90Var3.f.s) {
                                            kk0.b("visitSubtreeIf called on an unattached node");
                                        }
                                        f31 f31Var3 = new f31(new o01[16]);
                                        o01 o01Var5 = t90Var3.f;
                                        o01 o01Var6 = o01Var5.k;
                                        if (o01Var6 == null) {
                                            to1.i(f31Var3, o01Var5);
                                        } else {
                                            f31Var3.b(o01Var6);
                                        }
                                        while (true) {
                                            int i5 = f31Var3.h;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            o01 o01Var7 = (o01) f31Var3.k(i5 - 1);
                                            if ((o01Var7.i & 1024) != 0) {
                                                for (o01 o01Var8 = o01Var7; o01Var8 != null && o01Var8.s; o01Var8 = o01Var8.k) {
                                                    if ((o01Var8.h & 1024) != 0) {
                                                        o01 o01VarM2 = o01Var8;
                                                        f31 f31Var4 = null;
                                                        while (o01VarM2 != null) {
                                                            if (o01VarM2 instanceof t90) {
                                                                t90 t90Var4 = (t90) o01VarM2;
                                                                if (t90Var4.s) {
                                                                    n90 n90VarG0 = t90Var4.G0();
                                                                    if (t90Var4.s && n90VarG0.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((o01VarM2.h & 1024) != 0 && (o01VarM2 instanceof oz)) {
                                                                int i6 = 0;
                                                                for (o01 o01Var9 = ((oz) o01VarM2).u; o01Var9 != null; o01Var9 = o01Var9.k) {
                                                                    if ((o01Var9.h & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            o01VarM2 = o01Var9;
                                                                        } else {
                                                                            if (f31Var4 == null) {
                                                                                f31Var4 = new f31(new o01[16]);
                                                                            }
                                                                            if (o01VarM2 != null) {
                                                                                f31Var4.b(o01VarM2);
                                                                                o01VarM2 = null;
                                                                            }
                                                                            f31Var4.b(o01Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            o01VarM2 = to1.M(f31Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            to1.i(f31Var3, o01Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                for (o01 o01Var10 = ((oz) o01VarM).u; o01Var10 != null; o01Var10 = o01Var10.k) {
                                    if ((o01Var10.h & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            o01VarM = o01Var10;
                                        } else {
                                            if (f31Var2 == null) {
                                                f31Var2 = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var2.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var2.b(o01Var10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var2);
                        }
                    }
                }
            }
            to1.i(f31Var, o01Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        pu1 pu1VarW;
        kd0 kd0Var;
        kd0 kd0Var2;
        d4 d4Var = this.R;
        if (d4Var != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                dr0 dr0Var = (dr0) d4Var.g.c.b(iKeyAt);
                if (dr0Var != null && (pu1VarW = dr0Var.w()) != null) {
                    x21 x21Var = pu1VarW.f;
                    Object objG = x21Var.g(ou1.g);
                    if (objG == null) {
                        objG = null;
                    }
                    t0 t0Var = (t0) objG;
                    if (t0Var != null && (kd0Var2 = (kd0) t0Var.b) != null) {
                    }
                    Object objG2 = x21Var.g(ou1.h);
                    t0 t0Var2 = (t0) (objG2 != null ? objG2 : null);
                    if (t0Var2 != null && (kd0Var = (kd0) t0Var2.b) != null) {
                    }
                }
            }
        }
        a4 a4Var = this.Q;
        if (a4Var != null) {
            gg ggVar = (gg) a4Var.g;
            if (ggVar.a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (ggVar.a.get(Integer.valueOf(iKeyAt2)) != null) {
                        h81.m();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new d71("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new d71("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new d71("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // defpackage.ry
    public final void b(pu0 pu0Var) {
        uu0 uu0Var = this.l;
        if (uu0Var != null) {
            ey0 ey0Var = (ey0) uu0Var.a.g;
            if (ey0Var.f && !ey0Var.h) {
                am amVar = uu0Var.d;
                if (amVar != null) {
                    amVar.cancel();
                }
                uu0Var.d = null;
                return;
            }
            if (ey0Var.g) {
                return;
            }
            if (!ey0Var.h) {
                mi1.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!ey0Var.i.i()) {
                mi1.a("Attempted to start retaining exited values with pending exited values");
            }
            ey0Var.h = false;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.E.h(false, i, this.g);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.E.h(true, i, this.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        q21 q21Var = this.J;
        if (!isAttachedToWindow()) {
            l(getRoot());
        }
        u(true);
        dy1.h().m();
        this.L = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            im imVar = this.x;
            f4 f4Var = imVar.a;
            Canvas canvas2 = f4Var.a;
            f4Var.a = canvas;
            getRoot().i(f4Var, null);
            imVar.a.a = canvas2;
            if (q21Var.i()) {
                int i = q21Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((ef0) ((ob1) q21Var.f(i2))).g();
                }
            }
            int i3 = bf2.f;
            q21Var.d();
            this.L = false;
            Trace.endSection();
            q21 q21Var2 = this.K;
            if (q21Var2 != null) {
                q21Var.b(q21Var2);
                q21Var2.d();
            }
            if (n()) {
                gc.a(this, this.E0);
                View view = this.q;
                if (view != null) {
                    gc.a(view, this.F0);
                    if (!Float.isNaN(this.F0)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.E0 = Float.NaN;
                this.F0 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instruction units count: 1979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b5.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:68:0x015b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.I0;
        k4 k4Var = this.H0;
        if (z) {
            removeCallbacks(k4Var);
            k4Var.run();
        }
        if (!o(motionEvent) && isAttachedToWindow()) {
            h5 h5Var = this.E;
            b5 b5Var = h5Var.i;
            AccessibilityManager accessibilityManager = h5Var.l;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    b5Var.u(true);
                    og0 og0Var = new og0();
                    dr0 root = b5Var.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
                    o61 o61Var = root.J;
                    s61 s61Var = (s61) o61Var.e;
                    yn1 yn1Var = s61.R;
                    ((s61) o61Var.e).W0(s61.V, s61Var.O0(jFloatToRawIntBits), og0Var, 1, true);
                    q21 q21Var = og0Var.f;
                    int i2 = q21Var.b - 1;
                    while (true) {
                        if (-1 >= i2) {
                            i = Integer.MIN_VALUE;
                            break;
                        }
                        Object objF = q21Var.f(i2);
                        objF.getClass();
                        dr0 dr0VarQ = to1.Q((o01) objF);
                        if (b5Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(dr0VarQ) != null) {
                            h81.m();
                            return false;
                        }
                        if (dr0VarQ.J.d(8)) {
                            int iV = h5Var.v(dr0VarQ.g);
                            tu1 tu1VarA = ab1.a(dr0VarQ, false);
                            if (p5.I(tu1VarA)) {
                                if (!tu1VarA.k().f.c(xu1.B)) {
                                    i = iV;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2--;
                    }
                    b5Var.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i3 = h5Var.j;
                    if (i3 != i) {
                        h5Var.j = i;
                        h5.z(h5Var, i, 128, null, 12);
                        h5.z(h5Var, i3, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i4 = h5Var.j;
                    if (i4 == Integer.MIN_VALUE) {
                        b5Var.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i4 != Integer.MIN_VALUE) {
                        h5Var.j = Integer.MIN_VALUE;
                        h5.z(h5Var, Integer.MIN_VALUE, 128, null, 12);
                        h5.z(h5Var, i4, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && q(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.A0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.A0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.I0 = true;
                        postDelayed(k4Var, 8L);
                        return false;
                    }
                } else if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (r(motionEvent)) {
                if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = 0;
        if (!isFocused()) {
            return ((m90) getFocusOwner()).d(keyEvent, new s4(this, keyEvent, b));
        }
        tt0 tt0Var = getComposeViewContext().s;
        ng2.a.setValue(new kh1(keyEvent.getMetaState()));
        return ((m90) getFocusOwner()).d(keyEvent, ws.m) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        o61 o61Var;
        if (isFocused()) {
            m90 m90Var = (m90) getFocusOwner();
            if (m90Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                t90 t90VarU = tx.U(m90Var.c);
                if (t90VarU != null) {
                    if (!t90VarU.f.s) {
                        kk0.b("visitAncestors called on an unattached node");
                    }
                    o01 o01Var = t90VarU.f;
                    dr0 dr0VarQ = to1.Q(t90VarU);
                    while (dr0VarQ != null) {
                        if ((((o01) dr0VarQ.J.g).i & 131072) != 0) {
                            while (o01Var != null) {
                                if ((o01Var.h & 131072) != 0) {
                                    o01 o01VarM = o01Var;
                                    f31 f31Var = null;
                                    while (o01VarM != null) {
                                        if ((o01VarM.h & 131072) != 0 && (o01VarM instanceof oz)) {
                                            int i = 0;
                                            for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                                if ((o01Var2.h & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        o01VarM = o01Var2;
                                                    } else {
                                                        if (f31Var == null) {
                                                            f31Var = new f31(new o01[16]);
                                                        }
                                                        if (o01VarM != null) {
                                                            f31Var.b(o01VarM);
                                                            o01VarM = null;
                                                        }
                                                        f31Var.b(o01Var2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        o01VarM = to1.M(f31Var);
                                    }
                                }
                                o01Var = o01Var.j;
                            }
                        }
                        dr0VarQ = dr0VarQ.u();
                        o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            i5.a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object wfVar;
        t90 t90VarF;
        if (this.I0) {
            k4 k4Var = this.H0;
            removeCallbacks(k4Var);
            MotionEvent motionEvent2 = this.A0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.I0 = false;
            } else {
                k4Var.run();
            }
        }
        if (!o(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || r(motionEvent))) {
            int iJ = j(motionEvent);
            if ((iJ & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (wfVar = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    wfVar = new wf(1);
                }
                if (wfVar.equals(new wf(1)) && (t90VarF = ((m90) getFocusOwner()).f()) != null) {
                    s61 s61VarP = to1.P(t90VarF);
                    if (!qk.A(s61VarP).M(s61VarP, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        ((m90) getFocusOwner()).b(8, false, true);
                    }
                }
            }
            if ((iJ & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return h(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        rl1 rl1VarA;
        if (view == null || this.d0.a) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus != null && !viewFindNextFocus.equals(this)) {
            ViewParent parent = viewFindNextFocus.getParent();
            while (true) {
                if (parent == null) {
                    viewFindNextFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        } else {
            viewFindNextFocus = null;
            break;
        }
        if (view == this) {
            t90 t90VarU = tx.U(((m90) getFocusOwner()).c);
            rl1VarA = t90VarU != null ? tx.V(t90VarU) : null;
            if (rl1VarA == null) {
                rl1VarA = g90.a(view, this);
            }
        } else {
            rl1VarA = g90.a(view, this);
        }
        c90 c90VarB = g90.b(i);
        int i2 = c90VarB != null ? c90VarB.a : 6;
        yl1 yl1Var = new yl1();
        if (((m90) getFocusOwner()).e(i2, rl1VarA, new t4(yl1Var, (byte) 0)) == null) {
            return view;
        }
        Object obj = yl1Var.f;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || i2 == 1 || i2 == 2 || za1.A(tx.V((t90) obj), g90.a(viewFindNextFocus, this), rl1VarA, i2)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final ga getAndroidViewsHandler$ui() {
        if (this.a0 == null) {
            ga gaVar = new ga(getContext());
            this.a0 = gaVar;
            addView(gaVar, -1);
            requestLayout();
        }
        ga gaVar2 = this.a0;
        gaVar2.getClass();
        return gaVar2;
    }

    public ag getAutofill() {
        return this.Q;
    }

    public fg getAutofillManager() {
        return this.R;
    }

    public gg getAutofillTree() {
        return this.I;
    }

    public final ds getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.N0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.O.getValue();
    }

    public final x5 getContentCaptureManager$ui() {
        return this.F;
    }

    public iw getCoroutineContext() {
        return this.s;
    }

    public yz getDensity() {
        return (yz) this.p.getValue();
    }

    public rl1 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            t90 t90VarU = tx.U(((m90) getFocusOwner()).c);
            if (t90VarU != null) {
                return tx.V(t90VarU);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return g90.a(viewFindFocus, this);
        }
        return null;
    }

    public j90 getFocusOwner() {
        return this.r;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        rl1 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (sm.d(((m90) getFocusOwner()).e(6, null, u4.h), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public aa0 getFontFamilyResolver() {
        return (aa0) this.u0.getValue();
    }

    public z90 getFontLoader() {
        return this.t0;
    }

    public final tu0 getFrameEndScheduler$ui() {
        return this.k;
    }

    public af0 getGraphicsContext() {
        return this.H;
    }

    public ag0 getHapticFeedBack() {
        return this.w0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((ke) this.d0.d).s() || !this.n.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public vk0 getInputModeManager() {
        return this.x0;
    }

    public final cl0 getInsetsListener() {
        return this.z;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.j0;
    }

    @Override // android.view.View, android.view.ViewParent
    public mq0 getLayoutDirection() {
        return (mq0) this.v0.getValue();
    }

    public ow0 getLocaleList() {
        return (ow0) this.P.getValue();
    }

    public long getMeasureIteration() {
        if (this.d0.a) {
            return 1L;
        }
        kk0.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public q01 getModifierLocalManager() {
        return this.y0;
    }

    /* JADX INFO: renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public b5 m8getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public of1 getPlacementScope() {
        int i = qf1.b;
        return new px0(this, (byte) 1);
    }

    public dh1 getPointerIconService() {
        return this.Q0;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final kj0 m1getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.i;
    }

    public tl1 getRectManager() {
        return this.C;
    }

    public vn1 getRetainedValuesStore() {
        return this.m;
    }

    public dr0 getRoot() {
        return this.A;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        or1 or1Var;
        if (Build.VERSION.SDK_INT < 31 || (or1Var = this.O0) == null) {
            return false;
        }
        return ((Boolean) or1Var.a.getValue()).booleanValue();
    }

    public wu1 getSemanticsOwner() {
        return this.D;
    }

    public fr0 getSharedDrawScope() {
        return this.j;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? cc.a.a(this) : this.W;
    }

    public sb1 getSnapshotObserver() {
        return this.V;
    }

    public uy1 getSoftwareKeyboardController() {
        qz qzVar = this.s0;
        if (qzVar != null) {
            return qzVar;
        }
        qz qzVar2 = new qz(getTextInputService());
        this.s0 = qzVar2;
        return qzVar2;
    }

    public n62 getTextInputService() {
        n62 n62Var = this.q0;
        if (n62Var != null) {
            return n62Var;
        }
        n62 n62Var2 = new n62(getLegacyTextInputServiceAndroid());
        this.q0 = n62Var2;
        return n62Var2;
    }

    public l72 getTextToolbar() {
        return this.z0;
    }

    public final vo1 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public ye2 getViewConfiguration() {
        return this.y;
    }

    public final p4 getViewTreeOwners() {
        hz1.x(this.n0.getValue());
        return null;
    }

    public mg2 getWindowInfo() {
        return getComposeViewContext().s;
    }

    public final d4 get_autofillManager$ui() {
        return this.R;
    }

    public final void i(dr0 dr0Var, boolean z) {
        this.d0.h(dr0Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final int j(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        b5 b5Var;
        removeCallbacks(this.G0);
        try {
            C(motionEvent);
            this.k0 = true;
            u(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.A0;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                nn nnVar = this.N;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!nnVar.a) {
                                ((kx0) ((gh1) nnVar.d).g).a();
                                ((lg0) nnVar.c).c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z) {
                            motionEvent2 = motionEvent3;
                        } else {
                            H(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (z || !z2 || actionMasked2 == 3 || actionMasked2 == 9 || !q(motionEvent)) {
                    b5Var = this;
                } else {
                    b5Var = this;
                    b5Var.H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = b5Var.A0;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = b5Var.A0;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    z01 z01Var = b5Var.M;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            z01Var.c.delete(pointerId);
                            z01Var.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = b5Var.A0;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = b5Var.A0;
                        boolean z3 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = b5Var.A0;
                        boolean z4 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z3 || z4) {
                            if (pointerId >= 0) {
                                z01Var.c.delete(pointerId);
                                z01Var.b.delete(pointerId);
                            }
                            lg0 lg0Var = (lg0) nnVar.c;
                            if (lg0Var.d) {
                                lg0Var.d = true;
                            } else {
                                lg0Var.g.a.g();
                            }
                        }
                    }
                }
                b5Var.A0 = MotionEvent.obtainNoHistory(motionEvent);
                int iG = G(motionEvent);
                Trace.endSection();
                b5Var.k0 = false;
                return iG;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.k0 = false;
            throw th3;
        }
    }

    @Override // defpackage.ry
    public final void k(pu0 pu0Var) {
        am amVarS;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(wi2.r());
        }
        uu0 uu0Var = this.l;
        if (uu0Var != null) {
            tu0 tu0Var = this.k;
            tu0Var.getClass();
            ey0 ey0Var = (ey0) uu0Var.a.g;
            if (!ey0Var.f || ey0Var.h) {
                return;
            }
            try {
                amVarS = ((si2) tu0Var).a.s(new g8(uu0Var, (byte) 10));
            } catch (CancellationException unused) {
                if (!ey0Var.g) {
                    if (ey0Var.h) {
                        mi1.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ey0Var.a();
                    ey0Var.h = true;
                }
                amVarS = null;
            }
            am amVar = uu0Var.d;
            if (amVar != null) {
                amVar.cancel();
            }
            uu0Var.d = amVarS;
        }
    }

    public final void m(dr0 dr0Var) {
        this.d0.w(dr0Var, false);
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            m((dr0) objArr[i2]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        vn1 vn1Var;
        Object obj;
        super.onAttachedToWindow();
        setAttached(true);
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            setShowLayoutBounds(wi2.r());
        }
        this.z.onViewAttachedToWindow(this);
        int i2 = 0;
        if (i > 28) {
            if (V0 == null) {
                m4 m4Var = new m4();
                V0 = m4Var;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (R0 == null) {
                        R0 = Class.forName("android.os.SystemProperties");
                    }
                    Method declaredMethod = T0;
                    if (declaredMethod == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = R0;
                        declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                        T0 = declaredMethod;
                    }
                    if (declaredMethod != null) {
                        declaredMethod.invoke(null, m4Var);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            q21 q21Var = U0;
            synchronized (q21Var) {
                q21Var.a(this);
            }
        }
        if (!this.N0) {
            getComposeViewContext().c();
        }
        this.N0 = false;
        m(getRoot());
        l(getRoot());
        getSnapshotObserver().a.d();
        a4 a4Var = this.Q;
        if (a4Var != null) {
            cg cgVar = cg.a;
            cgVar.getClass();
            ((AutofillManager) a4Var.h).registerCallback(cgVar);
        }
        pu0 pu0Var = getComposeViewContext().c;
        lf2 lf2Var = getComposeViewContext().e;
        tu0 tu0Var = this.k;
        if (pu0Var == null || lf2Var == null || tu0Var == null) {
            vn1Var = null;
        } else {
            kf2 kf2VarF = lf2Var.f();
            jf2 jf2Var = new jf2();
            ww wwVar = ww.b;
            kf2VarF.getClass();
            wwVar.getClass();
            a4 a4Var2 = new a4(kf2VarF, jf2Var, wwVar);
            tn tnVarA = bm1.a(vu0.class);
            String strB = tnVarA.b();
            if (strB == null) {
                dk.i("Local and anonymous classes can not be ViewModels");
                return;
            }
            vu0 vu0Var = (vu0) a4Var2.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            d21 d21Var = vu0Var.b;
            Object objB = d21Var.b(id);
            if (objB == null) {
                objB = new q21(1);
                d21Var.h(id, objB);
            }
            q21 q21Var2 = (q21) objB;
            Object[] objArr = q21Var2.a;
            int i3 = q21Var2.b;
            while (true) {
                if (i2 >= i3) {
                    obj = null;
                    break;
                }
                obj = objArr[i2];
                if (!((uu0) obj).c) {
                    break;
                } else {
                    i2++;
                }
            }
            uu0 uu0Var = (uu0) obj;
            if (uu0Var == null) {
                uu0Var = new uu0();
                q21Var2.a(uu0Var);
            }
            uu0Var.c = true;
            this.l = uu0Var;
            vn1Var = uu0Var.b;
        }
        if (vn1Var == null) {
            vn1Var = o3.S;
        }
        this.m = vn1Var;
        kd0 kd0Var = this.o0;
        if (kd0Var != null) {
            kd0Var.k(getComposeViewContext());
            this.o0 = null;
        }
        su0 su0VarG = getComposeViewContext().c.g();
        su0VarG.a(this);
        su0VarG.a(this.F);
        this.x0.a.setValue(new uk0(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            m5.a.b(this);
        }
        d4 d4Var = this.R;
        if (d4Var != null) {
            ((m90) getFocusOwner()).g.a(d4Var);
            getSemanticsOwner().d.a(d4Var);
        }
        ((m90) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        yv1 yv1Var = (yv1) this.r0.get();
        i8 i8Var = (i8) (yv1Var != null ? yv1Var.b : null);
        if (i8Var == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        yv1 yv1Var2 = (yv1) i8Var.i.get();
        tk0 tk0Var = (tk0) (yv1Var2 != null ? yv1Var2.b : null);
        return tk0Var != null && (tk0Var.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        yv1 yv1Var = (yv1) this.r0.get();
        i8 i8Var = (i8) (yv1Var != null ? yv1Var.b : null);
        byte b = 15;
        if (i8Var != null) {
            yv1 yv1Var2 = (yv1) i8Var.i.get();
            tk0 tk0Var = (tk0) (yv1Var2 != null ? yv1Var2.b : null);
            if (tk0Var == null) {
                return null;
            }
            synchronized (tk0Var.c) {
                if (tk0Var.e) {
                    return null;
                }
                ol1 ol1VarA = tk0Var.a.a(editorInfo);
                u3 u3Var = new u3(tk0Var, b);
                InputConnection j71Var = Build.VERSION.SDK_INT >= 34 ? new j71(ol1VarA, u3Var) : new i71(ol1VarA, u3Var);
                tk0Var.d.b(new fg2(j71Var));
                return j71Var;
            }
        }
        p62 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.d) {
            return null;
        }
        wi0 wi0Var = legacyTextInputServiceAndroid.h;
        i62 i62Var = legacyTextInputServiceAndroid.g;
        int i5 = wi0Var.e;
        boolean z = wi0Var.a;
        if (i5 == 1) {
            i = z ? 6 : 0;
        } else if (i5 == 0) {
            i = 1;
        } else if (i5 == 2) {
            i = 2;
        } else if (i5 == 6) {
            i = 5;
        } else if (i5 == 5) {
            i = 7;
        } else if (i5 == 3) {
            i = 3;
        } else if (i5 == 4) {
            i = 4;
        } else {
            if (i5 != 7) {
                dk.t("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i6 = wi0Var.d;
        if (i6 != 1) {
            if (i6 == 2) {
                editorInfo.inputType = 1;
                i |= Integer.MIN_VALUE;
                editorInfo.imeOptions = i;
            } else if (i6 == 3) {
                editorInfo.inputType = 2;
                i2 = 2;
            } else if (i6 == 4) {
                editorInfo.inputType = 3;
                i2 = 3;
            } else if (i6 == 5) {
                i2 = 17;
                editorInfo.inputType = 17;
            } else if (i6 == 6) {
                i2 = 33;
                editorInfo.inputType = 33;
            } else if (i6 == 7) {
                i2 = 129;
                editorInfo.inputType = 129;
            } else if (i6 == 8) {
                i2 = 18;
                editorInfo.inputType = 18;
            } else {
                if (i6 != 9) {
                    dk.t("Invalid Keyboard Type");
                    return null;
                }
                i2 = 8194;
                editorInfo.inputType = 8194;
            }
            i3 = i2;
            if (!z && (i2 & 1) == 1) {
                i3 |= 131072;
                editorInfo.inputType = i3;
                if (i5 == 1) {
                    editorInfo.imeOptions = 1073741824 | i;
                }
            }
            if ((i3 & 1) == 1) {
                i4 = wi0Var.b;
                if (i4 == 1) {
                    i3 |= 4096;
                    editorInfo.inputType = i3;
                } else if (i4 == 2) {
                    i3 |= 8192;
                    editorInfo.inputType = i3;
                } else if (i4 == 3) {
                    i3 |= 16384;
                    editorInfo.inputType = i3;
                }
                if (wi0Var.c) {
                    editorInfo.inputType = 32768 | i3;
                }
            }
            long j = i62Var.b;
            int i7 = d72.c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            tx.n0(editorInfo, i62Var.a.g);
            editorInfo.imeOptions |= 33554432;
            if (d50.d()) {
                d50.a().g(editorInfo);
            }
            nl1 nl1Var = new nl1(legacyTextInputServiceAndroid.g, new gh1(legacyTextInputServiceAndroid, b), legacyTextInputServiceAndroid.h.c);
            legacyTextInputServiceAndroid.i.add(new WeakReference(nl1Var));
            return nl1Var;
        }
        editorInfo.inputType = 1;
        i2 = 1;
        i3 = i2;
        if (!z) {
            i3 |= 131072;
            editorInfo.inputType = i3;
            if (i5 == 1) {
                editorInfo.imeOptions = 1073741824 | i;
            }
        }
        if ((i3 & 1) == 1) {
            i4 = wi0Var.b;
            if (i4 == 1) {
                i3 |= 4096;
                editorInfo.inputType = i3;
            } else if (i4 == 2) {
                i3 |= 8192;
                editorInfo.inputType = i3;
            } else if (i4 == 3) {
                i3 |= 16384;
                editorInfo.inputType = i3;
            }
            if (wi0Var.c) {
                editorInfo.inputType = 32768 | i3;
            }
        }
        long j2 = i62Var.b;
        int i8 = d72.c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        tx.n0(editorInfo, i62Var.a.g);
        editorInfo.imeOptions |= 33554432;
        if (d50.d()) {
            d50.a().g(editorInfo);
        }
        nl1 nl1Var2 = new nl1(legacyTextInputServiceAndroid.g, new gh1(legacyTextInputServiceAndroid, b), legacyTextInputServiceAndroid.h.c);
        legacyTextInputServiceAndroid.i.add(new WeakReference(nl1Var2));
        return nl1Var2;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        x5 x5Var = this.F;
        x5Var.getClass();
        u5.e(x5Var, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.z.onViewDetachedFromWindow(this);
        View view = this.q;
        if (n() && view != null) {
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            q21 q21Var = U0;
            synchronized (q21Var) {
                q21Var.j(this);
            }
        }
        getComposeViewContext().b();
        ry1 ry1Var = getSnapshotObserver().a;
        r81 r81Var = ry1Var.h;
        if (r81Var != null) {
            r81Var.a();
        }
        ry1Var.a();
        su0 su0VarG = getComposeViewContext().c.g();
        su0VarG.f(this.F);
        su0VarG.f(this);
        a4 a4Var = this.Q;
        if (a4Var != null) {
            cg cgVar = cg.a;
            cgVar.getClass();
            ((AutofillManager) a4Var.h).unregisterCallback(cgVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        uu0 uu0Var = this.l;
        if (uu0Var != null) {
            uu0Var.c = false;
        }
        this.l = null;
        if (i >= 31) {
            m5.a.a(this);
        }
        d4 d4Var = this.R;
        if (d4Var != null) {
            getSemanticsOwner().d.j(d4Var);
            ((m90) getFocusOwner()).g.j(d4Var);
        }
        tl1 rectManager = getRectManager();
        rectManager.f = rectManager.c.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        tl1 rectManager2 = getRectManager();
        l4 l4Var = rectManager2.h;
        if (l4Var != null) {
            rectManager2.a.removeCallbacks(l4Var);
            rectManager2.h = null;
        }
        ((m90) getFocusOwner()).g.j(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        m90 m90Var = (m90) getFocusOwner();
        qk.t(m90Var.c, true);
        if (m90Var.f() != null) {
            t90 t90VarF = m90Var.f();
            m90Var.i(null);
            if (t90VarF != null) {
                t90VarF.F0(s90.f, s90.h);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.j0 = 0L;
        K();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        J(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.j0 = 0L;
            this.d0.m(this.K0);
            this.b0 = null;
            K();
            if (this.a0 != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zy0 zy0Var = this.d0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m(getRoot());
            }
            long jG = g(i);
            long jG2 = g(i2);
            long jQ = yi.q((int) (jG >>> 32), (int) (jG & 4294967295L), (int) (jG2 >>> 32), (int) (4294967295L & jG2));
            du duVar = this.b0;
            if (duVar == null) {
                this.b0 = new du(jQ);
                this.c0 = false;
            } else if (!du.b(duVar.a, jQ)) {
                this.c0 = true;
            }
            zy0Var.y(jQ);
            zy0Var.o();
            setMeasuredDimension(getRoot().K.p.f, getRoot().K.p.g);
            if (this.a0 != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().K.p.f, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().K.p.g, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            d4 d4Var = this.R;
            if (d4Var != null) {
                dr0 dr0Var = d4Var.g.a;
                AutofillId autofillId = d4Var.l;
                String str = d4Var.j;
                tl1 tl1Var = d4Var.i;
                t61.m(viewStructure, dr0Var, autofillId, str, tl1Var);
                Object[] objArr = n71.a;
                q21 q21Var = new q21(2);
                q21Var.a(dr0Var);
                q21Var.a(viewStructure);
                while (q21Var.i()) {
                    Object objK = q21Var.k(q21Var.b - 1);
                    objK.getClass();
                    ViewStructure viewStructure2 = (ViewStructure) objK;
                    Object objK2 = q21Var.k(q21Var.b - 1);
                    objK2.getClass();
                    o21 o21Var = (o21) ((dr0) objK2).n();
                    int i2 = ((f31) o21Var.g).h;
                    for (int i3 = 0; i3 < i2; i3++) {
                        dr0 dr0Var2 = (dr0) o21Var.get(i3);
                        if (!dr0Var2.S && dr0Var2.H() && dr0Var2.I()) {
                            pu1 pu1VarW = dr0Var2.w();
                            if (pu1VarW != null) {
                                x21 x21Var = pu1VarW.f;
                                if (x21Var.b(ou1.g) || x21Var.b(ou1.h) || x21Var.b(xu1.r) || x21Var.b(xu1.s)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    t61.m(viewStructureNewChild, dr0Var2, autofillId, str, tl1Var);
                                    q21Var.a(dr0Var2);
                                    q21Var.a(viewStructureNewChild);
                                } else {
                                    q21Var.a(dr0Var2);
                                    q21Var.a(viewStructure2);
                                }
                            } else {
                                q21Var.a(dr0Var2);
                                q21Var.a(viewStructure2);
                            }
                        }
                    }
                }
            }
            a4 a4Var = this.Q;
            if (a4Var != null) {
                gg ggVar = (gg) a4Var.g;
                LinkedHashMap linkedHashMap = ggVar.a;
                LinkedHashMap linkedHashMap2 = ggVar.a;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        h81.m();
                        return;
                    }
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId((AutofillId) a4Var.i, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, ((b5) a4Var.f).getContext().getPackageName(), null, null);
                    viewStructureNewChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        ch1 ch1Var;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (ch1Var = ((w4) getPointerIconService()).a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return ch1Var instanceof j8 ? PointerIcon.getSystemIcon(context, ((j8) ch1Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        mq0 mq0Var;
        if (this.h) {
            int[] iArr = g90.a;
            mq0 mq0Var2 = mq0.f;
            if (i != 0) {
                mq0Var = i != 1 ? null : mq0.g;
            } else {
                mq0Var = mq0Var2;
            }
            if (mq0Var != null) {
                mq0Var2 = mq0Var;
            }
            setLayoutDirection(mq0Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        or1 or1Var;
        if (Build.VERSION.SDK_INT < 31 || (or1Var = this.O0) == null) {
            return;
        }
        or1Var.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        K();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this.x0.a.setValue(new uk0(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        x5 x5Var = this.F;
        x5Var.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (sm.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            u5.b(x5Var, longSparseArray);
        } else {
            x5Var.f.post(new t5(x5Var, longSparseArray, (byte) 0));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zR;
        this.M0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zR = wi2.r())) {
            return;
        }
        setShowLayoutBounds(zR);
        l(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.A0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        byte b = 1;
        if (!isFocused()) {
            c90 c90VarB = g90.b(i);
            int i2 = c90VarB != null ? c90VarB.a : 7;
            Boolean boolE = ((m90) getFocusOwner()).e(i2, rect != null ? new rl1(rect.left, rect.top, rect.right, rect.bottom) : null, new x4(i2, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!sm.d(boolE, bool)) {
                if (!sm.d(((m90) getFocusOwner()).e(i2, null, new x4(i2, b)), bool)) {
                    if (hasFocus() && (i2 == 1 || i2 == 2)) {
                        return ((m90) getFocusOwner()).h(i2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(float[] fArr) {
        B();
        wy0.e(fArr, this.h0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.l0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.l0 & 4294967295L));
        float[] fArr2 = this.g0;
        wy0.d(fArr2);
        wy0.f(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        p5.S(fArr, fArr2);
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.E.m = j;
    }

    public final void setComposeViewContext(ds dsVar) {
        if (getCoroutineContext() != dsVar.b.j() && !((o21) getRoot().n()).isEmpty()) {
            kk0.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            ds dsVar2 = get_composeViewContext();
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            if (dsVar != dsVar2) {
                if (isAttachedToWindow()) {
                    dsVar2.b();
                    dsVar.c();
                }
                set_composeViewContext(dsVar);
                setCoroutineContext(dsVar.b.j());
            }
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.N0 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.O.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(x5 x5Var) {
        this.F = x5Var;
    }

    public void setCoroutineContext(iw iwVar) {
        this.s = iwVar;
    }

    public final void setFrameEndScheduler$ui(tu0 tu0Var) {
        this.k = tu0Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.j0 = j;
    }

    public final void setOnReadyForComposition(kd0 kd0Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.N0) {
            kd0Var.k(getComposeViewContext());
        } else {
            this.o0 = kd0Var;
        }
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m2setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(kj0 kj0Var) {
        this.i = kj0Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.W = z;
    }

    public void setUncaughtExceptionHandler(vo1 vo1Var) {
        this.d0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j) {
        B();
        long jB = wy0.b(j, this.h0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.l0 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.l0 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void u(boolean z) {
        r4 r4Var;
        zy0 zy0Var = this.d0;
        if (((ke) zy0Var.d).s() || ((f31) ((c81) zy0Var.e).g).h != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    r4Var = this.K0;
                } finally {
                    Trace.endSection();
                }
            } else {
                r4Var = null;
            }
            if (zy0Var.m(r4Var)) {
                requestLayout();
            }
            zy0Var.c(false);
            getRectManager().a();
        }
    }

    public final void v(dr0 dr0Var, long j) {
        zy0 zy0Var = this.d0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            zy0Var.n(dr0Var, j);
            if (!((ke) zy0Var.d).s()) {
                zy0Var.c(false);
                getRectManager().a();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void w() {
        q21 q21Var;
        Object[] objArr;
        if (this.S) {
            ry1 ry1Var = getSnapshotObserver().a;
            synchronized (ry1Var.g) {
                try {
                    f31 f31Var = ry1Var.f;
                    int i = f31Var.h;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = f31Var.f;
                        if (i2 >= i) {
                            break;
                        }
                        qy1 qy1Var = (qy1) objArr[i2];
                        qy1Var.d();
                        if (!qy1Var.f.j()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = f31Var.f;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    f31Var.h = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.S = false;
        }
        ga gaVar = this.a0;
        if (gaVar != null) {
            f(gaVar);
        }
        d4 d4Var = this.R;
        if (d4Var != null) {
            e21 e21Var = d4Var.m;
            if (e21Var.d == 0 && d4Var.n) {
                ((AutofillManager) d4Var.f.g).commit();
                d4Var.n = false;
            }
            if (e21Var.d != 0) {
                d4Var.n = true;
            }
        }
        while (this.D0.i() && this.D0.f(0) != null) {
            int i5 = this.D0.b;
            int i6 = 0;
            while (true) {
                q21Var = this.D0;
                if (i6 < i5) {
                    zc0 zc0Var = (zc0) q21Var.f(i6);
                    q21 q21Var2 = this.D0;
                    if (i6 < 0 || i6 >= q21Var2.b) {
                        q21Var2.n(i6);
                        throw null;
                    }
                    Object[] objArr3 = q21Var2.a;
                    Object obj = objArr3[i6];
                    objArr3[i6] = null;
                    if (zc0Var != null) {
                        zc0Var.a();
                    }
                    i6++;
                }
            }
            q21Var.l(0, i5);
        }
    }

    public final void x(dr0 dr0Var) {
        h5 h5Var = this.E;
        h5Var.C = true;
        if (h5Var.q()) {
            h5Var.r(dr0Var);
        }
        x5 x5Var = this.F;
        x5Var.k = true;
        if (x5Var.f()) {
            x5Var.l.c(nc2.a);
        }
    }

    public final void y(dr0 dr0Var, boolean z, boolean z2, boolean z3) {
        dr0 dr0VarU;
        dr0 dr0VarU2;
        zy0 zy0Var = this.d0;
        if (!z) {
            if (zy0Var.w(dr0Var, z2) && z3) {
                E(dr0Var);
                return;
            }
            return;
        }
        ke keVar = (ke) zy0Var.d;
        dr0 dr0Var2 = dr0Var.m;
        hr0 hr0Var = dr0Var.K;
        if (dr0Var2 == null) {
            kk0.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = hr0Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    dk.n();
                    return;
                }
                if (!hr0Var.e || z2) {
                    hr0Var.e = true;
                    hr0Var.p.z = true;
                    if (dr0Var.S) {
                        return;
                    }
                    if ((sm.d(dr0Var.J(), Boolean.TRUE) || zy0.j(dr0Var)) && ((dr0VarU = dr0Var.u()) == null || !dr0VarU.K.e)) {
                        keVar.a(dr0Var, an0.f);
                    } else if ((dr0Var.I() || zy0.k(dr0Var)) && ((dr0VarU2 = dr0Var.u()) == null || !dr0VarU2.q())) {
                        keVar.a(dr0Var, an0.h);
                    }
                    if (zy0Var.b || !z3) {
                        return;
                    }
                    E(dr0Var);
                    return;
                }
                return;
            }
        }
        ((f31) zy0Var.g).b(new yy0(dr0Var, true, z2));
    }

    public final void z(dr0 dr0Var, boolean z, boolean z2) {
        hr0 hr0Var = dr0Var.K;
        an0 an0Var = an0.i;
        zy0 zy0Var = this.d0;
        if (!z) {
            zy0Var.getClass();
            int iOrdinal = hr0Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                dk.n();
                return;
            }
            dr0 dr0VarU = dr0Var.u();
            boolean z3 = dr0VarU == null || dr0VarU.I();
            if (!z2) {
                if (dr0Var.q()) {
                    return;
                }
                if (dr0Var.p() && dr0Var.I() == z3 && dr0Var.I() == hr0Var.p.y) {
                    return;
                }
            }
            bz0 bz0Var = hr0Var.p;
            bz0Var.A = true;
            bz0Var.B = true;
            if (!dr0Var.S && bz0Var.y && z3) {
                if ((dr0VarU == null || !dr0VarU.p()) && (dr0VarU == null || !dr0VarU.q())) {
                    ((ke) zy0Var.d).a(dr0Var, an0Var);
                }
                if (zy0Var.b) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        ke keVar = (ke) zy0Var.d;
        int iOrdinal2 = hr0Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    dk.n();
                    return;
                }
            }
        }
        if ((hr0Var.e || hr0Var.f) && !z2) {
            return;
        }
        hr0Var.f = true;
        hr0Var.g = true;
        bz0 bz0Var2 = hr0Var.p;
        bz0Var2.A = true;
        bz0Var2.B = true;
        if (dr0Var.S) {
            return;
        }
        dr0 dr0VarU2 = dr0Var.u();
        if (sm.d(dr0Var.J(), Boolean.TRUE) && ((dr0VarU2 == null || !dr0VarU2.K.e) && (dr0VarU2 == null || !dr0VarU2.K.f))) {
            keVar.a(dr0Var, an0.g);
        } else if (dr0Var.I() && ((dr0VarU2 == null || !dr0VarU2.p()) && (dr0VarU2 == null || !dr0VarU2.q()))) {
            keVar.a(dr0Var, an0Var);
        }
        if (zy0Var.b) {
            return;
        }
        E(null);
    }

    public z3 getAccessibilityManager() {
        return this.G;
    }

    public i4 getClipboard() {
        return this.U;
    }

    public j4 getClipboardManager() {
        return this.T;
    }

    public p6 getDragAndDropManager() {
        return this.t;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public d21 m7getLayoutNodes() {
        return this.B;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @d00
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m0getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @d00
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public wo1 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(vo1 vo1Var) {
    }
}
