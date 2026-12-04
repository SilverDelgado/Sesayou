package defpackage;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements View.OnClickListener {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y1(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        byte b = this.f;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.g;
        switch (b) {
            case 0:
                ((o2) obj).a();
                break;
            case 1:
                l3 l3Var = (l3) obj;
                if (view == l3Var.i && (message = l3Var.k) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                l3Var.z.obtainMessage(1, l3Var.b).sendToTarget();
                break;
            default:
                n82 n82Var = ((Toolbar) obj).O;
                pz0 pz0Var = n82Var != null ? n82Var.g : null;
                if (pz0Var != null) {
                    pz0Var.collapseActionView();
                }
                break;
        }
    }
}
