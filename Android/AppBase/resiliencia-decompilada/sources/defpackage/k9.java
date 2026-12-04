package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.textclassifier.TextClassification;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k9 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k9(b41 b41Var, w31 w31Var, boolean z) {
        this.f = (byte) 12;
        this.g = b41Var;
        this.h = w31Var;
    }

    /* JADX WARN: Code duplicated, block: B:221:0x04da  */
    /* JADX WARN: Code duplicated, block: B:227:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:253:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac A[LOOP:0: B:59:0x0177->B:69:0x01ac, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [gv] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3, types: [o71] */
    @Override // defpackage.zc0
    public final Object a() {
        o71 o71Var;
        List listQ0;
        ox1 ox1VarC;
        String[] strArrNames;
        long j;
        x62 x62VarD;
        bu0 bu0Var;
        xb xbVar;
        ?? o71Var2 = 0;
        Object next = null;
        Iterable iterableL = null;
        switch (this.f) {
            case 0:
                ((yl1) this.g).f = ((zc0) this.h).a();
                return nc2.a;
            case 1:
                ((um) this.g).c(this.h);
                return nc2.a;
            case 2:
                tg tgVar = (tg) this.g;
                fr0 fr0Var = (fr0) this.h;
                tgVar.z = tgVar.u.a(fr0Var.f.d(), fr0Var.getLayoutDirection(), fr0Var);
                return nc2.a;
            case 3:
                i62 i62Var = (i62) this.g;
                d31 d31Var = (d31) this.h;
                if (!d72.b(i62Var.b, ((i62) d31Var.getValue()).b) || !sm.d(i62Var.c, ((i62) d31Var.getValue()).c)) {
                    d31Var.setValue(i62Var);
                }
                return nc2.a;
            case 4:
                qs qsVar = (qs) this.g;
                Object obj = this.h;
                he0 he0Var = qsVar.f;
                px1 px1Var = he0Var.c;
                ox1 ox1VarC2 = px1Var.c();
                int i = 0;
                while (true) {
                    try {
                        if (i < px1Var.g) {
                            if (ox1VarC2.l(i)) {
                                Object objN = ox1VarC2.n(i);
                                if (objN != obj) {
                                    le0 le0Var = objN instanceof le0 ? (le0) objN : null;
                                    if ((le0Var != null ? le0Var.a : null) == obj) {
                                    }
                                }
                                o71 o71Var3 = new o71(i, null);
                                ox1VarC2.c();
                                o71Var = o71Var3;
                                if (o71Var != 0) {
                                    int i2 = o71Var.a;
                                    Integer num = o71Var.b;
                                    ox1VarC = px1Var.c();
                                    try {
                                        ArrayList arrayListP = np0.P(ox1VarC, i2, num);
                                        ox1VarC.c();
                                        listQ0 = oo.q0(arrayListP, he0Var.E());
                                    } catch (Throwable th) {
                                        ox1VarC.c();
                                        throw th;
                                    }
                                } else {
                                    listQ0 = t50.f;
                                }
                                return new vr(listQ0, he0Var.C);
                            }
                            int[] iArr = ox1VarC2.b;
                            int i3 = i + 1;
                            int iD = (i3 < ox1VarC2.c ? iArr[(i3 * 5) + 4] : ox1VarC2.e) - rx1.d(iArr, i);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= iD) {
                                    i = i3;
                                } else {
                                    Object objH = ox1VarC2.h(i, i4);
                                    if (objH != obj) {
                                        le0 le0Var2 = objH instanceof le0 ? (le0) objH : null;
                                        if ((le0Var2 != null ? le0Var2.a : null) != obj) {
                                            i4++;
                                        }
                                    }
                                    o71Var2 = new o71(i, Integer.valueOf(i4));
                                }
                            }
                        }
                        ox1VarC2.c();
                        o71Var = o71Var2;
                        if (o71Var != 0) {
                            int i5 = o71Var.a;
                            Integer num2 = o71Var.b;
                            ox1VarC = px1Var.c();
                            ArrayList arrayListP2 = np0.P(ox1VarC, i5, num2);
                            ox1VarC.c();
                            listQ0 = oo.q0(arrayListP2, he0Var.E());
                        } else {
                            listQ0 = t50.f;
                        }
                        return new vr(listQ0, he0Var.C);
                    } catch (Throwable th2) {
                        ox1VarC2.c();
                        throw th2;
                    }
                }
            case 5:
                return new xl0(d91.P(((b42) this.g).h((lq0) ((zc0) this.h).a())));
            case 6:
                ((i42) this.g).d.k((ch) this.h);
                return nc2.a;
            case 7:
                ((y00) this.g).e((w31) this.h, false);
                return nc2.a;
            case EstadoUi.Error.$stable /* 8 */:
                o60 o60Var = (o60) this.g;
                String str = (String) this.h;
                Enum[] enumArr = o60Var.a;
                l60 l60Var = new l60(str, enumArr.length);
                for (Enum r0 : enumArr) {
                    l60Var.j(r0.name(), false);
                }
                return l60Var;
            case 9:
                ((yl1) this.g).f = wa2.i((x90) this.h, nf1.a);
                return nc2.a;
            case 10:
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.g;
                mo0 mo0Var = (mo0) this.h;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                vy0.J(mo0Var, serialDescriptor);
                int iD2 = serialDescriptor.d();
                for (int i6 = 0; i6 < iD2; i6++) {
                    List listH = serialDescriptor.h(i6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listH) {
                        if (obj2 instanceof po0) {
                            arrayList.add(obj2);
                        }
                    }
                    po0 po0Var = (po0) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (po0Var != null && (strArrNames = po0Var.names()) != null) {
                        for (String str2 : strArrNames) {
                            String str3 = sm.d(serialDescriptor.c(), uv1.b) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str2)) {
                                throw new eo0(tm0.u(-1, "The suggested name '" + str2 + "' for " + str3 + ' ' + serialDescriptor.e(i6) + " is already one of the names for " + str3 + ' ' + serialDescriptor.e(((Number) qy0.I(str2, linkedHashMap)).intValue()) + " in " + serialDescriptor, null, null, null));
                            }
                            linkedHashMap.put(str2, Integer.valueOf(i6));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? u50.f : linkedHashMap;
            case 11:
                return new pt0((aq1) this.g, u50.f, (yp1) this.h);
            case 12:
                b41 b41Var = (b41) this.g;
                w31 w31Var = (w31) this.h;
                w31Var.getClass();
                synchronized (b41Var.a) {
                    try {
                        zz1 zz1Var = b41Var.b;
                        Iterable iterable = (Iterable) zz1Var.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : iterable) {
                            if (sm.d((w31) obj3, w31Var)) {
                                zz1Var.h(null, arrayList2);
                            } else {
                                arrayList2.add(obj3);
                            }
                        }
                        zz1Var.h(null, arrayList2);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return nc2.a;
            case 13:
                v41 v41Var = (v41) this.g;
                d31 d31Var2 = (d31) this.h;
                v41Var.f(((List) d31Var2.getValue()).size() > 1);
                x31 x31Var = new x31((w31) oo.n0((List) d31Var2.getValue()));
                List list = (List) d31Var2.getValue();
                list.getClass();
                int size = list.size() - 1;
                if (size < 0) {
                    size = 0;
                }
                if (size < 0) {
                    dk.e(hz1.j(size, "Requested element count ", " is less than zero."));
                } else if (size == 0) {
                    iterableL = t50.f;
                } else if (size >= list.size()) {
                    iterableL = oo.v0(list);
                } else if (size == 1) {
                    list.getClass();
                    if (list instanceof List) {
                        next = oo.g0(list);
                    } else {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            h81.h("Collection is empty.");
                        }
                    }
                    iterableL = d91.C(next);
                } else {
                    ArrayList arrayList3 = new ArrayList(size);
                    Iterator it2 = list.iterator();
                    int i7 = 0;
                    while (it2.hasNext()) {
                        arrayList3.add(it2.next());
                        i7++;
                        if (i7 == size) {
                            iterableL = d91.L(arrayList3);
                        }
                    }
                    iterableL = d91.L(arrayList3);
                }
                List listR0 = oo.r0(iterableL);
                ArrayList arrayList4 = new ArrayList(listR0.size());
                int size2 = listR0.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    arrayList4.add(new x31((w31) listR0.get(i8)));
                }
                t50 t50Var = t50.f;
                v41Var.a = x31Var;
                v41Var.b = arrayList4;
                v41Var.c = t50Var;
                a4 a4Var = v41Var.e;
                if (a4Var != null) {
                    ((r51) a4Var.g).d(v41Var);
                }
                return nc2.a;
            case 14:
                bg2 bg2Var = (bg2) this.g;
                t41 t41Var = (t41) this.h;
                bg2Var.getClass();
                wi2.v(to1.B(bg2Var), null, new ag2(bg2Var, null), 3);
                t41Var.a("login", new au0((byte) 17));
                return nc2.a;
            case ab1.f /* 15 */:
                ke keVar = (ke) this.g;
                fl1 fl1Var = (fl1) this.h;
                if (((rf) keVar.g).get() == 0) {
                    fl1Var.a();
                }
                return nc2.a;
            case 16:
                y21 y21Var = (y21) this.g;
                ss ssVar = (ss) this.h;
                Object[] objArr = y21Var.b;
                long[] jArr = y21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j2 = jArr[i9];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((255 & j2) < 128) {
                                    ssVar.z(objArr[(i9 << 3) + i11]);
                                }
                                j2 >>= 8;
                            }
                            if (i10 == 8) {
                                if (i9 != length) {
                                    i9++;
                                }
                            }
                        } else if (i9 != length) {
                            i9++;
                        }
                    }
                }
                return nc2.a;
            case 17:
                Context context = (Context) this.g;
                TextClassification textClassification = (TextClassification) this.h;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        activity.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Log.e("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                    }
                    break;
                } else {
                    activity.send();
                }
                return nc2.a;
            case 18:
                wi2.v((rw) this.g, null, new cy(this.h, (gv) o71Var2, (byte) 10), 1);
                return nc2.a;
            default:
                a62 a62Var = (a62) this.g;
                long j3 = ((fm0) ((d31) this.h).getValue()).a;
                x71 x71VarG = a62Var.g();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (x71VarG != null) {
                    long j4 = x71VarG.a;
                    xb xbVarK = a62Var.k();
                    if (xbVarK != null && xbVarK.g.length() != 0) {
                        rf0 rf0Var = (rf0) a62Var.r.getValue();
                        int i12 = rf0Var == null ? -1 : d62.a[rf0Var.ordinal()];
                        if (i12 != -1) {
                            if (i12 == 1 || i12 == 2) {
                                long j5 = a62Var.l().b;
                                int i13 = d72.c;
                                j = j5 >> 32;
                            } else {
                                if (i12 != 3) {
                                    dk.n();
                                    return null;
                                }
                                long j6 = a62Var.l().b;
                                int i14 = d72.c;
                                j = j6 & 4294967295L;
                            }
                            int i15 = (int) j;
                            bu0 bu0Var2 = a62Var.d;
                            if (bu0Var2 != null && (x62VarD = bu0Var2.d()) != null && (bu0Var = a62Var.d) != null && (xbVar = bu0Var.a.a) != null) {
                                int iM = za1.m(a62Var.b.r(i15), 0, xbVar.g.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (x62VarD.d(j4) >> 32));
                                w62 w62Var = x62VarD.a;
                                p11 p11Var = w62Var.b;
                                int iD3 = p11Var.d(iM);
                                float fD = w62Var.d(iD3);
                                float fE = w62Var.e(iD3);
                                float fL = za1.l(fIntBitsToFloat, Math.min(fD, fE), Math.max(fD, fE));
                                if (fm0.a(j3, 0L) || Math.abs(fIntBitsToFloat - fL) <= ((int) (j3 >> 32)) / 2) {
                                    float f = p11Var.f(iD3);
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fL)) << 32) | (((long) Float.floatToRawIntBits(((p11Var.b(iD3) - f) / 2.0f) + f)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new x71(jFloatToRawIntBits);
        }
    }

    public /* synthetic */ k9(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }
}
