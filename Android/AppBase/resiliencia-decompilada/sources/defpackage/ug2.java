package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ug2 extends WindowInsetsAnimation$Callback {
    public final pg2 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public ug2(pg2 pg2Var) {
        super(pg2Var.g);
        this.d = new HashMap();
        this.a = pg2Var;
    }

    public final xg2 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        xg2 xg2Var = (xg2) map.get(windowInsetsAnimation);
        if (xg2Var != null) {
            return xg2Var;
        }
        xg2 xg2Var2 = new xg2(0, null, 0L);
        xg2Var2.a = new vg2(windowInsetsAnimation);
        map.put(windowInsetsAnimation, xg2Var2);
        return xg2Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.c();
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationJ = h1.j(list.get(size));
            xg2 xg2VarA = a(windowInsetsAnimationJ);
            xg2VarA.a.e(windowInsetsAnimationJ.getFraction());
            this.c.add(xg2VarA);
        }
        return this.a.d(th2.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        c81 c81VarE = this.a.e(a(windowInsetsAnimation), new c81(bounds));
        c81VarE.getClass();
        h1.n();
        return h1.h(((zk0) c81VarE.g).d(), ((zk0) c81VarE.h).d());
    }
}
