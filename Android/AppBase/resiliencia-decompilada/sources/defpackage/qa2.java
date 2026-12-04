package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qa2 implements KSerializer {
    public final KSerializer a;
    public final KSerializer b;
    public final KSerializer c;
    public final sv1 d = rc1.c("kotlin.Triple", new SerialDescriptor[0], new rv1((Object) this, (byte) 9));

    public qa2(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.a = kSerializer;
        this.b = kSerializer2;
        this.c = kSerializer3;
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        sv1 sv1Var = this.d;
        ls lsVarA = decoder.a(sv1Var);
        Object obj = np0.u;
        Object objS = obj;
        Object objS2 = objS;
        Object objS3 = objS2;
        while (true) {
            int iK = lsVarA.k(sv1Var);
            if (iK == -1) {
                lsVarA.b(sv1Var);
                if (objS == obj) {
                    throw new wv1("Element 'first' is missing");
                }
                if (objS2 == obj) {
                    throw new wv1("Element 'second' is missing");
                }
                if (objS3 != obj) {
                    return new pa2(objS, objS2, objS3);
                }
                throw new wv1("Element 'third' is missing");
            }
            if (iK == 0) {
                objS = lsVarA.s(sv1Var, 0, this.a, null);
            } else if (iK == 1) {
                objS2 = lsVarA.s(sv1Var, 1, this.b, null);
            } else {
                if (iK != 2) {
                    throw new wv1(hz1.k("Unexpected index ", iK));
                }
                objS3 = lsVarA.s(sv1Var, 2, this.c, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        pa2 pa2Var = (pa2) obj;
        pa2Var.getClass();
        sv1 sv1Var = this.d;
        CompositeEncoder compositeEncoderA = encoder.a(sv1Var);
        k02 k02Var = (k02) compositeEncoderA;
        k02Var.i(sv1Var, 0, this.a, pa2Var.f);
        k02Var.i(sv1Var, 1, this.b, pa2Var.g);
        k02Var.i(sv1Var, 2, this.c, pa2Var.h);
        compositeEncoderA.b(sv1Var);
    }
}
