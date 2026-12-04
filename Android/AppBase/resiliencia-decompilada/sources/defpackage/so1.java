package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class so1 {
    public ev a;
    public iw b;
    public Executor c;
    public c92 d;
    public zy0 e;
    public dn0 f;
    public final ke g = new ke(new q4(0, this, so1.class, "onClosed", "onClosed()V", 0, 4));
    public final ThreadLocal h = new ThreadLocal();
    public final LinkedHashMap i = new LinkedHashMap();
    public boolean j = true;

    public List a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(qy0.J(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            tn tnVar = (tn) entry.getKey();
            tnVar.getClass();
            Class clsA = tnVar.a();
            clsA.getClass();
            linkedHashMap2.put(clsA, entry.getValue());
        }
        return t50.f;
    }

    public abstract dn0 b();

    public uo1 c() {
        throw new d71(0);
    }

    public final dn0 d() {
        dn0 dn0Var = this.f;
        if (dn0Var != null) {
            return dn0Var;
        }
        sm.L("internalTracker");
        throw null;
    }

    public Set e() {
        return oo.y0(new ArrayList(po.X(x50.f, 10)));
    }

    public LinkedHashMap f() {
        int iJ = qy0.J(po.X(x50.f, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        return new LinkedHashMap(iJ);
    }

    public final boolean g() {
        zy0 zy0Var = this.e;
        if (zy0Var != null) {
            return ((z12) zy0Var.g) != null;
        }
        sm.L("connectionManager");
        throw null;
    }

    public final boolean h() {
        if (i()) {
            zy0 zy0Var = this.e;
            if (zy0Var == null) {
                sm.L("connectionManager");
                throw null;
            }
            z12 z12Var = (z12) zy0Var.g;
            if (z12Var == null) {
                dk.t("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
                return false;
            }
            if (z12Var.O().t()) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        zy0 zy0Var = this.e;
        if (zy0Var == null) {
            sm.L("connectionManager");
            throw null;
        }
        qc0 qc0Var = (qc0) zy0Var.h;
        if (qc0Var != null) {
            return qc0Var.isOpen();
        }
        return false;
    }

    public final Object j(boolean z, od0 od0Var, hv hvVar) {
        if (((AtomicBoolean) this.g.i).get()) {
            dk.t("Database is closed");
            return null;
        }
        zy0 zy0Var = this.e;
        if (zy0Var != null) {
            return ((gt) zy0Var.f).s(z, od0Var, hvVar);
        }
        sm.L("connectionManager");
        throw null;
    }
}
