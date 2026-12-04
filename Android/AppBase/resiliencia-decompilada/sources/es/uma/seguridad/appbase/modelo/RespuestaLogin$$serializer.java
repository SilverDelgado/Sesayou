package es.uma.seguridad.appbase.modelo;

import defpackage.d00;
import defpackage.ls;
import defpackage.ne0;
import defpackage.o02;
import defpackage.pc2;
import defpackage.to1;
import defpackage.wg1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@d00
public final /* synthetic */ class RespuestaLogin$$serializer implements ne0 {
    public static final int $stable;
    public static final RespuestaLogin$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        RespuestaLogin$$serializer respuestaLogin$$serializer = new RespuestaLogin$$serializer();
        INSTANCE = respuestaLogin$$serializer;
        $stable = 8;
        wg1 wg1Var = new wg1("es.uma.seguridad.appbase.modelo.RespuestaLogin", respuestaLogin$$serializer, 4);
        wg1Var.j("token", false);
        wg1Var.j("usuario", false);
        wg1Var.j("nombre", false);
        wg1Var.j("rol", false);
        descriptor = wg1Var;
    }

    private RespuestaLogin$$serializer() {
    }

    @Override // defpackage.ne0
    public final KSerializer[] childSerializers() {
        o02 o02Var = o02.a;
        return new KSerializer[]{o02Var, o02Var, o02Var, o02Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final RespuestaLogin deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ls lsVarA = decoder.a(serialDescriptor);
        int i = 0;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        boolean z = true;
        while (z) {
            int iK = lsVarA.k(serialDescriptor);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strG = lsVarA.g(serialDescriptor, 0);
                i |= 1;
            } else if (iK == 1) {
                strG2 = lsVarA.g(serialDescriptor, 1);
                i |= 2;
            } else if (iK == 2) {
                strG3 = lsVarA.g(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    throw new pc2(iK);
                }
                strG4 = lsVarA.g(serialDescriptor, 3);
                i |= 8;
            }
        }
        lsVarA.b(serialDescriptor);
        return new RespuestaLogin(i, strG, strG2, strG3, strG4, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, RespuestaLogin respuestaLogin) {
        encoder.getClass();
        respuestaLogin.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderA = encoder.a(serialDescriptor);
        RespuestaLogin.write$Self$app(respuestaLogin, compositeEncoderA, serialDescriptor);
        compositeEncoderA.b(serialDescriptor);
    }

    @Override // defpackage.ne0
    public KSerializer[] typeParametersSerializers() {
        return to1.f;
    }
}
