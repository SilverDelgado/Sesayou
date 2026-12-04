package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nh0 extends o32 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ th0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nh0(String str, th0 th0Var, int i, int i2, byte b) {
        super(str, true);
        this.e = b;
        this.f = th0Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.o32
    public final long a() {
        switch (this.e) {
            case 0:
                th0 th0Var = this.f;
                try {
                    th0Var.B.u(this.g, this.h, true);
                    break;
                } catch (IOException e) {
                    th0Var.b(2, 2, e);
                }
                return -1L;
            case 1:
                v01 v01Var = this.f.p;
                int i = this.h;
                v01Var.getClass();
                if (i == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.D.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                th0 th0Var2 = this.f;
                try {
                    int i2 = this.g;
                    int i3 = this.h;
                    if (i3 == 0) {
                        throw null;
                    }
                    th0Var2.B.v(i2, i3);
                    return -1L;
                } catch (IOException e2) {
                    th0Var2.b(2, 2, e2);
                }
                break;
        }
    }
}
