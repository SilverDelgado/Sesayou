package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new w2(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                xd xdVar = new xd(parcel);
                xdVar.f = parcel.readByte() != 0;
                return xdVar;
            case 2:
                return new qg(parcel);
            case 3:
                return new rg(parcel);
            case 4:
                return new py(parcel.readInt());
            case 5:
                zb0 zb0Var = new zb0();
                zb0Var.f = parcel.readString();
                zb0Var.g = parcel.readInt();
                return zb0Var;
            case 6:
                ec0 ec0Var = new ec0();
                ec0Var.j = null;
                ec0Var.k = new ArrayList();
                ec0Var.l = new ArrayList();
                ec0Var.f = parcel.createStringArrayList();
                ec0Var.g = parcel.createStringArrayList();
                ec0Var.h = (qg[]) parcel.createTypedArray(qg.CREATOR);
                ec0Var.i = parcel.readInt();
                ec0Var.j = parcel.readString();
                ec0Var.k = parcel.createStringArrayList();
                ec0Var.l = parcel.createTypedArrayList(rg.CREATOR);
                ec0Var.m = parcel.createTypedArrayList(zb0.CREATOR);
                return ec0Var;
            case 7:
                return new ic0(parcel);
            case EstadoUi.Error.$stable /* 8 */:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new hm0((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 9:
                h61 h61Var = new h61(parcel);
                h61Var.f = parcel.readInt();
                return h61Var;
            case 10:
                return new ParcelImpl(parcel);
            case 11:
                return new fd1(parcel.readFloat());
            case 12:
                return new gd1(parcel.readInt());
            default:
                return new hd1(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w2[i];
            case 1:
                return new xd[i];
            case 2:
                return new qg[i];
            case 3:
                return new rg[i];
            case 4:
                return new py[i];
            case 5:
                return new zb0[i];
            case 6:
                return new ec0[i];
            case 7:
                return new ic0[i];
            case EstadoUi.Error.$stable /* 8 */:
                return new hm0[i];
            case 9:
                return new h61[i];
            case 10:
                return new ParcelImpl[i];
            case 11:
                return new fd1[i];
            case 12:
                return new gd1[i];
            default:
                return new hd1[i];
        }
    }
}
