package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xc1 extends t61 {
    public final /* synthetic */ byte b;
    public final String c;
    public final boolean d;

    /* JADX WARN: Illegal instructions before constructor call */
    public xc1(String str, boolean z, byte b) {
        this.b = b;
        byte b2 = 1;
        switch (b) {
            case 1:
                super(b2);
                Objects.requireNonNull(str, "name == null");
                this.c = str;
                this.d = z;
                break;
            case 2:
                super(b2);
                Objects.requireNonNull(str, "name == null");
                this.c = str;
                this.d = z;
                break;
            default:
                super(b2);
                Objects.requireNonNull(str, "name == null");
                this.c = str;
                this.d = z;
                break;
        }
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        String string;
        String string2;
        String string3;
        byte b = this.b;
        boolean z = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                if (obj != null && (string = obj.toString()) != null) {
                    zm1Var.a(str, string, z);
                }
                break;
            case 1:
                if (obj != null && (string2 = obj.toString()) != null) {
                    zm1Var.b(str, string2, z);
                }
                break;
            default:
                if (obj != null && (string3 = obj.toString()) != null) {
                    zm1Var.d(str, string3, z);
                }
                break;
        }
    }
}
