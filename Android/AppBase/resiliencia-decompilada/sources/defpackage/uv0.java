package defpackage;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv0 implements SerialDescriptor {
    public final SerialDescriptor a;

    public uv0(SerialDescriptor serialDescriptor) {
        this.a = serialDescriptor;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        str.getClass();
        Integer numG = w02.G(str);
        if (numG != null) {
            return numG.intValue();
        }
        dk.i(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final t61 c() {
        return y02.c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return 1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv0)) {
            return false;
        }
        uv0 uv0Var = (uv0) obj;
        return sm.d(this.a, uv0Var.a) && sm.d(b(), uv0Var.b());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List h(int i) {
        if (i >= 0) {
            return t50.f;
        }
        StringBuilder sbQ = hz1.q(i, "Illegal index ", ", ");
        sbQ.append(b());
        sbQ.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbQ.toString().toString());
    }

    public final int hashCode() {
        return b().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor i(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder sbQ = hz1.q(i, "Illegal index ", ", ");
        sbQ.append(b());
        sbQ.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbQ.toString().toString());
    }

    public final String toString() {
        return b() + '(' + this.a + ')';
    }
}
