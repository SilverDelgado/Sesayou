package defpackage;

import android.R;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends p1 {
    public final /* synthetic */ h5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(h5 h5Var) {
        super((byte) 0);
        this.h = h5Var;
    }

    @Override // defpackage.p1
    public final void h(int i, n1 n1Var, String str, Bundle bundle) {
        this.h.e(i, n1Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0207  */
    /* JADX WARN: Code duplicated, block: B:103:0x0257  */
    /* JADX WARN: Code duplicated, block: B:105:0x025b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0261  */
    /* JADX WARN: Code duplicated, block: B:112:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0282  */
    /* JADX WARN: Code duplicated, block: B:114:0x0285  */
    /* JADX WARN: Code duplicated, block: B:116:0x0289  */
    /* JADX WARN: Code duplicated, block: B:117:0x028c  */
    /* JADX WARN: Code duplicated, block: B:120:0x029d  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:125:0x02af  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:133:0x0301  */
    /* JADX WARN: Code duplicated, block: B:136:0x030c  */
    /* JADX WARN: Code duplicated, block: B:138:0x031c  */
    /* JADX WARN: Code duplicated, block: B:144:0x033a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0342  */
    /* JADX WARN: Code duplicated, block: B:149:0x0354 A[LOOP:3: B:146:0x0340->B:149:0x0354, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0371  */
    /* JADX WARN: Code duplicated, block: B:156:0x0381  */
    /* JADX WARN: Code duplicated, block: B:162:0x039f  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:181:0x040e  */
    /* JADX WARN: Code duplicated, block: B:183:0x041c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0423  */
    /* JADX WARN: Code duplicated, block: B:187:0x0437  */
    /* JADX WARN: Code duplicated, block: B:189:0x0449  */
    /* JADX WARN: Code duplicated, block: B:191:0x0453  */
    /* JADX WARN: Code duplicated, block: B:193:0x0463  */
    /* JADX WARN: Code duplicated, block: B:196:0x0471  */
    /* JADX WARN: Code duplicated, block: B:199:0x0494  */
    /* JADX WARN: Code duplicated, block: B:201:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:208:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:214:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:216:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:219:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:230:0x050e  */
    /* JADX WARN: Code duplicated, block: B:232:0x0516  */
    /* JADX WARN: Code duplicated, block: B:235:0x051c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0523  */
    /* JADX WARN: Code duplicated, block: B:240:0x0530  */
    /* JADX WARN: Code duplicated, block: B:243:0x0536  */
    /* JADX WARN: Code duplicated, block: B:245:0x0539  */
    /* JADX WARN: Code duplicated, block: B:248:0x0550 A[LOOP:8: B:244:0x0537->B:248:0x0550, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x0558  */
    /* JADX WARN: Code duplicated, block: B:254:0x0563  */
    /* JADX WARN: Code duplicated, block: B:257:0x056c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0570  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:260:0x0575  */
    /* JADX WARN: Code duplicated, block: B:261:0x057c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0586  */
    /* JADX WARN: Code duplicated, block: B:267:0x058e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0592  */
    /* JADX WARN: Code duplicated, block: B:270:0x0596  */
    /* JADX WARN: Code duplicated, block: B:273:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:275:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:276:0x05af  */
    /* JADX WARN: Code duplicated, block: B:279:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:282:0x05da  */
    /* JADX WARN: Code duplicated, block: B:285:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:286:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:289:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0612  */
    /* JADX WARN: Code duplicated, block: B:293:0x061b  */
    /* JADX WARN: Code duplicated, block: B:294:0x0622  */
    /* JADX WARN: Code duplicated, block: B:297:0x0633  */
    /* JADX WARN: Code duplicated, block: B:298:0x063b  */
    /* JADX WARN: Code duplicated, block: B:301:0x0646  */
    /* JADX WARN: Code duplicated, block: B:302:0x064b  */
    /* JADX WARN: Code duplicated, block: B:305:0x0654  */
    /* JADX WARN: Code duplicated, block: B:307:0x0658  */
    /* JADX WARN: Code duplicated, block: B:309:0x0663  */
    /* JADX WARN: Code duplicated, block: B:312:0x066d  */
    /* JADX WARN: Code duplicated, block: B:314:0x0675  */
    /* JADX WARN: Code duplicated, block: B:317:0x0684  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:322:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:325:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:327:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:330:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:333:0x06da  */
    /* JADX WARN: Code duplicated, block: B:335:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:338:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:341:0x0711  */
    /* JADX WARN: Code duplicated, block: B:344:0x0727  */
    /* JADX WARN: Code duplicated, block: B:348:0x073b  */
    /* JADX WARN: Code duplicated, block: B:349:0x0742  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0745  */
    /* JADX WARN: Code duplicated, block: B:354:0x0758  */
    /* JADX WARN: Code duplicated, block: B:359:0x0777  */
    /* JADX WARN: Code duplicated, block: B:360:0x077a  */
    /* JADX WARN: Code duplicated, block: B:363:0x079c  */
    /* JADX WARN: Code duplicated, block: B:365:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:374:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:376:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:384:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:386:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:388:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:390:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:393:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:396:0x0812  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:404:0x082e  */
    /* JADX WARN: Code duplicated, block: B:407:0x083b  */
    /* JADX WARN: Code duplicated, block: B:410:0x085d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0865  */
    /* JADX WARN: Code duplicated, block: B:413:0x086b  */
    /* JADX WARN: Code duplicated, block: B:416:0x0874  */
    /* JADX WARN: Code duplicated, block: B:419:0x0882  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:422:0x088b  */
    /* JADX WARN: Code duplicated, block: B:427:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:429:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:431:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:432:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:434:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:436:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:438:0x08df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:441:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:446:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:449:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:451:0x090e  */
    /* JADX WARN: Code duplicated, block: B:453:0x0928  */
    /* JADX WARN: Code duplicated, block: B:455:0x0939  */
    /* JADX WARN: Code duplicated, block: B:459:0x094c  */
    /* JADX WARN: Code duplicated, block: B:461:0x0952  */
    /* JADX WARN: Code duplicated, block: B:462:0x0955  */
    /* JADX WARN: Code duplicated, block: B:464:0x0959  */
    /* JADX WARN: Code duplicated, block: B:465:0x095c  */
    /* JADX WARN: Code duplicated, block: B:468:0x096c  */
    /* JADX WARN: Code duplicated, block: B:470:0x0982  */
    /* JADX WARN: Code duplicated, block: B:473:0x0999 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:476:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:478:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:480:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:483:0x09be  */
    /* JADX WARN: Code duplicated, block: B:486:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:489:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:491:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:493:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:494:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:496:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:506:0x0a1c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:509:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:511:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:524:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:530:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:532:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:535:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:537:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:53:0x010f  */
    /* JADX WARN: Code duplicated, block: B:540:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:543:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:546:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:549:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:552:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:555:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:558:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:561:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:562:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:565:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:567:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:570:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:573:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:576:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:578:0x0b82  */
    /* JADX WARN: Code duplicated, block: B:580:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:583:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:585:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:587:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:591:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:593:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:594:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:596:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:598:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:600:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:602:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:605:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:607:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:611:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:612:0x0c50  */
    /* JADX WARN: Code duplicated, block: B:615:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:619:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:622:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:633:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:635:0x0ca5  */
    /* JADX WARN: Code duplicated, block: B:638:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:641:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:650:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x0555 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x07de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x07d9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0bcd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x093b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x093b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x016f  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:85:0x01af  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fe  */
    /* JADX WARN: Instruction removed from duplicated block: B:607:0x0c27, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:635:0x0ca5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18, types: [t50] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.p1
    public final n1 o(int i) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        n1 n1Var;
        int i2;
        tu1 tu1VarL;
        Integer numValueOf;
        int iIntValue;
        b21 b21Var;
        ez1 ez1Var;
        Resources resources;
        pu1 pu1Var;
        x21 x21Var;
        Object objG;
        boolean zI;
        List listJ;
        int size;
        boolean z;
        int i3;
        int i4;
        int i5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        xb xbVarZ;
        h5 h5Var;
        b21 b21Var2;
        tu1 tu1Var;
        x21 x21Var2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        n1 n1Var2;
        pu1 pu1Var2;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        av1 av1Var;
        x21 x21Var3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        tu1 tu1Var2;
        String strY;
        Object objG2;
        l82 l82Var;
        Object objG3;
        Boolean bool;
        Object objG4;
        List list;
        String str;
        Object objG5;
        String str2;
        Object objG6;
        n1 n1Var3;
        Object objG7;
        int i6;
        Object objG8;
        Boolean bool2;
        Object objG9;
        Integer num;
        int iIntValue2;
        av1 av1Var2;
        h5 h5Var2;
        boolean z2;
        tu1 tu1VarL2;
        boolean z3;
        Object objG10;
        Object objG11;
        t0 t0Var;
        Object objG12;
        t0 t0Var2;
        t0 t0Var3;
        String strO;
        ArrayList arrayList;
        CharSequence charSequenceE;
        uj1 uj1Var;
        float f;
        Object objG13;
        float f2;
        mr1 mr1Var;
        mr1 mr1Var2;
        int i7;
        CharSequence charSequence;
        boolean zG;
        int iD;
        b5 b5Var;
        int iD2;
        String str3;
        n1 n1Var4;
        t0 t0Var4;
        t0 t0Var5;
        t0 t0Var6;
        av1 av1Var3;
        List list2;
        int size2;
        c21 c21Var;
        m21 m21Var;
        int[] iArr;
        int i8;
        int[] iArrCopyOf;
        int i9;
        int i10;
        ArrayList arrayList2;
        int i11;
        x21 x21Var4;
        Object objG14;
        Object objG15;
        t0 t0Var7;
        Object objG16;
        t0 t0Var8;
        Object objG17;
        t0 t0Var9;
        Object objG18;
        t0 t0Var10;
        Object objG19;
        Object objG20;
        Object objG21;
        boolean zU;
        mq0 mq0Var;
        dr0 dr0Var;
        i1 i1Var;
        i1 i1Var2;
        Object objG22;
        tu1 tu1VarL3;
        Object objG23;
        Object objG24;
        mo moVar;
        ArrayList arrayList3;
        List listJ2;
        int size3;
        int i12;
        int i13;
        boolean zE;
        int i14;
        int i15;
        Object objG25;
        tu1 tu1Var3;
        t0 t0Var11;
        av1 av1Var4;
        t0 t0Var12;
        String str4;
        List list3;
        dr0 dr0VarU;
        pu1 pu1VarW;
        boolean zD;
        Object objG26;
        pu1 pu1VarW2;
        t0 t0Var13;
        t0 t0Var14;
        t0 t0Var15;
        t0 t0Var16;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        Object objG27;
        int iD3;
        tu1 tu1VarL4;
        boolean zBooleanValue;
        pu1 pu1Var3;
        av1 av1Var5;
        Object objG28;
        yz density;
        ke keVar;
        SpannableString spannableString2;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString3;
        ?? arrayList5;
        ?? arrayList6;
        int size4;
        int i16;
        ?? arrayList7;
        int size5;
        int i17;
        int size6;
        int i18;
        wb wbVar;
        int i19;
        Object obj;
        int i20;
        nv0 nv0Var;
        WeakHashMap weakHashMap;
        Object hrVar;
        wb wbVar2;
        mv0 mv0Var;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        int size7;
        int i21;
        wb wbVar3;
        ad2 ad2Var;
        WeakHashMap weakHashMap3;
        Object uRLSpan2;
        int size8;
        int i22;
        wb wbVar4;
        he2 he2Var;
        int i23;
        int i24;
        int size9;
        int i25;
        wb wbVar5;
        int size10;
        int i26;
        int i27;
        int i28;
        long jB;
        ya0 ya0Var;
        wa0 wa0Var;
        l62 l62Var;
        long j;
        r42 r42Var;
        k62 hpVar;
        long jB2;
        SpannableString spannableString4;
        ya0 ya0Var2;
        int i29;
        int i30;
        int i31;
        tu1 tu1Var4;
        vl0 vl0VarN;
        int i32;
        vu1 vu1Var;
        boolean zD2;
        tu1 tu1Var5;
        Object parentForAccessibility;
        View view;
        h5 h5Var3 = this.h;
        AccessibilityManager accessibilityManager = h5Var3.l;
        b5 b5Var2 = h5Var3.i;
        if (b5Var2.getComposeViewContext().c.g().h == iu0.f) {
            if (accessibilityManager.isEnabled()) {
                n1Var4 = null;
            } else {
                n1Var4 = new n1(AccessibilityNodeInfo.obtain());
            }
            h5Var2 = h5Var3;
            i6 = i;
        } else {
            vu1 vu1Var2 = (vu1) h5Var3.n().b(i);
            if (vu1Var2 == null) {
                if (accessibilityManager.isEnabled()) {
                    n1Var4 = null;
                } else {
                    n1Var4 = new n1(AccessibilityNodeInfo.obtain());
                }
                h5Var2 = h5Var3;
                i6 = i;
            } else {
                tu1 tu1Var6 = vu1Var2.a;
                pu1 pu1VarK = tu1Var6.k();
                dr0 dr0Var2 = tu1Var6.c;
                Object objG29 = pu1VarK.f.g(xu1.o);
                if (objG29 == null) {
                    objG29 = null;
                }
                boolean zD3 = sm.d(objG29, Boolean.TRUE);
                if (!zD3) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    n1Var = new n1(accessibilityNodeInfoObtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        x0.k(accessibilityNodeInfoObtain, zD3);
                    } else {
                        n1Var.f(64, zD3);
                    }
                    if (i == -1) {
                        parentForAccessibility = b5Var2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        n1Var.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        tu1VarL = tu1Var6.l();
                        if (tu1VarL != null) {
                            numValueOf = Integer.valueOf(tu1VarL.f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            kk0.c("semanticsNode " + i + " has null parent");
                            dk.d();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == b5Var2.getSemanticsOwner().a().f) {
                            iIntValue = -1;
                        }
                        n1Var.b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(b5Var2, iIntValue);
                    }
                    n1Var.c = i;
                    accessibilityNodeInfoObtain.setSource(b5Var2, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(h5Var3.f(vu1Var2));
                    b21Var = h5Var3.O;
                    ez1Var = h5Var3.x;
                    resources = b5Var2.getContext().getResources();
                    n1Var.g("android.view.View");
                    pu1Var = tu1Var6.d;
                    x21Var = pu1Var.f;
                    if (x21Var.c(xu1.G)) {
                        n1Var.g("android.widget.EditText");
                    }
                    if (x21Var.c(xu1.C)) {
                        n1Var.g("android.widget.TextView");
                    }
                    objG = x21Var.g(xu1.z);
                    if (objG == null) {
                        objG = null;
                    }
                    if (((oo1) objG) != null && (tu1Var6.n() || tu1.j(4, tu1Var6).isEmpty())) {
                        n1Var.g("android.widget.Button");
                    }
                    accessibilityNodeInfoObtain.setPackageName(b5Var2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(p5.I(tu1Var6));
                    if (i2 >= 34) {
                        zI = x0.i(accessibilityManager);
                    } else {
                        zI = true;
                    }
                    listJ = tu1.j(4, tu1Var6);
                    size = listJ.size();
                    z = zI;
                    i3 = 0;
                    i4 = 0;
                    while (i4 < size) {
                        List list5 = listJ;
                        tu1Var4 = (tu1) listJ.get(i4);
                        int i33 = i4;
                        vl0VarN = h5Var3.n();
                        int i34 = size;
                        i32 = tu1Var4.f;
                        if (!vl0VarN.a(i32)) {
                            if (b5Var2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tu1Var4.c) == null) {
                                h81.m();
                                return null;
                            }
                            if (i32 != -1) {
                                vu1Var = (vu1) h5Var3.n().b(i32);
                                if (vu1Var != null || (tu1Var5 = vu1Var.a) == null) {
                                    zD2 = false;
                                } else {
                                    Object objG30 = tu1Var5.k().f.g(xu1.o);
                                    if (objG30 == null) {
                                        objG30 = null;
                                    }
                                    zD2 = sm.d(objG30, Boolean.TRUE);
                                }
                                if (z || !zD2) {
                                    accessibilityNodeInfoObtain.addChild(b5Var2, i32);
                                }
                                b21Var.f(i32, i3);
                                i3++;
                            }
                        }
                        i4 = i33 + 1;
                        listJ = list5;
                        size = i34;
                    }
                    i5 = h5Var3.p;
                    accessibilityNodeInfo = n1Var.a;
                    if (i == i5) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        n1Var.a(i1.d);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        n1Var.a(i1.c);
                    }
                    xbVarZ = yi.z(tu1Var6);
                    if (xbVarZ != null) {
                        b5Var2.getFontFamilyResolver();
                        density = b5Var2.getDensity();
                        keVar = h5Var3.K;
                        String str5 = xbVarZ.g;
                        list4 = xbVarZ.f;
                        spannableString2 = new SpannableString(str5);
                        arrayList4 = xbVarZ.h;
                        if (arrayList4 != null) {
                            size10 = arrayList4.size();
                            i26 = 0;
                            while (i26 < size10) {
                                ArrayList arrayList8 = arrayList4;
                                wb wbVar6 = (wb) arrayList4.get(i26);
                                int i35 = size10;
                                cz1 cz1Var = (cz1) wbVar6.a;
                                int i36 = i26;
                                i27 = wbVar6.b;
                                i28 = wbVar6.c;
                                h5 h5Var4 = h5Var3;
                                jB = cz1Var.a.b();
                                b21 b21Var3 = b21Var;
                                tu1 tu1Var7 = tu1Var6;
                                long j2 = cz1Var.b;
                                ya0Var = cz1Var.c;
                                wa0Var = cz1Var.d;
                                l62Var = cz1Var.j;
                                n1 n1Var5 = n1Var;
                                ow0 ow0Var = cz1Var.k;
                                x21 x21Var5 = x21Var;
                                AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoObtain;
                                j = cz1Var.l;
                                r42Var = cz1Var.m;
                                hpVar = cz1Var.a;
                                pu1 pu1Var4 = pu1Var;
                                AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo;
                                jB2 = hpVar.b();
                                int i37 = vo.h;
                                if (!yb2.a(jB, jB2)) {
                                    if (jB != 16) {
                                        hpVar = new hp(jB);
                                    } else {
                                        hpVar = j62.a;
                                    }
                                }
                                ra1.r(spannableString2, hpVar.b(), i27, i28);
                                spannableString4 = spannableString2;
                                ra1.s(spannableString4, j2, density, i27, i28);
                                if (ya0Var == null || wa0Var != null) {
                                    if (ya0Var == null) {
                                        ya0Var2 = ya0.h;
                                    } else {
                                        ya0Var2 = ya0Var;
                                    }
                                    if (wa0Var != null) {
                                        i29 = wa0Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    StyleSpan styleSpan = new StyleSpan(tm0.y(ya0Var2, i29));
                                    i30 = 33;
                                    spannableString4.setSpan(styleSpan, i27, i28, 33);
                                } else {
                                    i30 = 33;
                                }
                                if (r42Var != null) {
                                    i31 = r42Var.a;
                                    if ((i31 | 1) == i31) {
                                        spannableString4.setSpan(new UnderlineSpan(), i27, i28, i30);
                                    }
                                    if ((i31 | 2) == i31) {
                                        spannableString4.setSpan(new StrikethroughSpan(), i27, i28, i30);
                                    }
                                }
                                if (l62Var != null) {
                                    spannableString4.setSpan(new ScaleXSpan(l62Var.a), i27, i28, i30);
                                }
                                ra1.t(spannableString4, ow0Var, i27, i28);
                                if (j != 16) {
                                    spannableString4.setSpan(new BackgroundColorSpan(to1.T(j)), i27, i28, i30);
                                }
                                i26 = i36 + 1;
                                spannableString2 = spannableString4;
                                pu1Var = pu1Var4;
                                arrayList4 = arrayList8;
                                size10 = i35;
                                h5Var3 = h5Var4;
                                tu1Var6 = tu1Var7;
                                b21Var = b21Var3;
                                n1Var = n1Var5;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo5;
                                x21Var = x21Var5;
                                accessibilityNodeInfo = accessibilityNodeInfo6;
                            }
                        }
                        h5Var = h5Var3;
                        b21Var2 = b21Var;
                        tu1Var = tu1Var6;
                        AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo;
                        x21Var2 = x21Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        n1Var2 = n1Var;
                        spannableString3 = spannableString2;
                        pu1Var2 = pu1Var;
                        int length = str5.length();
                        arrayList5 = t50.f;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size9 = list4.size();
                            while (i25 < size9) {
                                Object obj2 = list4.get(i25);
                                wbVar5 = (wb) obj2;
                                if (!(wbVar5.a instanceof he2) && yb.b(0, length, wbVar5.b, wbVar5.c)) {
                                    arrayList6.add(obj2);
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size4 = arrayList6.size();
                        while (i16 < size4) {
                            wb wbVar7 = (wb) arrayList6.get(i16);
                            he2Var = (he2) wbVar7.a;
                            i23 = wbVar7.b;
                            i24 = wbVar7.c;
                            if (he2Var instanceof he2) {
                                dk.n();
                                return null;
                            }
                            spannableString3.setSpan(new TtsSpan.VerbatimBuilder(he2Var.a).build(), i23, i24, 33);
                        }
                        int length2 = str5.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size8 = list4.size();
                            while (i22 < size8) {
                                Object obj3 = list4.get(i22);
                                wbVar4 = (wb) obj3;
                                if (!(wbVar4.a instanceof ad2) && yb.b(0, length2, wbVar4.b, wbVar4.c)) {
                                    arrayList7.add(obj3);
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size5 = arrayList7.size();
                        while (i17 < size5) {
                            wb wbVar8 = (wb) arrayList7.get(i17);
                            ad2Var = (ad2) wbVar8.a;
                            int i38 = wbVar8.b;
                            int i39 = wbVar8.c;
                            weakHashMap3 = (WeakHashMap) keVar.g;
                            uRLSpan2 = weakHashMap3.get(ad2Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(ad2Var.a);
                                weakHashMap3.put(ad2Var, uRLSpan2);
                            }
                            spannableString3.setSpan((URLSpan) uRLSpan2, i38, i39, 33);
                        }
                        int length3 = str5.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size7 = list4.size();
                            while (i21 < size7) {
                                Object obj4 = list4.get(i21);
                                wbVar3 = (wb) obj4;
                                if (!(wbVar3.a instanceof nv0) && yb.b(0, length3, wbVar3.b, wbVar3.c)) {
                                    arrayList5.add(obj4);
                                }
                            }
                        }
                        size6 = arrayList5.size();
                        while (i18 < size6) {
                            wbVar = (wb) arrayList5.get(i18);
                            i19 = wbVar.b;
                            obj = wbVar.a;
                            i20 = wbVar.c;
                            if (i19 != i20) {
                                nv0Var = (nv0) obj;
                                if (nv0Var instanceof mv0) {
                                    obj.getClass();
                                    mv0Var = (mv0) obj;
                                    wbVar2 = new wb(i19, i20, mv0Var);
                                    weakHashMap2 = (WeakHashMap) keVar.h;
                                    uRLSpan = weakHashMap2.get(wbVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(mv0Var.a);
                                        weakHashMap2.put(wbVar2, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) keVar.i;
                                    hrVar = weakHashMap.get(wbVar);
                                    if (hrVar == null) {
                                        hrVar = new hr(nv0Var);
                                        weakHashMap.put(wbVar, hrVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) hrVar, i19, i20, 33);
                                }
                            }
                        }
                        spannableString = (SpannableString) h5.K(spannableString3);
                        accessibilityNodeInfo3 = accessibilityNodeInfo7;
                    } else {
                        h5Var = h5Var3;
                        b21Var2 = b21Var;
                        tu1Var = tu1Var6;
                        dr0Var2 = dr0Var2;
                        x21Var2 = x21Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        n1Var2 = n1Var;
                        pu1Var2 = pu1Var;
                        spannableString = null;
                        accessibilityNodeInfo3 = accessibilityNodeInfo;
                    }
                    accessibilityNodeInfo3.setText(spannableString);
                    av1Var = xu1.M;
                    x21Var3 = x21Var2;
                    if (x21Var3.c(av1Var)) {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo4.setContentInvalid(true);
                        objG28 = x21Var3.g(av1Var);
                        if (objG28 == null) {
                            objG28 = null;
                        }
                        accessibilityNodeInfo4.setError((CharSequence) objG28);
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                    }
                    tu1Var2 = tu1Var;
                    strY = yi.y(tu1Var2, resources);
                    if (Build.VERSION.SDK_INT >= 30) {
                        j1.h(accessibilityNodeInfo3, strY);
                    } else {
                        accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strY);
                    }
                    accessibilityNodeInfo4.setCheckable(yi.x(tu1Var2));
                    objG2 = x21Var3.g(xu1.K);
                    if (objG2 == null) {
                        objG2 = null;
                    }
                    l82Var = (l82) objG2;
                    if (l82Var != null) {
                        if (l82Var == l82.f) {
                            accessibilityNodeInfo3.setChecked(true);
                        } else if (l82Var == l82.g) {
                            accessibilityNodeInfo3.setChecked(false);
                        }
                    }
                    objG3 = x21Var3.g(xu1.J);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        accessibilityNodeInfo3.setChecked(bool.booleanValue());
                    }
                    if (pu1Var2.h || tu1.j(4, tu1Var2).isEmpty()) {
                        objG4 = x21Var3.g(xu1.a);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        list = (List) objG4;
                        if (list != null) {
                            str = (String) oo.h0(list);
                        } else {
                            str = null;
                        }
                        accessibilityNodeInfo4.setContentDescription(str);
                    }
                    objG5 = x21Var3.g(xu1.A);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    str2 = (String) objG5;
                    if (str2 != null) {
                        tu1VarL4 = tu1Var2;
                        while (true) {
                            if (tu1VarL4 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            pu1Var3 = tu1VarL4.d;
                            av1Var5 = yu1.a;
                            if (pu1Var3.f.c(av1Var5)) {
                                zBooleanValue = ((Boolean) pu1Var3.b(av1Var5)).booleanValue();
                                break;
                            }
                            tu1VarL4 = tu1VarL4.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfo4.setViewIdResourceName(str2);
                        }
                    }
                    objG6 = x21Var3.g(xu1.h);
                    if (objG6 == null) {
                        objG6 = null;
                    }
                    if (((nc2) objG6) == null) {
                        n1Var3 = n1Var2;
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo3.setHeading(true);
                        n1Var3 = n1Var2;
                    } else {
                        n1Var3 = n1Var2;
                        n1Var3.f(2, true);
                    }
                    objG7 = x21Var3.g(xu1.i);
                    if (objG7 == null) {
                        objG7 = null;
                    }
                    if (((nc2) objG7) != null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            accessibilityNodeInfo4.setTextEntryKey(true);
                        } else {
                            n1Var3.f(8, true);
                        }
                    }
                    i6 = i;
                    if (i6 != -1) {
                        iD3 = b21Var2.d(tu1Var2.f);
                        if (iD3 != -1) {
                            accessibilityNodeInfo4.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    accessibilityNodeInfo4.setPassword(x21Var3.c(xu1.L));
                    objG8 = x21Var3.g(xu1.O);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    bool2 = Boolean.TRUE;
                    accessibilityNodeInfo4.setEditable(sm.d(objG8, bool2));
                    objG9 = x21Var3.g(xu1.P);
                    if (objG9 == null) {
                        objG9 = null;
                    }
                    num = (Integer) objG9;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                    accessibilityNodeInfo4.setEnabled(yi.o(tu1Var2));
                    av1Var2 = xu1.l;
                    accessibilityNodeInfo4.setFocusable(x21Var3.c(av1Var2));
                    if (accessibilityNodeInfo4.isFocusable()) {
                        accessibilityNodeInfo4.setFocused(((Boolean) pu1Var2.b(av1Var2)).booleanValue());
                        if (accessibilityNodeInfo4.isFocused()) {
                            accessibilityNodeInfo3.addAction(2);
                            h5Var2 = h5Var;
                            h5Var2.q = i6;
                        } else {
                            h5Var2 = h5Var;
                            z2 = true;
                            accessibilityNodeInfo3.addAction(1);
                        }
                        accessibilityNodeInfo3.setVisibleToUser(p5.H(tu1Var2) ^ z2);
                        if (tu1Var2.n()) {
                            tu1VarL2 = tu1Var2.l();
                            tu1VarL2.getClass();
                        } else {
                            tu1VarL2 = tu1Var2;
                        }
                        if (tu1VarL2.m().f()) {
                            z3 = false;
                            accessibilityNodeInfo3.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        objG10 = x21Var3.g(xu1.k);
                        if (objG10 == null) {
                            objG10 = null;
                        }
                        if (objG10 == null) {
                            h81.m();
                            return null;
                        }
                        accessibilityNodeInfo3.setClickable(z3);
                        objG11 = x21Var3.g(ou1.b);
                        if (objG11 == null) {
                            objG11 = null;
                        }
                        t0Var = (t0) objG11;
                        if (t0Var != null) {
                            objG27 = x21Var3.g(xu1.J);
                            if (objG27 == null) {
                                objG27 = null;
                            }
                            sm.d(objG27, bool2);
                            accessibilityNodeInfo3.setClickable(true);
                            if (yi.o(tu1Var2) && accessibilityNodeInfo4.isClickable()) {
                                n1Var3.a(new i1(null, 16, t0Var.a, null));
                            }
                        }
                        accessibilityNodeInfo3.setLongClickable(false);
                        objG12 = x21Var3.g(ou1.c);
                        if (objG12 == null) {
                            objG12 = null;
                        }
                        t0Var2 = (t0) objG12;
                        if (t0Var2 != null) {
                            accessibilityNodeInfo3.setLongClickable(true);
                            if (yi.o(tu1Var2)) {
                                n1Var3.a(new i1(null, 32, t0Var2.a, null));
                            }
                        }
                        t0Var3 = (t0) ra1.g(pu1Var2, ou1.q);
                        if (t0Var3 != null) {
                            n1Var3.a(new i1(t0Var3.a, 16384));
                        }
                        if (yi.o(tu1Var2)) {
                            t0Var13 = (t0) ra1.g(pu1Var2, ou1.k);
                            if (t0Var13 != null) {
                                n1Var3.a(new i1(t0Var13.a, 2097152));
                            }
                            t0Var14 = (t0) ra1.g(pu1Var2, ou1.p);
                            if (t0Var14 != null) {
                                n1Var3.a(new i1(t0Var14.a, R.id.accessibilityActionImeEnter));
                            }
                            t0Var15 = (t0) ra1.g(pu1Var2, ou1.r);
                            if (t0Var15 != null) {
                                n1Var3.a(new i1(t0Var15.a, 65536));
                            }
                            t0Var16 = (t0) ra1.g(pu1Var2, ou1.s);
                            if (t0Var16 != null && accessibilityNodeInfo4.isFocused()) {
                                primaryClipDescription = b5Var2.getClipboardManager().a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    n1Var3.a(new i1(t0Var16.a, 32768));
                                }
                            }
                        }
                        strO = h5.o(tu1Var2);
                        if (strO != null && strO.length() != 0) {
                            accessibilityNodeInfo4.setTextSelection(h5Var2.m(tu1Var2), h5Var2.l(tu1Var2));
                            t0Var12 = (t0) ra1.g(pu1Var2, ou1.j);
                            if (t0Var12 != null) {
                                str4 = t0Var12.a;
                            } else {
                                str4 = null;
                            }
                            n1Var3.a(new i1(str4, 131072));
                            accessibilityNodeInfo3.addAction(256);
                            accessibilityNodeInfo3.addAction(512);
                            accessibilityNodeInfo3.setMovementGranularities(11);
                            list3 = (List) ra1.g(pu1Var2, xu1.a);
                            if ((list3 != null || list3.isEmpty()) && x21Var3.c(ou1.a) && (!x21Var3.c(xu1.G) || sm.d(ra1.g(pu1Var2, av1Var2), bool2))) {
                                dr0VarU = dr0Var2.u();
                                while (true) {
                                    if (dr0VarU == null) {
                                        dr0VarU = null;
                                        break;
                                    }
                                    pu1VarW2 = dr0VarU.w();
                                    if (pu1VarW2 == null && pu1VarW2.h) {
                                        if (pu1VarW2.f.c(xu1.G)) {
                                            break;
                                        }
                                    }
                                    dr0VarU = dr0VarU.u();
                                }
                                if (dr0VarU == null) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                } else {
                                    pu1VarW = dr0VarU.w();
                                    if (pu1VarW != null) {
                                        objG26 = pu1VarW.f.g(av1Var2);
                                        if (objG26 == null) {
                                            objG26 = null;
                                        }
                                        zD = sm.d(objG26, bool2);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = n1Var3.e();
                        if (charSequenceE != null && charSequenceE.length() != 0 && x21Var3.c(ou1.a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (x21Var3.c(xu1.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (x21Var3.c(xu1.Q)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo4.setAvailableExtraData(arrayList);
                        uj1Var = (uj1) ra1.g(pu1Var2, xu1.c);
                        f = 0.0f;
                        if (uj1Var != null) {
                            av1Var4 = ou1.i;
                            if (x21Var3.c(av1Var4)) {
                                n1Var3.g("android.widget.SeekBar");
                            } else {
                                n1Var3.g("android.widget.ProgressBar");
                            }
                            if (uj1Var != uj1.b) {
                                accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                            }
                            if (x21Var3.c(av1Var4)) {
                                yi.o(tu1Var2);
                            }
                        }
                        if (yi.o(tu1Var2) && (t0Var11 = (t0) ra1.g(pu1Var2, ou1.i)) != null) {
                            n1Var3.a(new i1(t0Var11.a, R.id.accessibilityActionSetProgress));
                        }
                        vy0.R(tu1Var2, n1Var3);
                        objG13 = tu1Var2.k().f.g(xu1.g);
                        if (objG13 == null) {
                            objG13 = null;
                        }
                        if (objG13 == null) {
                            tu1VarL3 = tu1Var2.l();
                            if (tu1VarL3 == null) {
                                f2 = 0.0f;
                            } else {
                                objG23 = tu1VarL3.k().f.g(xu1.e);
                                if (objG23 == null) {
                                    objG23 = null;
                                }
                                if (objG23 != null) {
                                    objG24 = tu1VarL3.k().f.g(xu1.f);
                                    if (objG24 == null) {
                                        objG24 = null;
                                    }
                                    moVar = (mo) objG24;
                                    if (moVar == null && (moVar.a < 0 || moVar.b < 0)) {
                                        f2 = 0.0f;
                                    } else if (tu1Var2.k().f.c(xu1.J)) {
                                        f2 = 0.0f;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        listJ2 = tu1.j(4, tu1VarL3);
                                        size3 = listJ2.size();
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < size3) {
                                            float f3 = f;
                                            tu1Var3 = (tu1) listJ2.get(i12);
                                            List list6 = listJ2;
                                            if (tu1Var3.k().f.c(xu1.J)) {
                                                arrayList3.add(tu1Var3);
                                                if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                    i13++;
                                                }
                                            }
                                            i12++;
                                            f = f3;
                                            listJ2 = list6;
                                        }
                                        f2 = f;
                                        if (!arrayList3.isEmpty()) {
                                            zE = vy0.e(arrayList3);
                                            if (zE) {
                                                i14 = 0;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (zE) {
                                                i15 = i13;
                                            } else {
                                                i15 = 0;
                                            }
                                            objG25 = tu1Var2.k().f.g(xu1.J);
                                            if (objG25 == null) {
                                                objG25 = Boolean.FALSE;
                                            }
                                            accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                        }
                                    }
                                } else {
                                    f2 = 0.0f;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            h81.m();
                        }
                        mr1Var = (mr1) ra1.g(pu1Var2, xu1.v);
                        t0 t0Var17 = (t0) ra1.g(pu1Var2, ou1.d);
                        if (mr1Var != null && t0Var17 != null) {
                            objG21 = tu1Var2.k().f.g(xu1.f);
                            if (objG21 == null) {
                                objG21 = null;
                            }
                            if (objG21 == null) {
                                objG22 = tu1Var2.k().f.g(xu1.e);
                                if (objG22 == null) {
                                    objG22 = null;
                                }
                                if (objG22 == null) {
                                    n1Var3.g("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) mr1Var.b.a()).floatValue() > f2) {
                                accessibilityNodeInfo3.setScrollable(true);
                            }
                            if (yi.o(tu1Var2)) {
                                zU = h5.u(mr1Var);
                                mq0Var = mq0.g;
                                if (zU) {
                                    n1Var3.a(i1.e);
                                    dr0Var = dr0Var2;
                                    if (dr0Var.D == mq0Var) {
                                        i1Var2 = i1.h;
                                    } else {
                                        i1Var2 = i1.j;
                                    }
                                    n1Var3.a(i1Var2);
                                } else {
                                    dr0Var = dr0Var2;
                                }
                                if (h5.t(mr1Var)) {
                                    n1Var3.a(i1.f);
                                    if (dr0Var.D == mq0Var) {
                                        i1Var = i1.j;
                                    } else {
                                        i1Var = i1.h;
                                    }
                                    n1Var3.a(i1Var);
                                }
                            }
                        }
                        mr1Var2 = (mr1) ra1.g(pu1Var2, xu1.w);
                        if (mr1Var2 != null && t0Var17 != null) {
                            objG19 = tu1Var2.k().f.g(xu1.f);
                            if (objG19 == null) {
                                objG19 = null;
                            }
                            if (objG19 == null) {
                                objG20 = tu1Var2.k().f.g(xu1.e);
                                if (objG20 == null) {
                                    objG20 = null;
                                }
                                if (objG20 == null) {
                                    n1Var3.g("android.widget.ScrollView");
                                }
                            }
                            if (((Number) mr1Var2.b.a()).floatValue() > f2) {
                                accessibilityNodeInfo3.setScrollable(true);
                            }
                            if (yi.o(tu1Var2)) {
                                if (h5.u(mr1Var2)) {
                                    n1Var3.a(i1.e);
                                    n1Var3.a(i1.i);
                                }
                                if (h5.t(mr1Var2)) {
                                    n1Var3.a(i1.f);
                                    n1Var3.a(i1.g);
                                }
                            }
                        }
                        i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 29) {
                            pu1 pu1Var5 = tu1Var2.d;
                            x21Var4 = pu1Var5.f;
                            objG14 = pu1Var5.f.g(xu1.z);
                            if (objG14 == null) {
                                objG14 = null;
                            }
                            if (yi.o(tu1Var2)) {
                                objG15 = x21Var4.g(ou1.y);
                                if (objG15 == null) {
                                    objG15 = null;
                                }
                                t0Var7 = (t0) objG15;
                                if (t0Var7 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageUp, t0Var7.a, null));
                                }
                                objG16 = x21Var4.g(ou1.A);
                                if (objG16 == null) {
                                    objG16 = null;
                                }
                                t0Var8 = (t0) objG16;
                                if (t0Var8 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageDown, t0Var8.a, null));
                                }
                                objG17 = x21Var4.g(ou1.z);
                                if (objG17 == null) {
                                    objG17 = null;
                                }
                                t0Var9 = (t0) objG17;
                                if (t0Var9 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageLeft, t0Var9.a, null));
                                }
                                objG18 = x21Var4.g(ou1.B);
                                if (objG18 == null) {
                                    objG18 = null;
                                }
                                t0Var10 = (t0) objG18;
                                if (t0Var10 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageRight, t0Var10.a, null));
                                }
                            }
                        }
                        charSequence = (CharSequence) ra1.g(pu1Var2, xu1.d);
                        if (i7 >= 28) {
                            accessibilityNodeInfo3.setPaneTitle(charSequence);
                        } else {
                            accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (yi.o(tu1Var2)) {
                            t0Var4 = (t0) ra1.g(pu1Var2, ou1.t);
                            if (t0Var4 != null) {
                                n1Var3.a(new i1(t0Var4.a, 262144));
                            }
                            t0Var5 = (t0) ra1.g(pu1Var2, ou1.u);
                            if (t0Var5 != null) {
                                n1Var3.a(new i1(t0Var5.a, 524288));
                            }
                            t0Var6 = (t0) ra1.g(pu1Var2, ou1.v);
                            if (t0Var6 != null) {
                                n1Var3.a(new i1(t0Var6.a, 1048576));
                            }
                            av1Var3 = ou1.x;
                            if (x21Var3.c(av1Var3)) {
                                list2 = (List) pu1Var2.b(av1Var3);
                                size2 = list2.size();
                                c21Var = h5.S;
                                if (size2 < c21Var.b) {
                                    throw new IllegalStateException("Can't have more than " + c21Var.b + " custom actions for one widget");
                                }
                                ez1 ez1Var2 = new ez1(0);
                                m21 m21VarA = m71.a();
                                if (ez1Var.f) {
                                    np0.r(ez1Var);
                                }
                                if (sm.g(ez1Var.i, i6, ez1Var.g) >= 0) {
                                    m21Var = (m21) np0.m(ez1Var, i6);
                                    iArr = c21Var.a;
                                    i8 = c21Var.b;
                                    iArrCopyOf = new int[16];
                                    i9 = 0;
                                    i10 = 0;
                                    while (i9 < i8) {
                                        int i40 = iArr[i9];
                                        int i41 = i8;
                                        i11 = i10 + 1;
                                        int i42 = i9;
                                        if (iArrCopyOf.length < i11) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i11, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i10] = i40;
                                        i9 = i42 + 1;
                                        i10 = i11;
                                        i8 = i41;
                                    }
                                    arrayList2 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        hz1.x(list2.get(0));
                                        m21Var.getClass();
                                        throw null;
                                    }
                                    if (arrayList2.size() <= 0) {
                                        hz1.x(arrayList2.get(0));
                                        if (i10 <= 0) {
                                            dk.q("Index must be between 0 and size");
                                            return null;
                                        }
                                        int i43 = iArrCopyOf[0];
                                        throw null;
                                    }
                                } else if (list2.size() > 0) {
                                    hz1.x(list2.get(0));
                                    c21Var.c(0);
                                    throw null;
                                }
                                h5Var2.w.e(i6, ez1Var2);
                                ez1Var.e(i6, m21VarA);
                            }
                        }
                        zG = yi.G(tu1Var2, resources);
                        if (Build.VERSION.SDK_INT >= 28) {
                            accessibilityNodeInfo3.setScreenReaderFocusable(zG);
                        } else {
                            n1Var3.f(1, zG);
                        }
                        iD = h5Var2.G.d(i6);
                        if (iD != -1) {
                            ib1.t(b5Var2.getAndroidViewsHandler$ui(), iD);
                            b5Var = b5Var2;
                            accessibilityNodeInfo4.setTraversalBefore(b5Var, iD);
                            h5Var2.e(i6, n1Var3, h5Var2.I, null);
                        } else {
                            b5Var = b5Var2;
                        }
                        iD2 = h5Var2.H.d(i6);
                        if (iD2 != -1) {
                            ib1.t(b5Var.getAndroidViewsHandler$ui(), iD2);
                        }
                        str3 = (String) ra1.g(pu1Var2, yu1.b);
                        if (str3 != null) {
                            n1Var3.g(str3);
                        }
                        n1Var4 = n1Var3;
                    } else {
                        h5Var2 = h5Var;
                    }
                    z2 = true;
                    accessibilityNodeInfo3.setVisibleToUser(p5.H(tu1Var2) ^ z2);
                    if (tu1Var2.n()) {
                        tu1VarL2 = tu1Var2.l();
                        tu1VarL2.getClass();
                    } else {
                        tu1VarL2 = tu1Var2;
                    }
                    if (tu1VarL2.m().f()) {
                        z3 = false;
                        accessibilityNodeInfo3.setVisibleToUser(false);
                    } else {
                        z3 = false;
                    }
                    objG10 = x21Var3.g(xu1.k);
                    if (objG10 == null) {
                        objG10 = null;
                    }
                    if (objG10 == null) {
                        h81.m();
                        return null;
                    }
                    accessibilityNodeInfo3.setClickable(z3);
                    objG11 = x21Var3.g(ou1.b);
                    if (objG11 == null) {
                        objG11 = null;
                    }
                    t0Var = (t0) objG11;
                    if (t0Var != null) {
                        objG27 = x21Var3.g(xu1.J);
                        if (objG27 == null) {
                            objG27 = null;
                        }
                        sm.d(objG27, bool2);
                        accessibilityNodeInfo3.setClickable(true);
                        if (yi.o(tu1Var2)) {
                            n1Var3.a(new i1(null, 16, t0Var.a, null));
                        }
                    }
                    accessibilityNodeInfo3.setLongClickable(false);
                    objG12 = x21Var3.g(ou1.c);
                    if (objG12 == null) {
                        objG12 = null;
                    }
                    t0Var2 = (t0) objG12;
                    if (t0Var2 != null) {
                        accessibilityNodeInfo3.setLongClickable(true);
                        if (yi.o(tu1Var2)) {
                            n1Var3.a(new i1(null, 32, t0Var2.a, null));
                        }
                    }
                    t0Var3 = (t0) ra1.g(pu1Var2, ou1.q);
                    if (t0Var3 != null) {
                        n1Var3.a(new i1(t0Var3.a, 16384));
                    }
                    if (yi.o(tu1Var2)) {
                        t0Var13 = (t0) ra1.g(pu1Var2, ou1.k);
                        if (t0Var13 != null) {
                            n1Var3.a(new i1(t0Var13.a, 2097152));
                        }
                        t0Var14 = (t0) ra1.g(pu1Var2, ou1.p);
                        if (t0Var14 != null) {
                            n1Var3.a(new i1(t0Var14.a, R.id.accessibilityActionImeEnter));
                        }
                        t0Var15 = (t0) ra1.g(pu1Var2, ou1.r);
                        if (t0Var15 != null) {
                            n1Var3.a(new i1(t0Var15.a, 65536));
                        }
                        t0Var16 = (t0) ra1.g(pu1Var2, ou1.s);
                        if (t0Var16 != null) {
                            primaryClipDescription = b5Var2.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                n1Var3.a(new i1(t0Var16.a, 32768));
                            }
                        }
                    }
                    strO = h5.o(tu1Var2);
                    if (strO != null) {
                        accessibilityNodeInfo4.setTextSelection(h5Var2.m(tu1Var2), h5Var2.l(tu1Var2));
                        t0Var12 = (t0) ra1.g(pu1Var2, ou1.j);
                        if (t0Var12 != null) {
                            str4 = t0Var12.a;
                        } else {
                            str4 = null;
                        }
                        n1Var3.a(new i1(str4, 131072));
                        accessibilityNodeInfo3.addAction(256);
                        accessibilityNodeInfo3.addAction(512);
                        accessibilityNodeInfo3.setMovementGranularities(11);
                        list3 = (List) ra1.g(pu1Var2, xu1.a);
                        if (list3 != null) {
                            dr0VarU = dr0Var2.u();
                            while (true) {
                                if (dr0VarU == null) {
                                    dr0VarU = null;
                                    break;
                                }
                                pu1VarW2 = dr0VarU.w();
                                if (pu1VarW2 == null) {
                                }
                                dr0VarU = dr0VarU.u();
                            }
                            if (dr0VarU == null) {
                                accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                            } else {
                                pu1VarW = dr0VarU.w();
                                if (pu1VarW != null) {
                                    objG26 = pu1VarW.f.g(av1Var2);
                                    if (objG26 == null) {
                                        objG26 = null;
                                    }
                                    zD = sm.d(objG26, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            dr0VarU = dr0Var2.u();
                            while (true) {
                                if (dr0VarU == null) {
                                    dr0VarU = null;
                                    break;
                                }
                                pu1VarW2 = dr0VarU.w();
                                if (pu1VarW2 == null) {
                                }
                                dr0VarU = dr0VarU.u();
                            }
                            if (dr0VarU == null) {
                                accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                            } else {
                                pu1VarW = dr0VarU.w();
                                if (pu1VarW != null) {
                                    objG26 = pu1VarW.f.g(av1Var2);
                                    if (objG26 == null) {
                                        objG26 = null;
                                    }
                                    zD = sm.d(objG26, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = n1Var3.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (x21Var3.c(xu1.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (x21Var3.c(xu1.Q)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    accessibilityNodeInfo4.setAvailableExtraData(arrayList);
                    uj1Var = (uj1) ra1.g(pu1Var2, xu1.c);
                    f = 0.0f;
                    if (uj1Var != null) {
                        av1Var4 = ou1.i;
                        if (x21Var3.c(av1Var4)) {
                            n1Var3.g("android.widget.SeekBar");
                        } else {
                            n1Var3.g("android.widget.ProgressBar");
                        }
                        if (uj1Var != uj1.b) {
                            accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                        }
                        if (x21Var3.c(av1Var4)) {
                            yi.o(tu1Var2);
                        }
                    }
                    if (yi.o(tu1Var2)) {
                        n1Var3.a(new i1(t0Var11.a, R.id.accessibilityActionSetProgress));
                    }
                    vy0.R(tu1Var2, n1Var3);
                    objG13 = tu1Var2.k().f.g(xu1.g);
                    if (objG13 == null) {
                        objG13 = null;
                    }
                    if (objG13 == null) {
                        tu1VarL3 = tu1Var2.l();
                        if (tu1VarL3 == null) {
                            f2 = 0.0f;
                        } else {
                            objG23 = tu1VarL3.k().f.g(xu1.e);
                            if (objG23 == null) {
                                objG23 = null;
                            }
                            if (objG23 != null) {
                                objG24 = tu1VarL3.k().f.g(xu1.f);
                                if (objG24 == null) {
                                    objG24 = null;
                                }
                                moVar = (mo) objG24;
                                if (moVar == null) {
                                    if (tu1Var2.k().f.c(xu1.J)) {
                                        f2 = 0.0f;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        listJ2 = tu1.j(4, tu1VarL3);
                                        size3 = listJ2.size();
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < size3) {
                                            float f4 = f;
                                            tu1Var3 = (tu1) listJ2.get(i12);
                                            List list7 = listJ2;
                                            if (tu1Var3.k().f.c(xu1.J)) {
                                                arrayList3.add(tu1Var3);
                                                if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                    i13++;
                                                }
                                            }
                                            i12++;
                                            f = f4;
                                            listJ2 = list7;
                                        }
                                        f2 = f;
                                        if (!arrayList3.isEmpty()) {
                                            zE = vy0.e(arrayList3);
                                            if (zE) {
                                                i14 = 0;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (zE) {
                                                i15 = i13;
                                            } else {
                                                i15 = 0;
                                            }
                                            objG25 = tu1Var2.k().f.g(xu1.J);
                                            if (objG25 == null) {
                                                objG25 = Boolean.FALSE;
                                            }
                                            accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                        }
                                    }
                                } else if (tu1Var2.k().f.c(xu1.J)) {
                                    f2 = 0.0f;
                                } else {
                                    arrayList3 = new ArrayList();
                                    listJ2 = tu1.j(4, tu1VarL3);
                                    size3 = listJ2.size();
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < size3) {
                                        float f5 = f;
                                        tu1Var3 = (tu1) listJ2.get(i12);
                                        List list8 = listJ2;
                                        if (tu1Var3.k().f.c(xu1.J)) {
                                            arrayList3.add(tu1Var3);
                                            if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                i13++;
                                            }
                                        }
                                        i12++;
                                        f = f5;
                                        listJ2 = list8;
                                    }
                                    f2 = f;
                                    if (!arrayList3.isEmpty()) {
                                        zE = vy0.e(arrayList3);
                                        if (zE) {
                                            i14 = 0;
                                        } else {
                                            i14 = i13;
                                        }
                                        if (zE) {
                                            i15 = i13;
                                        } else {
                                            i15 = 0;
                                        }
                                        objG25 = tu1Var2.k().f.g(xu1.J);
                                        if (objG25 == null) {
                                            objG25 = Boolean.FALSE;
                                        }
                                        accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                    }
                                }
                            } else {
                                f2 = 0.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                        h81.m();
                    }
                    mr1Var = (mr1) ra1.g(pu1Var2, xu1.v);
                    t0 t0Var18 = (t0) ra1.g(pu1Var2, ou1.d);
                    if (mr1Var != null) {
                        objG21 = tu1Var2.k().f.g(xu1.f);
                        if (objG21 == null) {
                            objG21 = null;
                        }
                        if (objG21 == null) {
                            objG22 = tu1Var2.k().f.g(xu1.e);
                            if (objG22 == null) {
                                objG22 = null;
                            }
                            if (objG22 == null) {
                                n1Var3.g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) mr1Var.b.a()).floatValue() > f2) {
                            accessibilityNodeInfo3.setScrollable(true);
                        }
                        if (yi.o(tu1Var2)) {
                            zU = h5.u(mr1Var);
                            mq0Var = mq0.g;
                            if (zU) {
                                n1Var3.a(i1.e);
                                dr0Var = dr0Var2;
                                if (dr0Var.D == mq0Var) {
                                    i1Var2 = i1.h;
                                } else {
                                    i1Var2 = i1.j;
                                }
                                n1Var3.a(i1Var2);
                            } else {
                                dr0Var = dr0Var2;
                            }
                            if (h5.t(mr1Var)) {
                                n1Var3.a(i1.f);
                                if (dr0Var.D == mq0Var) {
                                    i1Var = i1.j;
                                } else {
                                    i1Var = i1.h;
                                }
                                n1Var3.a(i1Var);
                            }
                        }
                    }
                    mr1Var2 = (mr1) ra1.g(pu1Var2, xu1.w);
                    if (mr1Var2 != null) {
                        objG19 = tu1Var2.k().f.g(xu1.f);
                        if (objG19 == null) {
                            objG19 = null;
                        }
                        if (objG19 == null) {
                            objG20 = tu1Var2.k().f.g(xu1.e);
                            if (objG20 == null) {
                                objG20 = null;
                            }
                            if (objG20 == null) {
                                n1Var3.g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) mr1Var2.b.a()).floatValue() > f2) {
                            accessibilityNodeInfo3.setScrollable(true);
                        }
                        if (yi.o(tu1Var2)) {
                            if (h5.u(mr1Var2)) {
                                n1Var3.a(i1.e);
                                n1Var3.a(i1.i);
                            }
                            if (h5.t(mr1Var2)) {
                                n1Var3.a(i1.f);
                                n1Var3.a(i1.g);
                            }
                        }
                    }
                    i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 29) {
                        pu1 pu1Var6 = tu1Var2.d;
                        x21Var4 = pu1Var6.f;
                        objG14 = pu1Var6.f.g(xu1.z);
                        if (objG14 == null) {
                            objG14 = null;
                        }
                        if (yi.o(tu1Var2)) {
                            objG15 = x21Var4.g(ou1.y);
                            if (objG15 == null) {
                                objG15 = null;
                            }
                            t0Var7 = (t0) objG15;
                            if (t0Var7 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageUp, t0Var7.a, null));
                            }
                            objG16 = x21Var4.g(ou1.A);
                            if (objG16 == null) {
                                objG16 = null;
                            }
                            t0Var8 = (t0) objG16;
                            if (t0Var8 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageDown, t0Var8.a, null));
                            }
                            objG17 = x21Var4.g(ou1.z);
                            if (objG17 == null) {
                                objG17 = null;
                            }
                            t0Var9 = (t0) objG17;
                            if (t0Var9 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageLeft, t0Var9.a, null));
                            }
                            objG18 = x21Var4.g(ou1.B);
                            if (objG18 == null) {
                                objG18 = null;
                            }
                            t0Var10 = (t0) objG18;
                            if (t0Var10 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageRight, t0Var10.a, null));
                            }
                        }
                    }
                    charSequence = (CharSequence) ra1.g(pu1Var2, xu1.d);
                    if (i7 >= 28) {
                        accessibilityNodeInfo3.setPaneTitle(charSequence);
                    } else {
                        accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (yi.o(tu1Var2)) {
                        t0Var4 = (t0) ra1.g(pu1Var2, ou1.t);
                        if (t0Var4 != null) {
                            n1Var3.a(new i1(t0Var4.a, 262144));
                        }
                        t0Var5 = (t0) ra1.g(pu1Var2, ou1.u);
                        if (t0Var5 != null) {
                            n1Var3.a(new i1(t0Var5.a, 524288));
                        }
                        t0Var6 = (t0) ra1.g(pu1Var2, ou1.v);
                        if (t0Var6 != null) {
                            n1Var3.a(new i1(t0Var6.a, 1048576));
                        }
                        av1Var3 = ou1.x;
                        if (x21Var3.c(av1Var3)) {
                            list2 = (List) pu1Var2.b(av1Var3);
                            size2 = list2.size();
                            c21Var = h5.S;
                            if (size2 < c21Var.b) {
                                throw new IllegalStateException("Can't have more than " + c21Var.b + " custom actions for one widget");
                            }
                            ez1 ez1Var3 = new ez1(0);
                            m21 m21VarA2 = m71.a();
                            if (ez1Var.f) {
                                np0.r(ez1Var);
                            }
                            if (sm.g(ez1Var.i, i6, ez1Var.g) >= 0) {
                                m21Var = (m21) np0.m(ez1Var, i6);
                                iArr = c21Var.a;
                                i8 = c21Var.b;
                                iArrCopyOf = new int[16];
                                i9 = 0;
                                i10 = 0;
                                while (i9 < i8) {
                                    int i44 = iArr[i9];
                                    int i45 = i8;
                                    i11 = i10 + 1;
                                    int i46 = i9;
                                    if (iArrCopyOf.length < i11) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i11, (iArrCopyOf.length * 3) / 2));
                                    }
                                    iArrCopyOf[i10] = i44;
                                    i9 = i46 + 1;
                                    i10 = i11;
                                    i8 = i45;
                                }
                                arrayList2 = new ArrayList();
                                if (list2.size() <= 0) {
                                    hz1.x(list2.get(0));
                                    m21Var.getClass();
                                    throw null;
                                }
                                if (arrayList2.size() <= 0) {
                                    hz1.x(arrayList2.get(0));
                                    if (i10 <= 0) {
                                        dk.q("Index must be between 0 and size");
                                        return null;
                                    }
                                    int i47 = iArrCopyOf[0];
                                    throw null;
                                }
                            } else if (list2.size() > 0) {
                                hz1.x(list2.get(0));
                                c21Var.c(0);
                                throw null;
                            }
                            h5Var2.w.e(i6, ez1Var3);
                            ez1Var.e(i6, m21VarA2);
                        }
                    }
                    zG = yi.G(tu1Var2, resources);
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo3.setScreenReaderFocusable(zG);
                    } else {
                        n1Var3.f(1, zG);
                    }
                    iD = h5Var2.G.d(i6);
                    if (iD != -1) {
                        ib1.t(b5Var2.getAndroidViewsHandler$ui(), iD);
                        b5Var = b5Var2;
                        accessibilityNodeInfo4.setTraversalBefore(b5Var, iD);
                        h5Var2.e(i6, n1Var3, h5Var2.I, null);
                    } else {
                        b5Var = b5Var2;
                    }
                    iD2 = h5Var2.H.d(i6);
                    if (iD2 != -1) {
                        ib1.t(b5Var.getAndroidViewsHandler$ui(), iD2);
                    }
                    str3 = (String) ra1.g(pu1Var2, yu1.b);
                    if (str3 != null) {
                        n1Var3.g(str3);
                    }
                    n1Var4 = n1Var3;
                } else if (Build.VERSION.SDK_INT >= 34 ? x0.i(accessibilityManager) : true) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    n1Var = new n1(accessibilityNodeInfoObtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        x0.k(accessibilityNodeInfoObtain, zD3);
                    } else {
                        n1Var.f(64, zD3);
                    }
                    if (i == -1) {
                        parentForAccessibility = b5Var2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        n1Var.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        tu1VarL = tu1Var6.l();
                        if (tu1VarL != null) {
                            numValueOf = Integer.valueOf(tu1VarL.f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            kk0.c("semanticsNode " + i + " has null parent");
                            dk.d();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == b5Var2.getSemanticsOwner().a().f) {
                            iIntValue = -1;
                        }
                        n1Var.b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(b5Var2, iIntValue);
                    }
                    n1Var.c = i;
                    accessibilityNodeInfoObtain.setSource(b5Var2, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(h5Var3.f(vu1Var2));
                    b21Var = h5Var3.O;
                    ez1Var = h5Var3.x;
                    resources = b5Var2.getContext().getResources();
                    n1Var.g("android.view.View");
                    pu1Var = tu1Var6.d;
                    x21Var = pu1Var.f;
                    if (x21Var.c(xu1.G)) {
                        n1Var.g("android.widget.EditText");
                    }
                    if (x21Var.c(xu1.C)) {
                        n1Var.g("android.widget.TextView");
                    }
                    objG = x21Var.g(xu1.z);
                    if (objG == null) {
                        objG = null;
                    }
                    if (((oo1) objG) != null) {
                        n1Var.g("android.widget.Button");
                    }
                    accessibilityNodeInfoObtain.setPackageName(b5Var2.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(p5.I(tu1Var6));
                    if (i2 >= 34) {
                        zI = x0.i(accessibilityManager);
                    } else {
                        zI = true;
                    }
                    listJ = tu1.j(4, tu1Var6);
                    size = listJ.size();
                    z = zI;
                    i3 = 0;
                    i4 = 0;
                    while (i4 < size) {
                        List list9 = listJ;
                        tu1Var4 = (tu1) listJ.get(i4);
                        int i310 = i4;
                        vl0VarN = h5Var3.n();
                        int i311 = size;
                        i32 = tu1Var4.f;
                        if (!vl0VarN.a(i32)) {
                            if (b5Var2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tu1Var4.c) == null) {
                                h81.m();
                                return null;
                            }
                            if (i32 != -1) {
                                vu1Var = (vu1) h5Var3.n().b(i32);
                                if (vu1Var != null) {
                                    zD2 = false;
                                } else {
                                    zD2 = false;
                                }
                                if (z) {
                                    accessibilityNodeInfoObtain.addChild(b5Var2, i32);
                                } else {
                                    accessibilityNodeInfoObtain.addChild(b5Var2, i32);
                                }
                                b21Var.f(i32, i3);
                                i3++;
                            }
                        }
                        i4 = i310 + 1;
                        listJ = list9;
                        size = i311;
                    }
                    i5 = h5Var3.p;
                    accessibilityNodeInfo = n1Var.a;
                    if (i == i5) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        n1Var.a(i1.d);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        n1Var.a(i1.c);
                    }
                    xbVarZ = yi.z(tu1Var6);
                    if (xbVarZ != null) {
                        b5Var2.getFontFamilyResolver();
                        density = b5Var2.getDensity();
                        keVar = h5Var3.K;
                        String str6 = xbVarZ.g;
                        list4 = xbVarZ.f;
                        spannableString2 = new SpannableString(str6);
                        arrayList4 = xbVarZ.h;
                        if (arrayList4 != null) {
                            size10 = arrayList4.size();
                            i26 = 0;
                            while (i26 < size10) {
                                ArrayList arrayList9 = arrayList4;
                                wb wbVar9 = (wb) arrayList4.get(i26);
                                int i312 = size10;
                                cz1 cz1Var2 = (cz1) wbVar9.a;
                                int i313 = i26;
                                i27 = wbVar9.b;
                                i28 = wbVar9.c;
                                h5 h5Var5 = h5Var3;
                                jB = cz1Var2.a.b();
                                b21 b21Var4 = b21Var;
                                tu1 tu1Var8 = tu1Var6;
                                long j3 = cz1Var2.b;
                                ya0Var = cz1Var2.c;
                                wa0Var = cz1Var2.d;
                                l62Var = cz1Var2.j;
                                n1 n1Var6 = n1Var;
                                ow0 ow0Var2 = cz1Var2.k;
                                x21 x21Var6 = x21Var;
                                AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfoObtain;
                                j = cz1Var2.l;
                                r42Var = cz1Var2.m;
                                hpVar = cz1Var2.a;
                                pu1 pu1Var7 = pu1Var;
                                AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfo;
                                jB2 = hpVar.b();
                                int i314 = vo.h;
                                if (!yb2.a(jB, jB2)) {
                                    if (jB != 16) {
                                        hpVar = new hp(jB);
                                    } else {
                                        hpVar = j62.a;
                                    }
                                }
                                ra1.r(spannableString2, hpVar.b(), i27, i28);
                                spannableString4 = spannableString2;
                                ra1.s(spannableString4, j3, density, i27, i28);
                                if (ya0Var == null) {
                                    if (ya0Var == null) {
                                        ya0Var2 = ya0.h;
                                    } else {
                                        ya0Var2 = ya0Var;
                                    }
                                    if (wa0Var != null) {
                                        i29 = wa0Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    StyleSpan styleSpan2 = new StyleSpan(tm0.y(ya0Var2, i29));
                                    i30 = 33;
                                    spannableString4.setSpan(styleSpan2, i27, i28, 33);
                                } else {
                                    if (ya0Var == null) {
                                        ya0Var2 = ya0.h;
                                    } else {
                                        ya0Var2 = ya0Var;
                                    }
                                    if (wa0Var != null) {
                                        i29 = wa0Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    StyleSpan styleSpan3 = new StyleSpan(tm0.y(ya0Var2, i29));
                                    i30 = 33;
                                    spannableString4.setSpan(styleSpan3, i27, i28, 33);
                                }
                                if (r42Var != null) {
                                    i31 = r42Var.a;
                                    if ((i31 | 1) == i31) {
                                        spannableString4.setSpan(new UnderlineSpan(), i27, i28, i30);
                                    }
                                    if ((i31 | 2) == i31) {
                                        spannableString4.setSpan(new StrikethroughSpan(), i27, i28, i30);
                                    }
                                }
                                if (l62Var != null) {
                                    spannableString4.setSpan(new ScaleXSpan(l62Var.a), i27, i28, i30);
                                }
                                ra1.t(spannableString4, ow0Var2, i27, i28);
                                if (j != 16) {
                                    spannableString4.setSpan(new BackgroundColorSpan(to1.T(j)), i27, i28, i30);
                                }
                                i26 = i313 + 1;
                                spannableString2 = spannableString4;
                                pu1Var = pu1Var7;
                                arrayList4 = arrayList9;
                                size10 = i312;
                                h5Var3 = h5Var5;
                                tu1Var6 = tu1Var8;
                                b21Var = b21Var4;
                                n1Var = n1Var6;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo8;
                                x21Var = x21Var6;
                                accessibilityNodeInfo = accessibilityNodeInfo9;
                            }
                        }
                        h5Var = h5Var3;
                        b21Var2 = b21Var;
                        tu1Var = tu1Var6;
                        AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfo;
                        x21Var2 = x21Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        n1Var2 = n1Var;
                        spannableString3 = spannableString2;
                        pu1Var2 = pu1Var;
                        int length4 = str6.length();
                        arrayList5 = t50.f;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size9 = list4.size();
                            for (i25 = 0; i25 < size9; i25++) {
                                Object obj5 = list4.get(i25);
                                wbVar5 = (wb) obj5;
                                if (!(wbVar5.a instanceof he2)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size4 = arrayList6.size();
                        for (i16 = 0; i16 < size4; i16++) {
                            wb wbVar10 = (wb) arrayList6.get(i16);
                            he2Var = (he2) wbVar10.a;
                            i23 = wbVar10.b;
                            i24 = wbVar10.c;
                            if (he2Var instanceof he2) {
                                dk.n();
                                return null;
                            }
                            spannableString3.setSpan(new TtsSpan.VerbatimBuilder(he2Var.a).build(), i23, i24, 33);
                        }
                        int length5 = str6.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size8 = list4.size();
                            for (i22 = 0; i22 < size8; i22++) {
                                Object obj6 = list4.get(i22);
                                wbVar4 = (wb) obj6;
                                if (!(wbVar4.a instanceof ad2)) {
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size5 = arrayList7.size();
                        for (i17 = 0; i17 < size5; i17++) {
                            wb wbVar11 = (wb) arrayList7.get(i17);
                            ad2Var = (ad2) wbVar11.a;
                            int i315 = wbVar11.b;
                            int i316 = wbVar11.c;
                            weakHashMap3 = (WeakHashMap) keVar.g;
                            uRLSpan2 = weakHashMap3.get(ad2Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(ad2Var.a);
                                weakHashMap3.put(ad2Var, uRLSpan2);
                            }
                            spannableString3.setSpan((URLSpan) uRLSpan2, i315, i316, 33);
                        }
                        int length6 = str6.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size7 = list4.size();
                            for (i21 = 0; i21 < size7; i21++) {
                                Object obj7 = list4.get(i21);
                                wbVar3 = (wb) obj7;
                                if (!(wbVar3.a instanceof nv0)) {
                                }
                            }
                        }
                        size6 = arrayList5.size();
                        for (i18 = 0; i18 < size6; i18++) {
                            wbVar = (wb) arrayList5.get(i18);
                            i19 = wbVar.b;
                            obj = wbVar.a;
                            i20 = wbVar.c;
                            if (i19 != i20) {
                                nv0Var = (nv0) obj;
                                if (nv0Var instanceof mv0) {
                                    obj.getClass();
                                    mv0Var = (mv0) obj;
                                    wbVar2 = new wb(i19, i20, mv0Var);
                                    weakHashMap2 = (WeakHashMap) keVar.h;
                                    uRLSpan = weakHashMap2.get(wbVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(mv0Var.a);
                                        weakHashMap2.put(wbVar2, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) keVar.i;
                                    hrVar = weakHashMap.get(wbVar);
                                    if (hrVar == null) {
                                        hrVar = new hr(nv0Var);
                                        weakHashMap.put(wbVar, hrVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) hrVar, i19, i20, 33);
                                }
                            }
                        }
                        spannableString = (SpannableString) h5.K(spannableString3);
                        accessibilityNodeInfo3 = accessibilityNodeInfo10;
                    } else {
                        h5Var = h5Var3;
                        b21Var2 = b21Var;
                        tu1Var = tu1Var6;
                        dr0Var2 = dr0Var2;
                        x21Var2 = x21Var;
                        accessibilityNodeInfo2 = accessibilityNodeInfoObtain;
                        n1Var2 = n1Var;
                        pu1Var2 = pu1Var;
                        spannableString = null;
                        accessibilityNodeInfo3 = accessibilityNodeInfo;
                    }
                    accessibilityNodeInfo3.setText(spannableString);
                    av1Var = xu1.M;
                    x21Var3 = x21Var2;
                    if (x21Var3.c(av1Var)) {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo4.setContentInvalid(true);
                        objG28 = x21Var3.g(av1Var);
                        if (objG28 == null) {
                            objG28 = null;
                        }
                        accessibilityNodeInfo4.setError((CharSequence) objG28);
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                    }
                    tu1Var2 = tu1Var;
                    strY = yi.y(tu1Var2, resources);
                    if (Build.VERSION.SDK_INT >= 30) {
                        j1.h(accessibilityNodeInfo3, strY);
                    } else {
                        accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strY);
                    }
                    accessibilityNodeInfo4.setCheckable(yi.x(tu1Var2));
                    objG2 = x21Var3.g(xu1.K);
                    if (objG2 == null) {
                        objG2 = null;
                    }
                    l82Var = (l82) objG2;
                    if (l82Var != null) {
                        if (l82Var == l82.f) {
                            accessibilityNodeInfo3.setChecked(true);
                        } else if (l82Var == l82.g) {
                            accessibilityNodeInfo3.setChecked(false);
                        }
                    }
                    objG3 = x21Var3.g(xu1.J);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        accessibilityNodeInfo3.setChecked(bool.booleanValue());
                    }
                    if (pu1Var2.h) {
                        objG4 = x21Var3.g(xu1.a);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        list = (List) objG4;
                        if (list != null) {
                            str = (String) oo.h0(list);
                        } else {
                            str = null;
                        }
                        accessibilityNodeInfo4.setContentDescription(str);
                    } else {
                        objG4 = x21Var3.g(xu1.a);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        list = (List) objG4;
                        if (list != null) {
                            str = (String) oo.h0(list);
                        } else {
                            str = null;
                        }
                        accessibilityNodeInfo4.setContentDescription(str);
                    }
                    objG5 = x21Var3.g(xu1.A);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    str2 = (String) objG5;
                    if (str2 != null) {
                        tu1VarL4 = tu1Var2;
                        while (true) {
                            if (tu1VarL4 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            pu1Var3 = tu1VarL4.d;
                            av1Var5 = yu1.a;
                            if (pu1Var3.f.c(av1Var5)) {
                                zBooleanValue = ((Boolean) pu1Var3.b(av1Var5)).booleanValue();
                                break;
                            }
                            tu1VarL4 = tu1VarL4.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfo4.setViewIdResourceName(str2);
                        }
                    }
                    objG6 = x21Var3.g(xu1.h);
                    if (objG6 == null) {
                        objG6 = null;
                    }
                    if (((nc2) objG6) == null) {
                        n1Var3 = n1Var2;
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo3.setHeading(true);
                        n1Var3 = n1Var2;
                    } else {
                        n1Var3 = n1Var2;
                        n1Var3.f(2, true);
                    }
                    objG7 = x21Var3.g(xu1.i);
                    if (objG7 == null) {
                        objG7 = null;
                    }
                    if (((nc2) objG7) != null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            accessibilityNodeInfo4.setTextEntryKey(true);
                        } else {
                            n1Var3.f(8, true);
                        }
                    }
                    i6 = i;
                    if (i6 != -1) {
                        iD3 = b21Var2.d(tu1Var2.f);
                        if (iD3 != -1) {
                            accessibilityNodeInfo4.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    accessibilityNodeInfo4.setPassword(x21Var3.c(xu1.L));
                    objG8 = x21Var3.g(xu1.O);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    bool2 = Boolean.TRUE;
                    accessibilityNodeInfo4.setEditable(sm.d(objG8, bool2));
                    objG9 = x21Var3.g(xu1.P);
                    if (objG9 == null) {
                        objG9 = null;
                    }
                    num = (Integer) objG9;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                    accessibilityNodeInfo4.setEnabled(yi.o(tu1Var2));
                    av1Var2 = xu1.l;
                    accessibilityNodeInfo4.setFocusable(x21Var3.c(av1Var2));
                    if (accessibilityNodeInfo4.isFocusable()) {
                        accessibilityNodeInfo4.setFocused(((Boolean) pu1Var2.b(av1Var2)).booleanValue());
                        if (accessibilityNodeInfo4.isFocused()) {
                            accessibilityNodeInfo3.addAction(2);
                            h5Var2 = h5Var;
                            h5Var2.q = i6;
                        } else {
                            h5Var2 = h5Var;
                            z2 = true;
                            accessibilityNodeInfo3.addAction(1);
                        }
                        accessibilityNodeInfo3.setVisibleToUser(p5.H(tu1Var2) ^ z2);
                        if (tu1Var2.n()) {
                            tu1VarL2 = tu1Var2.l();
                            tu1VarL2.getClass();
                        } else {
                            tu1VarL2 = tu1Var2;
                        }
                        if (tu1VarL2.m().f()) {
                            z3 = false;
                            accessibilityNodeInfo3.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        objG10 = x21Var3.g(xu1.k);
                        if (objG10 == null) {
                            objG10 = null;
                        }
                        if (objG10 == null) {
                            h81.m();
                            return null;
                        }
                        accessibilityNodeInfo3.setClickable(z3);
                        objG11 = x21Var3.g(ou1.b);
                        if (objG11 == null) {
                            objG11 = null;
                        }
                        t0Var = (t0) objG11;
                        if (t0Var != null) {
                            objG27 = x21Var3.g(xu1.J);
                            if (objG27 == null) {
                                objG27 = null;
                            }
                            sm.d(objG27, bool2);
                            accessibilityNodeInfo3.setClickable(true);
                            if (yi.o(tu1Var2)) {
                                n1Var3.a(new i1(null, 16, t0Var.a, null));
                            }
                        }
                        accessibilityNodeInfo3.setLongClickable(false);
                        objG12 = x21Var3.g(ou1.c);
                        if (objG12 == null) {
                            objG12 = null;
                        }
                        t0Var2 = (t0) objG12;
                        if (t0Var2 != null) {
                            accessibilityNodeInfo3.setLongClickable(true);
                            if (yi.o(tu1Var2)) {
                                n1Var3.a(new i1(null, 32, t0Var2.a, null));
                            }
                        }
                        t0Var3 = (t0) ra1.g(pu1Var2, ou1.q);
                        if (t0Var3 != null) {
                            n1Var3.a(new i1(t0Var3.a, 16384));
                        }
                        if (yi.o(tu1Var2)) {
                            t0Var13 = (t0) ra1.g(pu1Var2, ou1.k);
                            if (t0Var13 != null) {
                                n1Var3.a(new i1(t0Var13.a, 2097152));
                            }
                            t0Var14 = (t0) ra1.g(pu1Var2, ou1.p);
                            if (t0Var14 != null) {
                                n1Var3.a(new i1(t0Var14.a, R.id.accessibilityActionImeEnter));
                            }
                            t0Var15 = (t0) ra1.g(pu1Var2, ou1.r);
                            if (t0Var15 != null) {
                                n1Var3.a(new i1(t0Var15.a, 65536));
                            }
                            t0Var16 = (t0) ra1.g(pu1Var2, ou1.s);
                            if (t0Var16 != null) {
                                primaryClipDescription = b5Var2.getClipboardManager().a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    n1Var3.a(new i1(t0Var16.a, 32768));
                                }
                            }
                        }
                        strO = h5.o(tu1Var2);
                        if (strO != null) {
                            accessibilityNodeInfo4.setTextSelection(h5Var2.m(tu1Var2), h5Var2.l(tu1Var2));
                            t0Var12 = (t0) ra1.g(pu1Var2, ou1.j);
                            if (t0Var12 != null) {
                                str4 = t0Var12.a;
                            } else {
                                str4 = null;
                            }
                            n1Var3.a(new i1(str4, 131072));
                            accessibilityNodeInfo3.addAction(256);
                            accessibilityNodeInfo3.addAction(512);
                            accessibilityNodeInfo3.setMovementGranularities(11);
                            list3 = (List) ra1.g(pu1Var2, xu1.a);
                            if (list3 != null) {
                                dr0VarU = dr0Var2.u();
                                while (true) {
                                    if (dr0VarU == null) {
                                        dr0VarU = null;
                                        break;
                                    }
                                    pu1VarW2 = dr0VarU.w();
                                    if (pu1VarW2 == null) {
                                    }
                                    dr0VarU = dr0VarU.u();
                                }
                                if (dr0VarU == null) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                } else {
                                    pu1VarW = dr0VarU.w();
                                    if (pu1VarW != null) {
                                        objG26 = pu1VarW.f.g(av1Var2);
                                        if (objG26 == null) {
                                            objG26 = null;
                                        }
                                        zD = sm.d(objG26, bool2);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                dr0VarU = dr0Var2.u();
                                while (true) {
                                    if (dr0VarU == null) {
                                        dr0VarU = null;
                                        break;
                                    }
                                    pu1VarW2 = dr0VarU.w();
                                    if (pu1VarW2 == null) {
                                    }
                                    dr0VarU = dr0VarU.u();
                                }
                                if (dr0VarU == null) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                } else {
                                    pu1VarW = dr0VarU.w();
                                    if (pu1VarW != null) {
                                        objG26 = pu1VarW.f.g(av1Var2);
                                        if (objG26 == null) {
                                            objG26 = null;
                                        }
                                        zD = sm.d(objG26, bool2);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = n1Var3.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (x21Var3.c(xu1.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (x21Var3.c(xu1.Q)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo4.setAvailableExtraData(arrayList);
                        uj1Var = (uj1) ra1.g(pu1Var2, xu1.c);
                        f = 0.0f;
                        if (uj1Var != null) {
                            av1Var4 = ou1.i;
                            if (x21Var3.c(av1Var4)) {
                                n1Var3.g("android.widget.SeekBar");
                            } else {
                                n1Var3.g("android.widget.ProgressBar");
                            }
                            if (uj1Var != uj1.b) {
                                accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                            }
                            if (x21Var3.c(av1Var4)) {
                                yi.o(tu1Var2);
                            }
                        }
                        if (yi.o(tu1Var2)) {
                            n1Var3.a(new i1(t0Var11.a, R.id.accessibilityActionSetProgress));
                        }
                        vy0.R(tu1Var2, n1Var3);
                        objG13 = tu1Var2.k().f.g(xu1.g);
                        if (objG13 == null) {
                            objG13 = null;
                        }
                        if (objG13 == null) {
                            tu1VarL3 = tu1Var2.l();
                            if (tu1VarL3 == null) {
                                f2 = 0.0f;
                            } else {
                                objG23 = tu1VarL3.k().f.g(xu1.e);
                                if (objG23 == null) {
                                    objG23 = null;
                                }
                                if (objG23 != null) {
                                    objG24 = tu1VarL3.k().f.g(xu1.f);
                                    if (objG24 == null) {
                                        objG24 = null;
                                    }
                                    moVar = (mo) objG24;
                                    if (moVar == null) {
                                        if (tu1Var2.k().f.c(xu1.J)) {
                                            arrayList3 = new ArrayList();
                                            listJ2 = tu1.j(4, tu1VarL3);
                                            size3 = listJ2.size();
                                            i12 = 0;
                                            i13 = 0;
                                            while (i12 < size3) {
                                                float f6 = f;
                                                tu1Var3 = (tu1) listJ2.get(i12);
                                                List list10 = listJ2;
                                                if (tu1Var3.k().f.c(xu1.J)) {
                                                    arrayList3.add(tu1Var3);
                                                    if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                        i13++;
                                                    }
                                                }
                                                i12++;
                                                f = f6;
                                                listJ2 = list10;
                                            }
                                            f2 = f;
                                            if (!arrayList3.isEmpty()) {
                                                zE = vy0.e(arrayList3);
                                                if (zE) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = i13;
                                                }
                                                if (zE) {
                                                    i15 = i13;
                                                } else {
                                                    i15 = 0;
                                                }
                                                objG25 = tu1Var2.k().f.g(xu1.J);
                                                if (objG25 == null) {
                                                    objG25 = Boolean.FALSE;
                                                }
                                                accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                            }
                                        } else {
                                            f2 = 0.0f;
                                        }
                                    } else if (tu1Var2.k().f.c(xu1.J)) {
                                        f2 = 0.0f;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        listJ2 = tu1.j(4, tu1VarL3);
                                        size3 = listJ2.size();
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < size3) {
                                            float f7 = f;
                                            tu1Var3 = (tu1) listJ2.get(i12);
                                            List list11 = listJ2;
                                            if (tu1Var3.k().f.c(xu1.J)) {
                                                arrayList3.add(tu1Var3);
                                                if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                    i13++;
                                                }
                                            }
                                            i12++;
                                            f = f7;
                                            listJ2 = list11;
                                        }
                                        f2 = f;
                                        if (!arrayList3.isEmpty()) {
                                            zE = vy0.e(arrayList3);
                                            if (zE) {
                                                i14 = 0;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (zE) {
                                                i15 = i13;
                                            } else {
                                                i15 = 0;
                                            }
                                            objG25 = tu1Var2.k().f.g(xu1.J);
                                            if (objG25 == null) {
                                                objG25 = Boolean.FALSE;
                                            }
                                            accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                        }
                                    }
                                } else {
                                    f2 = 0.0f;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            h81.m();
                        }
                        mr1Var = (mr1) ra1.g(pu1Var2, xu1.v);
                        t0 t0Var19 = (t0) ra1.g(pu1Var2, ou1.d);
                        if (mr1Var != null) {
                            objG21 = tu1Var2.k().f.g(xu1.f);
                            if (objG21 == null) {
                                objG21 = null;
                            }
                            if (objG21 == null) {
                                objG22 = tu1Var2.k().f.g(xu1.e);
                                if (objG22 == null) {
                                    objG22 = null;
                                }
                                if (objG22 == null) {
                                    n1Var3.g("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) mr1Var.b.a()).floatValue() > f2) {
                                accessibilityNodeInfo3.setScrollable(true);
                            }
                            if (yi.o(tu1Var2)) {
                                zU = h5.u(mr1Var);
                                mq0Var = mq0.g;
                                if (zU) {
                                    n1Var3.a(i1.e);
                                    dr0Var = dr0Var2;
                                    if (dr0Var.D == mq0Var) {
                                        i1Var2 = i1.h;
                                    } else {
                                        i1Var2 = i1.j;
                                    }
                                    n1Var3.a(i1Var2);
                                } else {
                                    dr0Var = dr0Var2;
                                }
                                if (h5.t(mr1Var)) {
                                    n1Var3.a(i1.f);
                                    if (dr0Var.D == mq0Var) {
                                        i1Var = i1.j;
                                    } else {
                                        i1Var = i1.h;
                                    }
                                    n1Var3.a(i1Var);
                                }
                            }
                        }
                        mr1Var2 = (mr1) ra1.g(pu1Var2, xu1.w);
                        if (mr1Var2 != null) {
                            objG19 = tu1Var2.k().f.g(xu1.f);
                            if (objG19 == null) {
                                objG19 = null;
                            }
                            if (objG19 == null) {
                                objG20 = tu1Var2.k().f.g(xu1.e);
                                if (objG20 == null) {
                                    objG20 = null;
                                }
                                if (objG20 == null) {
                                    n1Var3.g("android.widget.ScrollView");
                                }
                            }
                            if (((Number) mr1Var2.b.a()).floatValue() > f2) {
                                accessibilityNodeInfo3.setScrollable(true);
                            }
                            if (yi.o(tu1Var2)) {
                                if (h5.u(mr1Var2)) {
                                    n1Var3.a(i1.e);
                                    n1Var3.a(i1.i);
                                }
                                if (h5.t(mr1Var2)) {
                                    n1Var3.a(i1.f);
                                    n1Var3.a(i1.g);
                                }
                            }
                        }
                        i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 29) {
                            pu1 pu1Var8 = tu1Var2.d;
                            x21Var4 = pu1Var8.f;
                            objG14 = pu1Var8.f.g(xu1.z);
                            if (objG14 == null) {
                                objG14 = null;
                            }
                            if (yi.o(tu1Var2)) {
                                objG15 = x21Var4.g(ou1.y);
                                if (objG15 == null) {
                                    objG15 = null;
                                }
                                t0Var7 = (t0) objG15;
                                if (t0Var7 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageUp, t0Var7.a, null));
                                }
                                objG16 = x21Var4.g(ou1.A);
                                if (objG16 == null) {
                                    objG16 = null;
                                }
                                t0Var8 = (t0) objG16;
                                if (t0Var8 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageDown, t0Var8.a, null));
                                }
                                objG17 = x21Var4.g(ou1.z);
                                if (objG17 == null) {
                                    objG17 = null;
                                }
                                t0Var9 = (t0) objG17;
                                if (t0Var9 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageLeft, t0Var9.a, null));
                                }
                                objG18 = x21Var4.g(ou1.B);
                                if (objG18 == null) {
                                    objG18 = null;
                                }
                                t0Var10 = (t0) objG18;
                                if (t0Var10 != null) {
                                    n1Var3.a(new i1(null, R.id.accessibilityActionPageRight, t0Var10.a, null));
                                }
                            }
                        }
                        charSequence = (CharSequence) ra1.g(pu1Var2, xu1.d);
                        if (i7 >= 28) {
                            accessibilityNodeInfo3.setPaneTitle(charSequence);
                        } else {
                            accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (yi.o(tu1Var2)) {
                            t0Var4 = (t0) ra1.g(pu1Var2, ou1.t);
                            if (t0Var4 != null) {
                                n1Var3.a(new i1(t0Var4.a, 262144));
                            }
                            t0Var5 = (t0) ra1.g(pu1Var2, ou1.u);
                            if (t0Var5 != null) {
                                n1Var3.a(new i1(t0Var5.a, 524288));
                            }
                            t0Var6 = (t0) ra1.g(pu1Var2, ou1.v);
                            if (t0Var6 != null) {
                                n1Var3.a(new i1(t0Var6.a, 1048576));
                            }
                            av1Var3 = ou1.x;
                            if (x21Var3.c(av1Var3)) {
                                list2 = (List) pu1Var2.b(av1Var3);
                                size2 = list2.size();
                                c21Var = h5.S;
                                if (size2 < c21Var.b) {
                                    throw new IllegalStateException("Can't have more than " + c21Var.b + " custom actions for one widget");
                                }
                                ez1 ez1Var4 = new ez1(0);
                                m21 m21VarA3 = m71.a();
                                if (ez1Var.f) {
                                    np0.r(ez1Var);
                                }
                                if (sm.g(ez1Var.i, i6, ez1Var.g) >= 0) {
                                    m21Var = (m21) np0.m(ez1Var, i6);
                                    iArr = c21Var.a;
                                    i8 = c21Var.b;
                                    iArrCopyOf = new int[16];
                                    i9 = 0;
                                    i10 = 0;
                                    while (i9 < i8) {
                                        int i48 = iArr[i9];
                                        int i49 = i8;
                                        i11 = i10 + 1;
                                        int i410 = i9;
                                        if (iArrCopyOf.length < i11) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i11, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i10] = i48;
                                        i9 = i410 + 1;
                                        i10 = i11;
                                        i8 = i49;
                                    }
                                    arrayList2 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        hz1.x(list2.get(0));
                                        m21Var.getClass();
                                        throw null;
                                    }
                                    if (arrayList2.size() <= 0) {
                                        hz1.x(arrayList2.get(0));
                                        if (i10 <= 0) {
                                            dk.q("Index must be between 0 and size");
                                            return null;
                                        }
                                        int i411 = iArrCopyOf[0];
                                        throw null;
                                    }
                                } else if (list2.size() > 0) {
                                    hz1.x(list2.get(0));
                                    c21Var.c(0);
                                    throw null;
                                }
                                h5Var2.w.e(i6, ez1Var4);
                                ez1Var.e(i6, m21VarA3);
                            }
                        }
                        zG = yi.G(tu1Var2, resources);
                        if (Build.VERSION.SDK_INT >= 28) {
                            accessibilityNodeInfo3.setScreenReaderFocusable(zG);
                        } else {
                            n1Var3.f(1, zG);
                        }
                        iD = h5Var2.G.d(i6);
                        if (iD != -1) {
                            ib1.t(b5Var2.getAndroidViewsHandler$ui(), iD);
                            b5Var = b5Var2;
                            accessibilityNodeInfo4.setTraversalBefore(b5Var, iD);
                            h5Var2.e(i6, n1Var3, h5Var2.I, null);
                        } else {
                            b5Var = b5Var2;
                        }
                        iD2 = h5Var2.H.d(i6);
                        if (iD2 != -1) {
                            ib1.t(b5Var.getAndroidViewsHandler$ui(), iD2);
                        }
                        str3 = (String) ra1.g(pu1Var2, yu1.b);
                        if (str3 != null) {
                            n1Var3.g(str3);
                        }
                        n1Var4 = n1Var3;
                    } else {
                        h5Var2 = h5Var;
                    }
                    z2 = true;
                    accessibilityNodeInfo3.setVisibleToUser(p5.H(tu1Var2) ^ z2);
                    if (tu1Var2.n()) {
                        tu1VarL2 = tu1Var2.l();
                        tu1VarL2.getClass();
                    } else {
                        tu1VarL2 = tu1Var2;
                    }
                    if (tu1VarL2.m().f()) {
                        z3 = false;
                        accessibilityNodeInfo3.setVisibleToUser(false);
                    } else {
                        z3 = false;
                    }
                    objG10 = x21Var3.g(xu1.k);
                    if (objG10 == null) {
                        objG10 = null;
                    }
                    if (objG10 == null) {
                        h81.m();
                        return null;
                    }
                    accessibilityNodeInfo3.setClickable(z3);
                    objG11 = x21Var3.g(ou1.b);
                    if (objG11 == null) {
                        objG11 = null;
                    }
                    t0Var = (t0) objG11;
                    if (t0Var != null) {
                        objG27 = x21Var3.g(xu1.J);
                        if (objG27 == null) {
                            objG27 = null;
                        }
                        sm.d(objG27, bool2);
                        accessibilityNodeInfo3.setClickable(true);
                        if (yi.o(tu1Var2)) {
                            n1Var3.a(new i1(null, 16, t0Var.a, null));
                        }
                    }
                    accessibilityNodeInfo3.setLongClickable(false);
                    objG12 = x21Var3.g(ou1.c);
                    if (objG12 == null) {
                        objG12 = null;
                    }
                    t0Var2 = (t0) objG12;
                    if (t0Var2 != null) {
                        accessibilityNodeInfo3.setLongClickable(true);
                        if (yi.o(tu1Var2)) {
                            n1Var3.a(new i1(null, 32, t0Var2.a, null));
                        }
                    }
                    t0Var3 = (t0) ra1.g(pu1Var2, ou1.q);
                    if (t0Var3 != null) {
                        n1Var3.a(new i1(t0Var3.a, 16384));
                    }
                    if (yi.o(tu1Var2)) {
                        t0Var13 = (t0) ra1.g(pu1Var2, ou1.k);
                        if (t0Var13 != null) {
                            n1Var3.a(new i1(t0Var13.a, 2097152));
                        }
                        t0Var14 = (t0) ra1.g(pu1Var2, ou1.p);
                        if (t0Var14 != null) {
                            n1Var3.a(new i1(t0Var14.a, R.id.accessibilityActionImeEnter));
                        }
                        t0Var15 = (t0) ra1.g(pu1Var2, ou1.r);
                        if (t0Var15 != null) {
                            n1Var3.a(new i1(t0Var15.a, 65536));
                        }
                        t0Var16 = (t0) ra1.g(pu1Var2, ou1.s);
                        if (t0Var16 != null) {
                            primaryClipDescription = b5Var2.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                n1Var3.a(new i1(t0Var16.a, 32768));
                            }
                        }
                    }
                    strO = h5.o(tu1Var2);
                    if (strO != null) {
                        accessibilityNodeInfo4.setTextSelection(h5Var2.m(tu1Var2), h5Var2.l(tu1Var2));
                        t0Var12 = (t0) ra1.g(pu1Var2, ou1.j);
                        if (t0Var12 != null) {
                            str4 = t0Var12.a;
                        } else {
                            str4 = null;
                        }
                        n1Var3.a(new i1(str4, 131072));
                        accessibilityNodeInfo3.addAction(256);
                        accessibilityNodeInfo3.addAction(512);
                        accessibilityNodeInfo3.setMovementGranularities(11);
                        list3 = (List) ra1.g(pu1Var2, xu1.a);
                        if (list3 != null) {
                            dr0VarU = dr0Var2.u();
                            while (true) {
                                if (dr0VarU == null) {
                                    dr0VarU = null;
                                    break;
                                }
                                pu1VarW2 = dr0VarU.w();
                                if (pu1VarW2 == null) {
                                }
                                dr0VarU = dr0VarU.u();
                            }
                            if (dr0VarU == null) {
                                accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                            } else {
                                pu1VarW = dr0VarU.w();
                                if (pu1VarW != null) {
                                    objG26 = pu1VarW.f.g(av1Var2);
                                    if (objG26 == null) {
                                        objG26 = null;
                                    }
                                    zD = sm.d(objG26, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            dr0VarU = dr0Var2.u();
                            while (true) {
                                if (dr0VarU == null) {
                                    dr0VarU = null;
                                    break;
                                }
                                pu1VarW2 = dr0VarU.w();
                                if (pu1VarW2 == null) {
                                }
                                dr0VarU = dr0VarU.u();
                            }
                            if (dr0VarU == null) {
                                accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                            } else {
                                pu1VarW = dr0VarU.w();
                                if (pu1VarW != null) {
                                    objG26 = pu1VarW.f.g(av1Var2);
                                    if (objG26 == null) {
                                        objG26 = null;
                                    }
                                    zD = sm.d(objG26, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    accessibilityNodeInfo3.setMovementGranularities(accessibilityNodeInfo4.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = n1Var3.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (x21Var3.c(xu1.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (x21Var3.c(xu1.Q)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    accessibilityNodeInfo4.setAvailableExtraData(arrayList);
                    uj1Var = (uj1) ra1.g(pu1Var2, xu1.c);
                    f = 0.0f;
                    if (uj1Var != null) {
                        av1Var4 = ou1.i;
                        if (x21Var3.c(av1Var4)) {
                            n1Var3.g("android.widget.SeekBar");
                        } else {
                            n1Var3.g("android.widget.ProgressBar");
                        }
                        if (uj1Var != uj1.b) {
                            accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                        }
                        if (x21Var3.c(av1Var4)) {
                            yi.o(tu1Var2);
                        }
                    }
                    if (yi.o(tu1Var2)) {
                        n1Var3.a(new i1(t0Var11.a, R.id.accessibilityActionSetProgress));
                    }
                    vy0.R(tu1Var2, n1Var3);
                    objG13 = tu1Var2.k().f.g(xu1.g);
                    if (objG13 == null) {
                        objG13 = null;
                    }
                    if (objG13 == null) {
                        tu1VarL3 = tu1Var2.l();
                        if (tu1VarL3 == null) {
                            f2 = 0.0f;
                        } else {
                            objG23 = tu1VarL3.k().f.g(xu1.e);
                            if (objG23 == null) {
                                objG23 = null;
                            }
                            if (objG23 != null) {
                                objG24 = tu1VarL3.k().f.g(xu1.f);
                                if (objG24 == null) {
                                    objG24 = null;
                                }
                                moVar = (mo) objG24;
                                if (moVar == null) {
                                    if (tu1Var2.k().f.c(xu1.J)) {
                                        f2 = 0.0f;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        listJ2 = tu1.j(4, tu1VarL3);
                                        size3 = listJ2.size();
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < size3) {
                                            float f8 = f;
                                            tu1Var3 = (tu1) listJ2.get(i12);
                                            List list12 = listJ2;
                                            if (tu1Var3.k().f.c(xu1.J)) {
                                                arrayList3.add(tu1Var3);
                                                if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                    i13++;
                                                }
                                            }
                                            i12++;
                                            f = f8;
                                            listJ2 = list12;
                                        }
                                        f2 = f;
                                        if (!arrayList3.isEmpty()) {
                                            zE = vy0.e(arrayList3);
                                            if (zE) {
                                                i14 = 0;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (zE) {
                                                i15 = i13;
                                            } else {
                                                i15 = 0;
                                            }
                                            objG25 = tu1Var2.k().f.g(xu1.J);
                                            if (objG25 == null) {
                                                objG25 = Boolean.FALSE;
                                            }
                                            accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                        }
                                    }
                                } else if (tu1Var2.k().f.c(xu1.J)) {
                                    f2 = 0.0f;
                                } else {
                                    arrayList3 = new ArrayList();
                                    listJ2 = tu1.j(4, tu1VarL3);
                                    size3 = listJ2.size();
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < size3) {
                                        float f9 = f;
                                        tu1Var3 = (tu1) listJ2.get(i12);
                                        List list13 = listJ2;
                                        if (tu1Var3.k().f.c(xu1.J)) {
                                            arrayList3.add(tu1Var3);
                                            if (tu1Var3.c.v() < tu1Var2.c.v()) {
                                                i13++;
                                            }
                                        }
                                        i12++;
                                        f = f9;
                                        listJ2 = list13;
                                    }
                                    f2 = f;
                                    if (!arrayList3.isEmpty()) {
                                        zE = vy0.e(arrayList3);
                                        if (zE) {
                                            i14 = 0;
                                        } else {
                                            i14 = i13;
                                        }
                                        if (zE) {
                                            i15 = i13;
                                        } else {
                                            i15 = 0;
                                        }
                                        objG25 = tu1Var2.k().f.g(xu1.J);
                                        if (objG25 == null) {
                                            objG25 = Boolean.FALSE;
                                        }
                                        accessibilityNodeInfo3.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) objG25).booleanValue()));
                                    }
                                }
                            } else {
                                f2 = 0.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                        h81.m();
                    }
                    mr1Var = (mr1) ra1.g(pu1Var2, xu1.v);
                    t0 t0Var110 = (t0) ra1.g(pu1Var2, ou1.d);
                    if (mr1Var != null) {
                        objG21 = tu1Var2.k().f.g(xu1.f);
                        if (objG21 == null) {
                            objG21 = null;
                        }
                        if (objG21 == null) {
                            objG22 = tu1Var2.k().f.g(xu1.e);
                            if (objG22 == null) {
                                objG22 = null;
                            }
                            if (objG22 == null) {
                                n1Var3.g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) mr1Var.b.a()).floatValue() > f2) {
                            accessibilityNodeInfo3.setScrollable(true);
                        }
                        if (yi.o(tu1Var2)) {
                            zU = h5.u(mr1Var);
                            mq0Var = mq0.g;
                            if (zU) {
                                n1Var3.a(i1.e);
                                dr0Var = dr0Var2;
                                if (dr0Var.D == mq0Var) {
                                    i1Var2 = i1.h;
                                } else {
                                    i1Var2 = i1.j;
                                }
                                n1Var3.a(i1Var2);
                            } else {
                                dr0Var = dr0Var2;
                            }
                            if (h5.t(mr1Var)) {
                                n1Var3.a(i1.f);
                                if (dr0Var.D == mq0Var) {
                                    i1Var = i1.j;
                                } else {
                                    i1Var = i1.h;
                                }
                                n1Var3.a(i1Var);
                            }
                        }
                    }
                    mr1Var2 = (mr1) ra1.g(pu1Var2, xu1.w);
                    if (mr1Var2 != null) {
                        objG19 = tu1Var2.k().f.g(xu1.f);
                        if (objG19 == null) {
                            objG19 = null;
                        }
                        if (objG19 == null) {
                            objG20 = tu1Var2.k().f.g(xu1.e);
                            if (objG20 == null) {
                                objG20 = null;
                            }
                            if (objG20 == null) {
                                n1Var3.g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) mr1Var2.b.a()).floatValue() > f2) {
                            accessibilityNodeInfo3.setScrollable(true);
                        }
                        if (yi.o(tu1Var2)) {
                            if (h5.u(mr1Var2)) {
                                n1Var3.a(i1.e);
                                n1Var3.a(i1.i);
                            }
                            if (h5.t(mr1Var2)) {
                                n1Var3.a(i1.f);
                                n1Var3.a(i1.g);
                            }
                        }
                    }
                    i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 29) {
                        pu1 pu1Var9 = tu1Var2.d;
                        x21Var4 = pu1Var9.f;
                        objG14 = pu1Var9.f.g(xu1.z);
                        if (objG14 == null) {
                            objG14 = null;
                        }
                        if (yi.o(tu1Var2)) {
                            objG15 = x21Var4.g(ou1.y);
                            if (objG15 == null) {
                                objG15 = null;
                            }
                            t0Var7 = (t0) objG15;
                            if (t0Var7 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageUp, t0Var7.a, null));
                            }
                            objG16 = x21Var4.g(ou1.A);
                            if (objG16 == null) {
                                objG16 = null;
                            }
                            t0Var8 = (t0) objG16;
                            if (t0Var8 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageDown, t0Var8.a, null));
                            }
                            objG17 = x21Var4.g(ou1.z);
                            if (objG17 == null) {
                                objG17 = null;
                            }
                            t0Var9 = (t0) objG17;
                            if (t0Var9 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageLeft, t0Var9.a, null));
                            }
                            objG18 = x21Var4.g(ou1.B);
                            if (objG18 == null) {
                                objG18 = null;
                            }
                            t0Var10 = (t0) objG18;
                            if (t0Var10 != null) {
                                n1Var3.a(new i1(null, R.id.accessibilityActionPageRight, t0Var10.a, null));
                            }
                        }
                    }
                    charSequence = (CharSequence) ra1.g(pu1Var2, xu1.d);
                    if (i7 >= 28) {
                        accessibilityNodeInfo3.setPaneTitle(charSequence);
                    } else {
                        accessibilityNodeInfo3.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (yi.o(tu1Var2)) {
                        t0Var4 = (t0) ra1.g(pu1Var2, ou1.t);
                        if (t0Var4 != null) {
                            n1Var3.a(new i1(t0Var4.a, 262144));
                        }
                        t0Var5 = (t0) ra1.g(pu1Var2, ou1.u);
                        if (t0Var5 != null) {
                            n1Var3.a(new i1(t0Var5.a, 524288));
                        }
                        t0Var6 = (t0) ra1.g(pu1Var2, ou1.v);
                        if (t0Var6 != null) {
                            n1Var3.a(new i1(t0Var6.a, 1048576));
                        }
                        av1Var3 = ou1.x;
                        if (x21Var3.c(av1Var3)) {
                            list2 = (List) pu1Var2.b(av1Var3);
                            size2 = list2.size();
                            c21Var = h5.S;
                            if (size2 < c21Var.b) {
                                throw new IllegalStateException("Can't have more than " + c21Var.b + " custom actions for one widget");
                            }
                            ez1 ez1Var5 = new ez1(0);
                            m21 m21VarA4 = m71.a();
                            if (ez1Var.f) {
                                np0.r(ez1Var);
                            }
                            if (sm.g(ez1Var.i, i6, ez1Var.g) >= 0) {
                                m21Var = (m21) np0.m(ez1Var, i6);
                                iArr = c21Var.a;
                                i8 = c21Var.b;
                                iArrCopyOf = new int[16];
                                i9 = 0;
                                i10 = 0;
                                while (i9 < i8) {
                                    int i412 = iArr[i9];
                                    int i413 = i8;
                                    i11 = i10 + 1;
                                    int i414 = i9;
                                    if (iArrCopyOf.length < i11) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i11, (iArrCopyOf.length * 3) / 2));
                                    }
                                    iArrCopyOf[i10] = i412;
                                    i9 = i414 + 1;
                                    i10 = i11;
                                    i8 = i413;
                                }
                                arrayList2 = new ArrayList();
                                if (list2.size() <= 0) {
                                    hz1.x(list2.get(0));
                                    m21Var.getClass();
                                    throw null;
                                }
                                if (arrayList2.size() <= 0) {
                                    hz1.x(arrayList2.get(0));
                                    if (i10 <= 0) {
                                        dk.q("Index must be between 0 and size");
                                        return null;
                                    }
                                    int i415 = iArrCopyOf[0];
                                    throw null;
                                }
                            } else if (list2.size() > 0) {
                                hz1.x(list2.get(0));
                                c21Var.c(0);
                                throw null;
                            }
                            h5Var2.w.e(i6, ez1Var5);
                            ez1Var.e(i6, m21VarA4);
                        }
                    }
                    zG = yi.G(tu1Var2, resources);
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo3.setScreenReaderFocusable(zG);
                    } else {
                        n1Var3.f(1, zG);
                    }
                    iD = h5Var2.G.d(i6);
                    if (iD != -1) {
                        ib1.t(b5Var2.getAndroidViewsHandler$ui(), iD);
                        b5Var = b5Var2;
                        accessibilityNodeInfo4.setTraversalBefore(b5Var, iD);
                        h5Var2.e(i6, n1Var3, h5Var2.I, null);
                    } else {
                        b5Var = b5Var2;
                    }
                    iD2 = h5Var2.H.d(i6);
                    if (iD2 != -1) {
                        ib1.t(b5Var.getAndroidViewsHandler$ui(), iD2);
                    }
                    str3 = (String) ra1.g(pu1Var2, yu1.b);
                    if (str3 != null) {
                        n1Var3.g(str3);
                    }
                    n1Var4 = n1Var3;
                } else {
                    h5Var2 = h5Var3;
                    i6 = i;
                    n1Var4 = null;
                }
            }
        }
        if (h5Var2.t) {
            if (i6 == h5Var2.p) {
                h5Var2.r = n1Var4;
            }
            if (i6 == h5Var2.q) {
                h5Var2.s = n1Var4;
            }
        }
        return n1Var4;
    }

    @Override // defpackage.p1
    public final n1 q(int i) {
        h5 h5Var = this.h;
        if (i != 1) {
            if (i == 2) {
                return o(h5Var.p);
            }
            dk.i(hz1.k("Unknown focus type: ", i));
            return null;
        }
        int i2 = h5Var.q;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return o(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:159:0x0263  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0432  */
    /* JADX WARN: Code duplicated, block: B:272:0x0434  */
    /* JADX WARN: Code duplicated, block: B:275:0x0439  */
    /* JADX WARN: Code duplicated, block: B:276:0x043b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0441  */
    /* JADX WARN: Code duplicated, block: B:280:0x0443  */
    /* JADX WARN: Code duplicated, block: B:283:0x0449  */
    /* JADX WARN: Code duplicated, block: B:284:0x044b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0451  */
    /* JADX WARN: Code duplicated, block: B:288:0x0453  */
    /* JADX WARN: Code duplicated, block: B:291:0x0459  */
    /* JADX WARN: Code duplicated, block: B:292:0x045b  */
    /* JADX WARN: Code duplicated, block: B:299:0x0467  */
    /* JADX WARN: Code duplicated, block: B:308:0x0476  */
    /* JADX WARN: Code duplicated, block: B:310:0x047e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0489  */
    /* JADX WARN: Code duplicated, block: B:316:0x048e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:326:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:329:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:334:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:337:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:341:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:343:0x0502  */
    /* JADX WARN: Code duplicated, block: B:346:0x0507 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:386:0x0583  */
    /* JADX WARN: Code duplicated, block: B:389:0x058d  */
    /* JADX WARN: Code duplicated, block: B:392:0x0592 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:394:0x0596  */
    /* JADX WARN: Code duplicated, block: B:395:0x059b  */
    /* JADX WARN: Code duplicated, block: B:397:0x05a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:398:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:401:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:403:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:410:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:412:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:414:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:415:0x05df  */
    /* JADX WARN: Code duplicated, block: B:417:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:419:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:420:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:423:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:490:0x06d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:491:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:493:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:494:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:498:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:500:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:503:0x0702  */
    /* JADX WARN: Code duplicated, block: B:508:0x0710  */
    /* JADX WARN: Code duplicated, block: B:520:0x0727  */
    /* JADX WARN: Code duplicated, block: B:525:0x0739  */
    /* JADX WARN: Code duplicated, block: B:532:0x074b  */
    /* JADX WARN: Code duplicated, block: B:534:0x074f  */
    /* JADX WARN: Code duplicated, block: B:536:0x075c  */
    /* JADX WARN: Code duplicated, block: B:538:0x0760  */
    /* JADX WARN: Code duplicated, block: B:551:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:553:0x07c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:554:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:555:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:558:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:559:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:562:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:564:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:576:0x0806 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:577:0x0808  */
    /* JADX WARN: Code duplicated, block: B:578:0x080a  */
    /* JADX WARN: Code duplicated, block: B:581:0x080e  */
    /* JADX WARN: Code duplicated, block: B:582:0x0810  */
    /* JADX WARN: Code duplicated, block: B:585:0x0824  */
    /* JADX WARN: Code duplicated, block: B:587:0x0829  */
    /* JADX WARN: Code duplicated, block: B:589:0x0839 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:591:0x083c  */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x01b3, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005c, please report this as an issue */
    @Override // defpackage.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c5.v(int, int, android.os.Bundle):boolean");
    }
}
