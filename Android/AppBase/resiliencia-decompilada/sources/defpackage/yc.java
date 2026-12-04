package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yc extends y0 {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ cd d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(cd cdVar, Context context) {
        super(cdVar);
        this.d = cdVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.y0
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.y0
    public final int f() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((PowerManager) obj).isPowerSaveMode() ? 2 : 1;
            default:
                ke keVar = (ke) obj;
                LocationManager locationManager = (LocationManager) keVar.g;
                t8 t8Var = (t8) keVar.h;
                if (t8Var.b <= System.currentTimeMillis()) {
                    Context context = (Context) keVar.i;
                    Location lastKnownLocation2 = null;
                    if (dw1.i(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (dw1.i(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ta2 ta2Var = ta2.d;
                        if (ta2Var == null) {
                            ta2Var = new ta2();
                            ta2.d = ta2Var;
                        }
                        ta2 ta2Var2 = ta2Var;
                        ta2Var2.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        ta2Var2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = ta2Var2.c;
                        long j2 = ta2Var2.b;
                        long j3 = ta2Var2.a;
                        ta2Var2.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = ta2Var2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        t8Var.a = z;
                        t8Var.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = t8Var.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.y0
    public final void j() {
        byte b = this.c;
        cd cdVar = this.d;
        switch (b) {
            case 0:
                cdVar.d(true);
                break;
            default:
                cdVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(cd cdVar, ke keVar) {
        super(cdVar);
        this.d = cdVar;
        this.e = keVar;
    }
}
