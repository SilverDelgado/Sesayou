package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hh2 extends qh2 {
    public static boolean m = false;
    public static Method n;
    public static Class o;
    public static Field p;
    public static Field q;
    public final WindowInsets c;
    public zk0[] d;
    public zk0 e;
    public th2 f;
    public zk0 g;
    public int h;
    public int i;
    public int j;
    public Rect[][] k;
    public Rect[][] l;

    public hh2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var);
        this.e = null;
        this.k = new Rect[10][];
        this.l = new Rect[10][];
        this.c = windowInsets;
    }

    private o10 B(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.s()) {
            return o10.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        zo1 zo1VarD = qk.D(display, 0);
        zo1 zo1VarD2 = qk.D(display, 1);
        zo1 zo1VarD3 = qk.D(display, 2);
        zo1 zo1VarD4 = qk.D(display, 3);
        return o10.a(point.x, point.y, false, zo1VarD != null ? zo1VarD.b : 0, zo1VarD2 != null ? zo1VarD2.b : 0, zo1VarD3 != null ? zo1VarD3.b : 0, zo1VarD4 != null ? zo1VarD4.b : 0);
    }

    private static List<Rect> C(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[ra1.i(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] D(zk0 zk0Var) {
        ArrayList arrayList = new ArrayList();
        int i = zk0Var.a;
        int i2 = zk0Var.d;
        int i3 = zk0Var.c;
        int i4 = zk0Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, zk0Var.a, this.i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.j, i4));
        }
        if (i3 != 0) {
            int i5 = this.j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.i));
        }
        if (i2 != 0) {
            int i6 = this.i;
            arrayList.add(new Rect(0, i6 - i2, this.j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private zk0 E(int i, boolean z) {
        zk0 zk0VarA = zk0.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                zk0VarA = zk0.a(zk0VarA, F(i2, z));
            }
        }
        return zk0VarA;
    }

    private zk0 G() {
        th2 th2Var = this.f;
        return th2Var != null ? th2Var.a.k() : zk0.e;
    }

    private zk0 H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!m) {
            J();
        }
        Method method = n;
        if (method != null && o != null && p != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) p.get(q.get(objInvoke));
                if (rect != null) {
                    return zk0.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void J() {
        try {
            n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            o = cls;
            p = cls.getDeclaredField("mVisibleInsets");
            q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            p.setAccessible(true);
            q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        m = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.qh2
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    public zk0 F(int i, boolean z) {
        zk0 zk0VarK;
        int i2;
        zk0 zk0Var = zk0.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    zk0[] zk0VarArr = this.d;
                    zk0VarK = zk0VarArr != null ? zk0VarArr[ra1.i(8)] : null;
                    if (zk0VarK != null) {
                        return zk0VarK;
                    }
                    zk0 zk0VarM = m();
                    zk0 zk0VarG = G();
                    int i3 = zk0VarM.d;
                    if (i3 > zk0VarG.d) {
                        return zk0.b(0, 0, 0, i3);
                    }
                    zk0 zk0Var2 = this.g;
                    if (zk0Var2 != null && !zk0Var2.equals(zk0Var) && (i2 = this.g.d) > zk0VarG.d) {
                        return zk0.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return l();
                    }
                    if (i == 32) {
                        return j();
                    }
                    if (i == 64) {
                        return n();
                    }
                    if (i == 128) {
                        th2 th2Var = this.f;
                        m10 m10VarG = th2Var != null ? th2Var.a.g() : g();
                        if (m10VarG != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return zk0.b(i4 >= 28 ? vu.i(m10VarG.a) : 0, i4 >= 28 ? vu.k(m10VarG.a) : 0, i4 >= 28 ? vu.j(m10VarG.a) : 0, i4 >= 28 ? vu.h(m10VarG.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    zk0 zk0VarG2 = G();
                    zk0 zk0VarK2 = k();
                    return zk0.b(Math.max(zk0VarG2.a, zk0VarK2.a), 0, Math.max(zk0VarG2.c, zk0VarK2.c), Math.max(zk0VarG2.d, zk0VarK2.d));
                }
                if ((this.h & 2) == 0) {
                    zk0 zk0VarM2 = m();
                    th2 th2Var2 = this.f;
                    zk0VarK = th2Var2 != null ? th2Var2.a.k() : null;
                    int iMin = zk0VarM2.d;
                    if (zk0VarK != null) {
                        iMin = Math.min(iMin, zk0VarK.d);
                    }
                    return zk0.b(zk0VarM2.a, 0, zk0VarM2.c, iMin);
                }
            }
        } else {
            if (z) {
                return zk0.b(0, Math.max(G().b, m().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return zk0.b(0, m().b, 0, 0);
            }
        }
        return zk0Var;
    }

    public boolean I(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !F(i, false).equals(zk0.e);
    }

    public void K(zk0 zk0Var) {
        this.g = zk0Var;
    }

    @Override // defpackage.qh2
    public void d(View view) {
        this.j = view.getWidth();
        this.i = view.getHeight();
        zk0 zk0VarH = H(view);
        if (zk0VarH == null) {
            zk0VarH = zk0.e;
        }
        K(zk0VarH);
    }

    @Override // defpackage.qh2
    public List<Rect> e(int i) {
        return C(this.k, i);
    }

    @Override // defpackage.qh2
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        hh2 hh2Var = (hh2) obj;
        return Objects.equals(this.g, hh2Var.g) && L(this.h, hh2Var.h);
    }

    @Override // defpackage.qh2
    public List<Rect> f(int i) {
        return C(this.l, i);
    }

    @Override // defpackage.qh2
    public zk0 h(int i) {
        return E(i, false);
    }

    @Override // defpackage.qh2
    public zk0 i(int i) {
        return E(i, true);
    }

    @Override // defpackage.qh2
    public final zk0 m() {
        zk0 zk0Var = this.e;
        if (zk0Var != null) {
            return zk0Var;
        }
        WindowInsets windowInsets = this.c;
        zk0 zk0VarB = zk0.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = zk0VarB;
        return zk0VarB;
    }

    @Override // defpackage.qh2
    public void o(View view) {
        B(view);
    }

    @Override // defpackage.qh2
    public void p() {
        for (int i = 1; i <= 512; i <<= 1) {
            int i2 = ra1.i(i);
            this.k[i2] = D(h(i));
            if (i != 8) {
                this.l[i2] = D(i(i));
            }
        }
    }

    @Override // defpackage.qh2
    public th2 q(int i, int i2, int i3, int i4) {
        gh2 ah2Var;
        th2 th2VarC = th2.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            ah2Var = new fh2(th2VarC);
        } else if (i5 >= 35) {
            ah2Var = new eh2(th2VarC);
        } else if (i5 >= 34) {
            ah2Var = new dh2(th2VarC);
        } else if (i5 >= 31) {
            ah2Var = new ch2(th2VarC);
        } else if (i5 >= 30) {
            ah2Var = new bh2(th2VarC);
        } else {
            ah2Var = i5 >= 29 ? new ah2(th2VarC) : new yg2(th2VarC);
        }
        ah2Var.h(th2.a(m(), i, i2, i3, i4));
        ah2Var.f(th2.a(k(), i, i2, i3, i4));
        return ah2Var.b();
    }

    @Override // defpackage.qh2
    public boolean s() {
        return this.c.isRound();
    }

    @Override // defpackage.qh2
    public boolean t(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !I(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.qh2
    public void v(zk0[] zk0VarArr) {
        this.d = zk0VarArr;
    }

    @Override // defpackage.qh2
    public void w(th2 th2Var) {
        this.f = th2Var;
    }

    @Override // defpackage.qh2
    public void y(int i) {
        this.h = i;
    }

    @Override // defpackage.qh2
    public void z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.k = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.qh2
    public void u(o10 o10Var) {
    }
}
