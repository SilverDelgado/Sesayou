package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n11 extends Binder implements oi0 {
    public final /* synthetic */ MultiInstanceInvalidationService c;

    public n11(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.c = multiInstanceInvalidationService;
        attachInterface(this, oi0.b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        o11 o11Var;
        String str = oi0.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        ni0 ni0Var = null;
        ni0 ni0Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(ni0.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ni0)) {
                    mi0 mi0Var = new mi0();
                    mi0Var.c = strongBinder;
                    ni0Var = mi0Var;
                } else {
                    ni0Var = (ni0) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            ni0Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.c;
                synchronized (multiInstanceInvalidationService.h) {
                    try {
                        int i4 = multiInstanceInvalidationService.f + 1;
                        multiInstanceInvalidationService.f = i4;
                        if (multiInstanceInvalidationService.h.register(ni0Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.g.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.f--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(ni0.a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof ni0)) {
                    mi0 mi0Var2 = new mi0();
                    mi0Var2.c = strongBinder2;
                    ni0Var2 = mi0Var2;
                } else {
                    ni0Var2 = (ni0) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            ni0Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.c;
            synchronized (multiInstanceInvalidationService2.h) {
                multiInstanceInvalidationService2.h.unregister(ni0Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.c;
        synchronized (multiInstanceInvalidationService3.h) {
            String str2 = (String) multiInstanceInvalidationService3.g.get(Integer.valueOf(i6));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.h.beginBroadcast();
                while (true) {
                    o11Var = multiInstanceInvalidationService3.h;
                    if (i3 >= iBeginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = o11Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.g.get(num);
                        if (i6 != iIntValue && str2.equals(str3)) {
                            try {
                                ((ni0) multiInstanceInvalidationService3.h.getBroadcastItem(i3)).a(strArrCreateStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.h.finishBroadcast();
                        throw th2;
                    }
                }
                o11Var.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
