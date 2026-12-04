package kotlinx.serialization.encoding;

import defpackage.sw0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface Encoder {
    void B(String str);

    CompositeEncoder a(SerialDescriptor serialDescriptor);

    sw0 c();

    void e();

    void g(double d);

    void h(short s);

    void k(byte b);

    void l(boolean z);

    void m(SerialDescriptor serialDescriptor, int i);

    void o(int i);

    Encoder p(SerialDescriptor serialDescriptor);

    default void s(KSerializer kSerializer, Object obj) {
        kSerializer.serialize(this, obj);
    }

    void t(float f);

    default CompositeEncoder u(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return a(serialDescriptor);
    }

    void v(long j);

    void x(char c);
}
