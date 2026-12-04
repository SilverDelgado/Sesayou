package defpackage;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gk0 extends wg1 {
    public final boolean l;

    public gk0(String str, hk0 hk0Var) {
        super(str, hk0Var, 1);
        this.l = true;
    }

    @Override // defpackage.wg1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gk0) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.a.equals(serialDescriptor.b())) {
                gk0 gk0Var = (gk0) obj;
                if (gk0Var.l && Arrays.equals((SerialDescriptor[]) this.j.getValue(), (SerialDescriptor[]) gk0Var.j.getValue())) {
                    int iD = serialDescriptor.d();
                    int i = this.c;
                    if (i == iD) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (sm.d(i(i2).b(), serialDescriptor.i(i2).b()) && sm.d(i(i2).c(), serialDescriptor.i(i2).c())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean f() {
        return this.l;
    }

    @Override // defpackage.wg1
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
