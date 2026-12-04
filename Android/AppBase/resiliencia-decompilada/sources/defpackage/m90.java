package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m90 implements j90 {
    public final b5 a;
    public final b5 b;
    public final h90 d;
    public j21 f;
    public t90 h;
    public final t90 c = new t90(2, null, 14);
    public final k90 e = new k90(this);
    public final q21 g = new q21(1);

    public m90(b5 b5Var, b5 b5Var2) {
        this.a = b5Var;
        this.b = b5Var2;
        this.d = new h90(this, b5Var2);
    }

    public final boolean a(boolean z) {
        o61 o61Var;
        if (f() != null) {
            t90 t90VarF = f();
            i(null);
            if (t90VarF != null) {
                s90 s90Var = s90.f;
                s90 s90Var2 = s90.h;
                t90VarF.F0(s90Var, s90Var2);
                if (!t90VarF.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var = t90VarF.f.j;
                dr0 dr0VarQ = to1.Q(t90VarF);
                while (dr0VarQ != null) {
                    if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                        while (o01Var != null) {
                            if ((o01Var.h & 1024) != 0) {
                                o01 o01VarM = o01Var;
                                f31 f31Var = null;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof t90) {
                                        ((t90) o01VarM).F0(s90.g, s90Var2);
                                    } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                        int i = 0;
                                        for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                            if ((o01Var2.h & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    o01VarM = o01Var2;
                                                } else {
                                                    if (f31Var == null) {
                                                        f31Var = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM != null) {
                                                        f31Var.b(o01VarM);
                                                        o01VarM = null;
                                                    }
                                                    f31Var.b(o01Var2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    o01VarM = to1.M(f31Var);
                                }
                            }
                            o01Var = o01Var.j;
                        }
                    }
                    dr0VarQ = dr0VarQ.u();
                    o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                }
            }
        }
        return true;
    }

    public final boolean b(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = qk.O(this.c).ordinal()) == 0) {
            a(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                dk.n();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            c();
        }
        return z3;
    }

    public final void c() {
        b5 b5Var = this.a;
        if (b5Var.isFocused() || b5Var.hasFocus()) {
            b5Var.clearFocus();
        } else if (b5Var.hasFocus()) {
            View viewFindFocus = b5Var.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            b5Var.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0157 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0167 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:316:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:323:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x005b A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0160 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0149 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[ADDED_TO_REGION, LOOP:12: B:39:0x0078->B:67:0x00c4, LOOP_START, PHI: r6
  0x0078: PHI (r6v29 o01) = (r6v23 o01), (r6v30 o01) binds: [B:38:0x0076, B:67:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[ADDED_TO_REGION, LOOP:16: B:85:0x0102->B:113:0x014e, LOOP_START, PHI: r12
  0x0102: PHI (r12v14 o01) = (r12v8 o01), (r12v15 o01) binds: [B:84:0x0100, B:113:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0104 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0113 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0119 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [f31] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [f31] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v25, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v29, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v30, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v34, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [f31] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r6v39 */
    public final boolean d(KeyEvent keyEvent, zc0 zc0Var) {
        o01 o01Var;
        dr0 dr0VarQ;
        Object obj;
        Object obj2;
        o01 o01Var2;
        o61 o61Var;
        o01 o01VarM;
        f31 f31Var;
        o01 o01Var3;
        dr0 dr0VarQ2;
        Object obj3;
        Object obj4;
        o61 o61Var2;
        f31 f31Var2;
        o01 o01VarM2;
        int size;
        o61 o61Var3;
        boolean z;
        t90 t90Var = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!j(keyEvent)) {
                Trace.endSection();
                return false;
            }
            t90 t90VarU = tx.U(t90Var);
            if (t90VarU != null) {
                if (!t90VarU.f.s) {
                    kk0.b("visitLocalDescendants called on an unattached node");
                }
                o01 o01Var4 = t90VarU.f;
                if ((o01Var4.i & 9216) != 0) {
                    o01Var2 = null;
                    for (o01 o01Var5 = o01Var4.k; o01Var5 != null; o01Var5 = o01Var5.k) {
                        int i = o01Var5.h;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            o01Var2 = o01Var5;
                        }
                    }
                } else {
                    o01Var2 = null;
                }
                if (o01Var2 == null) {
                    if (t90VarU == null) {
                        if (!t90Var.f.s) {
                            kk0.b("visitAncestors called on an unattached node");
                        }
                        o01Var = t90Var.f.j;
                        dr0VarQ = to1.Q(t90Var);
                        loop15: while (true) {
                            if (dr0VarQ != null) {
                                obj = null;
                                break;
                            }
                            if ((((o01) dr0VarQ.J.g).i & 8192) != 0) {
                                while (o01Var != null) {
                                    if ((o01Var.h & 8192) != 0) {
                                        o01VarM = o01Var;
                                        f31Var = null;
                                        while (o01VarM != null) {
                                            if (o01VarM instanceof qp0) {
                                                obj = o01VarM;
                                                break loop15;
                                            }
                                            if ((o01VarM.h & 8192) == 0) {
                                            }
                                            o01VarM = to1.M(f31Var);
                                        }
                                    }
                                    o01Var = o01Var.j;
                                }
                            }
                            dr0VarQ = dr0VarQ.u();
                            if (dr0VarQ != null) {
                            }
                        }
                        obj2 = (qp0) obj;
                        if (obj2 != null) {
                            o01Var2 = ((o01) obj2).f;
                        } else {
                            o01Var2 = null;
                        }
                    } else {
                        if (!t90VarU.f.s) {
                            kk0.b("visitAncestors called on an unattached node");
                        }
                        o01Var3 = t90VarU.f;
                        dr0VarQ2 = to1.Q(t90VarU);
                        loop11: while (true) {
                            if (dr0VarQ2 != null) {
                                obj3 = null;
                                break;
                            }
                            if ((((o01) dr0VarQ2.J.g).i & 8192) != 0) {
                                while (o01Var3 != null) {
                                    if ((o01Var3.h & 8192) != 0) {
                                        f31Var2 = null;
                                        o01VarM2 = o01Var3;
                                        while (o01VarM2 != null) {
                                            if (o01VarM2 instanceof qp0) {
                                                obj3 = o01VarM2;
                                                break loop11;
                                            }
                                            if ((o01VarM2.h & 8192) == 0) {
                                            }
                                            o01VarM2 = to1.M(f31Var2);
                                        }
                                    }
                                    o01Var3 = o01Var3.j;
                                }
                            }
                            dr0VarQ2 = dr0VarQ2.u();
                            if (dr0VarQ2 != null) {
                            }
                        }
                        obj4 = (qp0) obj3;
                        if (obj4 != null) {
                            o01Var2 = ((o01) obj4).f;
                        } else {
                            if (!t90Var.f.s) {
                                kk0.b("visitAncestors called on an unattached node");
                            }
                            o01Var = t90Var.f.j;
                            dr0VarQ = to1.Q(t90Var);
                            loop15: while (true) {
                                if (dr0VarQ != null) {
                                    obj = null;
                                    break;
                                }
                                if ((((o01) dr0VarQ.J.g).i & 8192) != 0) {
                                    while (o01Var != null) {
                                        if ((o01Var.h & 8192) != 0) {
                                            o01VarM = o01Var;
                                            f31Var = null;
                                            while (o01VarM != null) {
                                                if (o01VarM instanceof qp0) {
                                                    obj = o01VarM;
                                                    break loop15;
                                                }
                                                if ((o01VarM.h & 8192) == 0) {
                                                }
                                                o01VarM = to1.M(f31Var);
                                            }
                                        }
                                        o01Var = o01Var.j;
                                    }
                                }
                                dr0VarQ = dr0VarQ.u();
                                if (dr0VarQ != null) {
                                }
                            }
                            obj2 = (qp0) obj;
                            if (obj2 != null) {
                                o01Var2 = ((o01) obj2).f;
                            } else {
                                o01Var2 = null;
                            }
                        }
                    }
                }
            } else if (t90VarU == null) {
                if (!t90Var.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01Var = t90Var.f.j;
                dr0VarQ = to1.Q(t90Var);
                loop15: while (true) {
                    if (dr0VarQ != null) {
                        obj = null;
                        break;
                    }
                    if ((((o01) dr0VarQ.J.g).i & 8192) != 0) {
                        while (o01Var != null) {
                            if ((o01Var.h & 8192) != 0) {
                                o01VarM = o01Var;
                                f31Var = null;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof qp0) {
                                        obj = o01VarM;
                                        break loop15;
                                    }
                                    if ((o01VarM.h & 8192) == 0 && (o01VarM instanceof oz)) {
                                        o01 o01Var6 = ((oz) o01VarM).u;
                                        int i2 = 0;
                                        while (o01Var6 != null) {
                                            if ((o01Var6.h & 8192) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    o01VarM = o01VarM;
                                                    f31Var = f31Var;
                                                    f31Var = f31Var;
                                                    o01VarM = o01Var6;
                                                } else {
                                                    if (f31Var == null) {
                                                        f31Var = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM != null) {
                                                        f31Var.b(o01VarM);
                                                        o01VarM = null;
                                                    }
                                                    f31Var.b(o01Var6);
                                                }
                                            } else {
                                                o01VarM = o01VarM;
                                                f31Var = f31Var;
                                            }
                                            o01Var6 = o01Var6.k;
                                            o01VarM = o01VarM;
                                            f31Var = f31Var;
                                        }
                                        if (i2 == 1) {
                                            o01VarM = o01VarM;
                                            f31Var = f31Var;
                                        } else {
                                            o01VarM = o01VarM;
                                            f31Var = f31Var;
                                        }
                                    }
                                    o01VarM = to1.M(f31Var);
                                }
                            }
                            o01Var = o01Var.j;
                        }
                    }
                    dr0VarQ = dr0VarQ.u();
                    o01Var = (dr0VarQ != null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                }
                obj2 = (qp0) obj;
                if (obj2 != null) {
                    o01Var2 = ((o01) obj2).f;
                } else {
                    o01Var2 = null;
                }
            } else {
                if (!t90VarU.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01Var3 = t90VarU.f;
                dr0VarQ2 = to1.Q(t90VarU);
                loop11: while (true) {
                    if (dr0VarQ2 != null) {
                        obj3 = null;
                        break;
                    }
                    if ((((o01) dr0VarQ2.J.g).i & 8192) != 0) {
                        while (o01Var3 != null) {
                            if ((o01Var3.h & 8192) != 0) {
                                f31Var2 = null;
                                o01VarM2 = o01Var3;
                                while (o01VarM2 != null) {
                                    if (o01VarM2 instanceof qp0) {
                                        obj3 = o01VarM2;
                                        break loop11;
                                    }
                                    if ((o01VarM2.h & 8192) == 0 && (o01VarM2 instanceof oz)) {
                                        o01 o01Var7 = ((oz) o01VarM2).u;
                                        int i3 = 0;
                                        while (o01Var7 != null) {
                                            if ((o01Var7.h & 8192) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    o01VarM2 = o01VarM2;
                                                    f31Var2 = f31Var2;
                                                    f31Var2 = f31Var2;
                                                    o01VarM2 = o01Var7;
                                                } else {
                                                    if (f31Var2 == null) {
                                                        f31Var2 = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM2 != null) {
                                                        f31Var2.b(o01VarM2);
                                                        o01VarM2 = null;
                                                    }
                                                    f31Var2.b(o01Var7);
                                                }
                                            } else {
                                                o01VarM2 = o01VarM2;
                                                f31Var2 = f31Var2;
                                            }
                                            o01Var7 = o01Var7.k;
                                            o01VarM2 = o01VarM2;
                                            f31Var2 = f31Var2;
                                        }
                                        if (i3 == 1) {
                                            o01VarM2 = o01VarM2;
                                            f31Var2 = f31Var2;
                                        } else {
                                            o01VarM2 = o01VarM2;
                                            f31Var2 = f31Var2;
                                        }
                                    }
                                    o01VarM2 = to1.M(f31Var2);
                                }
                            }
                            o01Var3 = o01Var3.j;
                        }
                    }
                    dr0VarQ2 = dr0VarQ2.u();
                    o01Var3 = (dr0VarQ2 != null || (o61Var2 = dr0VarQ2.J) == null) ? null : (d32) o61Var2.f;
                }
                obj4 = (qp0) obj3;
                if (obj4 != null) {
                    o01Var2 = ((o01) obj4).f;
                } else {
                    if (!t90Var.f.s) {
                        kk0.b("visitAncestors called on an unattached node");
                    }
                    o01Var = t90Var.f.j;
                    dr0VarQ = to1.Q(t90Var);
                    loop15: while (true) {
                        if (dr0VarQ != null) {
                            obj = null;
                            break;
                        }
                        if ((((o01) dr0VarQ.J.g).i & 8192) != 0) {
                            while (o01Var != null) {
                                if ((o01Var.h & 8192) != 0) {
                                    o01VarM = o01Var;
                                    f31Var = null;
                                    while (o01VarM != null) {
                                        if (o01VarM instanceof qp0) {
                                            obj = o01VarM;
                                            break loop15;
                                        }
                                        if ((o01VarM.h & 8192) == 0) {
                                        }
                                        o01VarM = to1.M(f31Var);
                                    }
                                }
                                o01Var = o01Var.j;
                            }
                        }
                        dr0VarQ = dr0VarQ.u();
                        if (dr0VarQ != null) {
                        }
                    }
                    obj2 = (qp0) obj;
                    if (obj2 != null) {
                        o01Var2 = ((o01) obj2).f;
                    } else {
                        o01Var2 = null;
                    }
                }
            }
            if (o01Var2 != null) {
                if (!o01Var2.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var8 = o01Var2.f.j;
                dr0 dr0VarQ3 = to1.Q(o01Var2);
                ArrayList arrayList = null;
                while (dr0VarQ3 != null) {
                    if ((((o01) dr0VarQ3.J.g).i & 8192) != 0) {
                        while (o01Var8 != null) {
                            if ((o01Var8.h & 8192) != 0) {
                                o01 o01VarM3 = o01Var8;
                                f31 f31Var3 = null;
                                while (o01VarM3 != null) {
                                    if (o01VarM3 instanceof qp0) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(o01VarM3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (o01VarM3.h & 8192) != 0 && (o01VarM3 instanceof oz)) {
                                        int i4 = 0;
                                        for (o01 o01Var9 = ((oz) o01VarM3).u; o01Var9 != null; o01Var9 = o01Var9.k) {
                                            if ((o01Var9.h & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    o01VarM3 = o01Var9;
                                                } else {
                                                    if (f31Var3 == null) {
                                                        f31Var3 = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM3 != null) {
                                                        f31Var3.b(o01VarM3);
                                                        o01VarM3 = null;
                                                    }
                                                    f31Var3.b(o01Var9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    o01VarM3 = to1.M(f31Var3);
                                }
                            }
                            o01Var8 = o01Var8.j;
                        }
                    }
                    dr0VarQ3 = dr0VarQ3.u();
                    o01Var8 = (dr0VarQ3 == null || (o61Var3 = dr0VarQ3.J) == null) ? null : (d32) o61Var3.f;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (((qp0) arrayList.get(size)).k(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size = i5;
                    }
                }
                ?? M = o01Var2.f;
                ?? f31Var4 = 0;
                while (M != 0) {
                    if (M instanceof qp0) {
                        if (((qp0) M).k(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M.h & 8192) != 0 && (M instanceof oz)) {
                        o01 o01Var10 = ((oz) M).u;
                        int i6 = 0;
                        while (o01Var10 != null) {
                            if ((o01Var10.h & 8192) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    f31Var4 = f31Var4;
                                    M = M;
                                    f31Var4 = f31Var4;
                                    M = o01Var10;
                                } else {
                                    if (f31Var4 == 0) {
                                        f31Var4 = new f31(new o01[16]);
                                    }
                                    if (M != 0) {
                                        f31Var4.b(M);
                                        M = 0;
                                    }
                                    f31Var4.b(o01Var10);
                                }
                            } else {
                                f31Var4 = f31Var4;
                                M = M;
                            }
                            o01Var10 = o01Var10.k;
                            f31Var4 = f31Var4;
                            M = M;
                        }
                        if (i6 == 1) {
                            f31Var4 = f31Var4;
                            M = M;
                        } else {
                            f31Var4 = f31Var4;
                            M = M;
                        }
                    }
                    M = to1.M(f31Var4);
                }
                if (((Boolean) zc0Var.a()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? M2 = o01Var2.f;
                ?? f31Var5 = 0;
                while (M2 != 0) {
                    if (M2 instanceof qp0) {
                        if (((qp0) M2).S(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M2.h & 8192) != 0 && (M2 instanceof oz)) {
                        o01 o01Var11 = ((oz) M2).u;
                        int i7 = 0;
                        while (o01Var11 != null) {
                            if ((o01Var11.h & 8192) != 0) {
                                i7++;
                                if (i7 == 1) {
                                    M2 = M2;
                                    f31Var5 = f31Var5;
                                    f31Var5 = f31Var5;
                                    M2 = o01Var11;
                                } else {
                                    if (f31Var5 == 0) {
                                        f31Var5 = new f31(new o01[16]);
                                    }
                                    if (M2 != 0) {
                                        f31Var5.b(M2);
                                        M2 = 0;
                                    }
                                    f31Var5.b(o01Var11);
                                }
                            } else {
                                M2 = M2;
                                f31Var5 = f31Var5;
                            }
                            o01Var11 = o01Var11.k;
                            M2 = M2;
                            f31Var5 = f31Var5;
                        }
                        if (i7 == 1) {
                            M2 = M2;
                            f31Var5 = f31Var5;
                        } else {
                            M2 = M2;
                            f31Var5 = f31Var5;
                        }
                    }
                    M2 = to1.M(f31Var5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((qp0) arrayList.get(i8)).S(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean e(int i, rl1 rl1Var, kd0 kd0Var) {
        boolean zG;
        t90 t90Var;
        o61 o61Var;
        t90 t90Var2 = this.c;
        t90 t90VarU = tx.U(t90Var2);
        byte b = 4;
        b5 b5Var = this.b;
        boolean zBooleanValue = false;
        if (t90VarU != null) {
            mq0 layoutDirection = b5Var.getLayoutDirection();
            n90 n90VarG0 = t90VarU.G0();
            o90 o90Var = n90VarG0.h;
            o90 o90Var2 = n90VarG0.i;
            if (i == 1) {
                o90Var = n90VarG0.b;
            } else if (i == 2) {
                o90Var = n90VarG0.c;
            } else if (i == 5) {
                o90Var = n90VarG0.d;
            } else if (i == 6) {
                o90Var = n90VarG0.e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        dk.n();
                        return null;
                    }
                    o90Var = o90Var2;
                }
                if (o90Var == o90.b) {
                    o90Var = null;
                }
                if (o90Var == null) {
                    o90Var = n90VarG0.f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    o90Var = o90Var2;
                } else if (iOrdinal2 != 1) {
                    dk.n();
                    return null;
                }
                if (o90Var == o90.b) {
                    o90Var = null;
                }
                if (o90Var == null) {
                    o90Var = n90VarG0.g;
                }
            } else {
                if (i != 7 && i != 8) {
                    dk.t("invalid FocusDirection");
                    return null;
                }
                m90 m90Var = (m90) ((b5) to1.R(t90VarU)).getFocusOwner();
                t90 t90VarF = m90Var.f();
                if (i == 7) {
                    n90VarG0.j.getClass();
                } else {
                    n90VarG0.k.getClass();
                }
                o90Var = t90VarF != m90Var.f() ? o90.d : o90.b;
            }
            o90 o90Var3 = o90.c;
            if (!sm.d(o90Var, o90Var3)) {
                if (sm.d(o90Var, o90.d)) {
                    t90 t90VarU2 = tx.U(t90Var2);
                    if (t90VarU2 != null) {
                        return (Boolean) kd0Var.k(t90VarU2);
                    }
                } else {
                    o90 o90Var4 = o90.b;
                    if (!sm.d(o90Var, o90Var4)) {
                        if (o90Var == o90Var4) {
                            dk.t("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (o90Var == o90Var3) {
                            dk.t("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        f31 f31Var = o90Var.a;
                        int i2 = f31Var.h;
                        if (i2 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = f31Var.f;
                            boolean z = false;
                            for (int i3 = 0; i3 < i2; i3++) {
                                Object obj = (q90) objArr[i3];
                                if (!((o01) obj).f.s) {
                                    kk0.b("visitChildren called on an unattached node");
                                }
                                f31 f31Var2 = new f31(new o01[16]);
                                o01 o01Var = ((o01) obj).f;
                                o01 o01Var2 = o01Var.k;
                                if (o01Var2 == null) {
                                    to1.i(f31Var2, o01Var);
                                } else {
                                    f31Var2.b(o01Var2);
                                }
                                while (true) {
                                    int i4 = f31Var2.h;
                                    if (i4 == 0) {
                                        break;
                                    }
                                    o01 o01VarM = (o01) f31Var2.k(i4 - 1);
                                    if ((o01VarM.i & 1024) == 0) {
                                        to1.i(f31Var2, o01VarM);
                                    } else {
                                        while (o01VarM != null) {
                                            if ((o01VarM.h & 1024) != 0) {
                                                f31 f31Var3 = null;
                                                while (o01VarM != null) {
                                                    if (o01VarM instanceof t90) {
                                                        if (((Boolean) kd0Var.k((t90) o01VarM)).booleanValue()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                                        int i5 = 0;
                                                        for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                                            if ((o01Var3.h & 1024) != 0) {
                                                                i5++;
                                                                if (i5 == 1) {
                                                                    o01VarM = o01Var3;
                                                                } else {
                                                                    if (f31Var3 == null) {
                                                                        f31Var3 = new f31(new o01[16]);
                                                                    }
                                                                    if (o01VarM != null) {
                                                                        f31Var3.b(o01VarM);
                                                                        o01VarM = null;
                                                                    }
                                                                    f31Var3.b(o01Var3);
                                                                }
                                                            }
                                                        }
                                                        if (i5 == 1) {
                                                        }
                                                    }
                                                    o01VarM = to1.M(f31Var3);
                                                }
                                                break;
                                            }
                                            o01VarM = o01VarM.k;
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        t90VarU = null;
        mq0 layoutDirection2 = b5Var.getLayoutDirection();
        qa qaVar = new qa(t90VarU, this, kd0Var, b);
        if (i == 1 || i == 2) {
            if (i == 1) {
                zG = dw1.l(t90Var2, qaVar);
            } else {
                if (i != 2) {
                    dk.t("This function should only be used for 1-D focus search");
                    return null;
                }
                zG = dw1.g(t90Var2, qaVar);
            }
            return Boolean.valueOf(zG);
        }
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return za1.K(i, qaVar, t90Var2, rl1Var);
        }
        if (i == 7) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    dk.n();
                    return null;
                }
                b = 3;
            }
            t90 t90VarU3 = tx.U(t90Var2);
            if (t90VarU3 != null) {
                return za1.K(b, qaVar, t90VarU3, rl1Var);
            }
            return null;
        }
        if (i != 8) {
            h81.n(c90.a(i), "Focus search invoked with invalid FocusDirection ");
            return null;
        }
        t90 t90VarU4 = tx.U(t90Var2);
        if (t90VarU4 == null) {
            t90Var = null;
            break;
        }
        if (!t90VarU4.f.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var4 = t90VarU4.f.j;
        dr0 dr0VarQ = to1.Q(t90VarU4);
        loop5: while (true) {
            if (dr0VarQ == null) {
                t90Var = null;
                break;
            }
            if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                while (o01Var4 != null) {
                    if ((o01Var4.h & 1024) != 0) {
                        o01 o01VarM2 = o01Var4;
                        f31 f31Var4 = null;
                        while (o01VarM2 != null) {
                            if (o01VarM2 instanceof t90) {
                                t90 t90Var3 = (t90) o01VarM2;
                                if (t90Var3.G0().a) {
                                    t90Var = t90Var3;
                                    break loop5;
                                }
                            } else if ((o01VarM2.h & 1024) != 0 && (o01VarM2 instanceof oz)) {
                                int i6 = 0;
                                for (o01 o01Var5 = ((oz) o01VarM2).u; o01Var5 != null; o01Var5 = o01Var5.k) {
                                    if ((o01Var5.h & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            o01VarM2 = o01Var5;
                                        } else {
                                            if (f31Var4 == null) {
                                                f31Var4 = new f31(new o01[16]);
                                            }
                                            if (o01VarM2 != null) {
                                                f31Var4.b(o01VarM2);
                                                o01VarM2 = null;
                                            }
                                            f31Var4.b(o01Var5);
                                        }
                                    }
                                }
                                if (i6 != 1) {
                                    o01VarM2 = to1.M(f31Var4);
                                }
                            }
                            o01VarM2 = to1.M(f31Var4);
                        }
                    }
                    o01Var4 = o01Var4.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var4 = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
        if (t90Var != null && t90Var != t90Var2) {
            zBooleanValue = ((Boolean) qaVar.k(t90Var)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final t90 f() {
        t90 t90Var = this.h;
        if (t90Var == null || !t90Var.s) {
            return null;
        }
        return t90Var;
    }

    public final boolean g(int i, boolean z) {
        yl1 yl1Var = new yl1();
        yl1Var.f = Boolean.FALSE;
        t90 t90VarF = f();
        Boolean boolE = e(i, this.a.getEmbeddedViewFocusRect(), new l90(yl1Var, i));
        if (!sm.d(boolE, Boolean.TRUE) || t90VarF == f()) {
            if (boolE != null && yl1Var.f != null) {
                if (!boolE.booleanValue() || !((Boolean) yl1Var.f).booleanValue()) {
                    if ((i == 1 || i == 2) && z && b(i, false, false)) {
                        Boolean boolE2 = e(i, null, new x4(i, (byte) 3));
                        if (boolE2 != null ? boolE2.booleanValue() : false) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean h(int i) {
        if (!b(i, false, false)) {
            return false;
        }
        Boolean boolE = e(i, null, new x4(i, (byte) 2));
        boolean zBooleanValue = boolE != null ? boolE.booleanValue() : false;
        if (!zBooleanValue) {
            c();
        }
        return zBooleanValue;
    }

    public final void i(t90 t90Var) {
        t90 t90Var2 = this.h;
        this.h = t90Var;
        q21 q21Var = this.g;
        Object[] objArr = q21Var.a;
        int i = q21Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((i90) objArr[i2]).a(t90Var2, t90Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3, types: [int] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    public final boolean j(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        boolean z;
        long j;
        int iNumberOfTrailingZeros2;
        long[] jArr;
        int i;
        long jT = np0.t(keyEvent);
        int iY = np0.y(keyEvent);
        int i2 = -862048943;
        long j2 = 0;
        char c = '\b';
        int i3 = 0;
        boolean z2 = true;
        if (iY != 2) {
            if (iY != 1) {
                return true;
            }
            j21 j21Var = this.f;
            if (j21Var == null || !j21Var.a(jT)) {
                return false;
            }
            j21 j21Var2 = this.f;
            if (j21Var2 != null) {
                int iHashCode = Long.hashCode(jT) * (-862048943);
                int i4 = iHashCode ^ (iHashCode << 16);
                int i5 = i4 & 127;
                int i6 = j21Var2.c;
                int i7 = i4 >>> 7;
                loop5: while (true) {
                    int i8 = i7 & i6;
                    long[] jArr2 = j21Var2.a;
                    int i9 = i8 >> 3;
                    int i10 = (i8 & 7) << 3;
                    long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
                    long j4 = (((long) i5) * 72340172838076673L) ^ j3;
                    for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                        if (j21Var2.b[iNumberOfTrailingZeros] == jT) {
                            break loop5;
                        }
                    }
                    if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i3 += 8;
                    i7 = i8 + i3;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    j21Var2.d--;
                    long[] jArr3 = j21Var2.a;
                    int i11 = j21Var2.c;
                    int i12 = iNumberOfTrailingZeros >> 3;
                    int i13 = (iNumberOfTrailingZeros & 7) << 3;
                    long j6 = (jArr3[i12] & (~(255 << i13))) | (254 << i13);
                    jArr3[i12] = j6;
                    jArr3[(((iNumberOfTrailingZeros - 7) & i11) + (i11 & 7)) >> 3] = j6;
                    return true;
                }
            }
            return true;
        }
        j21 j21Var3 = this.f;
        if (j21Var3 == null) {
            j21Var3 = new j21(3);
            this.f = j21Var3;
        }
        j21 j21Var4 = j21Var3;
        int iHashCode2 = Long.hashCode(jT) * (-862048943);
        int i14 = iHashCode2 ^ (iHashCode2 << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = j21Var4.c;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr4 = j21Var4.a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            long j7 = (jArr4[i20] >>> i21) | ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
            int i22 = i2;
            long j8 = i16;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L);
            while (j10 != j2) {
                iNumberOfTrailingZeros2 = (i18 + (Long.numberOfTrailingZeros(j10) >> 3)) & i17;
                long j11 = j2;
                if (j21Var4.b[iNumberOfTrailingZeros2] == jT) {
                    z = true;
                    break loop0;
                }
                j10 &= j10 - 1;
                j2 = j11;
            }
            long j12 = j2;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != j12) {
                int iB = j21Var4.b(i15);
                if (j21Var4.e != 0 || ((j21Var4.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    z = true;
                    j = 128;
                } else {
                    int i23 = j21Var4.c;
                    if (i23 <= 8 || Long.compareUnsigned(((long) j21Var4.d) * 32, ((long) i23) * 25) > 0) {
                        z = true;
                        j = 128;
                        int iB2 = ir1.b(j21Var4.c);
                        long[] jArr5 = j21Var4.a;
                        long[] jArr6 = j21Var4.b;
                        int i24 = j21Var4.c;
                        j21Var4.c(iB2);
                        long[] jArr7 = j21Var4.a;
                        long[] jArr8 = j21Var4.b;
                        int i25 = j21Var4.c;
                        int i26 = 0;
                        while (i26 < i24) {
                            if (((jArr5[i26 >> 3] >> ((i26 & 7) << 3)) & 255) < 128) {
                                long j13 = jArr6[i26];
                                int iHashCode3 = Long.hashCode(j13) * i22;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                jArr = jArr7;
                                int iB3 = j21Var4.b(i27 >>> 7);
                                long j14 = i27 & 127;
                                int i28 = iB3 >> 3;
                                int i29 = (iB3 & 7) << 3;
                                long j15 = (jArr[i28] & (~(255 << i29))) | (j14 << i29);
                                jArr[i28] = j15;
                                jArr[(((iB3 - 7) & i25) + (i25 & 7)) >> 3] = j15;
                                jArr8[iB3] = j13;
                            } else {
                                jArr = jArr7;
                            }
                            i26++;
                            jArr7 = jArr;
                            jArr5 = jArr5;
                            jArr6 = jArr6;
                        }
                    } else {
                        long[] jArr9 = j21Var4.a;
                        int i30 = j21Var4.c;
                        long[] jArr10 = j21Var4.b;
                        int i31 = (i30 + 7) >> 3;
                        int i32 = 0;
                        while (i32 < i31) {
                            long j16 = jArr9[i32] & (-9187201950435737472L);
                            jArr9[i32] = ((~j16) + (j16 >>> 7)) & (-72340172838076674L);
                            i32++;
                            c = c;
                            i30 = i30;
                        }
                        char c2 = c;
                        int i33 = i30;
                        j = 128;
                        int iL0 = kf.l0(jArr9);
                        int i34 = iL0 - 1;
                        long j17 = 72057594037927935L;
                        jArr9[i34] = (jArr9[i34] & 72057594037927935L) | (-72057594037927936L);
                        jArr9[iL0] = jArr9[0];
                        int i35 = i33;
                        int i36 = 0;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j18 = (jArr9[i37] >> i38) & 255;
                            if (j18 != 128 && j18 == 254) {
                                int iHashCode4 = Long.hashCode(jArr10[i36]) * i22;
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                long j19 = j17;
                                int i40 = i39 >>> 7;
                                int iB4 = j21Var4.b(i40);
                                int i41 = i40 & i35;
                                char c3 = c2;
                                if (((iB4 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr9[i37] = ((~(255 << i38)) & jArr9[i37]) | (((long) (i39 & 127)) << i38);
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36++;
                                } else {
                                    int i42 = iB4 >> 3;
                                    long j20 = jArr9[i42];
                                    int i43 = (iB4 & 7) << 3;
                                    if (((j20 >> i43) & 255) == 128) {
                                        int i44 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        jArr9[i37] = (jArr9[i37] & (~(255 << i38))) | (128 << i38);
                                        jArr10[iB4] = jArr10[i44];
                                        jArr10[i44] = j12;
                                        i = i44;
                                    } else {
                                        int i45 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        long j21 = jArr10[iB4];
                                        jArr10[iB4] = jArr10[i45];
                                        jArr10[i45] = j21;
                                        i = i45 - 1;
                                    }
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36 = i + 1;
                                    i35 = i35;
                                }
                                j17 = j19;
                                c2 = c3;
                                z2 = z2;
                            } else {
                                i36++;
                            }
                        }
                        z = z2;
                        j21Var4.e = ir1.a(j21Var4.c) - j21Var4.d;
                    }
                    iB = j21Var4.b(i15);
                }
                iNumberOfTrailingZeros2 = iB;
                j21Var4.d++;
                int i46 = j21Var4.e;
                long[] jArr11 = j21Var4.a;
                int i47 = iNumberOfTrailingZeros2 >> 3;
                long j22 = jArr11[i47];
                int i48 = (iNumberOfTrailingZeros2 & 7) << 3;
                j21Var4.e = i46 - (((j22 >> i48) & 255) == j ? z : 0);
                int i49 = j21Var4.c;
                long j23 = (j22 & (~(255 << i48))) | (j8 << i48);
                jArr11[i47] = j23;
                jArr11[(((iNumberOfTrailingZeros2 - 7) & i49) + (i49 & 7)) >> 3] = j23;
                break;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i2 = i22;
            j2 = j12;
        }
        j21Var4.b[iNumberOfTrailingZeros2] = jT;
        return z;
    }
}
