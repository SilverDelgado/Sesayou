package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rk0 {
    public final /* synthetic */ byte a;
    public final sg0 b;
    public final sg0 c;
    public final sg0 d;
    public final sg0 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public rk0(rk0[] rk0VarArr) {
        byte b = 0;
        this.a = (byte) 0;
        this.f = rk0VarArr;
        int length = rk0VarArr.length;
        sg0[] sg0VarArr = new sg0[length];
        for (int i = 0; i < length; i++) {
            sg0VarArr[i] = ((rk0[]) this.f)[i].b();
        }
        byte b2 = 1;
        this.b = new sg0(new me2(sg0VarArr, b), (byte) 1);
        int length2 = ((rk0[]) this.f).length;
        sg0[] sg0VarArr2 = new sg0[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            sg0VarArr2[i2] = ((rk0[]) this.f)[i2].d();
        }
        this.c = new sg0(new rg0(sg0VarArr2, b), (byte) 0);
        int length3 = ((rk0[]) this.f).length;
        sg0[] sg0VarArr3 = new sg0[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            sg0VarArr3[i3] = ((rk0[]) this.f)[i3].c();
        }
        this.d = new sg0(new me2(sg0VarArr3, b2), (byte) 1);
        int length4 = ((rk0[]) this.f).length;
        sg0[] sg0VarArr4 = new sg0[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            sg0VarArr4[i4] = ((rk0[]) this.f)[i4].a();
        }
        this.e = new sg0(new rg0(sg0VarArr4, b2), (byte) 0);
    }

    public final sg0 a() {
        byte b = this.a;
        return this.e;
    }

    public final sg0 b() {
        byte b = this.a;
        return this.b;
    }

    public final sg0 c() {
        byte b = this.a;
        return this.d;
    }

    public final sg0 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "innermostOf(");
                int i = 0;
                for (rk0 rk0Var : (rk0[]) obj) {
                    i++;
                    if (i > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    u71.g(sb, rk0Var, null);
                }
                sb.append((CharSequence) ")");
                return sb.toString();
            default:
                return hz1.l("RectRulers(", (String) obj, ')');
        }
    }

    public rk0(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new sg0(null, (byte) 1);
        this.c = new sg0(null, (byte) 0);
        this.d = new sg0(null, (byte) 1);
        this.e = new sg0(null, (byte) 0);
    }
}
