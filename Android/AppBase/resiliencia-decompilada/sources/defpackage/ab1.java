package defpackage;

import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab1 {
    public static final float a = 24.0f;
    public static final int b = 9;
    public static final int c = 6;
    public static final int d = 10;
    public static final int e = 5;
    public static final int f = 15;

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final tu1 a(dr0 dr0Var, boolean z) {
        o01 o01Var = (o01) dr0Var.J.g;
        Object obj = null;
        if ((o01Var.i & 8) != 0) {
            loop0: while (o01Var != null) {
                if ((o01Var.h & 8) == 0) {
                    if ((o01Var.i & 8) != 0) {
                        break;
                        break;
                    }
                    o01Var = o01Var.k;
                } else {
                    o01 o01VarM = o01Var;
                    f31 f31Var = null;
                    while (o01VarM != null) {
                        if (o01VarM instanceof ru1) {
                            obj = o01VarM;
                            break loop0;
                        }
                        if ((o01VarM.h & 8) != 0 && (o01VarM instanceof oz)) {
                            int i = 0;
                            for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                if ((o01Var2.h & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        o01VarM = o01Var2;
                                    } else {
                                        if (f31Var == null) {
                                            f31Var = new f31(new o01[16]);
                                        }
                                        if (o01VarM != null) {
                                            f31Var.b(o01VarM);
                                            o01VarM = null;
                                        }
                                        f31Var.b(o01Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        o01VarM = to1.M(f31Var);
                    }
                    if ((o01Var.i & 8) != 0) {
                        break;
                    }
                    o01Var = o01Var.k;
                }
            }
        }
        obj.getClass();
        o01 o01Var3 = ((o01) ((ru1) obj)).f;
        pu1 pu1VarW = dr0Var.w();
        if (pu1VarW == null) {
            pu1VarW = new pu1();
        }
        return new tu1(o01Var3, z, dr0Var, pu1VarW);
    }

    public static final void b(gh1 gh1Var, eh1 eh1Var, long j) {
        hz hzVar = (hz) gh1Var.g;
        ee2 ee2Var = hzVar.b;
        ee2 ee2Var2 = hzVar.a;
        boolean zH = za1.h(eh1Var);
        long j2 = eh1Var.b;
        if (zH) {
            px[] pxVarArr = ee2Var2.d;
            kf.g0(pxVarArr, 0, pxVarArr.length);
            ee2Var2.e = 0;
            px[] pxVarArr2 = ee2Var.d;
            kf.g0(pxVarArr2, 0, pxVarArr2.length);
            ee2Var.e = 0;
            hzVar.c = 0L;
        }
        if (!za1.j(eh1Var)) {
            List list = eh1Var.m;
            if (list == null) {
                list = t50.f;
            }
            int i = 0;
            for (int size = list.size(); i < size; size = size) {
                kg0 kg0Var = (kg0) list.get(i);
                hzVar.a(kg0Var.a, x71.e(kg0Var.e, j));
                i++;
            }
            hzVar.a(j2, x71.e(eh1Var.n, j));
        }
        if (za1.j(eh1Var) && j2 - hzVar.c > 40) {
            px[] pxVarArr3 = ee2Var2.d;
            kf.g0(pxVarArr3, 0, pxVarArr3.length);
            ee2Var2.e = 0;
            px[] pxVarArr4 = ee2Var.d;
            kf.g0(pxVarArr4, 0, pxVarArr4.length);
            ee2Var.e = 0;
            hzVar.c = 0L;
        }
        hzVar.c = j2;
    }

    public static void c(sx1 sx1Var, List list, ss ssVar) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = sx1Var.c((be0) list.get(i));
            int iM = sx1Var.M(sx1Var.b, sx1Var.q(iC));
            Object obj = iM < sx1Var.f(sx1Var.b, sx1Var.q(iC + 1)) ? sx1Var.c[sx1Var.g(iM)] : fs.a;
            el1 el1Var = obj instanceof el1 ? (el1) obj : null;
            if (el1Var != null) {
                el1Var.a = ssVar;
            }
        }
    }

    public static final int d(float f2) {
        return Math.round((float) Math.ceil(f2));
    }

    public static StaticLayout e(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            lk0.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            lk0.a("invalid end value");
        }
        if (i3 < 0) {
            lk0.a("invalid maxLines value");
        }
        if (i < 0) {
            lk0.a("invalid width value");
        }
        if (i4 < 0) {
            lk0.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            builderObtain.setUseLineSpacingFromFallbacks(true);
        }
        if (i10 >= 33) {
            k1.j(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final float f(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f2 = 0.0f;
        for (int i = 0; i < length; i++) {
            f2 += fArr[i] * fArr2[i];
        }
        return f2;
    }

    public static void g(w30 w30Var, za1 za1Var, long j) {
        if (za1Var instanceof xa1) {
            rl1 rl1Var = ((xa1) za1Var).a;
            w30Var.L(j, (((long) Float.floatToRawIntBits(rl1Var.a)) << 32) | (((long) Float.floatToRawIntBits(rl1Var.b)) & 4294967295L), (((long) Float.floatToRawIntBits(rl1Var.c - rl1Var.a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(rl1Var.d - rl1Var.b))), 3);
            return;
        }
        boolean z = za1Var instanceof ya1;
        n70 n70Var = n70.a;
        if (!z) {
            if (za1Var instanceof wa1) {
                w30Var.W(((wa1) za1Var).a, j, n70Var);
                return;
            } else {
                dk.n();
                return;
            }
        }
        ya1 ya1Var = (ya1) za1Var;
        a8 a8Var = ya1Var.b;
        if (a8Var != null) {
            w30Var.W(a8Var, j, n70Var);
            return;
        }
        yo1 yo1Var = ya1Var.a;
        float f2 = yo1Var.b;
        float f3 = yo1Var.a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (yo1Var.h >> 32));
        w30Var.v(j, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(yo1Var.c - f3)) << 32) | (((long) Float.floatToRawIntBits(yo1Var.d - f2)) & 4294967295L), (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final boolean h(long j, long j2) {
        return j == j2;
    }

    public static final fp1 i(xy0 xy0Var) {
        Object objJ = xy0Var.j();
        if (objJ instanceof fp1) {
            return (fp1) objJ;
        }
        return null;
    }

    public static ji1 j(ce ceVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new ji1(vu.l(ceVar));
        }
        TextPaint textPaint = new TextPaint(ceVar.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = ceVar.getBreakStrategy();
        int hyphenationFrequency = ceVar.getHyphenationFrequency();
        if (ceVar.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (ceVar.getInputType() & 15) != 3) {
            boolean z = ceVar.getLayoutDirection() == 1;
            switch (ceVar.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(vu.e(DecimalFormatSymbols.getInstance(ceVar.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new ji1(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final float k(fp1 fp1Var) {
        if (fp1Var != null) {
            return fp1Var.a;
        }
        return 0.0f;
    }

    public static boolean l(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final void m(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            kk0.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float f2 = f(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * f2);
                }
            }
            float fSqrt = (float) Math.sqrt(f(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f3 = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f3;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : f(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float f4 = f(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    f4 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = f4 / fArr11[i14];
        }
    }

    public static void n(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            vu.m(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void o(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static final long p(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static String q(long j) {
        return "PointerId(value=" + j + ')';
    }

    public static final void r(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public static ActionMode.Callback s(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof p72) || callback == null) ? callback : new p72(callback, textView);
    }
}
