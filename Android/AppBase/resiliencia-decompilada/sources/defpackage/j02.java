package defpackage;

import java.util.ArrayList;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j02 extends tx implements Decoder, ls {
    public final mo0 r;
    public final vi2 s;
    public final oc t;
    public final sw0 u;
    public int v;

    public j02(mo0 mo0Var, vi2 vi2Var, oc ocVar, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.r = mo0Var;
        this.s = vi2Var;
        this.t = ocVar;
        this.u = mo0Var.b;
        this.v = -1;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final String A() {
        return this.t.j();
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final float B() {
        oc ocVar = this.t;
        String strK = ocVar.k();
        try {
            float f = Float.parseFloat(strK);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            oc.m(ocVar, tm0.I(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'float' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final double C() {
        oc ocVar = this.t;
        String strK = ocVar.k();
        try {
            double d = Double.parseDouble(strK);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            oc.m(ocVar, tm0.I(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'double' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final ls a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        mo0 mo0Var = this.r;
        vi2 vi2VarN = rc1.n(mo0Var, serialDescriptor);
        oc ocVar = this.t;
        s7 s7Var = (s7) ocVar.d;
        int i = s7Var.b + 1;
        s7Var.b = i;
        if (i == ((Object[]) s7Var.d).length) {
            s7Var.d();
        }
        ((Object[]) s7Var.d)[i] = serialDescriptor;
        ocVar.h(vi2VarN.f);
        if (ocVar.w() == 4) {
            oc.m(ocVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = vi2VarN.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new j02(mo0Var, vi2VarN, ocVar, serialDescriptor);
        }
        return this.s == vi2VarN ? this : new j02(mo0Var, vi2VarN, ocVar, serialDescriptor);
    }

    @Override // defpackage.tx, defpackage.ls
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor.d() == 0 && vy0.D(this.r, serialDescriptor)) {
            while (k(serialDescriptor) != -1) {
            }
        }
        oc ocVar = this.t;
        if (ocVar.D()) {
            tm0.C(ocVar, "");
            throw null;
        }
        ocVar.h(this.s.g);
        s7 s7Var = (s7) ocVar.d;
        int i = s7Var.b;
        int[] iArr = (int[]) s7Var.e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            s7Var.b = i;
        }
        if (i != -1) {
            s7Var.b = i - 1;
        }
    }

    @Override // defpackage.ls
    public final sw0 c() {
        return this.u;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final long d() {
        return this.t.i();
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final boolean f() {
        boolean z;
        boolean z2;
        oc ocVar = this.t;
        int iC = ocVar.C();
        String str = (String) ocVar.g;
        if (iC == str.length()) {
            oc.m(ocVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iC) == '\"') {
            iC++;
            z = true;
        } else {
            z = false;
        }
        int iY = ocVar.y(iC);
        if (iY >= str.length() || iY == -1) {
            oc.m(ocVar, "EOF", 0, null, 6);
            throw null;
        }
        int i = iY + 1;
        int iCharAt = str.charAt(iY) | ' ';
        if (iCharAt == 102) {
            ocVar.d("alse", i);
            z2 = false;
        } else {
            if (iCharAt != 116) {
                oc.m(ocVar, "Expected valid boolean literal prefix, but had '" + ocVar.k() + '\'', 0, null, 6);
                throw null;
            }
            ocVar.d("rue", i);
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (ocVar.b == str.length()) {
            oc.m(ocVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(ocVar.b) == '\"') {
            ocVar.b++;
            return z2;
        }
        oc.m(ocVar, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final boolean h() {
        boolean z;
        oc ocVar = this.t;
        int iY = ocVar.y(ocVar.C());
        String str = (String) ocVar.g;
        int length = str.length() - iY;
        if (length >= 4 && iY != -1) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    if (length <= 4 || tm0.k(str.charAt(iY + 4)) != 0) {
                        ocVar.b = iY + 4;
                        z = true;
                        break;
                    }
                } else if ("null".charAt(i) == str.charAt(iY + i)) {
                    i++;
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        return !z;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final char i() {
        oc ocVar = this.t;
        String strK = ocVar.k();
        if (strK.length() == 1) {
            return strK.charAt(0);
        }
        oc.m(ocVar, hz1.l("Expected single char, but got '", strK, '\''), 0, null, 6);
        throw null;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final int j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        oc ocVar = this.t;
        String strJ = ocVar.j();
        String strConcat = " at path ".concat(((s7) ocVar.d).a());
        strJ.getClass();
        int iW = vy0.w(serialDescriptor, this.r, strJ);
        if (iW != -3) {
            return iW;
        }
        throw new wv1(serialDescriptor.b() + " does not contain element with name '" + strJ + '\'' + strConcat);
    }

    @Override // defpackage.ls
    public final int k(SerialDescriptor serialDescriptor) {
        oc ocVar = this.t;
        s7 s7Var = (s7) ocVar.d;
        serialDescriptor.getClass();
        vi2 vi2Var = this.s;
        int iOrdinal = vi2Var.ordinal();
        boolean zD = false;
        int i = -1;
        if (iOrdinal == 0) {
            boolean zD2 = ocVar.D();
            while (true) {
                if (!ocVar.c()) {
                    if (!zD2) {
                        break;
                    }
                    tm0.C(ocVar, "object");
                    throw null;
                }
                String strE = ocVar.e();
                ocVar.h(':');
                mo0 mo0Var = this.r;
                int iW = vy0.w(serialDescriptor, mo0Var, strE);
                if (iW != -3) {
                    i = iW;
                    break;
                }
                if (!vy0.D(mo0Var, serialDescriptor)) {
                    int i2 = s7Var.b;
                    int[] iArr = (int[]) s7Var.e;
                    if (iArr[i2] == -2) {
                        iArr[i2] = -1;
                        i2--;
                        s7Var.b = i2;
                    }
                    if (i2 != -1) {
                        s7Var.b = i2 - 1;
                    }
                    String string = ((String) ocVar.g).subSequence(0, ocVar.b).toString();
                    string.getClass();
                    ocVar.l(string.lastIndexOf(strE, string.length() - 1), hz1.l("Encountered an unknown key '", strE, '\''), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                byte bW = ocVar.w();
                if (bW == 8 || bW == 6) {
                    while (true) {
                        byte bW2 = ocVar.w();
                        if (bW2 == 1) {
                            ocVar.e();
                        } else {
                            if (bW2 == 8 || bW2 == 6) {
                                arrayList.add(Byte.valueOf(bW2));
                            } else if (bW2 == 9) {
                                if (((Number) oo.m0(arrayList)).byteValue() != 8) {
                                    oc.m(ocVar, "found ] instead of }", 0, null, 6);
                                    throw null;
                                }
                                to.b0(arrayList);
                            } else if (bW2 == 7) {
                                if (((Number) oo.m0(arrayList)).byteValue() != 6) {
                                    oc.m(ocVar, "found } instead of ]", 0, null, 6);
                                    throw null;
                                }
                                to.b0(arrayList);
                            } else if (bW2 == 10) {
                                oc.m(ocVar, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                throw null;
                            }
                            ocVar.f();
                            if (arrayList.size() == 0) {
                                break;
                            }
                        }
                    }
                } else {
                    ocVar.k();
                }
                zD2 = ocVar.D();
            }
        } else if (iOrdinal != 2) {
            boolean zD3 = ocVar.D();
            if (ocVar.c()) {
                int i3 = this.v;
                if (i3 != -1 && !zD3) {
                    oc.m(ocVar, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i = i3 + 1;
                this.v = i;
            } else if (zD3) {
                tm0.C(ocVar, "array");
                throw null;
            }
        } else {
            int i4 = this.v;
            boolean z = i4 % 2 != 0;
            if (!z) {
                ocVar.h(':');
            } else if (i4 != -1) {
                zD = ocVar.D();
            }
            if (ocVar.c()) {
                if (z) {
                    int i5 = this.v;
                    int i6 = ocVar.b;
                    if (i5 == -1) {
                        if (zD) {
                            oc.m(ocVar, "Unexpected leading comma", i6, null, 4);
                            throw null;
                        }
                    } else if (!zD) {
                        oc.m(ocVar, "Expected comma after the key-value pair", i6, null, 4);
                        throw null;
                    }
                }
                i = this.v + 1;
                this.v = i;
            } else if (zD) {
                tm0.C(ocVar, "object");
                throw null;
            }
        }
        if (vi2Var != vi2.MAP) {
            ((int[]) s7Var.e)[s7Var.b] = i;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0144, please report this as an issue */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object l(KSerializer kSerializer) {
        String message;
        String strA;
        mo0 mo0Var = this.r;
        oc ocVar = this.t;
        s7 s7Var = (s7) ocVar.d;
        kSerializer.getClass();
        try {
            if (!(kSerializer instanceof oh1)) {
                return kSerializer.deserialize(this);
            }
            String strV = ocVar.v(ib1.d(((oh1) kSerializer).getDescriptor(), mo0Var));
            if (strV != null) {
                try {
                    ec1.h((oh1) kSerializer, this, strV);
                    throw null;
                } catch (wv1 e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    int iM = p02.M(message2, '\n', 0, 6);
                    if (iM != -1) {
                        message2 = message2.substring(0, iM);
                    }
                    if (p02.K(message2, ".")) {
                        message2 = message2.substring(0, message2.length() - ".".length());
                    }
                    String message3 = e.getMessage();
                    message3.getClass();
                    String strSubstring = "";
                    int iM2 = p02.M(message3, '\n', 0, 6);
                    if (iM2 != -1) {
                        strSubstring = message3.substring(iM2 + 1, message3.length());
                    }
                    oc.m(ocVar, message2, 0, strSubstring, 2);
                    throw null;
                }
            }
            String strD = ib1.d(((oh1) kSerializer).getDescriptor(), mo0Var);
            go0 go0VarU0 = u0();
            String strB = ((oh1) kSerializer).getDescriptor().b();
            if (!(go0VarU0 instanceof to0)) {
                throw new eo0(tm0.u(-1, "Expected " + bm1.a(to0.class).c() + ", but had " + bm1.a(go0VarU0.getClass()).c() + " as the serialized body of " + strB, s7Var.a(), null, mo0Var.a.c ? tm0.G(-1, go0VarU0.toString()).toString() : null));
            }
            to0 to0Var = (to0) go0VarU0;
            go0 go0Var = (go0) to0Var.get(strD);
            if (go0Var != null) {
                xo0 xo0VarA = ho0.a(go0Var);
                strA = xo0VarA instanceof qo0 ? null : xo0VarA.a();
            }
            try {
                ec1.h((oh1) kSerializer, this, strA);
                throw null;
            } catch (wv1 e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw new eo0(tm0.u(-1, message4, null, null, mo0Var.a.c ? tm0.G(-1, to0Var.toString()).toString() : null));
            }
            message = e.getMessage();
            message.getClass();
            if (p02.J(message, "at path")) {
                throw e;
            }
            throw new l01(e.getMessage() + " at path: " + s7Var.a(), e, e.f, e.g);
        } catch (l01 e3) {
            message = e3.getMessage();
            message.getClass();
            if (p02.J(message, "at path")) {
                throw e3;
            }
            throw new l01(e3.getMessage() + " at path: " + s7Var.a(), e3, e3.f, e3.g);
        }
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final Decoder o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return l02.a(serialDescriptor) ? new do0(this.t, this.r) : this;
    }

    @Override // defpackage.tx, defpackage.ls
    public final Object s(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        s7 s7Var = (s7) this.t.d;
        serialDescriptor.getClass();
        kSerializer.getClass();
        boolean z = this.s == vi2.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) s7Var.e;
            int i2 = s7Var.b;
            if (iArr[i2] == -2) {
                ((Object[]) s7Var.d)[i2] = o3.X;
            }
        }
        Object objL = l(kSerializer);
        if (z) {
            int[] iArr2 = (int[]) s7Var.e;
            int i3 = s7Var.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                s7Var.b = i4;
                if (i4 == ((Object[]) s7Var.d).length) {
                    s7Var.d();
                }
            }
            Object[] objArr = (Object[]) s7Var.d;
            int i5 = s7Var.b;
            objArr[i5] = ((co0) s7Var.c).c ? objL : o3.W;
            ((int[]) s7Var.e)[i5] = -2;
        }
        return objL;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final int u() {
        oc ocVar = this.t;
        long jI = ocVar.i();
        int i = (int) jI;
        if (jI == i) {
            return i;
        }
        oc.m(ocVar, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    public final go0 u0() {
        return new m3(this.r.a, this.t).h();
    }

    public final wn0 v0() {
        return this.r;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final byte y() {
        oc ocVar = this.t;
        long jI = ocVar.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        oc.m(ocVar, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final short z() {
        oc ocVar = this.t;
        long jI = ocVar.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        oc.m(ocVar, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }
}
