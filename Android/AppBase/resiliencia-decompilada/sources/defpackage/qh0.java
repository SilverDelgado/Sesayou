package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qh0 extends o32 {
    public final /* synthetic */ byte e = 1;
    public final /* synthetic */ th0 f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh0(String str, th0 th0Var, int i, List list, boolean z) {
        super(str, true);
        this.f = th0Var;
        this.g = i;
    }

    @Override // defpackage.o32
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.p.getClass();
                try {
                    this.f.B.v(this.g, 9);
                    synchronized (this.f) {
                        this.f.D.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.p.getClass();
                try {
                    this.f.B.v(this.g, 9);
                    synchronized (this.f) {
                        this.f.D.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh0(String str, th0 th0Var, int i, List list) {
        super(str, true);
        this.f = th0Var;
        this.g = i;
    }
}
