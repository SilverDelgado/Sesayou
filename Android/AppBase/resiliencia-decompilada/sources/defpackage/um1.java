package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import es.uma.seguridad.appbase.modelo.MotivoError;
import es.uma.seguridad.appbase.modelo.PeticionLogin;
import es.uma.seguridad.appbase.modelo.RespuestaLogin;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class um1 extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ ke k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um1(ke keVar, String str, String str2, gv gvVar) {
        super(2, gvVar);
        this.k = keVar;
        this.l = str;
        this.m = str2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((um1) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new um1(this.k, this.l, this.m, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        ke keVar = this.k;
        try {
            if (!z) {
                oa1.s(obj);
                hc hcVar = (hc) keVar.g;
                PeticionLogin peticionLogin = new PeticionLogin(this.l, this.m);
                this.j = true;
                obj = hcVar.b(peticionLogin, this);
                sw swVar = sw.f;
                if (obj == swVar) {
                    return swVar;
                }
            } else {
                if (!z) {
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
            }
            RespuestaLogin respuestaLogin = (RespuestaLogin) obj;
            ((mg) keVar.h).p(respuestaLogin.getToken(), respuestaLogin.getUsuario());
            return new EstadoUi.Exito(respuestaLogin);
        } catch (ci0 e) {
            int i = e.f;
            return (i == 401 || i == 404) ? new EstadoUi.Error(MotivoError.CredencialesNoValidas.INSTANCE) : new EstadoUi.Error(MotivoError.Desconocido.INSTANCE);
        } catch (IOException unused) {
            return new EstadoUi.Error(MotivoError.SinConexion.INSTANCE);
        } catch (Exception unused2) {
            return new EstadoUi.Error(MotivoError.Desconocido.INSTANCE);
        }
    }
}
