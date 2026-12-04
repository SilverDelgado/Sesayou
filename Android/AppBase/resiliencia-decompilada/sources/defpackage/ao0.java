package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ao0 implements KSerializer {
    public static final ao0 a = new ao0();
    public static final zn0 b = zn0.b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        tx.J(decoder);
        return new yn0((List) new af(jo0.a, (byte) 0).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        yn0 yn0Var = (yn0) obj;
        yn0Var.getClass();
        tx.K(encoder);
        jo0 jo0Var = jo0.a;
        sv1 sv1Var = jo0.b;
        sv1Var.getClass();
        ye yeVar = new ye(sv1Var, (byte) 1);
        List list = yn0Var.f;
        int size = list.size();
        CompositeEncoder compositeEncoderU = encoder.u(yeVar);
        Iterator it = list.iterator();
        for (int i = 0; i < size; i++) {
            compositeEncoderU.i(yeVar, i, jo0Var, it.next());
        }
        compositeEncoderU.b(yeVar);
    }
}
