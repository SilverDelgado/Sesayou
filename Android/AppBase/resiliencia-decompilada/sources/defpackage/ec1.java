package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec1 implements xe2 {
    public static final void a(x21 x21Var, Object obj, Object obj2) {
        int iF = x21Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : x21Var.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof y21) {
                ((y21) obj3).a(obj2);
            } else if (obj3 != obj2) {
                y21 y21Var = new y21();
                y21Var.a(obj3);
                y21Var.a(obj2);
                obj2 = y21Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            x21Var.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        x21Var.b[i] = obj;
        x21Var.c[i] = obj2;
    }

    public static x21 c() {
        long[] jArr = ir1.a;
        return new x21();
    }

    public static boolean d(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final long e() {
        return Thread.currentThread().getId();
    }

    public static final int f(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int g(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final void h(oh1 oh1Var, ls lsVar, String str) {
        sw0 sw0VarC = lsVar.c();
        tn tnVar = oh1Var.a;
        sw0VarC.getClass();
        np0.O(tnVar, str);
        throw null;
    }

    public static final void i(oh1 oh1Var, Encoder encoder, Object obj) {
        obj.getClass();
        sw0 sw0VarC = encoder.c();
        tn tnVar = oh1Var.a;
        sw0VarC.getClass();
        tnVar.d(obj);
        tn tnVarA = bm1.a(obj.getClass());
        String strC = tnVarA.c();
        if (strC == null) {
            strC = String.valueOf(tnVarA);
        }
        np0.O(tnVar, strC);
        throw null;
    }

    public static final Rect j(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        textPaint2.getTextBounds(charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            textPaint.getTextBounds(charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    public static File k(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, hz1.k(str, i));
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static boolean l(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static ov1 m(od0 od0Var) {
        ov1 ov1Var = new ov1();
        ov1Var.h = p5.t(ov1Var, ov1Var, od0Var);
        return ov1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float n(of1 of1Var, boolean z, sg0[] sg0VarArr, float f) {
        float f2 = Float.NaN;
        for (sg0 sg0Var : sg0VarArr) {
            float fA = of1Var.a(sg0Var);
            if (Float.isNaN(f2)) {
                f2 = fA;
            } else if (z == (fA > f2)) {
                f2 = fA;
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static MappedByteBuffer o(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static void p(i62 i62Var, t42 t42Var, w62 w62Var, lq0 lq0Var, r62 r62Var, boolean z, z71 z71Var) {
        rl1 rl1VarB;
        if (z) {
            int iR = z71Var.r(d72.e(i62Var.b));
            String str = y42.a;
            if (iR < w62Var.a.a.g.length()) {
                rl1VarB = w62Var.b(iR);
            } else {
                rl1VarB = iR != 0 ? w62Var.b(iR - 1) : new rl1(0.0f, 0.0f, 1.0f, (int) (y42.a(t42Var.b, t42Var.g, t42Var.h, y42.a, 1) & 4294967295L));
            }
            float f = rl1VarB.b;
            float f2 = rl1VarB.a;
            long jS = lq0Var.S((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            rl1 rl1VarD = u71.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jS & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jS >> 32)))) << 32), (((long) Float.floatToRawIntBits(rl1VarB.c - f2)) << 32) | (((long) Float.floatToRawIntBits(rl1VarB.d - f)) & 4294967295L));
            if (sm.d((r62) r62Var.a.b.get(), r62Var)) {
                r62Var.b.h(rl1VarD);
            }
        }
    }

    public static final boolean q(x21 x21Var, Object obj, Object obj2) {
        Object objG = x21Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof y21)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            x21Var.l(obj);
            return true;
        }
        y21 y21Var = (y21) objG;
        boolean zL = y21Var.l(obj2);
        if (zL && y21Var.g()) {
            x21Var.l(obj);
        }
        return zL;
    }

    public static void r(sw0 sw0Var) {
        zz1 zz1Var;
        gf1 gf1Var;
        gf1 gf1Var2;
        do {
            zz1Var = ll1.z;
            gf1Var = (gf1) zz1Var.getValue();
            ye1 ye1VarA = gf1Var.h;
            qv0 qv0Var = (qv0) ye1VarA.get(sw0Var);
            if (qv0Var == null) {
                gf1Var2 = gf1Var;
            } else {
                Object obj = qv0Var.a;
                Object obj2 = qv0Var.b;
                ea2 ea2Var = ye1VarA.f;
                ea2 ea2VarV = ea2Var.v(sw0Var != null ? sw0Var.hashCode() : 0, 0, sw0Var);
                if (ea2Var != ea2VarV) {
                    ye1VarA = ea2VarV == null ? ye1.h : new ye1(ea2VarV, ye1VarA.g - 1);
                }
                o3 o3Var = o3.Q;
                if (obj != o3Var) {
                    Object obj3 = ye1VarA.get(obj);
                    obj3.getClass();
                    ye1VarA = ye1VarA.a(obj, new qv0(((qv0) obj3).a, obj2));
                }
                if (obj2 != o3Var) {
                    Object obj4 = ye1VarA.get(obj2);
                    obj4.getClass();
                    ye1VarA = ye1VarA.a(obj2, new qv0(obj, ((qv0) obj4).b));
                }
                Object obj5 = obj != o3Var ? gf1Var.f : obj2;
                if (obj2 != o3Var) {
                    obj = gf1Var.g;
                }
                gf1Var2 = new gf1(obj5, obj, ye1VarA);
            }
            if (gf1Var == gf1Var2) {
                return;
            }
        } while (!zz1Var.h(gf1Var, gf1Var2));
    }

    public static final void s(x21 x21Var, Object obj) {
        boolean zG;
        long[] jArr = x21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = x21Var.b[i4];
                        Object obj3 = x21Var.c[i4];
                        if (obj3 instanceof y21) {
                            y21 y21Var = (y21) obj3;
                            y21Var.l(obj);
                            zG = y21Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            x21Var.m(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public void b() {
    }
}
