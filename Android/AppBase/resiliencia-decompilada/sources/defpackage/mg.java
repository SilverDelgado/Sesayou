package defpackage;

import android.content.SharedPreferences;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.security.KeyStore;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mg implements qc1 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public mg(xb xbVar, k72 k72Var, List list, yz yzVar, aa0 aa0Var) {
        int i;
        xb xbVar2 = xbVar;
        k72 k72Var2 = k72Var;
        this.a = xbVar2;
        this.b = list;
        final byte b = 0;
        zc0 zc0Var = new zc0(this) { // from class: q11
            public final /* synthetic */ mg g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b2 = b;
                Object obj = null;
                int i2 = 1;
                mg mgVar = this.g;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) mgVar.e;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fA = ((pc1) obj2).a.a();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i2);
                                    float fA2 = ((pc1) obj3).a.a();
                                    if (Float.compare(fA, fA2) < 0) {
                                        obj2 = obj3;
                                        fA = fA2;
                                    }
                                    if (i2 != size) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        pc1 pc1Var = (pc1) obj;
                        return Float.valueOf(pc1Var != null ? pc1Var.a.a() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) mgVar.e;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC = ((pc1) obj4).a.i.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i2);
                                    float fC2 = ((pc1) obj5).a.i.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj4 = obj5;
                                        fC = fC2;
                                    }
                                    if (i2 != size2) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        pc1 pc1Var2 = (pc1) obj;
                        return Float.valueOf(pc1Var2 != null ? pc1Var2.a.i.c() : 0.0f);
                }
            }
        };
        rt0 rt0Var = rt0.g;
        this.c = to1.F(rt0Var, zc0Var);
        final byte b2 = 1;
        this.d = to1.F(rt0Var, new zc0(this) { // from class: q11
            public final /* synthetic */ mg g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b3 = b2;
                Object obj = null;
                int i2 = 1;
                mg mgVar = this.g;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) mgVar.e;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fA = ((pc1) obj2).a.a();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i2);
                                    float fA2 = ((pc1) obj3).a.a();
                                    if (Float.compare(fA, fA2) < 0) {
                                        obj2 = obj3;
                                        fA = fA2;
                                    }
                                    if (i2 != size) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        pc1 pc1Var = (pc1) obj;
                        return Float.valueOf(pc1Var != null ? pc1Var.a.a() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) mgVar.e;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC = ((pc1) obj4).a.i.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i2);
                                    float fC2 = ((pc1) obj5).a.i.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj4 = obj5;
                                        fC = fC2;
                                    }
                                    if (i2 != size2) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        pc1 pc1Var2 = (pc1) obj;
                        return Float.valueOf(pc1Var2 != null ? pc1Var2.a.i.c() : 0.0f);
                }
            }
        });
        tc1 tc1Var = k72Var2.b;
        xb xbVar3 = yb.a;
        ArrayList arrayList = xbVar2.i;
        String str = xbVar2.g;
        t50 t50Var = t50.f;
        List listT0 = arrayList != null ? oo.t0(arrayList, new u90((byte) 6)) : t50Var;
        ArrayList arrayList2 = new ArrayList();
        ze zeVar = new ze();
        int size = listT0.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            wb wbVar = (wb) listT0.get(i2);
            tc1 tc1VarA = tc1Var.a((tc1) wbVar.a);
            int i4 = wbVar.b;
            int i5 = wbVar.c;
            if (i4 > i5) {
                lk0.a("Reversed range is not supported");
            }
            while (i3 < i4 && !zeVar.isEmpty()) {
                wb wbVar2 = (wb) zeVar.last();
                listT0 = listT0;
                int i6 = wbVar2.c;
                t50Var = t50Var;
                Object obj = wbVar2.a;
                if (i4 < i6) {
                    arrayList2.add(new wb(i3, i4, obj));
                    i3 = i4;
                } else {
                    int i7 = size;
                    arrayList2.add(new wb(i3, i6, obj));
                    i3 = wbVar2.c;
                    while (!zeVar.isEmpty() && i3 == ((wb) zeVar.last()).c) {
                        zeVar.removeLast();
                    }
                    size = i7;
                }
            }
            List list2 = listT0;
            t50 t50Var2 = t50Var;
            int i8 = size;
            if (i3 < i4) {
                arrayList2.add(new wb(i3, i4, tc1Var));
                i3 = i4;
            }
            wb wbVar3 = (wb) zeVar.g();
            if (wbVar3 != null) {
                int i9 = wbVar3.c;
                Object obj2 = wbVar3.a;
                int i10 = wbVar3.b;
                if (i10 == i4 && i9 == i5) {
                    zeVar.removeLast();
                    zeVar.addLast(new wb(i4, i5, ((tc1) obj2).a(tc1VarA)));
                } else if (i10 == i9) {
                    arrayList2.add(new wb(i10, i9, obj2));
                    zeVar.removeLast();
                    zeVar.addLast(new wb(i4, i5, tc1VarA));
                } else {
                    if (i9 < i5) {
                        throw new IllegalArgumentException();
                    }
                    zeVar.addLast(new wb(i4, i5, ((tc1) obj2).a(tc1VarA)));
                }
            } else {
                zeVar.addLast(new wb(i4, i5, tc1VarA));
            }
            i2++;
            listT0 = list2;
            t50Var = t50Var2;
            size = i8;
        }
        t50 t50Var3 = t50Var;
        while (i3 <= str.length() && !zeVar.isEmpty()) {
            wb wbVar4 = (wb) zeVar.last();
            Object obj3 = wbVar4.a;
            int i11 = wbVar4.c;
            arrayList2.add(new wb(i3, i11, obj3));
            while (!zeVar.isEmpty() && i11 == ((wb) zeVar.last()).c) {
                zeVar.removeLast();
            }
            i3 = i11;
        }
        if (i3 < str.length()) {
            arrayList2.add(new wb(i3, str.length(), tc1Var));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new wb(0, 0, tc1Var));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int i12 = i;
        for (int size2 = arrayList2.size(); i12 < size2; size2 = size2) {
            wb wbVar5 = (wb) arrayList2.get(i12);
            int i13 = wbVar5.b;
            int i14 = wbVar5.c;
            String strSubstring = i13 != i14 ? str.substring(i13, i14) : "";
            List listA = yb.a(xbVar2, i13, i14, new q2((byte) 2));
            xb xbVar4 = new xb(strSubstring, listA == null ? t50Var3 : listA);
            tc1 tc1Var2 = (tc1) wbVar5.a;
            if (tc1Var2.b == 0) {
                tc1Var2 = new tc1(tc1Var2.a, tc1Var.b, tc1Var2.c, tc1Var2.d, tc1Var2.e, tc1Var2.f, tc1Var2.g, tc1Var2.h, tc1Var2.i);
            }
            k72 k72Var3 = new k72(k72Var2.a, tc1Var.a(tc1Var2));
            List list3 = xbVar4.f;
            List list4 = list3 == null ? t50Var3 : list3;
            List list5 = (List) this.b;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i15 = 0;
            while (i15 < size3) {
                wb wbVar6 = (wb) list5.get(i15);
                int i16 = wbVar6.b;
                tc1 tc1Var3 = tc1Var;
                int i17 = wbVar6.c;
                if (yb.b(i13, i14, i16, i17)) {
                    if (i13 > i16 || i17 > i14) {
                        lk0.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new wb(i16 - i13, i17 - i13, wbVar6.a));
                }
                i15++;
                list5 = list5;
                tc1Var = tc1Var3;
            }
            arrayList3.add(new pc1(new z7(strSubstring, k72Var3, list4, arrayList4, aa0Var, yzVar), i13, i14));
            i12++;
            xbVar2 = xbVar;
            k72Var2 = k72Var;
            str = str;
        }
        this.e = arrayList3;
    }

    @Override // defpackage.qc1
    public float a() {
        return ((Number) ((Lazy) this.c).getValue()).floatValue();
    }

    @Override // defpackage.qc1
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((pc1) arrayList.get(i)).a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qc1
    public float c() {
        return ((Number) ((Lazy) this.d).getValue()).floatValue();
    }

    public am d(lg lgVar, zc0 zc0Var) {
        int i;
        int i2;
        int i3;
        wl1 wl1Var = new wl1();
        wl1Var.f = -1;
        synchronized (this.a) {
            Throwable th = (Throwable) this.b;
            if (th != null) {
                lgVar.b(th);
                return o3.C;
            }
            rf rfVar = (rf) this.c;
            do {
                i = rfVar.get();
                i2 = i + 1;
            } while (!rfVar.compareAndSet(i, i2));
            byte b = 0;
            boolean z = (134217727 & i2) == 1;
            wl1Var.f = (i2 >>> 27) & 15;
            ((q21) this.d).a(lgVar);
            if (z) {
                try {
                    zc0Var.a();
                } catch (Throwable th2) {
                    synchronized (this.a) {
                        try {
                            if (((Throwable) this.b) == null) {
                                this.b = th2;
                                q21 q21Var = (q21) this.d;
                                Object[] objArr = q21Var.a;
                                int i4 = q21Var.b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    ((lg) objArr[i5]).b(th2);
                                }
                                ((q21) this.d).d();
                                rf rfVar2 = (rf) this.c;
                                do {
                                    i3 = rfVar2.get();
                                } while (!rfVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new c81(new kg(lgVar, this, wl1Var, b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi e(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        boolean[] zArr = (boolean[]) this.d;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.e;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(o(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.e = cArr2;
        return bidi;
    }

    public ed f() {
        Map mapUnmodifiableMap;
        ii0 ii0Var = (ii0) this.a;
        if (ii0Var == null) {
            dk.t("url == null");
            return null;
        }
        String str = (String) this.b;
        gg0 gg0VarM = ((p1) this.c).m();
        xm1 xm1Var = (xm1) this.d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
        byte[] bArr = cd2.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = u50.f;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new ed(ii0Var, str, gg0VarM, xm1Var, mapUnmodifiableMap);
    }

    public ol g(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            ol olVarA = ((nl) list.get(i)).a(type, annotationArr);
            if (olVarA != null) {
                return olVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((nl) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public boolean h(Cipher cipher) {
        String string = ((SharedPreferences) this.a).getString("datos", null);
        if (string == null) {
            return false;
        }
        try {
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(p02.S(string, ":", string), 2));
            bArrDoFinal.getClass();
            String str = new String(bArrDoFinal, in.a);
            this.d = p02.U(str, "\u0000");
            this.e = p02.S(str, "\u0000", str);
            ((zz1) this.b).h(null, xv1.i);
            return true;
        } catch (Exception unused) {
            j();
            return false;
        }
    }

    public void i(Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        String str = (String) this.d;
        if (str == null) {
            return;
        }
        String str2 = (String) this.e;
        if (str2 == null) {
            str2 = "";
        }
        byte[] bytes = hz1.m(str, "\u0000", str2).getBytes(in.a);
        bytes.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        ((SharedPreferences) this.a).edit().putString("datos", Base64.encodeToString(cipher.getIV(), 2) + ":" + Base64.encodeToString(bArrDoFinal, 2)).apply();
        ((zz1) this.b).h(null, xv1.i);
    }

    public void j() {
        this.d = null;
        this.e = null;
        ((SharedPreferences) this.a).edit().clear().apply();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("clave_datos");
        } catch (Exception unused) {
        }
        ((zz1) this.b).h(null, xv1.f);
    }

    public void k(kd0 kd0Var) {
        int i;
        synchronized (this.a) {
            try {
                q21 q21Var = (q21) this.d;
                this.d = (q21) this.e;
                this.e = q21Var;
                rf rfVar = (rf) this.c;
                do {
                    i = rfVar.get();
                } while (!rfVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = q21Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    kd0Var.k(q21Var.f(i3));
                }
                q21Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float l(int i, boolean z) {
        Layout layout = (Layout) this.a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float m(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.a;
        if (!z2) {
            return l(i, z);
        }
        int iA = yi.A(layout, i, z2);
        int lineStart = layout.getLineStart(iA);
        int lineEnd = layout.getLineEnd(iA);
        if (i != lineStart && i != lineEnd) {
            return l(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return l(i, z);
        }
        int iN = n(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(o(iN))) == -1;
        int iR = r(lineEnd, lineStart);
        int iO = o(iN);
        int i4 = lineStart - iO;
        int i5 = iR - iO;
        Bidi bidiE = e(iN);
        Bidi bidiCreateLineBidi = bidiE != null ? bidiE.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        oq0[] oq0VarArr = new oq0[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            oq0VarArr[i6] = new oq0(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, oq0VarArr, 0, runCount);
        if (i == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (oq0VarArr[i8].a == i) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            boolean z4 = (z || z3 == oq0VarArr[i3].c) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(iA);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(oq0VarArr[i3 - 1].a) : layout.getPrimaryHorizontal(oq0VarArr[i3 + 1].a);
            }
            return layout.getLineRight(iA);
        }
        int iR2 = i > iR ? r(i, lineStart) : i;
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (oq0VarArr[i9].b == iR2) {
                i2 = i9;
                break;
            }
            i9++;
        }
        boolean z5 = (z || z3 == oq0VarArr[i2].c) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(iA);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(oq0VarArr[i2 - 1].b) : layout.getPrimaryHorizontal(oq0VarArr[i2 + 1].b);
        }
        return layout.getLineRight(iA);
    }

    public int n(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        int iL = d91.l(arrayList, Integer.valueOf(i));
        int i2 = iL < 0 ? -(iL + 1) : iL + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int o(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.b).get(i - 1)).intValue();
    }

    public void p(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.d = str;
        this.e = str2;
        ((zz1) this.b).h(null, xv1.g);
    }

    public void q(String str, String str2) {
        str2.getClass();
        p1 p1Var = (p1) this.c;
        p1Var.getClass();
        np0.j(str);
        np0.k(str2, str);
        p1Var.x(str);
        p1Var.j(str, str2);
    }

    public int r(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.a).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((sm.j(cCharAt, 8192) < 0 || sm.j(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public void s(String str, xm1 xm1Var) {
        str.getClass();
        if (str.length() <= 0) {
            dk.i("method.isEmpty() == true");
            return;
        }
        if (xm1Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                dk.e(hz1.m("method ", str, " must have a request body."));
                return;
            }
        } else if (!wi2.z(str)) {
            dk.e(hz1.m("method ", str, " must not have a request body."));
            return;
        }
        this.b = str;
        this.d = xm1Var;
    }

    public jv t(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            jv jvVarA = ((iv) list.get(i)).a(type, annotationArr, annotationArr2, this);
            if (jvVarA != null) {
                return jvVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((iv) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public jv u(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            jv jvVarB = ((iv) list.get(i)).b(type, annotationArr, this);
            if (jvVarB != null) {
                return jvVarB;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((iv) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public void v(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.a).put(str, obj);
        zz1 zz1Var = (zz1) ((LinkedHashMap) this.c).get(str);
        if (zz1Var != null) {
            zz1Var.g(obj);
        }
        zz1 zz1Var2 = (zz1) ((LinkedHashMap) this.d).get(str);
        if (zz1Var2 != null) {
            zz1Var2.g(obj);
        }
    }

    public void w(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((iv) list.get(i)).getClass();
        }
    }

    public void x(Class cls, Object obj) {
        cls.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
        if (obj == null) {
            linkedHashMap.remove(cls);
            return;
        }
        if (linkedHashMap.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.e;
        Object objCast = cls.cast(obj);
        objCast.getClass();
        linkedHashMap2.put(cls, objCast);
    }

    public mg(byte b) {
        switch (b) {
            case 3:
                this.e = new LinkedHashMap();
                this.b = "GET";
                this.c = new p1((byte) 18);
                break;
            default:
                this.a = new Object();
                this.c = new rf(0);
                this.d = new q21();
                this.e = new q21();
                break;
        }
    }

    public mg(Map map) {
        map.getClass();
        this.a = new LinkedHashMap(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new v10(this, (byte) 2);
    }
}
