package es.uma.seguridad.appbase.modelo;

import defpackage.hz1;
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
public final class Perfil {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String correo;
    private final String dni;
    private final String nombre;
    private final String rol;
    private final String usuario;

    public /* synthetic */ Perfil(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.usuario = "";
        } else {
            this.usuario = str;
        }
        if ((i & 2) == 0) {
            this.nombre = "";
        } else {
            this.nombre = str2;
        }
        if ((i & 4) == 0) {
            this.correo = "";
        } else {
            this.correo = str3;
        }
        if ((i & 8) == 0) {
            this.dni = "";
        } else {
            this.dni = str4;
        }
        if ((i & 16) == 0) {
            this.rol = "";
        } else {
            this.rol = str5;
        }
    }

    public static /* synthetic */ Perfil copy$default(Perfil perfil, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = perfil.usuario;
        }
        if ((i & 2) != 0) {
            str2 = perfil.nombre;
        }
        if ((i & 4) != 0) {
            str3 = perfil.correo;
        }
        if ((i & 8) != 0) {
            str4 = perfil.dni;
        }
        if ((i & 16) != 0) {
            str5 = perfil.rol;
        }
        String str6 = str5;
        String str7 = str3;
        return perfil.copy(str, str2, str7, str4, str6);
    }

    public static final /* synthetic */ void write$Self$app(Perfil perfil, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.z(serialDescriptor) || !sm.d(perfil.usuario, "")) {
            compositeEncoder.C(serialDescriptor, 0, perfil.usuario);
        }
        if (compositeEncoder.z(serialDescriptor) || !sm.d(perfil.nombre, "")) {
            compositeEncoder.C(serialDescriptor, 1, perfil.nombre);
        }
        if (compositeEncoder.z(serialDescriptor) || !sm.d(perfil.correo, "")) {
            compositeEncoder.C(serialDescriptor, 2, perfil.correo);
        }
        if (compositeEncoder.z(serialDescriptor) || !sm.d(perfil.dni, "")) {
            compositeEncoder.C(serialDescriptor, 3, perfil.dni);
        }
        if (!compositeEncoder.z(serialDescriptor) && sm.d(perfil.rol, "")) {
            return;
        }
        compositeEncoder.C(serialDescriptor, 4, perfil.rol);
    }

    public final String component1() {
        return this.usuario;
    }

    public final String component2() {
        return this.nombre;
    }

    public final String component3() {
        return this.correo;
    }

    public final String component4() {
        return this.dni;
    }

    public final String component5() {
        return this.rol;
    }

    public final Perfil copy(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new Perfil(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Perfil)) {
            return false;
        }
        Perfil perfil = (Perfil) obj;
        return sm.d(this.usuario, perfil.usuario) && sm.d(this.nombre, perfil.nombre) && sm.d(this.correo, perfil.correo) && sm.d(this.dni, perfil.dni) && sm.d(this.rol, perfil.rol);
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final String getDni() {
        return this.dni;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getRol() {
        return this.rol;
    }

    public final String getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.rol.hashCode() + hz1.f(hz1.f(hz1.f(this.usuario.hashCode() * 31, 31, this.nombre), 31, this.correo), 31, this.dni);
    }

    public String toString() {
        String str = this.usuario;
        String str2 = this.nombre;
        String str3 = this.correo;
        String str4 = this.dni;
        String str5 = this.rol;
        StringBuilder sb = new StringBuilder("Perfil(usuario=");
        sb.append(str);
        sb.append(", nombre=");
        sb.append(str2);
        sb.append(", correo=");
        sb.append(str3);
        sb.append(", dni=");
        sb.append(str4);
        sb.append(", rol=");
        return hz1.p(sb, str5, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Perfil$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Perfil() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public Perfil(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.usuario = str;
        this.nombre = str2;
        this.correo = str3;
        this.dni = str4;
        this.rol = str5;
    }

    public /* synthetic */ Perfil(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }
}
