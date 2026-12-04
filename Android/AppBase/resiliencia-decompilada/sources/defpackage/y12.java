package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y12 implements kp1 {
    public final qc0 f;

    public y12(qc0 qc0Var) {
        qc0Var.getClass();
        this.f = qc0Var;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.kp1
    public final mp1 U(String str) {
        b22 b22Var;
        int i;
        str.getClass();
        qc0 qc0Var = this.f;
        v01 v01Var = null;
        if (!qc0Var.isOpen()) {
            rc1.o("connection is closed", 21);
            throw null;
        }
        String upperCase = p02.W(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iM = 0;
            loop0: while (iM < length) {
                char cCharAt = upperCase.charAt(iM);
                if (sm.j(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iM2 = iM + 1;
                            if (upperCase.charAt(iM2) == '*') {
                                do {
                                    iM2 = p02.M(upperCase, '*', iM2 + 1, 4);
                                    if (iM2 < 0) {
                                        break loop0;
                                    }
                                    i = iM2 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iM = iM2 + 2;
                            }
                        }
                        i2 = iM;
                        break;
                    }
                    if (upperCase.charAt(iM + 1) != '-') {
                        i2 = iM;
                        break;
                    }
                    iM = p02.M(upperCase, '\n', iM + 2, 4);
                    if (iM < 0) {
                        break;
                    }
                }
                iM++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new c22(qc0Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    b22Var = null;
                } else if (!p02.J(upperCase, "EXCLUSIVE")) {
                    b22Var = !p02.J(upperCase, "IMMEDIATE") ? b22.j : b22.i;
                } else {
                    b22Var = b22.h;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    b22Var = null;
                } else {
                    b22Var = b22.f;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    b22Var = null;
                } else {
                    b22Var = b22.f;
                }
                break;
            case 81327:
                b22Var = (!strSubstring.equals("ROL") || p02.J(upperCase, " TO ")) ? null : b22.g;
                break;
            default:
                b22Var = null;
                break;
        }
        if (b22Var != null) {
            return new c22(qc0Var, str, b22Var);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (p02.J(p02.S(lowerCase, "journal_mode", ""), "=")) {
                v01Var = v01.x;
            }
        }
        if (v01Var != null) {
            return new c22(qc0Var, str, new d22(qc0Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new c22(qc0Var, str) : new d22(qc0Var, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // defpackage.kp1
    public final boolean t() {
        return this.f.t();
    }
}
