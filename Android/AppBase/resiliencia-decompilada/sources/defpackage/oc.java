package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class oc {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public oc(g3 g3Var, gh1 gh1Var, wk1 wk1Var) {
        List listJ;
        this.a = (byte) 2;
        this.c = g3Var;
        this.d = gh1Var;
        t50 t50Var = t50.f;
        this.e = t50Var;
        this.f = t50Var;
        this.g = new ArrayList();
        URI uriG = g3Var.f.g();
        if (uriG.getHost() == null) {
            listJ = cd2.j(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = g3Var.e.select(uriG);
            listJ = (listSelect == null || listSelect.isEmpty()) ? cd2.j(Proxy.NO_PROXY) : cd2.s(listSelect);
        }
        this.e = listJ;
        this.b = 0;
    }

    public static /* synthetic */ void m(oc ocVar, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = ocVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        ocVar.l(i, str, str2);
        throw null;
    }

    public void A(ColorStateList colorStateList) {
        nt ntVar = (nt) this.f;
        if (ntVar == null) {
            ntVar = new nt();
            this.f = ntVar;
        }
        ntVar.c = colorStateList;
        ntVar.b = true;
        b();
    }

    public void B(PorterDuff.Mode mode) {
        nt ntVar = (nt) this.f;
        if (ntVar == null) {
            ntVar = new nt();
            this.f = ntVar;
        }
        ntVar.d = mode;
        ntVar.a = true;
        b();
    }

    public int C() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.g;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public boolean D() {
        int iC = C();
        String str = (String) this.g;
        if (iC >= str.length() || iC == -1 || str.charAt(iC) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public void E(char c) {
        String str = (String) this.g;
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strK = k();
                this.b = i;
                if (sm.d(strK, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        String strT = tm0.T(tm0.k(c));
        int i2 = this.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        m(this, "Expected " + strT + ", but had '" + ((i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3))) + "' instead", i3, null, 4);
        throw null;
    }

    public int a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.f).append((char) (n(i + 3, charSequence) + (n(i, charSequence) << 12) + (n(i + 1, charSequence) << 8) + (n(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        m(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void b() {
        View view = (View) this.c;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((nt) this.e) != null) {
                nt ntVar = (nt) this.g;
                if (ntVar == null) {
                    ntVar = new nt();
                    this.g = ntVar;
                }
                ntVar.c = null;
                ntVar.b = false;
                ntVar.d = null;
                ntVar.a = false;
                WeakHashMap weakHashMap = we2.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    ntVar.b = true;
                    ntVar.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    ntVar.a = true;
                    ntVar.d = backgroundTintMode;
                }
                if (ntVar.b || ntVar.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fd.b;
                    jn1.i(background, ntVar, drawableState);
                    return;
                }
            }
            nt ntVar2 = (nt) this.f;
            if (ntVar2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fd.b;
                jn1.i(background, ntVar2, drawableState2);
            } else {
                nt ntVar3 = (nt) this.e;
                if (ntVar3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fd.b;
                    jn1.i(background, ntVar3, drawableState3);
                }
            }
        }
    }

    public boolean c() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.g;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public void d(String str, int i) {
        String str2 = (String) this.g;
        if (str2.length() - i < str.length()) {
            m(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                m(this, "Expected valid boolean literal prefix, but had '" + k() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public String e() {
        String string;
        StringBuilder sb = (StringBuilder) this.f;
        String str = (String) this.g;
        h('\"');
        int i = this.b;
        int iM = p02.M(str, '\"', i, 4);
        if (iM == -1) {
            k();
            int i2 = this.b;
            m(this, hz1.m("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        int i3 = i;
        while (i3 < iM) {
            if (str.charAt(i3) == '\\') {
                int iY = this.b;
                char cCharAt = str.charAt(i3);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iY, i3);
                        int iY2 = y(i3 + 1);
                        if (iY2 == -1) {
                            m(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA = iY2 + 1;
                        char cCharAt2 = str.charAt(iY2);
                        if (cCharAt2 == 'u') {
                            iA = a(iA, str);
                        } else {
                            char c = cCharAt2 < 'u' ? fn.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                m(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iY = y(iA);
                        if (iY == -1) {
                            m(this, "Unexpected EOF", iY, null, 4);
                            throw null;
                        }
                    } else {
                        i3++;
                        if (i3 >= str.length()) {
                            sb.append((CharSequence) str, iY, i3);
                            iY = y(i3);
                            if (iY == -1) {
                                m(this, "Unexpected EOF", iY, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i3);
                    }
                    i3 = iY;
                    z = true;
                    cCharAt = str.charAt(i3);
                }
                if (z) {
                    sb.append((CharSequence) str, iY, i3);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iY, i3).toString();
                }
                this.b = i3 + 1;
                return string;
            }
            i3++;
        }
        this.b = iM + 1;
        return str.substring(i, iM);
    }

    public byte f() {
        String str = (String) this.g;
        int i = this.b;
        while (i != -1 && i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return tm0.k(cCharAt);
            }
            i = i2;
        }
        this.b = str.length();
        return (byte) 10;
    }

    public byte g(byte b) {
        String str = (String) this.g;
        byte bF = f();
        if (bF == b) {
            return bF;
        }
        String strT = tm0.T(b);
        int i = this.b;
        int i2 = i > 0 ? i - 1 : i;
        m(this, "Expected " + strT + ", but had '" + ((i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2))) + "' instead", i2, null, 4);
        throw null;
    }

    public void h(char c) {
        int i = this.b;
        if (i == -1) {
            E(c);
            throw null;
        }
        String str = (String) this.g;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                E(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        E(c);
        throw null;
    }

    public long i() {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        double dPow;
        int iY = y(C());
        String str = (String) this.g;
        if (iY >= str.length() || iY == -1) {
            m(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iY) == '\"') {
            iY++;
            if (iY == str.length()) {
                m(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iY;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j2 = 0;
        long j3 = 0;
        while (true) {
            if (i == str.length()) {
                z2 = z;
                z3 = z5;
                break;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z;
                if (cCharAt == '-' && z5) {
                    if (i == iY) {
                        m(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z5) {
                    z3 = z5;
                    if (cCharAt != '-') {
                        if (tm0.k(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            m(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z3) {
                            j2 = (j2 * 10) + ((long) i3);
                        } else {
                            j3 = (j3 * 10) - ((long) i3);
                            if (j3 > 0) {
                                m(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z = z2;
                        z5 = z3;
                    } else {
                        if (i != iY) {
                            m(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z5 = z3;
                        z6 = true;
                    }
                } else {
                    if (i == iY) {
                        m(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z4 = true;
                }
            } else {
                if (i == iY) {
                    m(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iY;
        if (iY == i || (z6 && iY == i - 1)) {
            m(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z2) {
            if (!z7) {
                m(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i) != '\"') {
                m(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.b = i;
        long j4 = j3;
        if (z3) {
            double d = j4;
            if (!z4) {
                dPow = Math.pow(10.0d, -j2);
            } else {
                if (!z4) {
                    dk.n();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j2);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                m(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                m(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j = (long) d2;
        } else {
            j = j4;
        }
        if (z6) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        m(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public String j() {
        String str = (String) this.e;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.e = null;
        return str;
    }

    public String k() {
        String string;
        StringBuilder sb = (StringBuilder) this.f;
        String str = (String) this.g;
        String str2 = (String) this.e;
        if (str2 != null) {
            str2.getClass();
            this.e = null;
            return str2;
        }
        int iC = C();
        if (iC >= str.length() || iC == -1) {
            m(this, "EOF", iC, null, 4);
            throw null;
        }
        byte bK = tm0.k(str.charAt(iC));
        if (bK == 1) {
            return j();
        }
        if (bK != 0) {
            m(this, "Expected beginning of the string, but got " + str.charAt(iC), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (tm0.k(str.charAt(iC)) == 0) {
            iC++;
            if (iC >= str.length()) {
                sb.append((CharSequence) str, this.b, iC);
                int iY = y(iC);
                if (iY == -1) {
                    this.b = iC;
                    sb.append((CharSequence) str, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iC = iY;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str, i, iC);
            String string3 = sb.toString();
            sb.setLength(0);
            string = string3;
        } else {
            string = str.subSequence(i, iC).toString();
        }
        this.b = iC;
        return string;
    }

    public void l(int i, String str, String str2) {
        String strA = ((s7) this.d).a();
        String str3 = (String) this.g;
        str3.getClass();
        throw new eo0(tm0.u(i, str, strA, str2, ((co0) this.c).c ? tm0.G(i, str3).toString() : null));
    }

    public int n(int i, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public ColorStateList o() {
        nt ntVar = (nt) this.f;
        if (ntVar != null) {
            return (ColorStateList) ntVar.c;
        }
        return null;
    }

    public PorterDuff.Mode p() {
        nt ntVar = (nt) this.f;
        if (ntVar != null) {
            return (PorterDuff.Mode) ntVar.d;
        }
        return null;
    }

    public boolean q() {
        return this.b < ((List) this.e).size() || !((ArrayList) this.g).isEmpty();
    }

    public void r(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = (View) this.c;
        Context context = view.getContext();
        int[] iArr = kk1.z;
        ke keVarV = ke.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) keVarV.g;
        View view2 = (View) this.c;
        we2.e(view2, view2.getContext(), iArr, attributeSet, (TypedArray) keVarV.g, i);
        try {
            if (typedArray.hasValue(0)) {
                this.b = typedArray.getResourceId(0, -1);
                fd fdVar = (fd) this.d;
                Context context2 = view.getContext();
                int i2 = this.b;
                synchronized (fdVar) {
                    colorStateListG = fdVar.a.g(context2, i2);
                }
                if (colorStateListG != null) {
                    z(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(keVarV.i(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(c40.b(typedArray.getInt(2, -1), null));
            }
            keVarV.x();
        } catch (Throwable th) {
            keVarV.x();
            throw th;
        }
    }

    public j41 s(String str) {
        i41 i41Var;
        str.getClass();
        u22 u22Var = (u22) this.g;
        if (u22Var == null || (i41Var = (i41) u22Var.getValue()) == null) {
            return null;
        }
        int i = k41.j;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleD = i41Var.d(uri, (LinkedHashMap) this.e);
        if (bundleD == null) {
            return null;
        }
        return new j41((k41) this.c, bundleD, i41Var.l, i41Var.b(uri), false);
    }

    public void t() {
        this.b = -1;
        z(null);
        b();
    }

    public String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.g);
                sb.append("', currentPosition=");
                return hz1.o(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    public void u(int i) {
        ColorStateList colorStateListG;
        this.b = i;
        fd fdVar = (fd) this.d;
        if (fdVar != null) {
            Context context = ((View) this.c).getContext();
            synchronized (fdVar) {
                colorStateListG = fdVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        z(colorStateListG);
        b();
    }

    public String v(String str) {
        str.getClass();
        int i = this.b;
        try {
            if (f() == 6 && sm.d(x(), str)) {
                this.e = null;
                if (f() == 5) {
                    return x();
                }
            }
            return null;
        } finally {
            this.b = i;
            this.e = null;
        }
    }

    public byte w() {
        String str = (String) this.g;
        int i = this.b;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.b = iY;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iY);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iY;
                return tm0.k(cCharAt);
            }
            i = iY + 1;
        }
    }

    public String x() {
        if (w() != 1) {
            return null;
        }
        String strJ = j();
        this.e = strJ;
        return strJ;
    }

    public int y(int i) {
        if (i < ((String) this.g).length()) {
            return i;
        }
        return -1;
    }

    public void z(ColorStateList colorStateList) {
        if (colorStateList != null) {
            nt ntVar = (nt) this.e;
            if (ntVar == null) {
                ntVar = new nt();
                this.e = ntVar;
            }
            ntVar.c = colorStateList;
            ntVar.b = true;
        } else {
            this.e = null;
        }
        b();
    }

    public oc(k41 k41Var) {
        this.a = (byte) 1;
        this.c = k41Var;
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
    }

    public oc(View view) {
        this.a = (byte) 0;
        this.b = -1;
        this.c = view;
        this.d = fd.a();
    }

    public oc(String str, co0 co0Var) {
        this.a = (byte) 4;
        str.getClass();
        this.c = co0Var;
        this.d = new s7(co0Var);
        this.f = new StringBuilder();
        this.g = str;
    }

    public oc() {
        this.a = (byte) 3;
        this.c = new sg0[32];
        this.d = new float[32];
        this.e = new byte[32];
        y21 y21Var = jr1.a;
        this.f = new y21();
        this.g = new y21();
    }
}
