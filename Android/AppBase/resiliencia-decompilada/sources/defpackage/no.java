package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class no extends s {
    public final KSerializer a;

    public no(KSerializer kSerializer) {
        this.a = kSerializer;
    }

    @Override // defpackage.s
    public void f(ls lsVar, int i, Object obj) {
        i(i, obj, lsVar.s(getDescriptor(), i, this.a, null));
    }

    public void i(int i, Object obj, Object obj2) {
        ((bj1) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderU = encoder.u(descriptor);
        Iterator itC = c(obj);
        for (int i = 0; i < iD; i++) {
            compositeEncoderU.i(getDescriptor(), i, this.a, itC.next());
        }
        compositeEncoderU.b(descriptor);
    }
}
