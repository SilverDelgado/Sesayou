package defpackage;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class sw0 implements q61, z71, hw, hg1, pj1, xw, rr1 {
    public final /* synthetic */ byte f;

    public /* synthetic */ sw0(byte b) {
        this.f = b;
    }

    public static ArrayList i(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((zj1) obj) != zj1.g) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(po.X(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((zj1) obj2).f);
        }
        return arrayList2;
    }

    public static byte[] j(List list) {
        ek ekVar = new ek();
        ArrayList arrayListI = i(list);
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            String str = (String) obj;
            ekVar.W(str.length());
            ekVar.c0(str);
        }
        return ekVar.C(ekVar.g);
    }

    public static w31 k(g50 g50Var, k41 k41Var, Bundle bundle, iu0 iu0Var, p1 p1Var) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        k41Var.getClass();
        iu0Var.getClass();
        return new w31(g50Var, k41Var, bundle, iu0Var, p1Var, string, null);
    }

    public static Typeface l(String str, ya0 ya0Var, int i) {
        if (i == 0 && sm.d(ya0Var, ya0.h) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), ya0Var.f, i == 1);
    }

    public static Typeface m(String str, ya0 ya0Var, int i) {
        if (i == 0 && sm.d(ya0Var, ya0.h) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iY = tm0.y(ya0Var, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iY) : Typeface.create(str, iY);
    }

    public static boolean t() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    @Override // defpackage.q61
    public boolean a(o01 o01Var) {
        return false;
    }

    @Override // defpackage.q61
    public int b() {
        return 8;
    }

    @Override // defpackage.q61
    public boolean c(o01 o01Var) {
        return p5.I(ab1.a(to1.Q(o01Var), false));
    }

    @Override // defpackage.q61
    public void d(dr0 dr0Var, long j, og0 og0Var, int i, boolean z) {
        o61 o61Var = dr0Var.J;
        s61 s61Var = (s61) o61Var.e;
        yn1 yn1Var = s61.R;
        ((s61) o61Var.e).W0(s61.V, s61Var.O0(j), og0Var, 1, z);
    }

    @Override // defpackage.pj1
    public void e() {
        switch (this.f) {
            case 12:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.pj1
    public void f(int i, Object obj) {
        String str;
        switch (this.f) {
            case 12:
                break;
            default:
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
                break;
        }
    }

    @Override // defpackage.q61
    public boolean g(og0 og0Var, dr0 dr0Var) {
        return false;
    }

    @Override // defpackage.q61
    public boolean h(dr0 dr0Var) {
        pu1 pu1VarW = dr0Var.w();
        boolean z = false;
        if (pu1VarW != null && pu1VarW.i) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public Typeface o(pe0 pe0Var, ya0 ya0Var, int i) {
        String str;
        switch (this.f) {
            case 9:
                pe0Var.getClass();
                return l("sans-serif", ya0Var, i);
            default:
                pe0Var.getClass();
                int i2 = ya0Var.f / 100;
                if (i2 >= 0 && i2 < 2) {
                    str = "sans-serif-thin";
                } else if (2 <= i2 && i2 < 4) {
                    str = "sans-serif-light";
                } else if (i2 == 4) {
                    str = "sans-serif";
                } else if (i2 == 5) {
                    str = "sans-serif-medium";
                } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                    str = "sans-serif-black";
                } else {
                    str = "sans-serif";
                }
                Typeface typeface = null;
                if (str.length() != 0) {
                    Typeface typefaceM = m(str, ya0Var, i);
                    if (!sm.d(typefaceM, Typeface.create(Typeface.DEFAULT, tm0.y(ya0Var, i))) && !sm.d(typefaceM, m(null, ya0Var, i))) {
                        typeface = typefaceM;
                    }
                }
                return typeface == null ? m("sans-serif", ya0Var, i) : typeface;
        }
    }

    public String p(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public void q(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public Object s(Object obj, Method method, Object[] objArr) {
        throw new AssertionError();
    }

    public String toString() {
        switch (this.f) {
            case 18:
                int iHashCode = hashCode();
                yi.i(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return "CreationExtras.Key@" + string + "<" + bm1.a(nq1.class).c() + ">";
            case 19:
                int iHashCode2 = hashCode();
                yi.i(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return "CreationExtras.Key@" + string2 + "<" + bm1.a(lf2.class).c() + ">";
            case 20:
                int iHashCode3 = hashCode();
                yi.i(16);
                String string3 = Integer.toString(iHashCode3, 16);
                string3.getClass();
                return "CreationExtras.Key@" + string3 + "<" + bm1.a(Bundle.class).c() + ">";
            case 21:
            case 22:
            case 23:
            case 26:
            default:
                return super.toString();
            case 24:
                return "SharingStarted.Eagerly";
            case 25:
                return "SharingStarted.Lazily";
            case 27:
                return "ReusedSlotId";
        }
    }

    public boolean u(Method method) {
        return false;
    }

    private final void v() {
    }

    @Override // defpackage.z71
    public int n(int i) {
        return i;
    }

    @Override // defpackage.z71
    public int r(int i) {
        return i;
    }

    private final void w(int i, Object obj) {
    }

    public void x(di1 di1Var, int i, int i2) {
    }

    @Override // defpackage.rr1
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.rr1
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
