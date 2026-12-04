package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import es.uma.seguridad.appbase.R;
import java.lang.reflect.InvocationTargetException;
import java.text.Bidi;
import java.util.Arrays;
import java.util.Collection;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oa1 {
    public static final rn1 a(Throwable th) {
        th.getClass();
        return new rn1(th);
    }

    public static final boolean b(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return sm.d(p02.W(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static final Object c(sh1 sh1Var, String str, hv hvVar) {
        Object objD = sh1Var.d(str, new xq1((byte) 20), hvVar);
        return objD == sw.f ? objD : nc2.a;
    }

    public static final void d(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = jg0.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static final String e(Collection collection) {
        return !collection.isEmpty() ? q02.w(oo.l0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final nq1 f(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            nq1 nq1Var = tag instanceof nq1 ? (nq1) tag : null;
            if (nq1Var != null) {
                return nq1Var;
            }
            Object objO = dw1.o(view);
            view = objO instanceof View ? (View) objO : null;
        }
        return null;
    }

    public static final float g(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static final int h(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                dk.i("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x025e A[EDGE_INSN: B:144:0x025e->B:171:0x02ba BREAK  A[LOOP:5: B:154:0x027a->B:206:0x027a]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    public static final int i(u62 u62Var, Layout layout, mg mgVar, int i, RectF rectF, ut1 ut1Var, u7 u7Var, boolean z) {
        oq0[] oq0VarArr;
        oq0[] oq0VarArr2;
        int i2;
        int iC;
        int i3;
        int i4;
        int iB;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i5 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i5];
        Layout layout2 = u62Var.f;
        int lineStart2 = layout2.getLineStart(i);
        int iF = u62Var.f(i);
        if (i5 < (iF - lineStart2) * 2) {
            lk0.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        qg0 qg0Var = new qg0(u62Var);
        boolean z2 = false;
        boolean z3 = layout2.getParagraphDirection(i) == 1;
        int i6 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z3 && !zIsRtlCharAt) {
                fA = qg0Var.a(lineStart2, z2, z2, true);
                fA3 = qg0Var.a(lineStart2 + 1, true, true, true);
            } else if (z3 && zIsRtlCharAt) {
                fA3 = qg0Var.a(lineStart2, false, false, false);
                fA = qg0Var.a(lineStart2 + 1, true, true, false);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = qg0Var.a(lineStart2, false, false, true);
                    fA = qg0Var.a(lineStart2 + 1, true, true, true);
                } else {
                    fA = qg0Var.a(lineStart2, false, false, false);
                    fA2 = qg0Var.a(lineStart2 + 1, true, true, false);
                }
                fA3 = fA2;
            }
            fArr[i6] = fA;
            fArr[i6 + 1] = fA3;
            i6 += 2;
            lineStart2++;
            z3 = z3;
            z2 = false;
        }
        Layout layout3 = (Layout) mgVar.a;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int iN = mgVar.n(lineStart3, false);
        int iO = mgVar.o(iN);
        int i7 = lineStart3 - iO;
        int i8 = lineEnd2 - iO;
        Bidi bidiE = mgVar.e(iN);
        if (bidiE == null || (bidiCreateLineBidi = bidiE.createLineBidi(i7, i8)) == null) {
            oq0VarArr = new oq0[]{new oq0(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            oq0VarArr = new oq0[runCount];
            int i9 = 0;
            while (i9 < runCount) {
                int i10 = runCount;
                oq0VarArr[i9] = new oq0(bidiCreateLineBidi.getRunStart(i9) + lineStart3, bidiCreateLineBidi.getRunLimit(i9) + lineStart3, bidiCreateLineBidi.getRunLevel(i9) % 2 == 1);
                i9++;
                runCount = i10;
            }
        }
        yl0 am0Var = z ? new am0(0, oq0VarArr.length - 1, 1) : new yl0(oq0VarArr.length - 1, 0, -1);
        int i11 = am0Var.f;
        int i12 = am0Var.g;
        int i13 = am0Var.h;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return -1;
        }
        while (true) {
            oq0 oq0Var = oq0VarArr[i11];
            boolean z4 = oq0Var.c;
            int iF2 = oq0Var.a;
            int iG = oq0Var.b;
            float f = z4 ? fArr[((iG - 1) - lineStart) * 2] : fArr[(iF2 - lineStart) * 2];
            float fG = z4 ? g(iF2, lineStart, fArr) : g(iG - 1, lineStart, fArr);
            float f2 = rectF.left;
            int i14 = i13;
            if (!z) {
                oq0VarArr2 = oq0VarArr;
                if (fG < f2) {
                    iG = -1;
                    break;
                }
                float f3 = rectF.right;
                if (f <= f3) {
                    if ((z4 || f3 < fG) && (!z4 || f2 > f)) {
                        int i15 = iG;
                        int i16 = iF2;
                        while (i15 - i16 > 1) {
                            int i17 = (i15 + i16) / 2;
                            float f4 = fArr[(i17 - lineStart) * 2];
                            int i18 = i15;
                            if ((z4 || f4 <= rectF.right) && (!z4 || f4 >= rectF.left)) {
                                i15 = i18;
                                i16 = i17;
                            } else {
                                i15 = i17;
                            }
                        }
                        i2 = z4 ? i15 : i16;
                    } else {
                        i2 = iG - 1;
                    }
                    int iB2 = ut1Var.b(i2 + 1);
                    if (iB2 == -1 || (iC = ut1Var.c(iB2)) <= iF2) {
                        iG = -1;
                        break;
                    }
                    if (iB2 < iF2) {
                        iB2 = iF2;
                    }
                    if (iC <= iG) {
                        iG = iC;
                    }
                    RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iB3 = iB2;
                    while (true) {
                        rectF2.left = z4 ? fArr[((iG - 1) - lineStart) * 2] : fArr[(iB3 - lineStart) * 2];
                        rectF2.right = z4 ? g(iB3, lineStart, fArr) : g(iG - 1, lineStart, fArr);
                        if (((Boolean) u7Var.g(rectF2, rectF)).booleanValue()) {
                            break;
                        }
                        iG = ut1Var.g(iG);
                        if (iG == -1 || iG <= iF2) {
                            iG = -1;
                            break;
                        }
                        iB3 = ut1Var.b(iG);
                        if (iB3 < iF2) {
                            iB3 = iF2;
                        }
                    }
                } else {
                    iG = -1;
                    break;
                }
                iF2 = iG;
            } else {
                if (fG < f2) {
                    oq0VarArr2 = oq0VarArr;
                    iF2 = -1;
                    break;
                }
                float f5 = rectF.right;
                if (f <= f5) {
                    if ((z4 || f2 > f) && (!z4 || f5 < fG)) {
                        int i19 = iG;
                        int i20 = iF2;
                        while (true) {
                            i3 = i19;
                            if (i19 - i20 <= 1) {
                                break;
                            }
                            int i21 = (i3 + i20) / 2;
                            float f6 = fArr[(i21 - lineStart) * 2];
                            if ((z4 || f6 <= rectF.left) && (!z4 || f6 >= rectF.right)) {
                                i19 = i3;
                                i20 = i21;
                            } else {
                                i19 = i21;
                            }
                        }
                        i4 = z4 ? i3 : i20;
                    } else {
                        i4 = iF2;
                    }
                    int iC2 = ut1Var.c(i4);
                    if (iC2 != -1 && (iB = ut1Var.b(iC2)) < iG) {
                        if (iB >= iF2) {
                            iF2 = iB;
                        }
                        if (iC2 > iG) {
                            iC2 = iG;
                        }
                        oq0VarArr2 = oq0VarArr;
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iC3 = iC2;
                        while (true) {
                            rectF3.left = z4 ? fArr[((iC3 - 1) - lineStart) * 2] : fArr[(iF2 - lineStart) * 2];
                            rectF3.right = z4 ? g(iF2, lineStart, fArr) : g(iC3 - 1, lineStart, fArr);
                            if (((Boolean) u7Var.g(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iF2 = ut1Var.f(iF2);
                            if (iF2 != -1 && iF2 < iG) {
                                iC3 = ut1Var.c(iF2);
                                if (iC3 > iG) {
                                    iC3 = iG;
                                }
                            }
                        }
                    } else {
                        oq0VarArr2 = oq0VarArr;
                    }
                    iF2 = -1;
                    break;
                } else {
                    oq0VarArr2 = oq0VarArr;
                    iF2 = -1;
                    break;
                }
            }
            if (iF2 >= 0) {
                return iF2;
            }
            if (i11 == i12) {
                return -1;
            }
            i11 += i14;
            i13 = i14;
            oq0VarArr = oq0VarArr2;
        }
    }

    public static final gn1 j(w62 w62Var, int i) {
        v62 v62Var = w62Var.a;
        p11 p11Var = w62Var.b;
        if (v62Var.a.g.length() != 0) {
            int iD = p11Var.d(i);
            if ((i != 0 && iD == p11Var.d(i - 1)) || (i != v62Var.a.g.length() && iD == p11Var.d(i + 1))) {
                return w62Var.a(i);
            }
        }
        return w62Var.g(i);
    }

    public static final KSerializer k(Object obj, KSerializer... kSerializerArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (kSerializerArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = KSerializer.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (objInvoke instanceof KSerializer) {
                return (KSerializer) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final boolean l(float f, float f2, a8 a8Var) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        a8 a8VarA = c8.a();
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            c8.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = a8VarA.b;
        if (rectF == null) {
            rectF = new RectF();
            a8VarA.b = rectF;
        }
        rectF.set(f3, f4, f5, f6);
        Path path = a8VarA.a;
        RectF rectF2 = a8VarA.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
        a8 a8VarA2 = c8.a();
        a8VarA2.d(a8Var, a8VarA, 1);
        boolean zIsEmpty = a8VarA2.a.isEmpty();
        a8VarA2.e();
        a8VarA.e();
        return !zIsEmpty;
    }

    public static final boolean m(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final String n(Collection collection) {
        return q02.w(oo.l0(collection, ",", null, null, null, 62)).concat(q02.w(" }"));
    }

    public static final String o(Collection collection) {
        return q02.w(oo.l0(collection, ",", null, null, null, 62)).concat(q02.w("},"));
    }

    public static final void p(String str) {
        throw new IllegalArgumentException(hz1.m("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static final void q(pa1 pa1Var, int i, Object obj) {
        pa1Var.e[(pa1Var.f - pa1Var.a[pa1Var.b - 1].b) + i] = obj;
    }

    public static final void r(pa1 pa1Var, int i, Object obj, int i2, Object obj2) {
        int i3 = pa1Var.f - pa1Var.a[pa1Var.b - 1].b;
        Object[] objArr = pa1Var.e;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final void s(Object obj) {
        if (obj instanceof rn1) {
            throw ((rn1) obj).f;
        }
    }

    public static final void t(int i, String str, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }
}
