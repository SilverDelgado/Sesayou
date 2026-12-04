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
public final class Elemento {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String contenido;
    private final String fecha;
    private final int id;
    private final String titulo;

    public /* synthetic */ Elemento(int i, int i2, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        this.id = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.titulo = "";
        } else {
            this.titulo = str;
        }
        if ((i & 4) == 0) {
            this.contenido = "";
        } else {
            this.contenido = str2;
        }
        if ((i & 8) == 0) {
            this.fecha = "";
        } else {
            this.fecha = str3;
        }
    }

    public static /* synthetic */ Elemento copy$default(Elemento elemento, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = elemento.id;
        }
        if ((i2 & 2) != 0) {
            str = elemento.titulo;
        }
        if ((i2 & 4) != 0) {
            str2 = elemento.contenido;
        }
        if ((i2 & 8) != 0) {
            str3 = elemento.fecha;
        }
        return elemento.copy(i, str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$app(Elemento elemento, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.z(serialDescriptor) || elemento.id != 0) {
            compositeEncoder.r(0, elemento.id, serialDescriptor);
        }
        if (compositeEncoder.z(serialDescriptor) || !sm.d(elemento.titulo, "")) {
            compositeEncoder.C(serialDescriptor, 1, elemento.titulo);
        }
        if (compositeEncoder.z(serialDescriptor) || !sm.d(elemento.contenido, "")) {
            compositeEncoder.C(serialDescriptor, 2, elemento.contenido);
        }
        if (!compositeEncoder.z(serialDescriptor) && sm.d(elemento.fecha, "")) {
            return;
        }
        compositeEncoder.C(serialDescriptor, 3, elemento.fecha);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.titulo;
    }

    public final String component3() {
        return this.contenido;
    }

    public final String component4() {
        return this.fecha;
    }

    public final Elemento copy(int i, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new Elemento(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Elemento)) {
            return false;
        }
        Elemento elemento = (Elemento) obj;
        return this.id == elemento.id && sm.d(this.titulo, elemento.titulo) && sm.d(this.contenido, elemento.contenido) && sm.d(this.fecha, elemento.fecha);
    }

    public final String getContenido() {
        return this.contenido;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public int hashCode() {
        return this.fecha.hashCode() + hz1.f(hz1.f(Integer.hashCode(this.id) * 31, 31, this.titulo), 31, this.contenido);
    }

    public String toString() {
        return "Elemento(id=" + this.id + ", titulo=" + this.titulo + ", contenido=" + this.contenido + ", fecha=" + this.fecha + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Elemento$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Elemento() {
        this(0, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public Elemento(int i, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = i;
        this.titulo = str;
        this.contenido = str2;
        this.fecha = str3;
    }

    public /* synthetic */ Elemento(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3);
    }
}
