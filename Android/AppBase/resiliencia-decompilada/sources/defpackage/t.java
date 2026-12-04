package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0261  */
    /* JADX WARN: Code duplicated, block: B:162:0x0272 A[Catch: all -> 0x02a1, LOOP:1: B:147:0x0212->B:162:0x0272, LOOP_END, TryCatch #0 {all -> 0x02a1, blocks: (B:144:0x0204, B:147:0x0212, B:149:0x0222, B:151:0x022e, B:153:0x0237, B:155:0x0246, B:157:0x0263, B:162:0x0272, B:163:0x0276, B:165:0x0288, B:169:0x029d, B:170:0x02a0, B:164:0x027b), top: B:229:0x0204, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r4;
        View viewFindFocus;
        byte b = this.f;
        Boolean bool = null;
        byte b2 = 2;
        Application application = 1;
        application = 1;
        int i = 0;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                ((v) obj2).c();
                return;
            case 1:
                Activity activity = (Activity) obj2;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = u2.g;
                Method method = u2.f;
                t2 t2Var = Build.VERSION.SDK_INT;
                if (t2Var >= 28) {
                    activity.recreate();
                    return;
                }
                if (((t2Var != 26 && t2Var != 27) || method != null) && (u2.e != null || u2.d != null)) {
                    try {
                        Object obj3 = u2.c.get(activity);
                        if (obj3 != null && (obj = u2.b.get(activity)) != null) {
                            application = activity.getApplication();
                            t2Var = new t2(activity);
                            application.registerActivityLifecycleCallbacks(t2Var);
                            handler.post(new i2(t2Var, obj3, 1 == true ? (byte) 1 : (byte) 0, false));
                            if (t2Var != 26 && t2Var != 27) {
                                application = 0;
                            }
                            try {
                                if (application != 0) {
                                    try {
                                        Boolean bool2 = Boolean.FALSE;
                                        method.invoke(obj, obj3, null, null, 0, bool2, null, null, bool2, bool2);
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = application;
                                        r5 = t2Var;
                                        handler.post(new i2(r4, r5, b2, false));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new i2(application, t2Var, b2, false));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = application;
                                r5 = t2Var;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 2:
                h5 h5Var = (h5) obj2;
                Trace.beginSection("measureAndLayout");
                try {
                    h5Var.i.u(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        h5Var.i();
                        Trace.endSection();
                        h5Var.N = false;
                        return;
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            case 3:
                x5 x5Var = (x5) obj2;
                boolean zF = x5Var.f();
                b5 b5Var = x5Var.f;
                if (zF) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        b5Var.u(true);
                        d21 d21Var = x5Var.o;
                        int[] iArr = d21Var.b;
                        long[] jArr = d21Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    int i4 = i;
                                    while (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr[(i2 << 3) + i4];
                                            if (!x5Var.e().a(i5)) {
                                                x5Var.i.add(new iu(i5, x5Var.n, ju.g, null));
                                                x5Var.l.c(nc2.a);
                                            }
                                        }
                                        j >>= 8;
                                        i4++;
                                        length = length;
                                    }
                                    int i6 = length;
                                    if (i3 == 8) {
                                        length = i6;
                                        if (i2 != length) {
                                            i2++;
                                            i = 0;
                                        }
                                    }
                                } else if (i2 != length) {
                                    i2++;
                                    i = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            x5Var.h(b5Var.getSemanticsOwner().a(), x5Var.p);
                            Trace.endSection();
                            x5Var.c(x5Var.e());
                            x5Var.m();
                            x5Var.q = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th5) {
                        Trace.endSection();
                        throw th5;
                    }
                }
                return;
            case 4:
                ActionMode actionMode = ((q9) obj2).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 5:
                iq iqVar = (iq) obj2;
                Runnable runnable = iqVar.g;
                if (runnable != null) {
                    runnable.run();
                    iqVar.g = null;
                    return;
                }
                return;
            case 6:
                pq.f((pq) obj2);
                return;
            case 7:
                ja0 ja0Var = (ja0) obj2;
                synchronized (ja0Var.c) {
                    try {
                        if (ja0Var.g == null) {
                            return;
                        }
                        try {
                            ab0 ab0VarC = ja0Var.c();
                            int i7 = ab0VarC.f;
                            if (i7 == 2) {
                                synchronized (ja0Var.c) {
                                }
                            }
                            if (i7 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i7 + ")");
                            }
                            try {
                                int i8 = a92.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = ja0Var.a;
                                ab0[] ab0VarArr = {ab0VarC};
                                ib1 ib1Var = za2.a;
                                na1.d("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface typefaceF = za2.a.f(context, ab0VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferO = ec1.o(ja0Var.a, ab0VarC.a);
                                    if (mappedByteBufferO == null || typefaceF == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        a4 a4Var = new a4(typefaceF, tx.l0(mappedByteBufferO));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (ja0Var.c) {
                                            try {
                                                tm0 tm0Var = ja0Var.g;
                                                if (tm0Var != null) {
                                                    tm0Var.K(a4Var);
                                                }
                                            } catch (Throwable th6) {
                                                throw th6;
                                            }
                                            break;
                                        }
                                        ja0Var.b();
                                        return;
                                    } catch (Throwable th7) {
                                        int i9 = a92.a;
                                        Trace.endSection();
                                        throw th7;
                                    }
                                } catch (Throwable th8) {
                                    Trace.endSection();
                                    throw th8;
                                }
                            } catch (Throwable th9) {
                                int i10 = a92.a;
                                Trace.endSection();
                                throw th9;
                            }
                            break;
                        } catch (Throwable th10) {
                            synchronized (ja0Var.c) {
                                try {
                                    tm0 tm0Var2 = ja0Var.g;
                                    if (tm0Var2 != null) {
                                        tm0Var2.J(th10);
                                    }
                                    ja0Var.b();
                                    return;
                                } catch (Throwable th11) {
                                    throw th11;
                                }
                            }
                        }
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case EstadoUi.Error.$stable /* 8 */:
                Iterator it = ((dc0) obj2).n.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    h81.m();
                    return;
                }
                return;
            case 9:
                jj1 jj1Var = (jj1) obj2;
                su0 su0Var = jj1Var.k;
                if (jj1Var.g == 0) {
                    jj1Var.h = true;
                    su0Var.d(hu0.ON_PAUSE);
                }
                if (jj1Var.f == 0 && jj1Var.h) {
                    su0Var.d(hu0.ON_STOP);
                    jj1Var.i = true;
                    return;
                }
                return;
            case 10:
                ko1.setRippleState$lambda$1((ko1) obj2);
                return;
            case 11:
                View view = (View) obj2;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            default:
                p62 p62Var = (p62) obj2;
                ke keVar = p62Var.b;
                p62Var.n = null;
                f31 f31Var = p62Var.m;
                View view2 = p62Var.a;
                if (!view2.isFocused() && (viewFindFocus = view2.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                    f31Var.g();
                    return;
                }
                Object[] objArr = f31Var.f;
                int i11 = f31Var.h;
                Boolean boolValueOf = null;
                for (int i12 = 0; i12 < i11; i12++) {
                    o62 o62Var = (o62) objArr[i12];
                    int iOrdinal = o62Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            bool = Boolean.FALSE;
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            dk.n();
                            return;
                        } else if (!sm.d(bool, Boolean.FALSE)) {
                            boolValueOf = Boolean.valueOf(o62Var == o62.h);
                        }
                    } else {
                        bool = Boolean.TRUE;
                    }
                    boolValueOf = bool;
                }
                f31Var.g();
                if (sm.d(bool, Boolean.TRUE)) {
                    ((InputMethodManager) ((Lazy) keVar.h).getValue()).restartInput((View) keVar.g);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((gh1) ((gh1) keVar.i).g).s();
                    } else {
                        ((gh1) ((gh1) keVar.i).g).i();
                    }
                }
                if (sm.d(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((Lazy) keVar.h).getValue()).restartInput((View) keVar.g);
                    return;
                }
                return;
        }
    }
}
