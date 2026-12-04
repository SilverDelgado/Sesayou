package defpackage;

import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nn {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public IOException a(boolean z, boolean z2, IOException iOException) {
        wk1 wk1Var = (wk1) this.b;
        if (iOException != null) {
            f(iOException);
        }
        return wk1Var.g(this, z2, z, iOException);
    }

    public boolean b(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentC;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (this.a && (viewParentC = c(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    int[] iArr4 = (int[]) this.e;
                    if (iArr4 == null) {
                        iArr4 = new int[2];
                        this.e = iArr4;
                    }
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentC instanceof j61) {
                    ((j61) viewParentC).c(nestedScrollView, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentC instanceof i61) {
                        ((i61) viewParentC).e(nestedScrollView, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentC.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentC + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public ViewParent c(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int d(c81 c81Var, b5 b5Var, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        lg0 lg0Var = (lg0) this.c;
        og0 og0Var = (og0) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            sk0 sk0VarJ = ((gh1) this.d).j(c81Var, b5Var);
            kx0 kx0Var = (kx0) sk0VarJ.g;
            int iH = kx0Var.h();
            while (true) {
                if (i >= iH) {
                    objArr = true;
                    break;
                }
                eh1 eh1Var = (eh1) kx0Var.i(i);
                i = (eh1Var.d || eh1Var.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int iH2 = kx0Var.h();
            for (int i4 = 0; i4 < iH2; i4++) {
                eh1 eh1Var2 = (eh1) kx0Var.i(i4);
                if (objArr != false || za1.h(eh1Var2)) {
                    ((dr0) this.b).A(eh1Var2.c, og0Var, eh1Var2.i, true);
                    if (!og0Var.f.h()) {
                        lg0Var.a(eh1Var2.a, og0Var, za1.h(eh1Var2));
                        og0Var.clear();
                    }
                }
            }
            boolean zB = lg0Var.b(sk0VarJ, z);
            int iH3 = kx0Var.h();
            int i5 = 0;
            while (true) {
                if (i5 >= iH3) {
                    i2 = 0;
                    break;
                }
                eh1 eh1Var3 = (eh1) kx0Var.i(i5);
                if (!x71.b(za1.H(eh1Var3, true), 0L) && eh1Var3.b()) {
                    i2 = 1;
                    break;
                }
                i5++;
            }
            int iH4 = kx0Var.h();
            for (int i6 = 0; i6 < iH4; i6++) {
                if (((eh1) kx0Var.i(i6)).b()) {
                    i3 = 1;
                    return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
                }
            }
            i3 = 0;
            return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
        } finally {
            this.a = false;
        }
    }

    public ln1 e(boolean z) throws IOException {
        try {
            ln1 ln1VarG = ((x60) this.d).g(z);
            if (ln1VarG == null) {
                return ln1VarG;
            }
            ln1VarG.m = this;
            return ln1VarG;
        } catch (IOException e) {
            f(e);
            throw e;
        }
    }

    public void f(IOException iOException) {
        this.a = true;
        ((y60) this.c).b(iOException);
        zk1 zk1VarH = ((x60) this.d).h();
        wk1 wk1Var = (wk1) this.b;
        synchronized (zk1VarH) {
            try {
                if (!(iOException instanceof h02)) {
                    if (!(zk1VarH.g != null) || (iOException instanceof mt)) {
                        zk1VarH.j = true;
                        if (zk1VarH.m == 0) {
                            zk1.d(wk1Var.f, zk1VarH.b, iOException);
                            zk1VarH.l++;
                        }
                    }
                } else if (((h02) iOException).f == 8) {
                    int i = zk1VarH.n + 1;
                    zk1VarH.n = i;
                    if (i > 1) {
                        zk1VarH.j = true;
                        zk1VarH.l++;
                    }
                } else if (((h02) iOException).f != 9 || !wk1Var.r) {
                    zk1VarH.j = true;
                    zk1VarH.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(int i, int i2) {
        if (i < 0.0f) {
            nk0.a("Index should be non-negative (" + i + ')');
        }
        ((gd1) this.b).h(i);
        ks0 ks0Var = (ks0) this.e;
        if (i != ks0Var.g) {
            ks0Var.g = i;
            int i3 = (i / 30) * 30;
            ks0Var.f.setValue(za1.L(Math.max(i3 - 100, 0), i3 + 130));
        }
        ((gd1) this.c).h(i2);
    }
}
