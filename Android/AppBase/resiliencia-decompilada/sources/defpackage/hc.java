package defpackage;

import es.uma.seguridad.appbase.modelo.PeticionLogin;
import es.uma.seguridad.appbase.modelo.RespuestaElementos;
import es.uma.seguridad.appbase.modelo.RespuestaLogin;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface hc {
    @ae0("api/elementos")
    Object a(@cg0("Authorization") String str, gv<? super RespuestaElementos> gvVar);

    @ub1("api/login")
    Object b(@ni PeticionLogin peticionLogin, gv<? super RespuestaLogin> gvVar);
}
