package defpackage;

import android.database.SQLException;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import es.uma.seguridad.appbase.R;
import java.text.BreakIterator;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc1 {
    public static v7 a(String str, k72 k72Var, long j, yz yzVar, aa0 aa0Var, int i, int i2) {
        t50 t50Var = t50.f;
        return new v7(new z7(str, k72Var, t50Var, t50Var, aa0Var, yzVar), i, 1, j);
    }

    public static final int b(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final sv1 c(String str, SerialDescriptor[] serialDescriptorArr, kd0 kd0Var) {
        if (p02.O(str)) {
            dk.i("Blank serial names are prohibited");
            return null;
        }
        un unVar = new un(str);
        kd0Var.k(unVar);
        return new sv1(str, y02.b, unVar.b.size(), kf.o0(serialDescriptorArr), unVar);
    }

    public static final sv1 d(String str, t61 t61Var, SerialDescriptor[] serialDescriptorArr, kd0 kd0Var) {
        if (p02.O(str)) {
            dk.i("Blank serial names are prohibited");
            return null;
        }
        if (t61Var.equals(y02.b)) {
            dk.i("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        un unVar = new un(str);
        kd0Var.k(unVar);
        return new sv1(str, t61Var, unVar.b.size(), kf.o0(serialDescriptorArr), unVar);
    }

    public static sv1 e(String str, t61 t61Var, SerialDescriptor[] serialDescriptorArr) {
        if (p02.O(str)) {
            dk.i("Blank serial names are prohibited");
            return null;
        }
        if (t61Var.equals(y02.b)) {
            dk.i("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        un unVar = new un(str);
        return new sv1(str, t61Var, unVar.b.size(), kf.o0(serialDescriptorArr), unVar);
    }

    public static final SerialDescriptor f(SerialDescriptor serialDescriptor, sw0 sw0Var) {
        serialDescriptor.getClass();
        sw0Var.getClass();
        return (!sm.d(serialDescriptor.c(), tv1.b) && serialDescriptor.f()) ? f(serialDescriptor.i(0), sw0Var) : serialDescriptor;
    }

    public static final void g(kp1 kp1Var, String str) {
        kp1Var.getClass();
        mp1 mp1VarU = kp1Var.U(str);
        try {
            mp1VarU.K();
            wi2.l(mp1VarU, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, ke] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final int h(String str, int i) {
        ?? r5;
        ?? r6;
        int spanEnd;
        d50 d50VarJ = j();
        Integer num = null;
        if (d50VarJ != null) {
            if (!(d50VarJ.c() == 1)) {
                dk.t("Not initialized yet");
                return 0;
            }
            u71.i(str, "charSequence cannot be null");
            ?? r4 = d50VarJ.e.b;
            r4.getClass();
            if (i < 0 || i >= str.length()) {
                r6 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                fb2[] fb2VarArr = (fb2[]) spanned.getSpans(i, i + 1, fb2.class);
                if (fb2VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(fb2VarArr[0]);
                    r6 = str;
                } else {
                    ?? r7 = str;
                    spanEnd = ((k50) r4.w(r7, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new k50(i))).h;
                    r6 = r7;
                }
            } else {
                ?? r8 = str;
                spanEnd = ((k50) r4.w(r8, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new k50(i))).h;
                r6 = r8;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r5 = r6;
            if (spanEnd != -1) {
                num = numValueOf;
            }
        } else {
            r5 = str;
        }
        if (num != null) {
            r5 = r6;
            return num.intValue();
        }
        r5 = r6;
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r5);
        return characterInstance.following(i);
    }

    public static final int i(String str, int i) {
        d50 d50VarJ = j();
        Integer num = null;
        if (d50VarJ != null) {
            Integer numValueOf = Integer.valueOf(d50VarJ.b(Math.max(0, i - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final d50 j() {
        if (!d50.d()) {
            return null;
        }
        d50 d50VarA = d50.a();
        if (d50VarA.c() == 1) {
            return d50VarA;
        }
        return null;
    }

    public static final ai1 k(View view) {
        ai1 ai1Var = (ai1) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (ai1Var != null) {
            return ai1Var;
        }
        ai1 ai1Var2 = new ai1();
        view.setTag(R.id.pooling_container_listener_holder_tag, ai1Var2);
        return ai1Var2;
    }

    public static final boolean l(int i, KeyEvent keyEvent) {
        return ((int) (np0.t(keyEvent) >> 32)) == i;
    }

    public static final Object m(g82 g82Var, od0 od0Var) throws Throwable {
        Object zpVar;
        Object objS;
        qk.G(g82Var, true, new x10(d91.y(g82Var.i.f()).C(g82Var.j, g82Var, g82Var.h)));
        try {
            if (od0Var instanceof vg) {
                wa2.f(2, od0Var);
                zpVar = od0Var.g(g82Var, g82Var);
            } else {
                zpVar = p5.c0(od0Var, g82Var, g82Var);
            }
        } catch (Throwable th) {
            zpVar = new zp(th, false);
        }
        sw swVar = sw.f;
        if (zpVar == swVar || (objS = g82Var.S(zpVar)) == np0.k) {
            return swVar;
        }
        if (objS instanceof zp) {
            Throwable th2 = ((zp) objS).a;
            if (!(th2 instanceof f82) || ((f82) th2).f != g82Var) {
                throw th2;
            }
            if (zpVar instanceof zp) {
                throw ((zp) zpVar).a;
            }
        } else {
            zpVar = np0.Q(objS);
        }
        return zpVar;
    }

    public static final vi2 n(mo0 mo0Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        t61 t61VarC = serialDescriptor.c();
        if (t61VarC instanceof nh1) {
            return vi2.POLY_OBJ;
        }
        if (sm.d(t61VarC, y02.c)) {
            return vi2.LIST;
        }
        if (!sm.d(t61VarC, y02.d)) {
            return vi2.OBJ;
        }
        SerialDescriptor serialDescriptorF = f(serialDescriptor.i(0), mo0Var.b);
        t61 t61VarC2 = serialDescriptorF.c();
        if ((t61VarC2 instanceof ej1) || sm.d(t61VarC2, uv1.b)) {
            return vi2.MAP;
        }
        String str = "Value of type '" + serialDescriptorF.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptorF.c() + '\'';
        serialDescriptorF.b();
        throw new eo0(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final void o(String str, int i) {
        throw new SQLException(hz1.k("Error code: ", i).concat(", message: ".concat(str)));
    }

    public static final ExtractedText p(i62 i62Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = i62Var.a.g;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = i62Var.b;
        extractedText.selectionStart = d72.f(j);
        extractedText.selectionEnd = d72.e(j);
        extractedText.flags = !p02.I(i62Var.a.g, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final tb2 q(String str) {
        int i;
        yi.i(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (sm.j(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new tb2(i2);
    }

    public static final yb2 r(String str) {
        str.getClass();
        yi.i(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (sm.j(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new yb2(j);
    }

    public static final ef2 s(tn tnVar, lf2 lf2Var, if2 if2Var, yw ywVar, he0 he0Var) {
        ywVar.getClass();
        kf2 kf2VarF = lf2Var.f();
        kf2VarF.getClass();
        a4 a4Var = new a4(kf2VarF, if2Var, ywVar);
        String strB = tnVar.b();
        if (strB != null) {
            return a4Var.w(tnVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        }
        dk.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static final void t(tu1 tu1Var, int i, nr1 nr1Var) {
        f31 f31Var = new f31(new tu1[16]);
        List listI = tu1Var.i(false, false);
        while (true) {
            f31Var.d(f31Var.h, listI);
            while (true) {
                int i2 = f31Var.h;
                if (i2 == 0) {
                    return;
                }
                tu1 tu1Var2 = (tu1) f31Var.k(i2 - 1);
                boolean zH = p5.H(tu1Var2);
                pu1 pu1Var = tu1Var2.d;
                x21 x21Var = pu1Var.f;
                if (!zH && !x21Var.c(xu1.j)) {
                    s61 s61VarD = tu1Var2.d();
                    if (s61VarD == null) {
                        throw hz1.h("Expected semantics node to have a coordinator.");
                    }
                    bm0 bm0VarS = to1.S(qk.m(s61VarD, true));
                    if (bm0VarS.a < bm0VarS.c && bm0VarS.b < bm0VarS.d) {
                        Object objG = pu1Var.f.g(ou1.e);
                        if (objG == null) {
                            objG = null;
                        }
                        od0 od0Var = (od0) objG;
                        Object objG2 = x21Var.g(xu1.w);
                        mr1 mr1Var = (mr1) (objG2 != null ? objG2 : null);
                        if (od0Var == null || mr1Var == null || ((Number) mr1Var.b.a()).floatValue() <= 0.0f) {
                            listI = tu1Var2.i(false, false);
                        } else {
                            int i3 = 1 + i;
                            nr1Var.k(new pr1(tu1Var2, i3, bm0VarS, s61VarD));
                            t(tu1Var2, i3, nr1Var);
                        }
                    }
                }
            }
        }
    }

    public static final Object u(long j, k kVar, qh1 qh1Var) {
        long jF;
        wg wgVar = f40.g;
        boolean z = j > 0;
        if (z) {
            long jE = f40.e(j, to1.V(999999L, j40.NANOSECONDS));
            jF = ((((int) jE) & 1) != 1 || f40.d(jE)) ? f40.f(jE, j40.MILLISECONDS) : jE >> 1;
        } else {
            if (z) {
                dk.n();
                return null;
            }
            jF = 0;
        }
        if (jF > 0) {
            return m(new g82(jF, qh1Var), kVar);
        }
        throw new f82("Timed out immediately", null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object v(long j, od0 od0Var, hv hvVar) throws Throwable {
        h82 h82Var;
        yl1 yl1Var;
        if (hvVar instanceof h82) {
            h82Var = (h82) hvVar;
            int i = h82Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                h82Var.k = i - Integer.MIN_VALUE;
            } else {
                h82Var = new h82(hvVar);
            }
        } else {
            h82Var = new h82(hvVar);
        }
        Object obj = h82Var.j;
        int i2 = h82Var.k;
        if (i2 == 0) {
            oa1.s(obj);
            if (j > 0) {
                yl1 yl1Var2 = new yl1();
                try {
                    h82Var.i = yl1Var2;
                    h82Var.k = 1;
                    g82 g82Var = new g82(j, h82Var);
                    yl1Var2.f = g82Var;
                    Object objM = m(g82Var, od0Var);
                    sw swVar = sw.f;
                    return objM == swVar ? swVar : objM;
                } catch (f82 e) {
                    e = e;
                    yl1Var = yl1Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yl1Var = h82Var.i;
        try {
            oa1.s(obj);
            return obj;
        } catch (f82 e2) {
            e = e2;
        }
        if (e.f != yl1Var.f) {
            throw e;
        }
        return null;
    }
}
