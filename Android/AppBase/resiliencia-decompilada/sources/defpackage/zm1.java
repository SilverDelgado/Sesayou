package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zm1 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final ii0 b;
    public String c;
    public hi0 d;
    public final mg e = new mg((byte) 3);
    public final p1 f;
    public iz0 g;
    public final boolean h;
    public final ke i;
    public final sk0 j;
    public xm1 k;

    public zm1(String str, ii0 ii0Var, String str2, gg0 gg0Var, iz0 iz0Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = ii0Var;
        this.c = str2;
        this.g = iz0Var;
        this.h = z;
        if (gg0Var != null) {
            this.f = gg0Var.c();
        } else {
            this.f = new p1((byte) 18);
        }
        if (z2) {
            this.j = new sk0((byte) 19);
            return;
        }
        if (z3) {
            ke keVar = new ke((byte) 12);
            this.i = keVar;
            iz0 iz0Var2 = z11.f;
            iz0Var2.getClass();
            if (iz0Var2.b.equals("multipart")) {
                keVar.h = iz0Var2;
            } else {
                h81.p(iz0Var2, "multipart != ");
                throw null;
            }
        }
    }

    public final void a(String str, String str2, boolean z) {
        sk0 sk0Var = this.j;
        if (z) {
            sk0Var.getClass();
            str.getClass();
            ((ArrayList) sk0Var.g).add(wg.a(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            ((ArrayList) sk0Var.h).add(wg.a(str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            return;
        }
        sk0Var.getClass();
        str.getClass();
        ((ArrayList) sk0Var.g).add(wg.a(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
        ((ArrayList) sk0Var.h).add(wg.a(str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
    }

    public final void b(String str, String str2, boolean z) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            p1 p1Var = this.f;
            if (z) {
                p1Var.k(str, str2);
                return;
            } else {
                p1Var.f(str, str2);
                return;
            }
        }
        try {
            Pattern pattern = iz0.d;
            this.g = qk.B(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e);
        }
    }

    public final void c(gg0 gg0Var, xm1 xm1Var) {
        ke keVar = this.i;
        keVar.getClass();
        xm1Var.getClass();
        if (gg0Var.a("Content-Type") != null) {
            dk.i("Unexpected header: Content-Type");
        } else if (gg0Var.a("Content-Length") != null) {
            dk.i("Unexpected header: Content-Length");
        } else {
            ((ArrayList) keVar.i).add(new y11(gg0Var, xm1Var));
        }
    }

    public final void d(String str, String str2, boolean z) {
        hi0 hi0Var;
        ii0 ii0Var = this.b;
        String str3 = this.c;
        if (str3 != null) {
            try {
                hi0Var = new hi0();
                hi0Var.c(ii0Var, str3);
            } catch (IllegalArgumentException unused) {
                hi0Var = null;
            }
            this.d = hi0Var;
            if (hi0Var == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(ii0Var);
                h81.l(sb, ", Relative: ", this.c);
                return;
            }
            this.c = null;
        }
        hi0 hi0Var2 = this.d;
        if (z) {
            hi0Var2.getClass();
            str.getClass();
            ArrayList arrayList = hi0Var2.g;
            if (arrayList == null) {
                arrayList = new ArrayList();
                hi0Var2.g = arrayList;
            }
            arrayList.add(wg.a(str, 0, 0, " \"'<>#&=", 211));
            ArrayList arrayList2 = hi0Var2.g;
            arrayList2.getClass();
            arrayList2.add(str2 != null ? wg.a(str2, 0, 0, " \"'<>#&=", 211) : null);
            return;
        }
        hi0Var2.getClass();
        str.getClass();
        ArrayList arrayList3 = hi0Var2.g;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            hi0Var2.g = arrayList3;
        }
        arrayList3.add(wg.a(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
        ArrayList arrayList4 = hi0Var2.g;
        arrayList4.getClass();
        arrayList4.add(str2 != null ? wg.a(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
    }
}
