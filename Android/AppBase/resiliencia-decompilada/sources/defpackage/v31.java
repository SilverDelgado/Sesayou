package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import es.uma.seguridad.appbase.modelo.RespuestaElementos;
import java.util.LinkedHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v31 implements zc0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ v31(p71 p71Var) {
        this.f = (byte) 1;
    }

    @Override // defpackage.zc0
    public final Object a() {
        switch (this.f) {
            case 0:
                fk0 fk0Var = new fk0((byte) 0);
                fk0Var.a(bm1.a(oq1.class), new au0((byte) 6));
                return fk0Var.b();
            case 1:
                y02 y02Var = y02.e;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
                if (p02.O("kotlin.Unit")) {
                    dk.i("Blank serial names are prohibited");
                } else {
                    if (!(y02Var == y02.b)) {
                        un unVar = new un("kotlin.Unit");
                        return new sv1("kotlin.Unit", y02Var, unVar.b.size(), kf.o0(serialDescriptorArr), unVar);
                    }
                    dk.i("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                }
                return null;
            case 2:
                return new lb1();
            case 3:
                uy uyVar = l10.a;
                return oy.h;
            case 4:
                return RespuestaElementos._childSerializers$_anonymous_();
            case 5:
                return new io1();
            case 6:
                return new zp1(new LinkedHashMap());
            case 7:
                return null;
            case EstadoUi.Error.$stable /* 8 */:
                return new yr1(0);
            case 9:
                return null;
            case 10:
                return new nw1();
            case 11:
                return new h20(0.0f);
            case 12:
            case 13:
                return null;
            case 14:
                return nb2.a;
            case ab1.f /* 15 */:
                return f72.b;
            case 16:
                ry1 ry1Var = new ry1(new xq1((byte) 22));
                ry1Var.d();
                return ry1Var;
            default:
                return new jb2(null, 32767);
        }
    }

    public /* synthetic */ v31(byte b) {
        this.f = b;
    }
}
