package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rh implements s71 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ yh g;

    public /* synthetic */ rh(yh yhVar, byte b) {
        this.f = b;
        this.g = yhVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0162  */
    /* JADX WARN: Code duplicated, block: B:104:0x016b A[LOOP:0: B:100:0x0160->B:104:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:92:0x0139  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x017c, please report this as an issue */
    @Override // defpackage.s71
    public final void c(Object obj) {
        gi giVar;
        Context contextJ;
        String str;
        String[] stringArray;
        int length;
        int i;
        byte b;
        byte b2 = this.f;
        int i2 = 0;
        String strM = null;
        yh yhVar = this.g;
        switch (b2) {
            case 0:
                bi biVar = (bi) obj;
                if (biVar != null) {
                    yhVar.P(biVar);
                    gi giVar2 = yhVar.a0;
                    g21 g21Var = giVar2.p;
                    if (g21Var == null) {
                        g21Var = new g21();
                        giVar2.p = g21Var;
                    }
                    gi.h(g21Var, null);
                }
                break;
            case 1:
                qh qhVar = (qh) obj;
                if (qhVar != null) {
                    int i3 = qhVar.a;
                    CharSequence charSequenceU = qhVar.b;
                    switch (i3) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case EstadoUi.Error.$stable /* 8 */:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case ab1.f /* 15 */:
                            break;
                        case 6:
                        default:
                            i3 = 8;
                            break;
                    }
                    Context contextJ2 = yhVar.j();
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 < 29 && ((i3 == 7 || i3 == 9) && contextJ2 != null)) {
                        KeyguardManager keyguardManagerA = zp0.a(contextJ2);
                        if ((keyguardManagerA == null ? false : zp0.b(keyguardManagerA)) && wa2.u(yhVar.a0.e())) {
                            yhVar.M();
                        } else if (yhVar.L()) {
                            if (charSequenceU == null) {
                                charSequenceU = vy0.u(yhVar.j(), i3);
                            }
                            giVar = yhVar.a0;
                            if (i3 == 5) {
                                b = giVar.j;
                                if (b != 0) {
                                    yhVar.O(i3, charSequenceU);
                                } else {
                                    yhVar.O(i3, charSequenceU);
                                }
                                yhVar.I();
                            } else {
                                if (giVar.u) {
                                    yhVar.N(i3, charSequenceU);
                                } else {
                                    yhVar.Q(charSequenceU);
                                    Handler handler = yhVar.Z;
                                    sh shVar = new sh(yhVar, i3, charSequenceU);
                                    contextJ = yhVar.j();
                                    if (contextJ != null) {
                                        str = Build.MODEL;
                                        if (i4 == 28) {
                                            i2 = 2000;
                                        } else {
                                            stringArray = contextJ.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                            length = stringArray.length;
                                            i = 0;
                                            while (true) {
                                                if (i < length) {
                                                    i2 = 2000;
                                                } else if (str.startsWith(stringArray[i])) {
                                                    i++;
                                                }
                                            }
                                        }
                                    } else {
                                        i2 = 2000;
                                    }
                                    handler.postDelayed(shVar, i2);
                                }
                                yhVar.a0.u = true;
                            }
                        } else {
                            if (charSequenceU == null) {
                                charSequenceU = yhVar.m(R.string.default_error_msg) + " " + i3;
                            }
                            yhVar.N(i3, charSequenceU);
                        }
                    } else if (yhVar.L()) {
                        if (charSequenceU == null) {
                            charSequenceU = vy0.u(yhVar.j(), i3);
                        }
                        giVar = yhVar.a0;
                        if (i3 == 5) {
                            b = giVar.j;
                            if (b != 0 || b == 3) {
                                yhVar.O(i3, charSequenceU);
                            }
                            yhVar.I();
                        } else {
                            if (giVar.u) {
                                yhVar.N(i3, charSequenceU);
                            } else {
                                yhVar.Q(charSequenceU);
                                Handler handler2 = yhVar.Z;
                                sh shVar2 = new sh(yhVar, i3, charSequenceU);
                                contextJ = yhVar.j();
                                if (contextJ != null) {
                                    str = Build.MODEL;
                                    if (i4 == 28 || str == null) {
                                        i2 = 2000;
                                    } else {
                                        stringArray = contextJ.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                        length = stringArray.length;
                                        i = 0;
                                        while (true) {
                                            if (i < length) {
                                                i2 = 2000;
                                            } else if (str.startsWith(stringArray[i])) {
                                                i++;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = 2000;
                                }
                                handler2.postDelayed(shVar2, i2);
                            }
                            yhVar.a0.u = true;
                        }
                    } else {
                        if (charSequenceU == null) {
                            charSequenceU = yhVar.m(R.string.default_error_msg) + " " + i3;
                        }
                        yhVar.N(i3, charSequenceU);
                    }
                    gi giVar3 = yhVar.a0;
                    g21 g21Var2 = giVar3.q;
                    if (g21Var2 == null) {
                        g21Var2 = new g21();
                        giVar3.q = g21Var2;
                    }
                    gi.h(g21Var2, null);
                }
                break;
            case 2:
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (yhVar.L()) {
                        yhVar.Q(charSequence);
                    }
                    gi giVar4 = yhVar.a0;
                    g21 g21Var3 = giVar4.q;
                    if (g21Var3 == null) {
                        g21Var3 = new g21();
                        giVar4.q = g21Var3;
                    }
                    gi.h(g21Var3, null);
                }
                break;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    if (yhVar.L()) {
                        yhVar.Q(yhVar.m(R.string.fingerprint_not_recognized));
                    }
                    gi giVar5 = yhVar.a0;
                    if (giVar5.l) {
                        Executor q7Var = giVar5.b;
                        if (q7Var == null) {
                            q7Var = new q7((byte) 2);
                        }
                        q7Var.execute(new y4(yhVar, (byte) 2));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    gi giVar6 = yhVar.a0;
                    g21 g21Var4 = giVar6.s;
                    if (g21Var4 == null) {
                        g21Var4 = new g21();
                        giVar6.s = g21Var4;
                    }
                    gi.h(g21Var4, Boolean.FALSE);
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue()) {
                    if (yhVar.K()) {
                        yhVar.M();
                    } else {
                        gi giVar7 = yhVar.a0;
                        String str2 = giVar7.i;
                        if (str2 != null) {
                            strM = str2;
                        } else if (giVar7.d != null) {
                            strM = "Cancelar";
                        }
                        if (strM == null) {
                            strM = yhVar.m(R.string.default_error_msg);
                        }
                        yhVar.N(13, strM);
                        yhVar.H(2);
                    }
                    yhVar.a0.g(false);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    yhVar.H(1);
                    yhVar.I();
                    gi giVar8 = yhVar.a0;
                    g21 g21Var5 = giVar8.v;
                    if (g21Var5 == null) {
                        g21Var5 = new g21();
                        giVar8.v = g21Var5;
                    }
                    gi.h(g21Var5, Boolean.FALSE);
                }
                break;
        }
    }
}
