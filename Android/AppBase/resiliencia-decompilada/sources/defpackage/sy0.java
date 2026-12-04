package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sy0 extends r {
    public final /* synthetic */ byte f;
    public final Object g;

    public /* synthetic */ sy0(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.r
    public final int a() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((Matcher) ((ke) obj).g).groupCount() + 1;
            default:
                return ((ye1) obj).g;
        }
    }

    public ry0 b(int i) {
        Matcher matcher = (Matcher) ((ke) this.g).g;
        am0 am0VarL = za1.L(matcher.start(i), matcher.end(i));
        if (am0VarL.f < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new ry0(strGroup, am0VarL);
    }

    @Override // defpackage.r, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f) {
            case 0:
                if (obj == null ? true : obj instanceof ry0) {
                    return super.contains((ry0) obj);
                }
                return false;
            default:
                return ((ye1) this.g).containsValue(obj);
        }
    }

    @Override // defpackage.r, java.util.Collection
    public boolean isEmpty() {
        switch (this.f) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f) {
            case 0:
                return new i92(new e32(new uo(new am0(0, a() - 1, 1), (byte) 0), new q(this, (byte) 16), (byte) 1));
            default:
                ea2 ea2Var = ((ye1) this.g).f;
                fa2[] fa2VarArr = new fa2[8];
                for (int i = 0; i < 8; i++) {
                    fa2VarArr[i] = new ga2((byte) 2);
                }
                return new ff1(ea2Var, fa2VarArr);
        }
    }
}
