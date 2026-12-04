package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dj1 extends no {
    public final cj1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj1(KSerializer kSerializer) {
        super(kSerializer);
        kSerializer.getClass();
        this.b = new cj1(kSerializer.getDescriptor());
    }

    @Override // defpackage.s
    public final Object a() {
        return (bj1) g(j());
    }

    @Override // defpackage.s
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.s, kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    public Object j() {
        return new boolean[0];
    }

    public void k(CompositeEncoder compositeEncoder, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        compositeEncoder.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.j(this.b, i2, zArr[i2]);
        }
    }

    @Override // defpackage.no, kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        cj1 cj1Var = this.b;
        CompositeEncoder compositeEncoderU = encoder.u(cj1Var);
        k(compositeEncoderU, obj, iD);
        compositeEncoderU.b(cj1Var);
    }
}
