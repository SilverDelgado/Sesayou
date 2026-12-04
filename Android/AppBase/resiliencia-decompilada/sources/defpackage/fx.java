package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx extends BaseAdapter implements Filterable {
    public boolean f;
    public boolean g;
    public Cursor h;
    public Context i;
    public int j;
    public dx k;
    public ex l;
    public jx m;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.h;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                dx dxVar = this.k;
                if (dxVar != null) {
                    cursor2.unregisterContentObserver(dxVar);
                }
                ex exVar = this.l;
                if (exVar != null) {
                    cursor2.unregisterDataSetObserver(exVar);
                }
            }
            this.h = cursor;
            if (cursor != null) {
                dx dxVar2 = this.k;
                if (dxVar2 != null) {
                    cursor.registerContentObserver(dxVar2);
                }
                ex exVar2 = this.l;
                if (exVar2 != null) {
                    cursor.registerDataSetObserver(exVar2);
                }
                this.j = cursor.getColumnIndexOrThrow("_id");
                this.f = true;
                notifyDataSetChanged();
            } else {
                this.j = -1;
                this.f = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f || (cursor = this.h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f) {
            return null;
        }
        this.h.moveToPosition(i);
        if (view == null) {
            p12 p12Var = (p12) this;
            view = p12Var.p.inflate(p12Var.o, viewGroup, false);
        }
        a(view, this.h);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        jx jxVar = this.m;
        if (jxVar != null) {
            return jxVar;
        }
        jx jxVar2 = new jx();
        jxVar2.a = this;
        this.m = jxVar2;
        return jxVar2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.f || (cursor = this.h) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.f && (cursor = this.h) != null && cursor.moveToPosition(i)) {
            return this.h.getLong(this.j);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f) {
            dk.t("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.h.moveToPosition(i)) {
            dk.t(hz1.k("couldn't move cursor to position ", i));
            return null;
        }
        if (view == null) {
            p12 p12Var = (p12) this;
            view = p12Var.p.inflate(p12Var.n, viewGroup, false);
            view.setTag(new o12(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(p12Var.u);
        }
        a(view, this.h);
        return view;
    }
}
