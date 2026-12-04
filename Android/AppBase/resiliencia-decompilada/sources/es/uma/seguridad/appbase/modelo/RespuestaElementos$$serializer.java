package es.uma.seguridad.appbase.modelo;

import defpackage.d00;
import defpackage.ls;
import defpackage.ne0;
import defpackage.pc2;
import defpackage.to1;
import defpackage.wg1;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@d00
public final /* synthetic */ class RespuestaElementos$$serializer implements ne0 {
    public static final int $stable;
    public static final RespuestaElementos$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        RespuestaElementos$$serializer respuestaElementos$$serializer = new RespuestaElementos$$serializer();
        INSTANCE = respuestaElementos$$serializer;
        $stable = 8;
        wg1 wg1Var = new wg1("es.uma.seguridad.appbase.modelo.RespuestaElementos", respuestaElementos$$serializer, 1);
        wg1Var.j("elementos", false);
        descriptor = wg1Var;
    }

    private RespuestaElementos$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ne0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{RespuestaElementos.$childSerializers[0].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final RespuestaElementos deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ls lsVarA = decoder.a(serialDescriptor);
        Lazy[] lazyArr = RespuestaElementos.$childSerializers;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iK = lsVarA.k(serialDescriptor);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    throw new pc2(iK);
                }
                list = (List) lsVarA.s(serialDescriptor, 0, (KSerializer) lazyArr[0].getValue(), list);
                i = 1;
            }
        }
        lsVarA.b(serialDescriptor);
        return new RespuestaElementos(i, list, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, RespuestaElementos respuestaElementos) {
        encoder.getClass();
        respuestaElementos.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderA = encoder.a(serialDescriptor);
        compositeEncoderA.i(serialDescriptor, 0, (KSerializer) RespuestaElementos.$childSerializers[0].getValue(), respuestaElementos.elementos);
        compositeEncoderA.b(serialDescriptor);
    }

    @Override // defpackage.ne0
    public KSerializer[] typeParametersSerializers() {
        return to1.f;
    }
}
