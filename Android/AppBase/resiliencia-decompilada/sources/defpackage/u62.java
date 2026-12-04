package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u62 {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public ae e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final gv0[] n;
    public final Rect o = new Rect();
    public mg p;

    /* JADX WARN: Code duplicated, block: B:122:0x0218  */
    /* JADX WARN: Code duplicated, block: B:123:0x021a  */
    /* JADX WARN: Code duplicated, block: B:125:0x021f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0221  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:95:0x019f A[PHI: r14
  0x019f: PHI (r14v7 int) = (r14v6 int), (r14v9 int) binds: [B:100:0x01b1, B:93:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    public u62(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, rq0 rq0Var) {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutE;
        boolean z2;
        int i10;
        gv0[] gv0VarArr;
        int i11;
        int i12;
        int i13;
        long jA;
        int i14;
        long j;
        char c;
        int i15;
        long jA2;
        int i16;
        int i17;
        long jA3;
        ?? r13;
        boolean zIsFallbackLineSpacingEnabled;
        int topPadding;
        boolean zIsFallbackLineSpacingEnabled2;
        int i18;
        Paint.FontMetricsInt fontMetricsInt;
        boolean z3;
        ?? r15;
        int i19;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = y62.b(i2);
        Layout.Alignment alignment = v32.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : v32.b : v32.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, zg.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = rq0Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || rq0Var.c() > f || z4) {
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutE = ab1.e(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    lk0.a("negative width");
                }
                if (iCeil < 0) {
                    lk0.a("negative ellipsized width");
                }
                layoutE = Build.VERSION.SDK_INT >= 33 ? g1.b(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                z2 = true;
            }
            this.f = layoutE;
            Trace.endSection();
            int iMin = Math.min(layoutE.getLineCount(), i9);
            this.g = iMin;
            int i20 = iMin - 1;
            this.d = iMin >= i9 && (layoutE.getEllipsisCount(i20) > 0 || layoutE.getLineEnd(i20) != charSequence.length());
            if (layoutE.getText() instanceof Spanned) {
                CharSequence text = layoutE.getText();
                text.getClass();
                if (za1.y((Spanned) text, gv0.class) || layoutE.getText().length() <= 0) {
                    CharSequence text2 = layoutE.getText();
                    text2.getClass();
                    i10 = 0;
                    gv0VarArr = (gv0[]) ((Spanned) text2).getSpans(0, layoutE.getText().length(), gv0.class);
                } else {
                    gv0VarArr = null;
                    i10 = 0;
                }
            } else {
                gv0VarArr = null;
                i10 = 0;
            }
            this.n = gv0VarArr;
            if (gv0VarArr == null) {
                i11 = 2;
                i12 = i10;
            } else {
                gv0 gv0Var = gv0VarArr.length == 0 ? null : gv0VarArr[i10];
                if (gv0Var != null) {
                    if (gv0Var.h) {
                        i11 = 2;
                        i19 = gv0Var.k == 2 ? 1 : i19;
                        i12 = i19;
                    } else {
                        i11 = 2;
                    }
                    i19 = i10;
                    i12 = i19;
                } else {
                    i11 = 2;
                    i12 = i10;
                }
            }
            if (gv0VarArr == null) {
                i13 = i10;
            } else {
                gv0 gv0Var2 = gv0VarArr.length == 0 ? null : gv0VarArr[i10];
                if (gv0Var2 != null && gv0Var2.i && gv0Var2.k == i11) {
                    i13 = 1;
                } else {
                    i13 = i10;
                }
            }
            if (i12 == 0 || i13 == 0) {
                jA = y62.b;
                if (z) {
                    i14 = 33;
                } else {
                    if (z2) {
                        BoringLayout boringLayout = (BoringLayout) layoutE;
                        i14 = 33;
                        if (Build.VERSION.SDK_INT >= 33) {
                            zIsFallbackLineSpacingEnabled2 = boringLayout.isFallbackLineSpacingEnabled();
                        } else {
                            r13 = i10;
                        }
                    } else {
                        i14 = 33;
                        StaticLayout staticLayout = (StaticLayout) layoutE;
                        int i21 = Build.VERSION.SDK_INT;
                        if (i21 >= 33) {
                            zIsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                        } else if (i21 >= 28) {
                            r13 = 1;
                        } else {
                            r13 = i10;
                        }
                    }
                    if (r13 == 0) {
                        r13 = zIsFallbackLineSpacingEnabled;
                        TextPaint paint = layoutE.getPaint();
                        CharSequence text3 = layoutE.getText();
                        c = ' ';
                        Rect rectJ = ec1.j(paint, text3, layoutE.getLineStart(i10), layoutE.getLineEnd(i10));
                        int lineAscent = layoutE.getLineAscent(i10);
                        j = 4294967295L;
                        int i22 = rectJ.top;
                        if (i22 < lineAscent) {
                            r13 = zIsFallbackLineSpacingEnabled2;
                            topPadding = lineAscent - i22;
                        } else {
                            r13 = zIsFallbackLineSpacingEnabled2;
                            topPadding = layoutE.getTopPadding();
                        }
                        i15 = 1;
                        rectJ = iMin != 1 ? ec1.j(paint, text3, layoutE.getLineStart(i20), layoutE.getLineEnd(i20)) : rectJ;
                        int lineDescent = layoutE.getLineDescent(i20);
                        int i23 = rectJ.bottom;
                        int bottomPadding = i23 > lineDescent ? i23 - lineDescent : layoutE.getBottomPadding();
                        jA2 = (topPadding == 0 && bottomPadding == 0) ? jA2 : y62.a(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (jA2 >> c);
                        }
                        if (i13 != 0) {
                            i17 = i10;
                        } else {
                            i17 = (int) (jA2 & j);
                        }
                        jA3 = y62.a(i16, i17);
                    }
                    jA2 = jA;
                    if (i12 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (jA2 >> c);
                    }
                    if (i13 != 0) {
                        i17 = i10;
                    } else {
                        i17 = (int) (jA2 & j);
                    }
                    jA3 = y62.a(i16, i17);
                }
                r13 = zIsFallbackLineSpacingEnabled;
                r13 = zIsFallbackLineSpacingEnabled2;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                jA2 = jA;
                if (i12 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (jA2 >> c);
                }
                if (i13 != 0) {
                    i17 = i10;
                } else {
                    i17 = (int) (jA2 & j);
                }
                jA3 = y62.a(i16, i17);
            } else {
                jA3 = y62.b;
                jA = jA3;
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                i14 = 33;
            }
            if (gv0VarArr != null) {
                int length2 = gv0VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i24 = iMax2; i24 < length2; i24++) {
                    gv0 gv0Var3 = gv0VarArr[i24];
                    int i25 = gv0Var3.p;
                    iMax = i25 < 0 ? Math.max(iMax, Math.abs(i25)) : iMax;
                    int i26 = gv0Var3.q;
                    if (i26 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i26));
                    }
                }
                jA = (iMax == 0 && iMax2 == 0) ? y62.b : y62.a(iMax, iMax2);
            }
            this.h = Math.max((int) (jA3 >> c), (int) (jA >> c));
            this.i = Math.max((int) (jA3 & j), (int) (jA & j));
            TextPaint textPaint2 = this.a;
            gv0[] gv0VarArr2 = this.n;
            int i27 = this.g - i15;
            Layout layout = this.f;
            if (layout.getLineStart(i27) != layout.getLineEnd(i27) || gv0VarArr2 == null || gv0VarArr2.length == 0) {
                i18 = i10;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                gv0 gv0Var4 = (gv0) kf.k0(gv0VarArr2);
                int length3 = spannableString.length();
                if (i27 == 0 || !(z3 = gv0Var4.i)) {
                    boolean z5 = gv0Var4.i;
                    z3 = z5 ? 1 : 0;
                    r15 = z5;
                } else {
                    r15 = i10;
                }
                spannableString.setSpan(new gv0(gv0Var4.f, length3, r15, z3, gv0Var4.j, gv0Var4.k), i10, spannableString.length(), i14);
                i18 = i10;
                StaticLayout staticLayoutE = ab1.e(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, kq0.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutE.getLineAscent(i18);
                fontMetricsInt.descent = staticLayoutE.getLineDescent(i18);
                fontMetricsInt.top = staticLayoutE.getLineTop(i18);
                fontMetricsInt.bottom = staticLayoutE.getLineBottom(i18);
            }
            this.m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i20) - g(i20))) : i18;
            this.l = fontMetricsInt;
            Layout layout2 = this.f;
            this.j = yi.u(layout2, i20, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = yi.v(layout3, i20, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.m;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final mg c() {
        mg mgVar = this.p;
        if (mgVar != null) {
            return mgVar;
        }
        mg mgVar2 = new mg();
        mgVar2.a = this.f;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iM = p02.M(((Layout) mgVar2.a).getText(), '\n', length, 4);
            length = iM < 0 ? ((Layout) mgVar2.a).getText().length() : iM + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) mgVar2.a).getText().length());
        mgVar2.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        mgVar2.c = arrayList2;
        mgVar2.d = new boolean[((ArrayList) mgVar2.b).size()];
        ((ArrayList) mgVar2.b).size();
        this.p = mgVar2;
        return mgVar2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.h + ((i != this.g + (-1) || (fontMetricsInt = this.l) == null) ? this.f.getLineBaseline(i) : g(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        ThreadLocal threadLocal = y62.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float g(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float h(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().m(i, true, z);
    }

    public final float i(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().m(i, false, z);
    }

    public final ae j() {
        ae aeVar = this.e;
        if (aeVar != null) {
            return aeVar;
        }
        Layout layout = this.f;
        ae aeVar2 = new ae(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = aeVar2;
        return aeVar2;
    }
}
