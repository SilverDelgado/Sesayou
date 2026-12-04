package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oa0 {
    public static final vx0 a = new vx0(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final ax1 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new an1());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new ax1(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((ia0) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static na0 b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceF;
        vx0 vx0Var = a;
        na1.d("getFontSync");
        try {
            Typeface typeface = (Typeface) vx0Var.c(str);
            if (typeface != null) {
                na0 na0Var = new na0(typeface);
                Trace.endSection();
                return na0Var;
            }
            try {
                gs gsVarA = ha0.a(context, list);
                List list2 = (List) gsVarA.b;
                boolean z = gsVarA.a;
                if (!z) {
                    ab0[] ab0VarArr = (ab0[]) list2.get(0);
                    if (ab0VarArr == null || ab0VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = ab0VarArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i4 = ab0VarArr[i3].f;
                            if (i4 != 0) {
                                if (i4 >= 0) {
                                    i2 = i4;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    if (!z) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    na0 na0Var2 = new na0(i2);
                    Trace.endSection();
                    return na0Var2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    ab0[] ab0VarArr2 = (ab0[]) list2.get(0);
                    ib1 ib1Var = za2.a;
                    na1.d("TypefaceCompat.createFromFontInfo");
                    try {
                        typefaceF = za2.a.f(context, ab0VarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    ib1 ib1Var2 = za2.a;
                    na1.d("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceF = za2.a.g(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceF == null) {
                    na0 na0Var3 = new na0(-3);
                    Trace.endSection();
                    return na0Var3;
                }
                vx0Var.d(str, typefaceF);
                na0 na0Var4 = new na0(typefaceF);
                Trace.endSection();
                return na0Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                na0 na0Var5 = new na0(-1);
                Trace.endSection();
                return na0Var5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
