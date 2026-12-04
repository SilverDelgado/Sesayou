package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cl0 extends pg2 implements Runnable, l81, View.OnAttachStateChangeListener {
    public boolean h;
    public int i;
    public th2 j;
    public final x21 k;
    public final gd1 l;
    public final q21 m;
    public final py1 n;

    public cl0() {
        super(1);
        x21 x21Var = new x21(9);
        wh2.a.getClass();
        x21Var.n(vh2.b, new li2("caption bar"));
        x21Var.n(vh2.c, new li2("display cutout"));
        x21Var.n(vh2.d, new li2("ime"));
        x21Var.n(vh2.e, new li2("mandatory system gestures"));
        x21Var.n(vh2.f, new li2("navigation bars"));
        x21Var.n(vh2.g, new li2("status bars"));
        x21Var.n(vh2.h, new li2("system gestures"));
        x21Var.n(vh2.i, new li2("tappable element"));
        x21Var.n(vh2.j, new li2("waterfall"));
        this.k = x21Var;
        this.l = new gd1(0);
        this.m = new q21(4);
        this.n = new py1();
    }

    @Override // defpackage.l81
    public final th2 a(View view, th2 th2Var) {
        if (this.h) {
            this.j = th2Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return th2Var;
            }
        } else if (this.i == 0) {
            f(th2Var);
        }
        return th2Var;
    }

    @Override // defpackage.pg2
    public final void b(xg2 xg2Var) {
        boolean z = false;
        this.h = false;
        int iD = xg2Var.a.d();
        this.i &= ~iD;
        this.j = null;
        wh2 wh2Var = (wh2) yh2.a.b(iD);
        if (wh2Var != null) {
            Object objG = this.k.g(wh2Var);
            objG.getClass();
            li2 li2Var = (li2) objG;
            li2Var.c.h(0.0f);
            li2Var.e.h(1.0f);
            li2Var.d.h(0L);
            li2Var.c.h(0.0f);
            li2Var.b.setValue(Boolean.FALSE);
            li2Var.j = -1L;
            li2Var.k = -1L;
            gd1 gd1Var = this.l;
            gd1Var.h(gd1Var.g() + 1);
            synchronized (dy1.c) {
                y21 y21Var = dy1.j.h;
                if (y21Var != null && y21Var.h()) {
                    z = true;
                }
            }
            if (z) {
                dy1.c();
            }
        }
    }

    @Override // defpackage.pg2
    public final void c() {
        this.h = true;
    }

    @Override // defpackage.pg2
    public final th2 d(th2 th2Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xg2 xg2Var = (xg2) list.get(i);
            wh2 wh2Var = (wh2) yh2.a.b(xg2Var.a.d());
            if (wh2Var != null) {
                Object objG = this.k.g(wh2Var);
                objG.getClass();
                li2 li2Var = (li2) objG;
                if (((Boolean) li2Var.b.getValue()).booleanValue()) {
                    wg2 wg2Var = xg2Var.a;
                    li2Var.c.h(wg2Var.c());
                    li2Var.e.h(wg2Var.a());
                    li2Var.d.h(wg2Var.b());
                }
            }
        }
        f(th2Var);
        return th2Var;
    }

    @Override // defpackage.pg2
    public final c81 e(xg2 xg2Var, c81 c81Var) {
        th2 th2Var = this.j;
        boolean z = false;
        this.h = false;
        this.j = null;
        if (xg2Var.a.b() > 0 && th2Var != null) {
            int iD = xg2Var.a.d();
            this.i |= iD;
            wh2 wh2Var = (wh2) yh2.a.b(iD);
            if (wh2Var != null) {
                Object objG = this.k.g(wh2Var);
                objG.getClass();
                li2 li2Var = (li2) objG;
                zk0 zk0VarH = th2Var.a.h(iD);
                long j = (((long) zk0VarH.a) << 48) | (((long) zk0VarH.b) << 32) | (((long) zk0VarH.c) << 16) | ((long) zk0VarH.d);
                long j2 = li2Var.h;
                if (!qa1.h(j, j2)) {
                    li2Var.j = j2;
                    li2Var.k = j;
                    li2Var.b.setValue(Boolean.TRUE);
                    wg2 wg2Var = xg2Var.a;
                    li2Var.c.h(wg2Var.c());
                    li2Var.e.h(wg2Var.a());
                    li2Var.d.h(wg2Var.b());
                    gd1 gd1Var = this.l;
                    gd1Var.h(gd1Var.g() + 1);
                    synchronized (dy1.c) {
                        y21 y21Var = dy1.j.h;
                        if (y21Var != null && y21Var.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        dy1.c();
                        return c81Var;
                    }
                }
            }
        }
        return c81Var;
    }

    public final void f(th2 th2Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        d21 d21Var = yh2.a;
        int[] iArr2 = d21Var.b;
        Object[] objArr3 = d21Var.c;
        long[] jArr2 = d21Var.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            wh2 wh2Var = (wh2) objArr3[i6];
                            zk0 zk0VarH = th2Var.a.h(i7);
                            long j3 = (((long) zk0VarH.a) << 48) | (((long) zk0VarH.b) << 32) | (((long) zk0VarH.c) << 16) | ((long) zk0VarH.d);
                            Object objG = this.k.g(wh2Var);
                            objG.getClass();
                            li2 li2Var = (li2) objG;
                            if (!qa1.h(j3, li2Var.h)) {
                                li2Var.h = j3;
                                z2 = true;
                                if (!qa1.h(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                zk0 zk0VarI = th2Var.a.i(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) zk0VarI.b) << 32) | (((long) zk0VarI.a) << 48) | (((long) zk0VarI.c) << 16) | ((long) zk0VarI.d);
                                if (!qa1.h(li2Var.i, j4)) {
                                    li2Var.i = j4;
                                    z2 = true;
                                    if (!qa1.h(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            li2Var.a.setValue(Boolean.valueOf(th2Var.a.t(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        m10 m10VarG = th2Var.a.g();
        if (m10VarG == null) {
            j = 0;
        } else {
            zk0 zk0VarA = m10VarG.a();
            j = (((long) zk0VarA.a) << c3) | (((long) zk0VarA.b) << c2) | (((long) zk0VarA.c) << c) | ((long) zk0VarA.d);
        }
        x21 x21Var = this.k;
        wh2.a.getClass();
        Object objG2 = x21Var.g(vh2.j);
        objG2.getClass();
        li2 li2Var2 = (li2) objG2;
        li2Var2.a.setValue(Boolean.valueOf(!qa1.h(j, 0L)));
        if (!qa1.h(li2Var2.h, j)) {
            li2Var2.h = j;
            li2Var2.i = j;
            z2 = z;
            if (!qa1.h(j, 0L)) {
                z3 = z2;
            }
        }
        if (m10VarG == null) {
            q21 q21Var = this.m;
            if (q21Var.b > 0) {
                q21Var.d();
                this.n.clear();
                z2 = z;
            }
        } else {
            List listD = Build.VERSION.SDK_INT >= 28 ? vu.d(m10VarG.a) : Collections.EMPTY_LIST;
            int size = listD.size();
            q21 q21Var2 = this.m;
            if (size < q21Var2.b) {
                q21Var2.l(listD.size(), this.m.b);
                this.n.d(listD.size(), this.n.size());
                z2 = z;
            } else {
                int size2 = listD.size() - this.m.b;
                int i8 = 0;
                while (i8 < size2) {
                    q21 q21Var3 = this.m;
                    q21Var3.a(u71.m(listD.get(q21Var3.b)));
                    this.n.add(new rk0("display cutout rect " + this.m.b));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = listD.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) listD.get(i9);
                d31 d31Var = (d31) this.m.f(i9);
                if (!sm.d(d31Var.getValue(), rect)) {
                    d31Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!listD.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.l.g() != 0) && z2) {
            gd1 gd1Var = this.l;
            gd1Var.h(gd1Var.g() + 1);
            synchronized (dy1.c) {
                y21 y21Var = dy1.j.h;
                z4 = (y21Var == null || y21Var.h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                dy1.c();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = we2.a;
        qe2.c(view, this);
        xg2.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = we2.a;
        qe2.c(view, null);
        xg2.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.h) {
            this.i = 0;
            this.h = false;
            th2 th2Var = this.j;
            if (th2Var != null) {
                f(th2Var);
                this.j = null;
            }
        }
    }
}
