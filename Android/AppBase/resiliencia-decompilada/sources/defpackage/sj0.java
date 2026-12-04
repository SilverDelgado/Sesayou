package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 {
    public final ms1 a;
    public nj0 b;
    public qj0 c;
    public pj0 d;
    public oj0 e;
    public qk f;
    public gh1 g;
    public long h = 9205357640488583168L;
    public hg0 i;
    public final tj0 j;
    public final tj0 k;
    public long l;

    public sj0(ms1 ms1Var) {
        this.a = ms1Var;
        tj0 tj0Var = new tj0();
        tj0Var.b = new ArrayList();
        this.j = tj0Var;
        tj0 tj0Var2 = new tj0();
        tj0Var2.b = new ArrayList();
        this.k = tj0Var2;
        this.l = 0L;
    }

    public static void c(sj0 sj0Var, lj0 lj0Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ms1 ms1Var = sj0Var.a;
        pj0 pj0Var = sj0Var.d;
        if (pj0Var == null) {
            pj0Var = new pj0();
            pj0Var.x = null;
            pj0Var.y = Long.MAX_VALUE;
            pj0Var.z = false;
            sj0Var.d = pj0Var;
        }
        pj0Var.x = lj0Var;
        pj0Var.y = j;
        hg0 hg0Var = sj0Var.i;
        ua1 ua1Var = ms1Var.v;
        if (hg0Var == null) {
            sj0Var.i = new hg0(ua1Var);
        } else {
            hg0Var.b = ua1Var;
            hg0Var.a = j2;
        }
        pj0Var.z = false;
        sj0Var.f = pj0Var;
    }

    public final void a() {
        nj0 nj0Var = this.b;
        mj0 mj0Var = mj0.h;
        if (nj0Var == null) {
            nj0Var = new nj0();
            nj0Var.x = mj0Var;
            nj0Var.y = false;
            this.b = nj0Var;
        }
        nj0Var.x = mj0Var;
        nj0Var.y = false;
        this.f = nj0Var;
    }

    public final void b(lj0 lj0Var, long j, hg0 hg0Var) {
        oj0 oj0Var = this.e;
        if (oj0Var == null) {
            oj0Var = new oj0();
            oj0Var.x = null;
            oj0Var.y = Long.MAX_VALUE;
            this.e = oj0Var;
        }
        oj0Var.x = lj0Var;
        oj0Var.y = j;
        hg0Var.a = 0L;
        this.f = oj0Var;
    }

    public final gh1 d() {
        gh1 gh1Var = this.g;
        if (gh1Var != null) {
            return gh1Var;
        }
        dk.i("Velocity Tracker not initialized.");
        return null;
    }

    public final void e(lj0 lj0Var, kj0 kj0Var, long j) {
        ms1 ms1Var = this.a;
        long jC = to1.P(ms1Var).c(0L);
        if (!x71.b(this.h, 9205357640488583168L) && !x71.b(jC, this.h)) {
            this.l = x71.e(this.l, x71.d(jC, this.h));
        }
        this.h = jC;
        ua1 ua1Var = ms1Var.v;
        ua1Var.getClass();
        int i = p30.a;
        if (Math.abs(Float.intBitsToFloat((int) (ua1Var == ua1.f ? j & 4294967295L : j >> 32))) > 2.0f) {
            tx.I(d(), lj0Var, ms1Var.v, kj0Var, this.j, this.l);
            tj0 tj0Var = this.k;
            ArrayList arrayList = tj0Var.b;
            if (arrayList.size() == 3) {
                int i2 = tj0Var.a;
                tj0Var.a = i2 + 1;
                arrayList.set(i2, new x71(j));
            } else {
                arrayList.add(new x71(j));
            }
            if (tj0Var.a == 3) {
                tj0Var.a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((x71) arrayList.get(i3)).a >> 32))));
            }
            float fD0 = (float) oo.d0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((x71) arrayList.get(i4)).a & 4294967295L))));
            }
            ms1Var.L0(new v20((((long) Float.floatToRawIntBits((float) oo.d0(arrayList3))) & 4294967295L) | (((long) Float.floatToRawIntBits(fD0)) << 32), true));
        }
    }

    public final void f(lj0 lj0Var, lj0 lj0Var2, kj0 kj0Var, long j) {
        if (this.g == null) {
            this.g = new gh1((byte) 22);
        }
        this.l = 0L;
        gh1 gh1VarD = d();
        ms1 ms1Var = this.a;
        tx.I(gh1VarD, lj0Var, ms1Var.v, kj0Var, this.j, this.l);
        long jD = x71.d(tx.j0(lj0Var2, ms1Var.v, kj0Var), j);
        if (((Boolean) ms1Var.w.k(new lh1(1))).booleanValue()) {
            this.h = to1.P(ms1Var).c(0L);
            ms1Var.L0(new w20(jD));
        }
        tj0 tj0Var = this.k;
        tj0Var.a = 0;
        tj0Var.b.clear();
    }
}
