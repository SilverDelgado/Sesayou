package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class qh2 {
    public static final th2 b;
    public final th2 a;

    static {
        gh2 ah2Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ah2Var = new fh2();
        } else if (i >= 35) {
            ah2Var = new eh2();
        } else if (i >= 34) {
            ah2Var = new dh2();
        } else if (i >= 31) {
            ah2Var = new ch2();
        } else if (i >= 30) {
            ah2Var = new bh2();
        } else {
            ah2Var = i >= 29 ? new ah2() : new yg2();
        }
        b = ah2Var.b().a.a().a.b().a.c();
    }

    public qh2(th2 th2Var) {
        this.a = th2Var;
    }

    public th2 a() {
        return this.a;
    }

    public th2 b() {
        return this.a;
    }

    public th2 c() {
        return this.a;
    }

    public List<Rect> e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh2)) {
            return false;
        }
        qh2 qh2Var = (qh2) obj;
        return s() == qh2Var.s() && r() == qh2Var.r() && Objects.equals(m(), qh2Var.m()) && Objects.equals(k(), qh2Var.k()) && Objects.equals(g(), qh2Var.g());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public m10 g() {
        return null;
    }

    public zk0 h(int i) {
        return zk0.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(s()), Boolean.valueOf(r()), m(), k(), g());
    }

    public zk0 i(int i) {
        if ((i & 8) == 0) {
            return zk0.e;
        }
        dk.i("Unable to query the maximum insets for IME");
        return null;
    }

    public zk0 j() {
        return m();
    }

    public zk0 k() {
        return zk0.e;
    }

    public zk0 l() {
        return m();
    }

    public zk0 m() {
        return zk0.e;
    }

    public zk0 n() {
        return m();
    }

    public th2 q(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean r() {
        return false;
    }

    public boolean s() {
        return false;
    }

    public boolean t(int i) {
        return true;
    }

    public void p() {
    }

    public void A(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void o(View view) {
    }

    public void u(o10 o10Var) {
    }

    public void v(zk0[] zk0VarArr) {
    }

    public void w(th2 th2Var) {
    }

    public void x(zk0 zk0Var) {
    }

    public void y(int i) {
    }

    public void z(Rect[][] rectArr) {
    }
}
