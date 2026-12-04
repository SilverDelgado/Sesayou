package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s52 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public final /* synthetic */ a62 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s52(a62 a62Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = a62Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                long j = ((x71) obj).a;
                return new s52(this.l, (gv) obj2, (byte) 0).s(nc2Var);
            default:
                return ((s52) p((gv) obj2, (rw) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        a62 a62Var = this.l;
        switch (b) {
            case 0:
                return new s52(a62Var, gvVar, (byte) 0);
            default:
                return new s52(a62Var, gvVar, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        Object coVar;
        Object xbVar;
        CharSequence text;
        CharSequence charSequence;
        int i;
        xb xbVar2;
        byte b = this.j;
        sw swVar = sw.f;
        a62 a62Var = this.l;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                byte b2 = this.k;
                if (b2 != 0) {
                    if (b2 == 1) {
                        oa1.s(obj);
                    } else {
                        if (b2 != 2) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                    }
                    return nc2Var;
                }
                oa1.s(obj);
                this.k = (byte) 1;
                if (a62Var.t(this) == swVar) {
                    return swVar;
                }
                ic1 ic1VarF = a62Var.f();
                if (ic1VarF != null) {
                    String str = (String) ic1VarF.f;
                    long j = ((d72) ic1VarF.g).a;
                    ig1 ig1Var = a62Var.j;
                    if (ig1Var != null) {
                        this.k = (byte) 2;
                        mg1 mg1Var = (mg1) ig1Var;
                        Object objG = (str.length() == 0 || d72.c(j)) ? nc2Var : wi2.G(mg1Var.a, new k30(mg1Var, new kg1(j, (gv) null, mg1Var, str), (gv) null), this);
                        if (objG != swVar) {
                            objG = nc2Var;
                        }
                        if (objG == swVar) {
                            return swVar;
                        }
                    }
                }
                return nc2Var;
            default:
                byte b3 = this.k;
                if (b3 == 0) {
                    oa1.s(obj);
                    eo eoVar = a62Var.h;
                    if (eoVar != null) {
                        this.k = (byte) 1;
                        ClipData primaryClip = ((i4) eoVar).a.a().getPrimaryClip();
                        coVar = primaryClip != null ? new co(primaryClip) : null;
                        if (coVar == swVar) {
                            return swVar;
                        }
                    }
                    return nc2Var;
                }
                if (b3 == 1) {
                    oa1.s(obj);
                    coVar = obj;
                } else {
                    if (b3 != 2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                    xbVar = obj;
                }
                xbVar2 = (xb) xbVar;
                if (xbVar2 != null && a62Var.h()) {
                    vb vbVar = new vb(na1.j(a62Var.l(), a62Var.l().a.g.length()));
                    vbVar.a(xbVar2);
                    xb xbVarB = vbVar.b();
                    xb xbVarI = na1.i(a62Var.l(), a62Var.l().a.g.length());
                    vb vbVar2 = new vb(xbVarB);
                    vbVar2.a(xbVarI);
                    xb xbVarB2 = vbVar2.b();
                    int length = xbVar2.g.length() + d72.f(a62Var.l().b);
                    a62Var.c.k(a62.b(xbVarB2, qa1.c(length, length)));
                    a62Var.r(tf0.f);
                    a62Var.a.e = true;
                }
                return nc2Var;
                co coVar2 = (co) coVar;
                if (coVar2 != null) {
                    this.k = (byte) 2;
                    int i2 = 0;
                    ClipData.Item itemAt = coVar2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        xbVar = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i3 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i3];
                                if (sm.d(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    wx wxVar = new wx();
                                    Parcel parcelObtain = Parcel.obtain();
                                    wxVar.a = parcelObtain;
                                    byte[] bArrDecode = Base64.decode(value, i2);
                                    parcelObtain.unmarshall(bArrDecode, i2, bArrDecode.length);
                                    parcelObtain.setDataPosition(i2);
                                    Parcel parcel = wxVar.a;
                                    long jA = vo.g;
                                    long jA2 = jA;
                                    long jB = n72.c;
                                    long jB2 = jB;
                                    ya0 ya0Var = null;
                                    wa0 wa0Var = null;
                                    xa0 xa0Var = null;
                                    String string = null;
                                    yg ygVar = null;
                                    l62 l62Var = null;
                                    r42 r42Var = null;
                                    gw1 gw1Var = null;
                                    while (true) {
                                        if (parcel.dataAvail() > 1) {
                                            byte b4 = parcel.readByte();
                                            i2 = i2;
                                            if (b4 == 1) {
                                                if (parcel.dataAvail() >= 8) {
                                                    jA = wxVar.a();
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 2) {
                                                if (parcel.dataAvail() >= 5) {
                                                    jB = wxVar.b();
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 3) {
                                                if (parcel.dataAvail() >= 4) {
                                                    ya0Var = new ya0(parcel.readInt());
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 4) {
                                                if (parcel.dataAvail() >= 1) {
                                                    byte b5 = parcel.readByte();
                                                    wa0Var = new wa0((b5 != 0 && b5 == 1) ? 1 : i2);
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 5) {
                                                if (parcel.dataAvail() >= 1) {
                                                    byte b6 = parcel.readByte();
                                                    if (b6 == 0) {
                                                        i = i2;
                                                    } else if (b6 == 1) {
                                                        i = 65535;
                                                    } else if (b6 == 3) {
                                                        i = 2;
                                                    } else if (b6 == 2) {
                                                        i = 1;
                                                    } else {
                                                        i = i2;
                                                    }
                                                    xa0Var = new xa0(i);
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 6) {
                                                string = parcel.readString();
                                            } else if (b4 == 7) {
                                                if (parcel.dataAvail() >= 5) {
                                                    jB2 = wxVar.b();
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 == 8) {
                                                if (parcel.dataAvail() >= 4) {
                                                    ygVar = new yg(parcel.readFloat());
                                                } else {
                                                    charSequence = text;
                                                }
                                            } else if (b4 != 9) {
                                                if (b4 != 10) {
                                                    if (b4 != 11) {
                                                        charSequence = text;
                                                        if (b4 == 12) {
                                                            if (parcel.dataAvail() >= 20) {
                                                                text = charSequence;
                                                                gw1Var = new gw1(parcel.readFloat(), wxVar.a(), (((long) Float.floatToRawIntBits(parcel.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcel.readFloat())) & 4294967295L));
                                                            }
                                                        }
                                                    } else if (parcel.dataAvail() >= 4) {
                                                        int i4 = parcel.readInt();
                                                        int i5 = (i4 & 2) != 0 ? 1 : i2;
                                                        int i6 = (i4 & 1) != 0 ? 1 : i2;
                                                        r42 r42Var2 = r42.d;
                                                        charSequence = text;
                                                        r42 r42Var3 = r42.c;
                                                        if (i5 != 0 && i6 != 0) {
                                                            List listD = d91.D(r42Var2, r42Var3);
                                                            Integer numValueOf = Integer.valueOf(i2);
                                                            int size = listD.size();
                                                            int i7 = i2;
                                                            while (i7 < size) {
                                                                numValueOf = Integer.valueOf(((r42) listD.get(i7)).a | numValueOf.intValue());
                                                                i7++;
                                                                listD = listD;
                                                            }
                                                            r42Var = new r42(numValueOf.intValue());
                                                        } else if (i5 != 0) {
                                                            r42Var = r42Var2;
                                                        } else {
                                                            if (i6 == 0) {
                                                                r42Var3 = r42.b;
                                                            }
                                                            r42Var = r42Var3;
                                                        }
                                                    }
                                                    text = charSequence;
                                                } else if (parcel.dataAvail() >= 8) {
                                                    jA2 = wxVar.a();
                                                }
                                                charSequence = text;
                                            } else if (parcel.dataAvail() >= 8) {
                                                l62Var = new l62(parcel.readFloat(), parcel.readFloat());
                                            } else {
                                                charSequence = text;
                                            }
                                        } else {
                                            charSequence = text;
                                            i2 = i2;
                                        }
                                    }
                                    arrayList.add(new wb(spanStart, spanEnd, new cz1(jA, jB, ya0Var, wa0Var, xa0Var, (w22) null, string, jB2, ygVar, l62Var, (ow0) null, jA2, r42Var, gw1Var, 49152)));
                                } else {
                                    charSequence = text;
                                    i2 = i2;
                                }
                                if (i3 != length2) {
                                    i3++;
                                    i2 = i2;
                                    text = charSequence;
                                }
                            }
                        } else {
                            charSequence = text;
                        }
                        String string2 = charSequence.toString();
                        xb xbVar3 = yb.a;
                        xbVar = new xb(arrayList.isEmpty() ? null : arrayList, string2);
                    } else {
                        xbVar = new xb(text.toString());
                    }
                    if (xbVar == swVar) {
                        return swVar;
                    }
                    xbVar2 = (xb) xbVar;
                    if (xbVar2 != null) {
                        vb vbVar3 = new vb(na1.j(a62Var.l(), a62Var.l().a.g.length()));
                        vbVar3.a(xbVar2);
                        xb xbVarB3 = vbVar3.b();
                        xb xbVarI2 = na1.i(a62Var.l(), a62Var.l().a.g.length());
                        vb vbVar4 = new vb(xbVarB3);
                        vbVar4.a(xbVarI2);
                        xb xbVarB4 = vbVar4.b();
                        int length3 = xbVar2.g.length() + d72.f(a62Var.l().b);
                        a62Var.c.k(a62.b(xbVarB4, qa1.c(length3, length3)));
                        a62Var.r(tf0.f);
                        a62Var.a.e = true;
                    }
                }
                return nc2Var;
        }
    }
}
