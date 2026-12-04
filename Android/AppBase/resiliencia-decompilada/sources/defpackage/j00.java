package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import android.view.ViewConfiguration;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j00 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Serializable d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public j00(AssetManager assetManager, Executor executor, pj1 pj1Var, String str, File file) {
        ?? r1;
        this.a = false;
        this.b = executor;
        this.c = pj1Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 26:
                    r1 = qk.s;
                    break;
                case 27:
                    r1 = qk.r;
                    break;
                case 28:
                case 29:
                case 30:
                    r1 = qk.q;
                    break;
                default:
                    r1 = 0;
                    break;
            }
        } else {
            r1 = qk.p;
        }
        this.d = r1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object c(j00 j00Var, yl1 yl1Var, vl1 vl1Var, us1 us1Var, yl1 yl1Var2, long j, hv hvVar) throws Throwable {
        i11 i11Var;
        vl1 vl1Var2;
        us1 us1Var2;
        yl1 yl1Var3;
        boolean z;
        if (hvVar instanceof i11) {
            i11Var = (i11) hvVar;
            int i = i11Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                i11Var.o = i - Integer.MIN_VALUE;
            } else {
                i11Var = new i11(hvVar);
            }
        } else {
            i11Var = new i11(hvVar);
        }
        Object objV = i11Var.n;
        int i2 = i11Var.o;
        gv gvVar = null;
        if (i2 == 0) {
            oa1.s(objV);
            if (j < 0) {
                return Boolean.FALSE;
            }
            cy cyVar = new cy((Object) j00Var, gvVar, (byte) 4);
            i11Var.i = j00Var;
            i11Var.j = yl1Var;
            i11Var.k = vl1Var;
            i11Var.l = us1Var;
            i11Var.m = yl1Var2;
            i11Var.o = 1;
            objV = rc1.v(j, cyVar, i11Var);
            sw swVar = sw.f;
            if (objV == swVar) {
                return swVar;
            }
            vl1Var2 = vl1Var;
            us1Var2 = us1Var;
            yl1Var3 = yl1Var2;
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl1 yl1Var4 = i11Var.m;
            us1 us1Var3 = i11Var.l;
            vl1Var2 = i11Var.k;
            yl1 yl1Var5 = i11Var.j;
            j00 j00Var2 = i11Var.i;
            oa1.s(objV);
            yl1Var3 = yl1Var4;
            us1Var2 = us1Var3;
            yl1Var = yl1Var5;
            j00Var = j00Var2;
        }
        f11 f11Var = (f11) objV;
        if (f11Var != null) {
            boolean z2 = ((f11) yl1Var.f).c;
            long j2 = f11Var.a;
            yl1Var.f = new f11(j2, f11Var.b, z2);
            vl1Var2.f = us1Var2.i(us1Var2.e(j2));
            yl1Var3.f = tx.D(30, 0.0f);
            j00Var.h(f11Var);
            z = !to1.D(vl1Var2.f);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static f11 g(ik ikVar) {
        f11 f11Var = null;
        ov1 ov1VarM = ec1.m(new j11(new v8((Object) ikVar, (byte) 16), null));
        while (ov1VarM.hasNext()) {
            f11 f11VarA = (f11) ov1VarM.next();
            if (f11Var != null) {
                f11VarA = f11Var.a(f11VarA);
            }
            f11Var = f11VarA;
        }
        return f11Var;
    }

    public float a(ss1 ss1Var, float f) {
        us1 us1Var = (us1) this.b;
        long jH = us1Var.h(us1Var.d(f));
        us1 us1Var2 = ss1Var.a;
        return us1Var.g(us1Var.e(us1Var2.c(us1Var2.k, jH, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public Object b(us1 us1Var, f11 f11Var, float f, float f2, hv hvVar) {
        g11 g11Var;
        vl1 vl1Var;
        float f3;
        us1 us1Var2;
        if (hvVar instanceof g11) {
            g11Var = (g11) hvVar;
            int i = g11Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                g11Var.n = i - Integer.MIN_VALUE;
            } else {
                g11Var = new g11(this, hvVar);
            }
        } else {
            g11Var = new g11(this, hvVar);
        }
        g11 g11Var2 = g11Var;
        Object obj = g11Var2.l;
        int i2 = g11Var2.n;
        rw rwVar = null;
        Object obj2 = nc2.a;
        Object obj3 = sw.f;
        if (i2 == 0) {
            oa1.s(obj);
            yl1 yl1Var = new yl1();
            yl1Var.f = f11Var;
            h(f11Var);
            f11 f11VarG = g((ik) this.f);
            if (f11VarG != null) {
                h(f11VarG);
                yl1Var.f = ((f11) yl1Var.f).a(f11VarG);
            }
            vl1 vl1Var2 = new vl1();
            float fG = us1Var.g(us1Var.e(((f11) yl1Var.f).a));
            vl1Var2.f = fG;
            if (!to1.D(fG)) {
                yl1 yl1Var2 = new yl1();
                yl1Var2.f = tx.D(30, 0.0f);
                h11 h11Var = new h11(vl1Var2, yl1Var2, yl1Var, f, this, f2, us1Var, null);
                g11Var2.i = us1Var;
                g11Var2.j = vl1Var2;
                g11Var2.k = f2;
                g11Var2.n = 1;
                if (i(us1Var, h11Var, g11Var2) != obj3) {
                    vl1Var = vl1Var2;
                    f3 = f2;
                    us1Var2 = us1Var;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oa1.s(obj);
                return obj2;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = g11Var2.k;
        vl1Var = g11Var2.j;
        us1Var2 = g11Var2.i;
        oa1.s(obj);
        sk0 sk0Var = (sk0) this.h;
        long jD = za1.d(((ee2) sk0Var.g).b(Float.MAX_VALUE), ((ee2) sk0Var.h).b(Float.MAX_VALUE));
        if (jD == 0) {
            float fD = us1Var2.d(Math.signum(vl1Var.f)) * Math.min(Math.abs(vl1Var.f) / 100.0f, f3) * 1000.0f;
            if (fD == 0.0f) {
                jD = 0;
            } else {
                jD = us1Var2.d == ua1.g ? za1.d(fD, 0.0f) : za1.d(0.0f, fD);
            }
        }
        long j = jD;
        tq tqVar = (tq) this.d;
        gv gvVar = null;
        g11Var2.i = null;
        g11Var2.j = null;
        g11Var2.n = 2;
        ms1 ms1Var = (ms1) tqVar.f;
        rw rwVar2 = (rw) ((zc0) ms1Var.P.h).a();
        if (rwVar2 != null) {
            rwVar = rwVar2;
        } else {
            dk.t("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        wi2.v(rwVar, null, new ks1(ms1Var, j, gvVar, (byte) 1), 3);
        return obj2 == obj3 ? obj3 : obj2;
    }

    public boolean d(xg1 xg1Var) {
        long j;
        p1 p1Var = (p1) this.c;
        yz yzVar = (yz) this.e;
        ViewConfiguration viewConfiguration = (ViewConfiguration) p1Var.g;
        int i = Build.VERSION.SDK_INT;
        float f = -(i > 26 ? viewConfiguration.getScaledVerticalScrollFactor() : yzVar.y(64.0f));
        float f2 = -(i > 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : yzVar.y(64.0f));
        List list = xg1Var.a;
        x71 x71Var = new x71(0L);
        int size = list.size();
        boolean zC = false;
        int i2 = 0;
        while (true) {
            j = x71Var.a;
            if (i2 >= size) {
                break;
            }
            x71Var = new x71(x71.e(j, ((eh1) list.get(i2)).j));
            i2++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        us1 us1Var = (us1) this.b;
        float fI = us1Var.i(us1Var.e(jFloatToRawIntBits));
        if (fI != 0.0f) {
            ns1 ns1Var = us1Var.a;
            zC = fI > 0.0f ? ns1Var.c() : ns1Var.a();
        }
        return zC ? !(((ik) this.f).c(new f11(jFloatToRawIntBits, ((eh1) oo.g0(xg1Var.a)).b, false)) instanceof an) : this.a;
    }

    public FileInputStream e(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((pj1) this.c).e();
            return null;
        }
    }

    public void f(final int i, final Serializable serializable) {
        ((Executor) this.b).execute(new Runnable() { // from class: i00
            @Override // java.lang.Runnable
            public final void run() {
                ((pj1) this.f.c).f(i, serializable);
            }
        });
    }

    public void h(f11 f11Var) {
        sk0 sk0Var = (sk0) this.h;
        long j = f11Var.b;
        long j2 = f11Var.a;
        ((ee2) sk0Var.g).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((ee2) sk0Var.h).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(us1 us1Var, h11 h11Var, hv hvVar) throws Throwable {
        k11 k11Var;
        if (hvVar instanceof k11) {
            k11Var = (k11) hvVar;
            int i = k11Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                k11Var.k = i - Integer.MIN_VALUE;
            } else {
                k11Var = new k11(this, hvVar);
            }
        } else {
            k11Var = new k11(this, hvVar);
        }
        Object obj = k11Var.i;
        int i2 = k11Var.k;
        gv gvVar = null;
        if (i2 == 0) {
            oa1.s(obj);
            this.a = true;
            i iVar = new i(us1Var, h11Var, gvVar, (byte) 16);
            k11Var.k = 1;
            iw iwVar = k11Var.g;
            iwVar.getClass();
            r12 r12Var = new r12(k11Var, iwVar);
            Object objN = t61.n(r12Var, r12Var, iVar);
            sw swVar = sw.f;
            if (objN == swVar) {
                return swVar;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        this.a = false;
        return nc2.a;
    }

    public j00(us1 us1Var, p1 p1Var, tq tqVar, yz yzVar) {
        this.b = us1Var;
        this.c = p1Var;
        this.d = tqVar;
        this.e = yzVar;
        this.f = p5.a(Integer.MAX_VALUE, 6, null);
        this.h = new sk0((byte) 27);
    }
}
