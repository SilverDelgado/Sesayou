package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class za2 {
    public static final ib1 a;
    public static final vx0 b;
    public static Paint c;

    static {
        na1.d("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new db2();
        } else if (i >= 29) {
            a = new cb2();
        } else if (i >= 28) {
            a = new bb2();
        } else {
            a = new ab2();
        }
        b = new vx0(16);
        c = null;
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, pa0 pa0Var, Resources resources, int i, String str, int i2, int i3, ae aeVar, boolean z) {
        Typeface typefaceE;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        if (pa0Var instanceof sa0) {
            sa0 sa0Var = (sa0) pa0Var;
            String str2 = sa0Var.d;
            typefaceE = null;
            byte b2 = 1;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = c(str2)) == null) {
                ArrayList arrayList = sa0Var.a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList.size()) {
                                        ia0 ia0Var = (ia0) arrayList.get(i5);
                                        if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(ia0Var.f)) {
                                            customFallbackBuilder.setSystemFallback(ia0Var.e);
                                        } else {
                                            String str3 = ia0Var.e;
                                            String str4 = ia0Var.f;
                                            Font fontD = d(c(str3));
                                            if (fontD == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + ia0Var.e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str4)) {
                                                    fontFamilyBuild = new FontFamily.Builder(fontD).build();
                                                } else {
                                                    try {
                                                        fontFamilyBuild = new FontFamily.Builder(l5.e(fontD).setFontVariationSettings(str4).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilder == null) {
                                                    customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                                }
                                                i5++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilder.build();
                                    break;
                                }
                            }
                            if (c(((ia0) arrayList.get(i4)).e) != null) {
                                i4++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = c(((ia0) arrayList.get(0)).e);
            }
            if (typefaceBuild != null) {
                if (aeVar != null) {
                    new Handler(Looper.getMainLooper()).post(new t5(aeVar, typefaceBuild, (byte) 2));
                }
                b.d(b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr4 = !z ? aeVar != null : sa0Var.c != 0;
            int i6 = z ? sa0Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            gh1 gh1Var = new gh1((byte) 17, z2);
            gh1Var.g = aeVar;
            ArrayList arrayList2 = sa0Var.a;
            q7 q7Var = new q7(handler, (byte) 4);
            sk0 sk0Var = new sk0(gh1Var, q7Var, (byte) 10);
            byte b3 = 6;
            if (objArr4 != true) {
                String strA = oa0.a(i3, arrayList2);
                Typeface typeface = (Typeface) oa0.a.c(strA);
                if (typeface != null) {
                    q7Var.execute(new i2(gh1Var, typeface, b3, objArr2 == true ? 1 : 0));
                    typefaceE = typeface;
                } else {
                    ma0 ma0Var = new ma0(sk0Var, objArr == true ? 1 : 0);
                    synchronized (oa0.c) {
                        try {
                            ax1 ax1Var = oa0.d;
                            ArrayList arrayList3 = (ArrayList) ax1Var.get(strA);
                            if (arrayList3 != null) {
                                arrayList3.add(ma0Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(ma0Var);
                                ax1Var.put(strA, arrayList4);
                                la0 la0Var = new la0(strA, context, arrayList2, i3, (byte) 1);
                                ThreadPoolExecutor threadPoolExecutor = oa0.b;
                                ma0 ma0Var2 = new ma0(strA, b2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                bn1 bn1Var = new bn1();
                                bn1Var.g = la0Var;
                                bn1Var.h = ma0Var2;
                                bn1Var.i = handler2;
                                threadPoolExecutor.execute(bn1Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    dk.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                ia0 ia0Var2 = (ia0) arrayList2.get(0);
                vx0 vx0Var = oa0.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{ia0Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strA2 = oa0.a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) oa0.a.c(strA2);
                if (typeface2 != null) {
                    q7Var.execute(new i2(gh1Var, typeface2, b3, objArr3 == true ? 1 : 0));
                    typefaceE = typeface2;
                } else if (i6 == -1) {
                    Object[] objArr5 = {ia0Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr5[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    na0 na0VarB = oa0.b(strA2, context, Collections.unmodifiableList(arrayList6), i3);
                    sk0Var.L(na0VarB);
                    typefaceE = na0VarB.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    na0 na0Var = (na0) oa0.b.submit(new la0(strA2, context, ia0Var2, i3, (byte) 0)).get(i6, TimeUnit.MILLISECONDS);
                                    sk0Var.L(na0Var);
                                    typefaceE = na0Var.a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused3) {
                        ((q7) sk0Var.h).execute(new sl((gh1) sk0Var.g, -3));
                    }
                }
            }
        } else {
            typefaceE = a.e(context, (qa0) pa0Var, resources, i3);
            if (aeVar != null) {
                if (typefaceE != null) {
                    new Handler(Looper.getMainLooper()).post(new t5(aeVar, typefaceE, (byte) 2));
                } else {
                    aeVar.a(-3);
                }
            }
        }
        if (typefaceE != null) {
            b.d(b(resources, i, str, i2, i3), typefaceE);
        }
        return typefaceE;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        Paint paint = c;
        if (paint == null) {
            paint = new Paint();
            c = paint;
        }
        paint.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
