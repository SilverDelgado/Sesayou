package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import es.uma.seguridad.appbase.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uh2 {
    public static final WeakHashMap v = new WeakHashMap();
    public final ha a;
    public final ha b;
    public final ha c;
    public final ha d;
    public final ha e;
    public final ha f;
    public final ha g;
    public final ha h;
    public final ha i;
    public final ld2 j;
    public final jd1 k;
    public final ld2 l;
    public final ld2 m;
    public final ld2 n;
    public final ld2 o;
    public final ld2 p;
    public final ld2 q;
    public final ld2 r;
    public final boolean s;
    public int t;
    public final dl0 u;

    public uh2(View view) {
        ha haVar = new ha("captionBar", 4);
        this.a = haVar;
        ha haVar2 = new ha("displayCutout", 128);
        this.b = haVar2;
        ha haVar3 = new ha("ime", 8);
        this.c = haVar3;
        ha haVar4 = new ha("mandatorySystemGestures", 32);
        this.d = haVar4;
        ha haVar5 = new ha("navigationBars", 2);
        this.e = haVar5;
        ha haVar6 = new ha("statusBars", 1);
        this.f = haVar6;
        ha haVar7 = new ha("systemBars", 519);
        this.g = haVar7;
        ha haVar8 = new ha("systemGestures", 16);
        this.h = haVar8;
        ha haVar9 = new ha("tappableElement", 64);
        this.i = haVar9;
        ld2 ld2Var = new ld2(new il0(0, 0, 0, 0), "waterfall");
        this.j = ld2Var;
        this.k = u71.m(null);
        new mc2(new mc2(haVar7, haVar3), haVar2);
        new mc2(new mc2(new mc2(haVar9, haVar4), haVar8), ld2Var);
        this.l = za1.M("captionBarIgnoringVisibility", 4);
        this.m = za1.M("navigationBarsIgnoringVisibility", 2);
        this.n = za1.M("statusBarsIgnoringVisibility", 1);
        this.o = za1.M("systemBarsIgnoringVisibility", 519);
        this.p = za1.M("tappableElementIgnoringVisibility", 64);
        this.q = new ld2(new il0(0, 0, 0, 0), "imeAnimationTarget");
        this.r = new ld2(new il0(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : false;
        this.u = new dl0(this);
        WeakHashMap weakHashMap = we2.a;
        th2 th2VarA = re2.a(view);
        if (th2VarA != null) {
            qh2 qh2Var = th2VarA.a;
            haVar.f(qh2Var.t(4));
            haVar2.f(qh2Var.t(128));
            haVar3.f(qh2Var.t(8));
            haVar4.f(qh2Var.t(32));
            haVar5.f(qh2Var.t(2));
            haVar6.f(qh2Var.t(1));
            haVar7.f(qh2Var.t(519));
            haVar8.f(qh2Var.t(16));
            haVar9.f(qh2Var.t(64));
        }
    }

    public static void a(uh2 uh2Var, th2 th2Var) {
        boolean z = false;
        uh2Var.a.g(th2Var, 0);
        uh2Var.c.g(th2Var, 0);
        uh2Var.b.g(th2Var, 0);
        uh2Var.e.g(th2Var, 0);
        uh2Var.f.g(th2Var, 0);
        uh2Var.g.g(th2Var, 0);
        uh2Var.h.g(th2Var, 0);
        uh2Var.i.g(th2Var, 0);
        uh2Var.d.g(th2Var, 0);
        uh2Var.l.f(ib1.u(th2Var.a.i(4)));
        uh2Var.m.f(ib1.u(th2Var.a.i(2)));
        uh2Var.n.f(ib1.u(th2Var.a.i(1)));
        uh2Var.o.f(ib1.u(th2Var.a.i(519)));
        uh2Var.p.f(ib1.u(th2Var.a.i(64)));
        m10 m10VarG = th2Var.a.g();
        uh2Var.j.f(ib1.u(m10VarG != null ? m10VarG.a() : zk0.e));
        a8 a8Var = null;
        if (m10VarG != null) {
            Path pathC = Build.VERSION.SDK_INT >= 31 ? u5.c(m10VarG.a) : null;
            if (pathC != null) {
                a8Var = new a8(pathC);
            }
        }
        uh2Var.k.setValue(a8Var);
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
