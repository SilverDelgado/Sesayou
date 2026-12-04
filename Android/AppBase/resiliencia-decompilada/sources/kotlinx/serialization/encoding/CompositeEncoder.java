package kotlinx.serialization.encoding;

import defpackage.cj1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface CompositeEncoder {
    void A(cj1 cj1Var, int i, float f);

    void C(SerialDescriptor serialDescriptor, int i, String str);

    void b(SerialDescriptor serialDescriptor);

    void d(cj1 cj1Var, int i, double d);

    void f(cj1 cj1Var, int i, short s);

    void i(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj);

    void j(cj1 cj1Var, int i, boolean z);

    void n(cj1 cj1Var, int i, char c);

    void q(cj1 cj1Var, int i, long j);

    void r(int i, int i2, SerialDescriptor serialDescriptor);

    void w(cj1 cj1Var, int i, byte b);

    Encoder y(cj1 cj1Var, int i);

    default boolean z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return true;
    }
}
