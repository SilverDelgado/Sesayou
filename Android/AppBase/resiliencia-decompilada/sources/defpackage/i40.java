package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i40 implements KSerializer {
    public static final i40 a = new i40();
    public static final fj1 b = new fj1("kotlin.time.Duration", ej1.j);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        wg wgVar = f40.g;
        String strA = decoder.A();
        strA.getClass();
        try {
            long jK = to1.K(strA);
            if (jK == f40.j) {
                throw new IllegalStateException("invariant failed");
            }
            return new f40(jK);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(hz1.m("Invalid ISO duration string format: '", strA, "'."), e);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j = ((f40) obj).f;
        wg wgVar = f40.g;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jG = j < 0 ? f40.g(j) : j;
        long jF = f40.f(jG, j40.HOURS);
        boolean z = false;
        int iF = f40.d(jG) ? 0 : (int) (f40.f(jG, j40.MINUTES) % 60);
        int iF2 = f40.d(jG) ? 0 : (int) (f40.f(jG, j40.SECONDS) % 60);
        int iC = f40.c(jG);
        if (f40.d(j)) {
            jF = 9999999999999L;
        }
        boolean z2 = jF != 0;
        boolean z3 = (iF2 == 0 && iC == 0) ? false : true;
        if (iF != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jF);
            sb.append('H');
        }
        if (z) {
            sb.append(iF);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            f40.b(sb, iF2, iC, 9, "S", true);
        }
        encoder.B(sb.toString());
    }
}
