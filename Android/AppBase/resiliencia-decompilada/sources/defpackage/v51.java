package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v51 {
    public b41 a;
    public boolean b;

    public k41 a() {
        return new r2(this);
    }

    public final b41 b() {
        b41 b41Var = this.a;
        if (b41Var != null) {
            return b41Var;
        }
        dk.t("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    public void d(List list, i51 i51Var) {
        r70 r70Var = new r70(new s70(new e32(new uo(list, (byte) 0), new q(this, i51Var, (byte) 18), (byte) 1), new xq1((byte) 7), (byte) 0));
        while (r70Var.hasNext()) {
            b().f((w31) r70Var.next());
        }
    }

    public void e(w31 w31Var, boolean z) {
        List list = (List) b().e.f.getValue();
        if (!list.contains(w31Var)) {
            dk.r("popBackStack was called with ", w31Var, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        w31 w31Var2 = null;
        while (f()) {
            w31Var2 = (w31) listIterator.previous();
            if (sm.d(w31Var2, w31Var)) {
                break;
            }
        }
        if (w31Var2 != null) {
            b().d(w31Var2, z);
        }
    }

    public boolean f() {
        return true;
    }

    public k41 c(k41 k41Var) {
        return k41Var;
    }
}
