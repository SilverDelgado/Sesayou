package defpackage;

import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bd1 extends t61 {
    public final Method b;
    public final int c;
    public final String d;
    public final boolean e;

    public bd1(Method method, int i, String str, boolean z) {
        super((byte) 1);
        this.b = method;
        this.c = i;
        Objects.requireNonNull(str, "name == null");
        this.d = str;
        this.e = z;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) throws EOFException {
        String strF;
        String str = this.d;
        if (obj == null) {
            throw vy0.K(this.b, this.c, hz1.m("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String string = obj.toString();
        if (zm1Var.c == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strF = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z = this.e;
            int i = 47;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                ek ekVar = new ek();
                ekVar.b0(0, iCharCount, string);
                ek ekVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (ekVar2 == null) {
                                ekVar2 = new ek();
                            }
                            ekVar2.d0(iCodePointAt2);
                            while (!ekVar2.v()) {
                                byte b = ekVar2.readByte();
                                ekVar.W(37);
                                char[] cArr = zm1.l;
                                ekVar.W(cArr[((b & 255) >> 4) & 15]);
                                ekVar.W(cArr[b & 15]);
                            }
                        } else {
                            ekVar.d0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                }
                strF = ekVar.F();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = zm1Var.c.replace("{" + str + "}", strF);
        if (zm1.m.matcher(strReplace).matches()) {
            dk.i("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        } else {
            zm1Var.c = strReplace;
        }
    }
}
