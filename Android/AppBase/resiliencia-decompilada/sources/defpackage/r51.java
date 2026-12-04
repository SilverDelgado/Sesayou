package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r51 {
    public final zz1 a = vy0.a(s51.l);
    public final zz1 b;
    public final qk1 c;
    public final ze d;
    public final ze e;
    public o51 f;
    public int g;
    public q51 h;
    public final r21 i;
    public final r21 j;
    public final r21 k;
    public boolean l;
    public boolean m;
    public boolean n;

    public r51() {
        zz1 zz1VarA = vy0.a(new p51());
        this.b = zz1VarA;
        this.c = new qk1(zz1VarA);
        this.d = new ze();
        this.e = new ze();
        this.i = ta1.a();
        this.j = ta1.a();
        this.k = ta1.a();
    }

    public final void a(a4 a4Var, q51 q51Var, int i) {
        r21 r21Var;
        boolean z;
        a4Var.getClass();
        if (q51Var.a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(q51Var);
            a4 a4Var2 = q51Var.a;
            sb.append("' is already added to dispatcher ");
            sb.append(a4Var2);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            r21Var = i != 1 ? this.i : this.j;
        } else {
            r21Var = this.k;
        }
        r21Var.g(q51Var);
        q51Var.a = a4Var;
        ((p51) this.c.f.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.n : this.l;
        } else {
            z = this.m;
        }
        q51Var.b(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        ze zeVar = this.d;
        if (!zeVar.isEmpty()) {
            Iterator it = zeVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((o51) it.next()).d) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ze zeVar2 = this.e;
        if (!zeVar2.isEmpty()) {
            Iterator it2 = zeVar2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((o51) it2.next()).d) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        if (z4) {
            r21 r21Var = this.k;
            Object[] objArr = r21Var.b;
            long[] jArr = r21Var.c;
            int i = r21Var.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                ((q51) objArr[i]).b(z);
                i = i2;
            }
        }
        if (z5) {
            r21 r21Var2 = this.j;
            Object[] objArr2 = r21Var2.b;
            long[] jArr2 = r21Var2.c;
            int i3 = r21Var2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((q51) objArr2[i3]).b(z2);
                i3 = i4;
            }
        }
        if (z6) {
            r21 r21Var3 = this.i;
            Object[] objArr3 = r21Var3.b;
            long[] jArr3 = r21Var3.c;
            int i5 = r21Var3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((q51) objArr3[i5]).b(z3);
                i5 = i6;
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        o51 o51VarC = this.f;
        if (o51VarC == null) {
            o51VarC = c(0);
        }
        d(o51VarC);
    }

    public final o51 c(int i) {
        Object next;
        Object next2;
        ze zeVar = this.e;
        ze zeVar2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = zeVar2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((o51) next).d);
            o51 o51Var = (o51) next;
            if (o51Var != null) {
                return o51Var;
            }
            for (Object obj2 : zeVar) {
                if (((o51) obj2).d) {
                    obj = obj2;
                    break;
                }
            }
            return (o51) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = zeVar2.iterator();
            while (it2.hasNext()) {
                ((o51) it2.next()).getClass();
            }
            Iterator it3 = zeVar.iterator();
            while (it3.hasNext()) {
                ((o51) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = zeVar2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((o51) next2).d);
        o51 o51Var2 = (o51) next2;
        if (o51Var2 != null) {
            return o51Var2;
        }
        for (Object obj3 : zeVar) {
            if (((o51) obj3).d) {
                obj = obj3;
                break;
            }
        }
        return (o51) obj;
    }

    public final void d(o51 o51Var) {
        p51 p51Var;
        o51 o51VarC = this.f;
        if (o51VarC == null) {
            o51VarC = c(0);
        }
        if (sm.d(o51VarC, o51Var)) {
            if (o51VarC == null) {
                p51Var = new p51();
            } else {
                ArrayList arrayList = new ArrayList();
                for (o51 o51Var2 : this.d) {
                    if (o51Var2.d && !o51Var2.b.isEmpty()) {
                        arrayList.addAll(o51Var2.b);
                    }
                }
                for (o51 o51Var3 : this.e) {
                    if (o51Var3.d && !o51Var3.b.isEmpty()) {
                        arrayList.addAll(o51Var3.b);
                    }
                }
                d91 d91Var = o51VarC.a;
                List list = o51VarC.c;
                d91Var.getClass();
                list.getClass();
                p51Var = new p51(d91Var, arrayList, list, arrayList.size());
            }
            zz1 zz1Var = this.b;
            if (sm.d((p51) zz1Var.getValue(), p51Var)) {
                return;
            }
            zz1Var.h(null, p51Var);
            r21 r21Var = this.k;
            Object[] objArr = r21Var.b;
            long[] jArr = r21Var.c;
            int i = r21Var.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) (2147483647L & (jArr[i] >> 31));
                ((q51) objArr[i]).getClass();
                i = i2;
            }
            r21 r21Var2 = this.j;
            Object[] objArr2 = r21Var2.b;
            long[] jArr2 = r21Var2.c;
            int i3 = r21Var2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((q51) objArr2[i3]).getClass();
                i3 = i4;
            }
            r21 r21Var3 = this.i;
            Object[] objArr3 = r21Var3.b;
            long[] jArr3 = r21Var3.c;
            int i5 = r21Var3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((q51) objArr3[i5]).getClass();
                i5 = i6;
            }
        }
    }
}
