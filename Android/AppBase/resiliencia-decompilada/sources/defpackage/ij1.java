package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ij1 extends p50 {
    final /* synthetic */ jj1 this$0;

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class a extends p50 {
        final /* synthetic */ jj1 this$0;

        public a(jj1 jj1Var) {
            this.this$0 = jj1Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            jj1 jj1Var = this.this$0;
            int i = jj1Var.f + 1;
            jj1Var.f = i;
            if (i == 1 && jj1Var.i) {
                jj1Var.k.d(hu0.ON_START);
                jj1Var.i = false;
            }
        }
    }

    public ij1(jj1 jj1Var) {
        this.this$0 = jj1Var;
    }

    @Override // defpackage.p50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = tm1.g;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((tm1) fragmentFindFragmentByTag).f = this.this$0.m;
        }
    }

    @Override // defpackage.p50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        jj1 jj1Var = this.this$0;
        int i = jj1Var.g - 1;
        jj1Var.g = i;
        if (i == 0) {
            Handler handler = jj1Var.j;
            handler.getClass();
            handler.postDelayed(jj1Var.l, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        le.j(activity, new a(this.this$0));
    }

    @Override // defpackage.p50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        jj1 jj1Var = this.this$0;
        int i = jj1Var.f - 1;
        jj1Var.f = i;
        if (i == 0 && jj1Var.h) {
            jj1Var.k.d(hu0.ON_STOP);
            jj1Var.i = true;
        }
    }
}
