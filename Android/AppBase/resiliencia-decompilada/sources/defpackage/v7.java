package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v7 {
    public final z7 a;
    public final int b;
    public final long c;
    public final u62 d;
    public final CharSequence e;
    public final List f;

    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x0213  */
    /* JADX WARN: Code duplicated, block: B:139:0x0216  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:143:0x024a  */
    /* JADX WARN: Code duplicated, block: B:145:0x024e A[LOOP:1: B:144:0x024c->B:145:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x0279  */
    /* JADX WARN: Code duplicated, block: B:149:0x027d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0295  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x02af  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02da  */
    /* JADX WARN: Code duplicated, block: B:187:0x032c  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x024a, please report this as an issue */
    public v7(z7 z7Var, int i, int i2, long j) throws Throwable {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TextUtils.TruncateAt truncateAt;
        char c;
        TextUtils.TruncateAt truncateAt2;
        u62 u62VarA;
        int i9;
        v7 v7Var;
        int i10;
        Layout layout;
        Spanned spanned;
        fw1[] fw1VarArr;
        CharSequence charSequence;
        Spanned spanned2;
        Object[] spans;
        ArrayList arrayList;
        int length;
        int i11;
        List list;
        int spanEnd;
        int lineForOffset;
        boolean z;
        boolean z2;
        boolean z3;
        int i12;
        int i13;
        CharSequence charSequence2 = z7Var.h;
        this.a = z7Var;
        this.b = i;
        this.c = j;
        if (du.i(j) != 0 || du.j(j) != 0) {
            lk0.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            lk0.a("maxLines should be greater than 0");
        }
        k72 k72Var = z7Var.b;
        if (i2 == 2) {
            i3 = 0;
            if (!n72.a(k72Var.a.h, za1.x(0)) && !n72.a(k72Var.a.h, n72.c) && (i13 = k72Var.b.a) != 0 && i13 != 5 && i13 != 4 && charSequence2.length() != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                if (!za1.y(spannableString, cj0.class)) {
                    spannableString.setSpan(new cj0(), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence2 = spannableString;
            }
        } else {
            i3 = 0;
        }
        CharSequence charSequence3 = charSequence2;
        this.e = charSequence3;
        tc1 tc1Var = k72Var.b;
        cz1 cz1Var = k72Var.a;
        int i14 = tc1Var.a;
        int i15 = i14 == 1 ? 3 : i14 == 2 ? 4 : i14 == 3 ? 2 : (i14 != 5 && i14 == 6) ? 1 : i3;
        int i16 = i14 == 4 ? 1 : i3;
        Throwable th = null;
        int i17 = tc1Var.h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i18 = tc1Var.g;
        int i19 = i18 & 255;
        if (i19 == 1) {
            i4 = i3;
        } else if (i19 == 2) {
            i4 = 1;
        } else if (i19 == 3) {
            i4 = 2;
        } else {
            i4 = i3;
        }
        int i20 = (i18 >> 8) & 255;
        if (i20 == 1) {
            i5 = i3;
        } else if (i20 == 2) {
            i5 = 1;
        } else if (i20 == 3) {
            i5 = 2;
        } else if (i20 == 4) {
            i5 = 3;
        } else {
            i5 = i3;
        }
        int i21 = (i18 >> 16) & 255;
        if (i21 == 1) {
            i7 = i3;
            i6 = 2;
        } else {
            i6 = 2;
            i7 = i21 == 2 ? 1 : i3;
        }
        if (i2 != i6) {
            if (i2 == 5) {
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            } else if (i2 == 4) {
                i8 = i17;
                truncateAt = TextUtils.TruncateAt.START;
                c = ' ';
            } else {
                i8 = i17;
                cz1Var = cz1Var;
                truncateAt = null;
                c = ' ';
            }
            u62VarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
            Layout layout2 = u62VarA.f;
            if (Build.VERSION.SDK_INT < 35 || z7Var.g.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                i9 = 2;
                v7Var = this;
                i10 = i;
            } else {
                int ellipsisStart = layout2.getEllipsisStart(0);
                int ellipsisCount = layout2.getEllipsisCount(0) + ellipsisStart;
                i9 = 2;
                CharSequence[] charSequenceArr = {charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(ellipsisCount, charSequence3.length())};
                v7Var = this;
                i10 = i;
                u62VarA = v7Var.a(i15, i16, truncateAt, i10, i8, i4, i5, i7, TextUtils.concat(charSequenceArr));
            }
            int i22 = u62VarA.g;
            if (i2 == i9 || u62VarA.a() <= du.g(j) || i10 <= 1) {
                v7Var.d = u62VarA;
            } else {
                int iG = du.g(j);
                for (int i23 = 0; i23 < i22; i23++) {
                    if (u62VarA.e(i23) > iG) {
                        i22 = i23;
                        break;
                    }
                }
                if (i22 >= 0 && i22 != v7Var.b) {
                    u62VarA = v7Var.a(i15, i16, truncateAt, i22 < 1 ? 1 : i22, i8, i4, i5, i7, v7Var.e);
                }
                v7Var.d = u62VarA;
            }
            cz1 cz1Var2 = cz1Var;
            v7Var.a.g.c(cz1Var2.a.c(), (((long) Float.floatToRawIntBits(v7Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(v7Var.d())) << c), cz1Var2.a.a());
            layout = u62VarA.f;
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                spanned = (Spanned) text;
                if (spanned.nextSpanTransition(-1, spanned.length(), fw1.class) != spanned.length()) {
                    CharSequence text2 = layout.getText();
                    text2.getClass();
                    fw1VarArr = (fw1[]) ((Spanned) text2).getSpans(0, layout.getText().length(), fw1.class);
                } else {
                    fw1VarArr = null;
                }
            } else {
                fw1VarArr = null;
            }
            if (fw1VarArr != null) {
                for (fw1 fw1Var : fw1VarArr) {
                    fw1Var.h.setValue(new hx1((((long) Float.floatToRawIntBits(v7Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(v7Var.d())) << c)));
                }
            }
            charSequence = v7Var.e;
            if (charSequence instanceof Spanned) {
                spanned2 = (Spanned) charSequence;
                spans = spanned2.getSpans(0, charSequence.length(), sf1.class);
                arrayList = new ArrayList(spans.length);
                length = spans.length;
                i11 = 0;
                while (i11 < length) {
                    sf1 sf1Var = (sf1) spans[i11];
                    int spanStart = spanned2.getSpanStart(sf1Var);
                    spanEnd = spanned2.getSpanEnd(sf1Var);
                    lineForOffset = v7Var.d.f.getLineForOffset(spanStart);
                    if (lineForOffset >= v7Var.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v7Var.d.f.getEllipsisCount(lineForOffset) > 0 || spanEnd <= v7Var.d.f.getEllipsisStart(lineForOffset) + v7Var.d.f.getLineStart(lineForOffset)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (spanEnd > v7Var.d.f(lineForOffset)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 && !z3) {
                        if (!z) {
                            boolean z4 = v7Var.d.f.getParagraphDirection(lineForOffset) == 1;
                            boolean zIsRtlCharAt = v7Var.d.f.isRtlCharAt(spanStart);
                            if (z4 && !zIsRtlCharAt) {
                                v7Var.d.h(spanStart, false);
                                sf1Var.b();
                                throw th;
                            }
                            if (z4 && zIsRtlCharAt) {
                                v7Var.d.i(spanStart, false);
                                sf1Var.b();
                                throw th;
                            }
                            u62 u62Var = v7Var.d;
                            if (zIsRtlCharAt) {
                                u62Var.h(spanStart, false);
                                sf1Var.b();
                                throw th;
                            }
                            u62Var.i(spanStart, false);
                            sf1Var.b();
                            throw th;
                        }
                    }
                    arrayList.add(th);
                    i11++;
                    th = th;
                }
                list = arrayList;
            } else {
                list = t50.f;
            }
            v7Var.f = list;
        }
        truncateAt2 = TextUtils.TruncateAt.END;
        i8 = i17;
        truncateAt = truncateAt2;
        c = ' ';
        u62VarA = a(i15, i16, truncateAt, i, i8, i4, i5, i7, charSequence3);
        Layout layout3 = u62VarA.f;
        if (Build.VERSION.SDK_INT < 35) {
            i9 = 2;
            v7Var = this;
            i10 = i;
        } else {
            i9 = 2;
            v7Var = this;
            i10 = i;
        }
        int i24 = u62VarA.g;
        if (i2 == i9) {
            v7Var.d = u62VarA;
        } else {
            v7Var.d = u62VarA;
        }
        cz1 cz1Var3 = cz1Var;
        v7Var.a.g.c(cz1Var3.a.c(), (((long) Float.floatToRawIntBits(v7Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(v7Var.d())) << c), cz1Var3.a.a());
        layout = u62VarA.f;
        if (layout.getText() instanceof Spanned) {
            fw1VarArr = null;
        } else {
            CharSequence text3 = layout.getText();
            text3.getClass();
            spanned = (Spanned) text3;
            if (spanned.nextSpanTransition(-1, spanned.length(), fw1.class) != spanned.length()) {
                CharSequence text4 = layout.getText();
                text4.getClass();
                fw1VarArr = (fw1[]) ((Spanned) text4).getSpans(0, layout.getText().length(), fw1.class);
            } else {
                fw1VarArr = null;
            }
        }
        if (fw1VarArr != null) {
            while (i12 < r2) {
                fw1Var.h.setValue(new hx1((((long) Float.floatToRawIntBits(v7Var.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(v7Var.d())) << c)));
            }
        }
        charSequence = v7Var.e;
        if (charSequence instanceof Spanned) {
            list = t50.f;
        } else {
            spanned2 = (Spanned) charSequence;
            spans = spanned2.getSpans(0, charSequence.length(), sf1.class);
            arrayList = new ArrayList(spans.length);
            length = spans.length;
            i11 = 0;
            while (i11 < length) {
                sf1 sf1Var2 = (sf1) spans[i11];
                int spanStart2 = spanned2.getSpanStart(sf1Var2);
                spanEnd = spanned2.getSpanEnd(sf1Var2);
                lineForOffset = v7Var.d.f.getLineForOffset(spanStart2);
                if (lineForOffset >= v7Var.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (v7Var.d.f.getEllipsisCount(lineForOffset) > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (spanEnd > v7Var.d.f(lineForOffset)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                arrayList.add(th);
                i11++;
                th = th;
            }
            list = arrayList;
        }
        v7Var.f = list;
    }

    public final u62 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        fg1 fg1Var;
        float fD = d();
        z7 z7Var = this.a;
        v9 v9Var = z7Var.g;
        int i8 = z7Var.l;
        rq0 rq0Var = z7Var.i;
        k72 k72Var = z7Var.b;
        w7 w7Var = x7.a;
        tg1 tg1Var = k72Var.c;
        return new u62(charSequence, fD, v9Var, i, truncateAt, i8, (tg1Var == null || (fg1Var = tg1Var.b) == null) ? false : fg1Var.a, i3, i5, i6, i7, i4, i2, rq0Var);
    }

    public final float b() {
        return this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    public final long c(rl1 rl1Var, int i, h81 h81Var) {
        ut1 ye0Var;
        int i2;
        int[] iArrE;
        RectF rectFP = t61.p(rl1Var);
        byte b = 0;
        int i3 = (i != 0 && i == 1) ? 1 : 0;
        u7 u7Var = new u7(h81Var, b);
        u62 u62Var = this.d;
        Layout layout = u62Var.f;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            iArrE = x0.e(u62Var, rectFP, i3, u7Var);
        } else {
            mg mgVarC = u62Var.c();
            if (i3 == 1) {
                ye0Var = new c81(layout.getText(), u62Var.j(), (byte) 15);
            } else {
                CharSequence text = layout.getText();
                ye0Var = i4 >= 29 ? new ye0(text, u62Var.a) : new ze0(text);
            }
            ut1 ut1Var = ye0Var;
            int lineForVertical = layout.getLineForVertical((int) rectFP.top);
            if (rectFP.top <= u62Var.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < u62Var.g) {
                int i5 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFP.bottom);
                if (lineForVertical2 != 0 || rectFP.bottom >= u62Var.g(0)) {
                    int i6 = oa1.i(u62Var, layout, mgVarC, i5, rectFP, ut1Var, u7Var, true);
                    while (true) {
                        i2 = i5;
                        if (i6 != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i5 = i2 + 1;
                        i6 = oa1.i(u62Var, layout, mgVarC, i5, rectFP, ut1Var, u7Var, true);
                    }
                    if (i6 == -1) {
                        iArrE = null;
                    } else {
                        int i7 = lineForVertical2;
                        int i8 = oa1.i(u62Var, layout, mgVarC, i7, rectFP, ut1Var, u7Var, false);
                        while (i8 == -1 && i2 < i7) {
                            i7--;
                            i8 = oa1.i(u62Var, layout, mgVarC, i7, rectFP, ut1Var, u7Var, false);
                        }
                        if (i8 == -1) {
                            iArrE = null;
                        } else {
                            iArrE = new int[]{ut1Var.b(i6 + 1), ut1Var.c(i8 - 1)};
                        }
                    }
                } else {
                    iArrE = null;
                }
            } else {
                iArrE = null;
            }
        }
        return iArrE == null ? d72.b : qa1.c(iArrE[0], iArrE[1]);
    }

    public final float d() {
        return du.h(this.c);
    }

    public final void e(fm fmVar) {
        Canvas canvasA = g4.a(fmVar);
        u62 u62Var = this.d;
        if (u62Var.d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, d(), b());
        }
        int i = u62Var.h;
        if (canvasA.getClipBounds(u62Var.o)) {
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            ThreadLocal threadLocal = y62.a;
            Object w32Var = threadLocal.get();
            if (w32Var == null) {
                w32Var = new w32();
                threadLocal.set(w32Var);
            }
            w32 w32Var2 = (w32) w32Var;
            w32Var2.a = canvasA;
            try {
                u62Var.f.draw(w32Var2);
                w32Var2.a = null;
                if (i != 0) {
                    canvasA.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                w32Var2.a = null;
                throw th;
            }
        }
        if (u62Var.d) {
            canvasA.restore();
        }
    }

    public final void f(fm fmVar, long j, gw1 gw1Var, r42 r42Var, x30 x30Var) {
        v9 v9Var = this.a.g;
        byte b = v9Var.c;
        v9Var.d(j);
        v9Var.f(gw1Var);
        v9Var.g(r42Var);
        v9Var.e(x30Var);
        v9Var.b(3);
        e(fmVar);
        v9Var.b(b);
    }

    public final void g(fm fmVar, ak akVar, float f, gw1 gw1Var, r42 r42Var, x30 x30Var) {
        v9 v9Var = this.a.g;
        byte b = v9Var.c;
        float fD = d();
        v9Var.c(akVar, (((long) Float.floatToRawIntBits(b())) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32), f);
        v9Var.f(gw1Var);
        v9Var.g(r42Var);
        v9Var.e(x30Var);
        v9Var.b(3);
        e(fmVar);
        v9Var.b(b);
    }
}
