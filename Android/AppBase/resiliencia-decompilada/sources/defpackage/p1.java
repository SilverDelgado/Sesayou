package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.View;
import android.view.autofill.AutofillManager;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class p1 implements zz0, oz0, gi1, s71, vn1, jv {
    public final /* synthetic */ byte f;
    public Object g;

    public p1(byte b) {
        this.f = b;
        switch (b) {
            case EstadoUi.Error.$stable /* 8 */:
                TimeUnit.MINUTES.getClass();
                this.g = new al1(s32.h);
                break;
            case 11:
                this.g = new yy1(to1.c);
                break;
            case 12:
                this.g = new ConcurrentHashMap(16);
                break;
            case 18:
                this.g = new ArrayList(20);
                break;
            case 22:
                ey0 ey0Var = new ey0();
                this.g = ey0Var;
                if (!ey0Var.g) {
                    if (ey0Var.h) {
                        mi1.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ey0Var.a();
                    ey0Var.h = true;
                    break;
                }
                break;
            case 29:
                this.g = Build.VERSION.SDK_INT >= 28 ? new sw0((byte) 9) : new sw0((byte) 10);
                break;
            default:
                this.g = new o1(this);
                break;
        }
    }

    public static ps0 A(p1 p1Var, int i) {
        mt0 mt0Var = (mt0) p1Var.g;
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            gt0 gt0Var = (gt0) mt0Var.f.getValue();
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            qs0 qs0Var = mt0Var.p;
            long j = gt0Var.j;
            boolean z = mt0Var.d;
            q2 q2Var = new q2(i, gt0Var);
            gq0 gq0Var = qs0Var.c;
            if (gq0Var == null) {
                return o3.L;
            }
            ke keVar = qs0Var.b;
            ri1 ri1Var = (ri1) gq0Var.d;
            boolean z2 = ri1Var instanceof u8;
            qi1 qi1Var = new qi1(gq0Var, i, keVar, q2Var);
            qi1Var.i = new du(j);
            if (!z2) {
                ri1Var.a(qi1Var);
            } else if (z) {
                u8 u8Var = (u8) ri1Var;
                u8Var.g.add(new hj1(1, qi1Var));
                if (!u8Var.h) {
                    u8Var.h = true;
                    u8Var.f.post(u8Var);
                }
            } else {
                u8 u8Var2 = (u8) ri1Var;
                u8Var2.g.add(new hj1(0, qi1Var));
                if (!u8Var2.h) {
                    u8Var2.h = true;
                    u8Var2.f.post(u8Var2);
                }
            }
            yi.S("compose:lazy:schedule_prefetch:index", i);
            return qi1Var;
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }

    public void B(float f, float f2) {
        ((ke) this.g).h().g(f, f2);
    }

    @Override // defpackage.gi1
    public long a(bm0 bm0Var, long j, mq0 mq0Var, long j2) {
        long j3 = ((xl0) ((zc0) this.g).a()).a;
        int iF = tm0.f(bm0Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), mq0Var == mq0.f);
        return (((long) tm0.f(bm0Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iF) << 32);
    }

    @Override // defpackage.zz0
    public void b(mz0 mz0Var, boolean z) {
        if (mz0Var instanceof f12) {
            ((f12) mz0Var).z.k().c(false);
        }
        zz0 zz0Var = ((k2) this.g).j;
        if (zz0Var != null) {
            zz0Var.b(mz0Var, z);
        }
    }

    @Override // defpackage.s71
    public void c(Object obj) {
        pu0 pu0Var = (pu0) obj;
        q00 q00Var = (q00) this.g;
        if (pu0Var == null || !q00Var.g0) {
            return;
        }
        dk.g(q00Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    public void d(dr0 dr0Var) {
        if (!dr0Var.H()) {
            kk0.b("DepthSortedSet.add called on an unattached node");
        }
        ((yy1) this.g).add(dr0Var);
    }

    @Override // defpackage.oz0
    public void e(mz0 mz0Var, MenuItem menuItem) {
        ((qm) this.g).k.removeCallbacksAndMessages(mz0Var);
    }

    public void f(String str, String str2) {
        str.getClass();
        str2.getClass();
        np0.j(str);
        np0.k(str2, str);
        j(str, str2);
    }

    @Override // defpackage.jv
    public Object g(Object obj) {
        return Optional.ofNullable(((jv) this.g).g((on1) obj));
    }

    @Override // defpackage.oz0
    public void i(mz0 mz0Var, pz0 pz0Var) {
        qm qmVar = (qm) this.g;
        Handler handler = qmVar.k;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = qmVar.m;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mz0Var == ((pm) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new om(this, i2 < arrayList.size() ? (pm) arrayList.get(i2) : null, pz0Var, mz0Var), mz0Var, SystemClock.uptimeMillis() + 200);
    }

    public void j(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = (ArrayList) this.g;
        arrayList.add(str);
        arrayList.add(p02.W(str2).toString());
    }

    public void k(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() <= 0) {
            dk.i("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                dk.e(cd2.g("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                return;
            }
        }
        j(str, str2);
    }

    @Override // defpackage.zz0
    public boolean l(mz0 mz0Var) {
        k2 k2Var = (k2) this.g;
        if (mz0Var == k2Var.h) {
            return false;
        }
        pz0 pz0Var = ((f12) mz0Var).A;
        zz0 zz0Var = k2Var.j;
        if (zz0Var != null) {
            return zz0Var.l(mz0Var);
        }
        return false;
    }

    public gg0 m() {
        return new gg0((String[]) ((ArrayList) this.g).toArray(new String[0]));
    }

    public void n(String str) {
        nf2 nf2Var = (nf2) ((u22) ((ke) this.g).i).getValue();
        mf2 mf2Var = (mf2) nf2Var.b.g(str);
        if (mf2Var == null) {
            return;
        }
        mf2Var.c = true;
        mf2 mf2Var2 = (mf2) nf2Var.b.l(str);
        if (mf2Var2 != null) {
            mf2Var2.b.a();
        }
    }

    public n1 o(int i) {
        return null;
    }

    public void p() {
        ((ns) this.g).getClass();
    }

    public n1 q(int i) {
        return null;
    }

    public wz1 r() {
        d50 d50VarA = d50.a();
        if (d50VarA.c() == 1) {
            return new xi0(true);
        }
        jd1 jd1VarM = u71.m(Boolean.FALSE);
        my myVar = new my(jd1VarM, this);
        d50VarA.a.writeLock().lock();
        try {
            if (d50VarA.c == 1 || d50VarA.c == 2) {
                d50VarA.d.post(new b50(Arrays.asList(myVar), d50VarA.c, null));
            } else {
                d50VarA.b.add(myVar);
            }
            return jd1VarM;
        } finally {
            d50VarA.a.writeLock().unlock();
        }
    }

    public void s(float f, float f2, float f3, float f4) {
        ke keVar = (ke) this.g;
        fm fmVarH = keVar.h();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (keVar.q() >> 32)) - (f3 + f);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (keVar.q() & 4294967295L)) - (f4 + f2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            jk0.a("Width and height must be greater than or equal to zero");
        }
        keVar.D(jFloatToRawIntBits);
        fmVarH.g(f, f2);
    }

    public void t() {
        ((qb0) this.g).I.Q();
    }

    public String toString() {
        switch (this.f) {
            case 11:
                return ((yy1) this.g).toString();
            case 24:
                return "NavControllerViewModel(provider=" + ((ke) this.g) + ")";
            default:
                return super.toString();
        }
    }

    public void u(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            ((AutofillManager) this.g).notifyViewVisibilityChanged(view, i, z);
        }
    }

    public boolean v(int i, int i2, Bundle bundle) {
        return false;
    }

    public boolean w(dr0 dr0Var) {
        if (!dr0Var.H()) {
            kk0.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((yy1) this.g).remove(dr0Var);
    }

    public void x(String str) {
        ArrayList arrayList = (ArrayList) this.g;
        int i = 0;
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void y(float f, long j) {
        fm fmVarH = ((ke) this.g).h();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        fmVarH.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        fmVarH.c(f);
        fmVarH.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void z(float f, float f2, long j) {
        fm fmVarH = ((ke) this.g).h();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        fmVarH.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        fmVarH.b(f, f2);
        fmVarH.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public /* synthetic */ p1(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[PHI: r12
  0x0028: PHI (r12v7 int) = (r12v6 int), (r12v8 int) binds: [B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public p1(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int i2 = 3;
        this.f = (byte) 3;
        int length = fArr.length - 1;
        oe[][] oeVarArr = new oe[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            if (i6 == 0) {
                i = i2;
            } else if (i6 == 1) {
                i3 = 1;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 != i2) {
                        int i7 = 4;
                        if (i6 != 4) {
                            i7 = 5;
                            if (i6 != 5) {
                                i = i4;
                            } else {
                                i = i7;
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        if (i3 != 1) {
                            i3 = 1;
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            oe[] oeVarArr2 = new oe[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                oeVarArr2[i11] = new oe(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            oeVarArr[i5] = oeVarArr2;
            i5 = i8;
            i4 = i;
            i2 = 3;
        }
        this.g = oeVarArr;
    }

    public /* synthetic */ p1(byte b, boolean z) {
        this.f = b;
    }

    public p1(int i) {
        this.f = (byte) 26;
        this.g = vy0.a(new int[i]);
    }

    public void h(int i, n1 n1Var, String str, Bundle bundle) {
    }
}
