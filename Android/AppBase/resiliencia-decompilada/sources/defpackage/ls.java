package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface ls {
    void b(SerialDescriptor serialDescriptor);

    sw0 c();

    Decoder e(cj1 cj1Var, int i);

    String g(SerialDescriptor serialDescriptor, int i);

    int k(SerialDescriptor serialDescriptor);

    double m(cj1 cj1Var, int i);

    char n(cj1 cj1Var, int i);

    long p(cj1 cj1Var, int i);

    float q(cj1 cj1Var, int i);

    Object s(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj);

    byte t(cj1 cj1Var, int i);

    short v(cj1 cj1Var, int i);

    int w(SerialDescriptor serialDescriptor, int i);

    boolean x(cj1 cj1Var, int i);
}
