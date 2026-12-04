package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vb implements Appendable {
    public final StringBuilder f = new StringBuilder(16);
    public final ArrayList g;

    public vb(xb xbVar) {
        new ArrayList();
        this.g = new ArrayList();
        new ArrayList();
        a(xbVar);
    }

    public final void a(xb xbVar) {
        StringBuilder sb = this.f;
        int length = sb.length();
        sb.append(xbVar.g);
        List list = xbVar.f;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                wb wbVar = (wb) list.get(i);
                this.g.add(new ub(wbVar.b + length, wbVar.c + length, wbVar.a, wbVar.d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof xb;
        StringBuilder sb = this.f;
        if (!z) {
            sb.append(charSequence, i, i2);
            return this;
        }
        xb xbVar = (xb) charSequence;
        int length = sb.length();
        sb.append((CharSequence) xbVar.g, i, i2);
        List listA = yb.a(xbVar, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                wb wbVar = (wb) listA.get(i3);
                this.g.add(new ub(wbVar.b + length, wbVar.c + length, wbVar.a, wbVar.d));
            }
        }
        return this;
    }

    public final xb b() {
        StringBuilder sb = this.f;
        String string = sb.toString();
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ub ubVar = (ub) arrayList.get(i);
            int length = sb.length();
            int i2 = ubVar.c;
            if (i2 != Integer.MIN_VALUE) {
                length = i2;
            }
            if (length == Integer.MIN_VALUE) {
                lk0.b("Item.end should be set first");
            }
            arrayList2.add(new wb(ubVar.b, length, ubVar.a, ubVar.d));
        }
        return new xb(string, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof xb) {
            a((xb) charSequence);
            return this;
        }
        this.f.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.f.append(c);
        return this;
    }
}
