package defpackage;

import android.R;
import android.graphics.Region;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class gh1 implements pj1, r80, lp1, yd2 {
    public final /* synthetic */ byte f;
    public Object g;

    public gh1(long[] jArr) {
        h21 h21Var;
        this.f = (byte) 8;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            h21Var = new h21(jArrCopyOf.length);
            int i = h21Var.b;
            if (i < 0) {
                dk.q("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                int length = jArrCopyOf.length + i;
                long[] jArrCopyOf2 = h21Var.a;
                if (jArrCopyOf2.length < length) {
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(length, (jArrCopyOf2.length * 3) / 2));
                    h21Var.a = jArrCopyOf2;
                }
                int i2 = h21Var.b;
                if (i != i2) {
                    kf.b0(jArrCopyOf2, jArrCopyOf2, jArrCopyOf.length + i, i, i2);
                }
                kf.b0(jArrCopyOf, jArrCopyOf2, i, 0, jArrCopyOf.length);
                h21Var.b += jArrCopyOf.length;
            }
        } else {
            h21Var = new h21(16);
        }
        this.g = h21Var;
    }

    @Override // defpackage.yd2, defpackage.vd2
    public boolean a() {
        return false;
    }

    @Override // defpackage.vd2
    public long b(sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.g).b(sbVar, sbVar2, sbVar3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.r80
    public Object c(s80 s80Var, gv gvVar) throws Throwable {
        y yVar;
        np1 np1Var;
        if (gvVar instanceof y) {
            yVar = (y) gvVar;
            int i = yVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                yVar.l = i - Integer.MIN_VALUE;
            } else {
                yVar = new y(this, gvVar);
            }
        } else {
            yVar = new y(this, gvVar);
        }
        Object obj = yVar.j;
        int i2 = yVar.l;
        nc2 nc2Var = nc2.a;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            np1Var = yVar.i;
            try {
                oa1.s(obj);
                np1Var.t();
                return nc2Var;
            } catch (Throwable th) {
                th = th;
                np1Var.t();
                throw th;
            }
        }
        oa1.s(obj);
        iw iwVar = yVar.g;
        iwVar.getClass();
        np1 np1Var2 = new np1(s80Var, iwVar);
        try {
            yVar.i = np1Var2;
            yVar.l = 1;
            try {
                Object objG = ((od0) this.g).g(np1Var2, yVar);
                sw swVar = sw.f;
                if (objG != swVar) {
                    objG = nc2Var;
                }
                if (objG == swVar) {
                    return swVar;
                }
                np1Var = np1Var2;
                np1Var.t();
                return nc2Var;
            } catch (Throwable th2) {
                th = th2;
                np1Var = np1Var2;
                np1Var.t();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.lp1
    public kp1 d(String str) {
        str.getClass();
        z12 z12Var = (z12) this.g;
        String databaseName = z12Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                dk.e(hz1.m("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !p02.T(databaseName).equals(p02.T(str))) {
            dk.u("This driver is configured to open a database named '", z12Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new y12(z12Var.O());
    }

    @Override // defpackage.pj1
    public void e() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.pj1
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case EstadoUi.Error.$stable /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.g).setResultCode(i);
    }

    public long g(long j) {
        hz hzVar = (hz) this.g;
        if (ce2.b(j) <= 0.0f || ce2.c(j) <= 0.0f) {
            kk0.b("maximumVelocity should be a positive value. You specified=" + ((Object) ce2.f(j)));
        }
        return za1.d(hzVar.a.b(ce2.b(j)), hzVar.b.b(ce2.c(j)));
    }

    public i80 h(int i) {
        switch (this.f) {
            case 18:
                return ((o80[]) this.g)[i];
            case 19:
                return (o80) this.g;
            default:
                return (i80) this.g;
        }
    }

    public void i() {
        View view = (View) this.g;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public sk0 j(c81 c81Var, b5 b5Var) {
        long j;
        boolean z;
        long jF;
        kx0 kx0Var = (kx0) this.g;
        ArrayList arrayList = (ArrayList) c81Var.g;
        kx0 kx0Var2 = new kx0(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            hh1 hh1Var = (hh1) arrayList.get(i);
            long j2 = hh1Var.a;
            fh1 fh1Var = (fh1) kx0Var.c(j2);
            if (fh1Var == null) {
                j = hh1Var.b;
                jF = hh1Var.d;
                z = false;
            } else {
                long j3 = fh1Var.a;
                j = j3;
                z = fh1Var.c;
                jF = b5Var.F(fh1Var.b);
            }
            long j4 = hh1Var.a;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            kx0Var2.f(j4, new eh1(j4, hh1Var.b, hh1Var.d, hh1Var.e, hh1Var.f, j, jF, z, hh1Var.g, hh1Var.i, hh1Var.j, hh1Var.k, hh1Var.l, hh1Var.m));
            boolean z2 = hh1Var.e;
            if (z2) {
                kx0Var.f(j2, new fh1(hh1Var.b, hh1Var.c, z2));
            } else {
                kx0Var.g(j2);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new sk0(kx0Var2, c81Var, (byte) 21);
    }

    @Override // defpackage.vd2
    public sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.g).l(j, sbVar, sbVar2, sbVar3);
    }

    @Override // defpackage.lp1
    public boolean m() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[LOOP:0: B:22:0x0051->B:34:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[EDGE_INSN: B:53:0x0099->B:35:0x0099 BREAK  A[LOOP:0: B:22:0x0051->B:34:0x0096], SYNTHETIC] */
    public Object n(um umVar, zc0 zc0Var) {
        ex1 ex1Var;
        lv1 lv1Var;
        if (((wr) this.g) == null) {
            li1.b("Called runAndWatch on a manager that has been disposed of");
        }
        wr wrVar = (wr) this.g;
        if ((wrVar instanceof ex1) && (lv1Var = (ex1Var = (ex1) wrVar).f) != null && !lv1Var.equals(umVar)) {
            u11 u11Var = new u11();
            lv1 lv1Var2 = ex1Var.f;
            if (lv1Var2 == null) {
                li1.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            y21 y21Var = ex1Var.d;
            ArrayList arrayList = u11Var.c;
            if (y21Var != null) {
                Object[] objArr = y21Var.b;
                long[] jArr = y21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8;
                            int i3 = 8 - ((~(i - length)) >>> 31);
                            int i4 = 0;
                            while (i4 < i3) {
                                if ((j & 255) < 128) {
                                    arrayList.add(new r11(objArr[(i << 3) + i4], lv1Var2));
                                }
                                j >>= i2;
                                i4++;
                                i2 = i2;
                            }
                            if (i3 != i2) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                Object obj = ex1Var.b;
                obj.getClass();
                arrayList.add(new r11(obj, lv1Var2));
            }
            u11Var.d();
            ex1Var.e();
            this.g = u11Var;
        }
        wr wrVar2 = (wr) this.g;
        wrVar2.getClass();
        ux1 ux1VarU = dy1.h().u(wrVar2.h(umVar));
        wrVar2.c(umVar);
        try {
            ux1 ux1VarJ = ux1VarU.j();
            try {
                Object objA = zc0Var.a();
                ux1.q(ux1VarJ);
                ux1VarU.c();
                wrVar2.d();
                return objA;
            } catch (Throwable th) {
                ux1.q(ux1VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            ux1VarU.c();
            throw th2;
        }
    }

    @Override // defpackage.vd2
    public sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.g).p(j, sbVar, sbVar2, sbVar3);
    }

    @Override // defpackage.vd2
    public sb q(sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.g).q(sbVar, sbVar2, sbVar3);
    }

    public void r(bm0 bm0Var) {
        ((Region) this.g).set(bm0Var.a, bm0Var.b, bm0Var.c, bm0Var.d);
    }

    public void s() {
        View viewFindViewById;
        View view = (View) this.g;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new t(viewFindViewById, (byte) 11));
    }

    public /* synthetic */ gh1(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    public gh1(float f, float f2, sb sbVar) {
        gh1 gh1Var;
        this.f = (byte) 21;
        int[] iArr = wd2.a;
        if (sbVar != null) {
            gh1Var = new gh1(sbVar, f, f2);
        } else {
            gh1Var = new gh1(f, f2);
        }
        this.g = new a4(gh1Var);
    }

    public gh1(yz yzVar) {
        this.f = (byte) 11;
        this.g = new e80(jz1.a, yzVar);
    }

    public gh1(z12 z12Var) {
        this.f = (byte) 12;
        z12Var.getClass();
        this.g = z12Var;
    }

    public gh1(View view) {
        this.f = (byte) 10;
        if (Build.VERSION.SDK_INT >= 30) {
            wy1 wy1Var = new wy1(view, (byte) 9);
            wy1Var.h = view;
            this.g = wy1Var;
            return;
        }
        this.g = new gh1((Object) view, (byte) 9);
    }

    public /* synthetic */ gh1(byte b, boolean z) {
        this.f = b;
    }

    public gh1(byte b) {
        this.f = b;
        switch (b) {
            case 3:
                this.g = new LinkedHashSet();
                break;
            case 5:
                this.g = new Region();
                break;
            case 22:
                this.g = new hz();
                break;
            default:
                this.g = new kx0((Object) null);
                break;
        }
    }

    public gh1(bd2 bd2Var) {
        this.f = (byte) 14;
        this.g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), bd2Var);
    }

    public gh1(sb sbVar, float f, float f2) {
        this.f = (byte) 18;
        int iB = sbVar.b();
        o80[] o80VarArr = new o80[iB];
        for (int i = 0; i < iB; i++) {
            o80VarArr[i] = new o80(f, f2, sbVar.a(i));
        }
        this.g = o80VarArr;
    }

    public gh1(float f, float f2) {
        this.f = (byte) 19;
        this.g = new o80(f, f2, 0.01f);
    }
}
