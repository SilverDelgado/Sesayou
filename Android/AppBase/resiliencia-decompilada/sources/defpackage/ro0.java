package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ro0 implements KSerializer {
    public static final ro0 a = new ro0();
    public static final sv1 b = rc1.e("kotlinx.serialization.json.JsonNull", uv1.b, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        tx.J(decoder);
        if (decoder.h()) {
            throw new eo0(tm0.u(-1, "Expected 'null' literal", null, null, null));
        }
        return qo0.INSTANCE;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ((qo0) obj).getClass();
        tx.K(encoder);
        encoder.e();
    }
}
