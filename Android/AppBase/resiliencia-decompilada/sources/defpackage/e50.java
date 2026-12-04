package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e50 implements ry {
    public final /* synthetic */ su0 f;

    public e50(EmojiCompatInitializer emojiCompatInitializer, su0 su0Var) {
        this.f = su0Var;
    }

    @Override // defpackage.ry
    public final void k(pu0 pu0Var) {
        (Build.VERSION.SDK_INT >= 28 ? bt.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new sl(), 500L);
        this.f.f(this);
    }
}
