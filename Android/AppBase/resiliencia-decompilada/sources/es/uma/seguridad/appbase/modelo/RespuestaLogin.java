package es.uma.seguridad.appbase.modelo;

import defpackage.hz1;
import defpackage.qa1;
import defpackage.sm;
import defpackage.vv1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@vv1
public final class RespuestaLogin {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String nombre;
    private final String rol;
    private final String token;
    private final String usuario;

    public /* synthetic */ RespuestaLogin(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            qa1.k(i, 15, RespuestaLogin$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.token = str;
        this.usuario = str2;
        this.nombre = str3;
        this.rol = str4;
    }

    public static /* synthetic */ RespuestaLogin copy$default(RespuestaLogin respuestaLogin, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = respuestaLogin.token;
        }
        if ((i & 2) != 0) {
            str2 = respuestaLogin.usuario;
        }
        if ((i & 4) != 0) {
            str3 = respuestaLogin.nombre;
        }
        if ((i & 8) != 0) {
            str4 = respuestaLogin.rol;
        }
        return respuestaLogin.copy(str, str2, str3, str4);
    }

    public static final /* synthetic */ void write$Self$app(RespuestaLogin respuestaLogin, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.C(serialDescriptor, 0, respuestaLogin.token);
        compositeEncoder.C(serialDescriptor, 1, respuestaLogin.usuario);
        compositeEncoder.C(serialDescriptor, 2, respuestaLogin.nombre);
        compositeEncoder.C(serialDescriptor, 3, respuestaLogin.rol);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.usuario;
    }

    public final String component3() {
        return this.nombre;
    }

    public final String component4() {
        return this.rol;
    }

    public final RespuestaLogin copy(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new RespuestaLogin(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RespuestaLogin)) {
            return false;
        }
        RespuestaLogin respuestaLogin = (RespuestaLogin) obj;
        return sm.d(this.token, respuestaLogin.token) && sm.d(this.usuario, respuestaLogin.usuario) && sm.d(this.nombre, respuestaLogin.nombre) && sm.d(this.rol, respuestaLogin.rol);
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getRol() {
        return this.rol;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.rol.hashCode() + hz1.f(hz1.f(this.token.hashCode() * 31, 31, this.usuario), 31, this.nombre);
    }

    public String toString() {
        return "RespuestaLogin(token=" + this.token + ", usuario=" + this.usuario + ", nombre=" + this.nombre + ", rol=" + this.rol + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return RespuestaLogin$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RespuestaLogin(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.token = str;
        this.usuario = str2;
        this.nombre = str3;
        this.rol = str4;
    }
}
