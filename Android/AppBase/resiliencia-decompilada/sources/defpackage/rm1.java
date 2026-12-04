package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rm1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, hu0 hu0Var) {
        hu0Var.getClass();
        if (activity instanceof pu0) {
            su0 su0VarG = ((pu0) activity).g();
            if (su0VarG instanceof su0) {
                su0VarG.d(hu0Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            tm1.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new tm1.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new tm1(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
