package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g8 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g8(Object obj, byte b) {
        super(0);
        this.g = b;
        this.h = obj;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0192  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195  */
    /* JADX WARN: Code duplicated, block: B:108:0x0199  */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:129:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007a A[LOOP:0: B:13:0x0045->B:23:0x007a, LOOP_END] */
    @Override // defpackage.zc0
    public final Object a() {
        int i;
        di2 di2Var;
        ss ssVar;
        byte b = this.g;
        Context context = null;
        lq0Var = null;
        lq0 lq0Var = null;
        context = null;
        boolean z = false;
        nc2 nc2Var = nc2.a;
        Object obj = this.h;
        switch (b) {
            case 0:
                p5.n(((i8) obj).h, null);
                return nc2Var;
            case 1:
                return nc2Var;
            case 2:
                r92 r92Var = (r92) obj;
                Object objF = r92Var.a.f();
                y50 y50Var = y50.h;
                if (objF == y50Var && r92Var.d.getValue() == y50Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                boolean zA = fm0.a(0L, 0L);
                View view = ((ds) obj).a;
                if (!zA) {
                    return new e00(0L, qk.b(view.getContext()).x(wa2.G(0L)));
                }
                Context context2 = view.getContext();
                Context baseContext = context2;
                while (baseContext instanceof ContextWrapper) {
                    if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                        context = baseContext;
                    } else {
                        ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                        if (contextWrapper.getBaseContext() != null) {
                            baseContext = contextWrapper.getBaseContext();
                        }
                    }
                    if (context != null) {
                        Configuration configuration = context2.getResources().getConfiguration();
                        c00 c00VarB = qk.b(context2);
                        long jA = tm0.a(configuration.screenWidthDp, configuration.screenHeightDp);
                        long jY = c00VarB.Y(jA);
                        return new e00((((long) ((int) Float.intBitsToFloat((int) (jY >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jY & 4294967295L)))) & 4294967295L), jA);
                    }
                    bi2.a.getClass();
                    ci2 ci2Var = ai2.b;
                    ci2Var.getClass();
                    ContextWrapper contextWrapper2 = (ContextWrapper) context;
                    i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        di2Var = a00.g;
                    } else if (i >= 30) {
                        di2Var = fj.g;
                    } else {
                        di2Var = v01.D;
                    }
                    zh2 zh2VarD = di2Var.d(contextWrapper2, ci2Var.b);
                    long jHeight = (((long) zh2VarD.a().height()) & 4294967295L) | (((long) zh2VarD.a().width()) << 32);
                    return new e00(jHeight, qk.b(context).x(wa2.G(jHeight)));
                }
                if (context != null) {
                    Configuration configuration2 = context2.getResources().getConfiguration();
                    c00 c00VarB2 = qk.b(context2);
                    long jA2 = tm0.a(configuration2.screenWidthDp, configuration2.screenHeightDp);
                    long jY2 = c00VarB2.Y(jA2);
                    return new e00((((long) ((int) Float.intBitsToFloat((int) (jY2 >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jY2 & 4294967295L)))) & 4294967295L), jA2);
                }
                bi2.a.getClass();
                ci2 ci2Var2 = ai2.b;
                ci2Var2.getClass();
                ContextWrapper contextWrapper3 = (ContextWrapper) context;
                i = Build.VERSION.SDK_INT;
                if (i >= 34) {
                    di2Var = a00.g;
                } else if (i >= 30) {
                    di2Var = fj.g;
                } else {
                    di2Var = v01.D;
                }
                zh2 zh2VarD2 = di2Var.d(contextWrapper3, ci2Var2.b);
                long jHeight2 = (((long) zh2VarD2.a().height()) & 4294967295L) | (((long) zh2VarD2.a().width()) << 32);
                return new e00(jHeight2, qk.b(context).x(wa2.G(jHeight2)));
            case 4:
                ((t90) obj).G0();
                return nc2Var;
            case 5:
                return (List) obj;
            case 6:
                try {
                    return (List) ((zc0) obj).a();
                } catch (SSLPeerUnverifiedException unused) {
                    return t50.f;
                }
            case 7:
                Object systemService = ((View) ((ke) obj).g).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case EstadoUi.Error.$stable /* 8 */:
                hr0 hr0Var = ((dr0) obj).K;
                hr0Var.p.E = true;
                ux0 ux0Var = hr0Var.q;
                if (ux0Var != null) {
                    ux0Var.y = true;
                }
                return nc2Var;
            case 9:
                jr0 jr0Var = (jr0) obj;
                if (!((Boolean) jr0Var.g.getValue()).booleanValue() && (ssVar = jr0Var.c) != null) {
                    ssVar.l();
                }
                return nc2Var;
            case 10:
                ey0 ey0Var = (ey0) ((uu0) obj).a.g;
                if (!ey0Var.g) {
                    if (ey0Var.h) {
                        mi1.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ey0Var.a();
                    ey0Var.h = true;
                }
                return nc2Var;
            case 11:
                return (rw) ((a4) obj).i;
            case 12:
                return ((e61) obj).E0();
            case 13:
                di1 di1Var = (di1) obj;
                lq0 parentLayoutCoordinates = di1Var.getParentLayoutCoordinates();
                if (parentLayoutCoordinates != null && parentLayoutCoordinates.B()) {
                    lq0Var = parentLayoutCoordinates;
                }
                if (lq0Var != null && di1Var.m9getPopupContentSizebOM6tXw() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                tl1 tl1Var = (tl1) obj;
                tl1Var.h = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    tl1Var.a();
                    return nc2Var;
                } finally {
                    Trace.endSection();
                }
            case ab1.f /* 15 */:
                rr0 rr0VarA = ((j12) obj).a();
                dr0 dr0Var = rr0VarA.f;
                if (rr0VarA.s != ((f31) ((o21) dr0Var.o()).g).h) {
                    x21 x21Var = rr0VarA.k;
                    Object[] objArr = x21Var.c;
                    long[] jArr = x21Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        ((jr0) objArr[(i2 << 3) + i4]).d = true;
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                    if (dr0Var.m != null) {
                        if (!dr0Var.K.e) {
                            dr0.T(dr0Var, false, 7);
                        }
                    } else if (!dr0Var.q()) {
                        dr0.V(dr0Var, false, 7);
                    }
                }
                return nc2Var;
            case 16:
                return new BaseInputConnection(((p62) obj).a, false);
            default:
                ((td2) obj).h.setValue(nc2Var);
                return nc2Var;
        }
    }
}
