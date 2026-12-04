package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class px1 implements ps, Iterable, cp0 {
    public int g;
    public int i;
    public int j;
    public boolean l;
    public int m;
    public HashMap o;
    public d21 p;
    public int[] f = new int[0];
    public Object[] h = new Object[0];
    public final Object k = new Object();
    public ArrayList n = new ArrayList();

    public final int a(be0 be0Var) {
        if (this.l) {
            ks.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!be0Var.a()) {
            li1.a("Anchor refers to a group that was removed");
        }
        return be0Var.a;
    }

    public final void b() {
        this.o = new HashMap();
    }

    public final ox1 c() {
        if (this.l) {
            dk.t("Cannot read while a writer is pending");
            return null;
        }
        this.j++;
        return new ox1(this);
    }

    public final sx1 d() {
        if (this.l) {
            ks.a("Cannot start a writer when another writer is pending");
        }
        if (this.j > 0) {
            ks.a("Cannot start a writer when a reader is pending");
        }
        this.l = true;
        this.m++;
        return new sx1(this);
    }

    public final boolean e(be0 be0Var) {
        int iC;
        return be0Var.a() && (iC = rx1.c(this.n, be0Var.a, this.g)) >= 0 && sm.d(this.n.get(iC), be0Var);
    }

    public final je0 f(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.o;
        if (map != null) {
            if (this.l) {
                ks.a("use active SlotWriter to crate an anchor for location instead");
            }
            be0 be0Var = (i < 0 || i >= (i2 = this.g) || (iC = rx1.c((arrayList = this.n), i, i2)) < 0) ? null : (be0) arrayList.get(iC);
            if (be0Var != null) {
                return (je0) map.get(be0Var);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new nf0(this, 0, this.g);
    }
}
