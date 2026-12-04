package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t41 {
    public final Context a;
    public final e41 b;
    public final g50 c;
    public final Activity d;
    public boolean e;
    public final vb0 f;
    public final boolean g;

    public t41(Context context) {
        context.getClass();
        this.a = context;
        this.b = new e41(this, new a41(this, (byte) 0));
        byte b = 1;
        this.c = new g50(context, (byte) 1);
        for (Object obj : pv1.u(context, new au0((byte) 8))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
                this.f = new vb0(this, (byte) 1);
                this.g = true;
                w51 w51Var = this.b.s;
                w51Var.a(new s41(w51Var));
                this.b.s.a(new s2(this.a));
                new u22(new a41(this, b));
            }
        }
        obj = null;
        this.d = (Activity) obj;
        this.f = new vb0(this, (byte) 1);
        this.g = true;
        w51 w51Var2 = this.b.s;
        w51Var2.a(new s41(w51Var2));
        this.b.s.a(new s2(this.a));
        new u22(new a41(this, b));
    }

    public final void a(String str, kd0 kd0Var) {
        kd0Var.getClass();
        e41 e41Var = this.b;
        e41Var.getClass();
        i51 i51VarA = sm.A(kd0Var);
        if (e41Var.c == null) {
            dk.u("Cannot navigate to ", str, ". Navigation graph has not been set for NavController ", e41Var, ".");
            return;
        }
        n41 n41VarI = e41Var.i();
        j41 j41VarD = n41VarI.d(str, true, n41VarI);
        if (j41VarD == null) {
            throw new IllegalArgumentException("Navigation destination that matches route " + str + " cannot be found in the navigation graph " + e41Var.c);
        }
        k41 k41Var = j41VarD.f;
        Bundle bundleA = k41Var.a(j41VarD.g);
        if (bundleA == null) {
            bundleA = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        }
        int i = k41.j;
        String str2 = (String) k41Var.g.f;
        Uri uri = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        uri.getClass();
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        e41Var.k(k41Var, bundleA, i51VarA);
    }
}
