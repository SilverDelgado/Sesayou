package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nt {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public ot a() {
        return new ot(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(qn... qnVarArr) {
        if (!this.a) {
            dk.i("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(qnVarArr.length);
        for (qn qnVar : qnVarArr) {
            arrayList.add(qnVar.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            dk.i("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            dk.i("At least one cipher suite is required");
        }
    }

    public void d(k82... k82VarArr) {
        if (!this.a) {
            dk.i("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(k82VarArr.length);
        for (k82 k82Var : k82VarArr) {
            arrayList.add(k82Var.f);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.String[]] */
    public void e(String... strArr) {
        if (!this.a) {
            dk.i("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            dk.i("At least one TLS version is required");
        }
    }
}
