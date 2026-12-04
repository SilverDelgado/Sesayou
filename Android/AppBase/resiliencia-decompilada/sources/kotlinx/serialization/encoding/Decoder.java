package kotlinx.serialization.encoding;

import defpackage.ls;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface Decoder {
    String A();

    float B();

    double C();

    ls a(SerialDescriptor serialDescriptor);

    long d();

    boolean f();

    boolean h();

    char i();

    int j(SerialDescriptor serialDescriptor);

    default Object l(KSerializer kSerializer) {
        kSerializer.getClass();
        return kSerializer.deserialize(this);
    }

    Decoder o(SerialDescriptor serialDescriptor);

    int u();

    byte y();

    short z();
}
