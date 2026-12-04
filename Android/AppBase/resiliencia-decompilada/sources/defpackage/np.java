package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class np implements iw, Serializable {
    public final iw f;
    public final gw g;

    public np(gw gwVar, iw iwVar) {
        iwVar.getClass();
        this.f = iwVar;
        this.g = gwVar;
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        hwVar.getClass();
        gw gwVar = this.g;
        gw gwVarU = gwVar.u(hwVar);
        iw iwVar = this.f;
        if (gwVarU != null) {
            return iwVar;
        }
        iw iwVarF = iwVar.F(hwVar);
        if (iwVarF == iwVar) {
            return this;
        }
        return iwVarF == r50.f ? gwVar : new np(gwVar, iwVarF);
    }

    public final boolean equals(Object obj) {
        boolean zD;
        if (this == obj) {
            return true;
        }
        if (obj instanceof np) {
            np npVar = (np) obj;
            int i = 2;
            np npVar2 = npVar;
            int i2 = 2;
            while (true) {
                iw iwVar = npVar2.f;
                npVar2 = iwVar instanceof np ? (np) iwVar : null;
                if (npVar2 == null) {
                    break;
                }
                i2++;
            }
            np npVar3 = this;
            while (true) {
                iw iwVar2 = npVar3.f;
                npVar3 = iwVar2 instanceof np ? (np) iwVar2 : null;
                if (npVar3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    gw gwVar = this.g;
                    if (!sm.d(npVar.u(gwVar.getKey()), gwVar)) {
                        zD = false;
                        break;
                    }
                    iw iwVar3 = this.f;
                    if (!(iwVar3 instanceof np)) {
                        iwVar3.getClass();
                        gw gwVar2 = (gw) iwVar3;
                        zD = sm.d(npVar.u(gwVar2.getKey()), gwVar2);
                        break;
                    }
                    this = (np) iwVar3;
                }
                if (zD) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode() + this.f.hashCode();
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        iwVar.getClass();
        return iwVar == r50.f ? this : (iw) iwVar.y(new re((byte) 5), this);
    }

    public final String toString() {
        return "[" + ((String) y(new re((byte) 1), "")) + ']';
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        hwVar.getClass();
        while (true) {
            gw gwVarU = this.g.u(hwVar);
            if (gwVarU != null) {
                return gwVarU;
            }
            iw iwVar = this.f;
            if (!(iwVar instanceof np)) {
                return iwVar.u(hwVar);
            }
            this = (np) iwVar;
        }
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(this.f.y(od0Var, obj), this.g);
    }
}
