package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xz0 extends e40 {
    public final byte s;
    public final byte t;
    public oz0 u;
    public pz0 v;

    public xz0(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.s = (byte) 21;
            this.t = (byte) 22;
        } else {
            this.s = (byte) 22;
            this.t = (byte) 21;
        }
    }

    @Override // defpackage.e40, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        jz0 jz0Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.u != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                jz0Var = (jz0) headerViewListAdapter.getWrappedAdapter();
            } else {
                jz0Var = (jz0) adapter;
                headersCount = 0;
            }
            pz0 pz0VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= jz0Var.getCount()) ? null : jz0Var.getItem(i);
            pz0 pz0Var = this.v;
            if (pz0Var != pz0VarB) {
                mz0 mz0Var = jz0Var.f;
                if (pz0Var != null) {
                    this.u.e(mz0Var, pz0Var);
                }
                this.v = pz0VarB;
                if (pz0VarB != null) {
                    this.u.i(mz0Var, pz0VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.s) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.t) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ((jz0) getAdapter()).f.c(false);
        return true;
    }

    public void setHoverListener(oz0 oz0Var) {
        this.u = oz0Var;
    }

    @Override // defpackage.e40, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
