package defpackage;

import android.content.ClipData;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import android.util.Xml;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sm {
    public static final l50 b;
    public static final ug0 j;
    public static final l50 l;
    public static final t72 n;
    public static final t72 o;
    public final pa1 a = new pa1();
    public static final int[] c = new int[0];
    public static final long[] d = new long[0];
    public static final Object[] e = new Object[0];
    public static final float[] f = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final long[] g = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};
    public static final wg h = new wg(28);
    public static final StackTraceElement[] i = new StackTraceElement[0];
    public static final x72 k = new x72(0, new long[0], new Object[0]);
    public static final t72 m = new t72((byte) 0);

    static {
        byte b2 = 1;
        b = new l50("RESUME_TOKEN", b2);
        byte b3 = 2;
        j = new ug0(b3);
        l = new l50("NO_THREAD_ELEMENTS", b2);
        n = new t72(b2);
        o = new t72(b3);
    }

    public static final i51 A(kd0 kd0Var) {
        int i2;
        boolean z;
        boolean z2;
        kd0Var.getClass();
        j51 j51Var = new j51();
        kd0Var.k(j51Var);
        String str = j51Var.c;
        ji0 ji0Var = j51Var.a;
        if (str != null) {
            z = j51Var.d;
            z2 = j51Var.e;
            ji0Var.h = str;
            i2 = -1;
        } else {
            i2 = j51Var.b;
            z = j51Var.d;
            z2 = j51Var.e;
            ji0Var.h = null;
        }
        boolean z3 = z2;
        int i3 = i2;
        boolean z4 = z;
        String str2 = (String) ji0Var.h;
        int i4 = ji0Var.f;
        if (str2 == null) {
            return new i51(false, false, i3, z4, z3, i4, ji0Var.g);
        }
        int i5 = ji0Var.g;
        int i6 = k41.j;
        i51 i51Var = new i51(false, false, "android-app://androidx.navigation/".concat(str2).hashCode(), z4, z3, i4, i5);
        i51Var.h = str2;
        return i51Var;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x020a  */
    public static final long B(int i2, int i3, String str) {
        char cCharAt;
        int i4;
        long j2;
        char c2;
        char c3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j3;
        char c4;
        int i10;
        int i11;
        int i12;
        long j4 = 4294967295L;
        if (i2 == i3) {
            return (((long) i2) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
        }
        char cCharAt2 = str.charAt(i2);
        boolean z = cCharAt2 == '-';
        if (z) {
            i4 = i2 + 1;
            if (i4 == i3) {
                return (((long) i4) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
            }
            cCharAt = str.charAt(i4);
            if (((char) (cCharAt - '0')) >= '\n' && cCharAt != '.') {
                return (((long) i4) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
            }
        } else {
            cCharAt = cCharAt2;
            i4 = i2;
        }
        int length = str.length();
        int i13 = i4;
        long j5 = 0;
        while (true) {
            if (i13 == i3) {
                j2 = j4;
                break;
            }
            j2 = j4;
            int i14 = cCharAt - '0';
            if (((char) i14) >= '\n') {
                break;
            }
            j5 = (j5 * 10) + ((long) i14);
            i13++;
            cCharAt = i13 < length ? str.charAt(i13) : (char) 0;
            j4 = j2;
        }
        int i15 = i13 - i4;
        char c5 = '0';
        if (i13 == i3 || cCharAt != '.') {
            c2 = ' ';
            c3 = 1;
            i5 = i13;
            i6 = i5;
            i7 = 0;
        } else {
            int i16 = i13 + 1;
            c2 = ' ';
            i5 = i16;
            while (true) {
                c3 = 1;
                if (i3 - i5 < 4) {
                    i12 = i16;
                    break;
                }
                i12 = i16;
                long jCharAt = ((long) str.charAt(i5)) | (((long) str.charAt(i5 + 1)) << 16) | (((long) str.charAt(i5 + 2)) << 32) | (((long) str.charAt(i5 + 3)) << 48);
                long j6 = jCharAt - 13511005043687472L;
                int i17 = (((jCharAt + 19703549022044230L) | j6) & (-35747867511423104L)) != 0 ? -1 : (int) ((j6 * 281475406208040961L) >>> 48);
                if (i17 < 0) {
                    break;
                }
                j5 = (j5 * 10000) + ((long) i17);
                i5 += 4;
                i16 = i12;
            }
            char cCharAt3 = i5 < length ? str.charAt(i5) : (char) 0;
            loop2: while (true) {
                cCharAt = cCharAt3;
                while (true) {
                    if (i5 == i3) {
                        break loop2;
                    }
                    int i18 = cCharAt - '0';
                    if (((char) i18) >= '\n') {
                        break loop2;
                    }
                    j5 = (j5 * 10) + ((long) i18);
                    i5++;
                    if (i5 < length) {
                        break;
                    }
                    cCharAt = 0;
                }
                cCharAt3 = str.charAt(i5);
            }
            i7 = i12 - i5;
            i15 -= i7;
            i6 = i12;
        }
        if (i15 == 0) {
            return (((long) i5) << c2) | (((long) Float.floatToRawIntBits(Float.NaN)) & j2);
        }
        if ((cCharAt | ' ') == 101) {
            i8 = i5 + 1;
            char cCharAt4 = i8 < length ? str.charAt(i8) : (char) 0;
            char c6 = cCharAt4 == '-' ? c3 : (char) 0;
            if (c6 != 0 || cCharAt4 == '+') {
                i8 = i5 + 2;
            }
            char cCharAt5 = str.charAt(i8);
            i9 = 0;
            while (true) {
                if (i8 == i3) {
                    i11 = i7;
                    break;
                }
                int i19 = cCharAt5 - c5;
                i11 = i7;
                if (((char) i19) >= '\n') {
                    break;
                }
                if (i9 < 1024) {
                    i9 = (i9 * 10) + i19;
                }
                i8++;
                cCharAt5 = i8 < length ? str.charAt(i8) : (char) 0;
                i7 = i11;
                c5 = '0';
            }
            if (c6 != 0) {
                i9 = -i9;
            }
            i7 = i11 + i9;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int i20 = 19;
        if (i15 > 19) {
            char cCharAt6 = str.charAt(i4);
            int i21 = i4;
            while (true) {
                if (i8 == i3) {
                    i10 = i20;
                    break;
                }
                if (cCharAt6 != '0' && cCharAt6 != '.') {
                    i10 = 19;
                    break;
                }
                if (cCharAt6 == '0') {
                    i15--;
                }
                i21++;
                cCharAt6 = i21 < length ? str.charAt(i21) : (char) 0;
                i20 = 19;
            }
            if (i15 > i10) {
                char cCharAt7 = str.charAt(i4);
                j3 = 0;
                while (i4 != i13 && Long.compareUnsigned(j3, 1000000000000000000L) < 0) {
                    j3 = (j3 * 10) + ((long) (cCharAt7 - '0'));
                    i4++;
                    cCharAt7 = i4 < length ? str.charAt(i4) : (char) 0;
                }
                if (Long.compareUnsigned(j3, 1000000000000000000L) >= 0) {
                    i7 = (i13 - i4) + i9;
                } else {
                    char cCharAt8 = str.charAt(i6);
                    int i22 = i6;
                    while (i22 != i5 && Long.compareUnsigned(j3, 1000000000000000000L) < 0) {
                        j3 = (j3 * 10) + ((long) (cCharAt8 - '0'));
                        i22++;
                        cCharAt8 = i22 < length ? str.charAt(i22) : (char) 0;
                    }
                    i7 = (i6 - i22) + i9;
                }
                c4 = c3;
            } else {
                j3 = j5;
                c4 = 0;
            }
        } else {
            j3 = j5;
            c4 = 0;
        }
        if (-10 <= i7 && i7 < 11 && c4 == 0 && Long.compareUnsigned(j3, 16777216L) <= 0) {
            float f2 = j3;
            float[] fArr = f;
            float f3 = i7 < 0 ? f2 / fArr[-i7] : f2 * fArr[i7];
            if (z) {
                f3 = -f3;
            }
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(f3)) & j2);
        }
        if (j3 == 0) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(z != 0 ? -0.0f : 0.0f)) & j2);
        }
        if (-126 > i7 || i7 >= 128) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j2);
        }
        long j7 = g[i7 + 325];
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j3);
        long j8 = j3 << iNumberOfLeadingZeros;
        long j9 = j8 & j2;
        long j10 = j8 >>> c2;
        long j11 = j7 & j2;
        long j12 = j7 >>> c2;
        long j13 = j10 * j12;
        long j14 = j12 * j9;
        long j15 = j13 + ((((j10 * j11) + ((j9 * j11) >>> c2)) + (j14 & j2)) >>> c2) + (j14 >>> c2);
        int i23 = (int) (j15 >>> 63);
        long j16 = j15 >>> (i23 + 9);
        int i24 = iNumberOfLeadingZeros + (i23 ^ 1);
        long j17 = j15 & 511;
        if (j17 == 511 || (j17 == 0 && (3 & j16) == 1)) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j2);
        }
        long j18 = (j16 + 1) >>> c3;
        if (j18 >= 9007199254740992L) {
            i24--;
            j18 = 4503599627370496L;
        }
        long j19 = j18 & (-4503599627370497L);
        long j20 = (((((long) i7) * 217706) >> 16) + 1087) - ((long) i24);
        if (j20 < 1 || j20 > 2046) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j2);
        }
        return (((long) i8) << c2) | (((long) Float.floatToRawIntBits((float) Double.longBitsToDouble((j20 << 52) | j19 | (z != 0 ? Long.MIN_VALUE : 0L)))) & j2);
    }

    public static void C(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static pa0 D(XmlResourceParser xmlResourceParser, Resources resources) throws Throwable {
        int next;
        int i2;
        TypedArray typedArray;
        do {
            next = xmlResourceParser.next();
            i2 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            J(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ik1.b);
        int i3 = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i4 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ik1.c);
                        int i5 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i6 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i7 = typedArrayObtainAttributes2.getInt(i6, 0);
                        int i8 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i8, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i8);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            J(xmlResourceParser);
                        }
                        arrayList.add(new ra0(string7, i5, z, string6, i7, resourceId2));
                    } else {
                        J(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new qa0((ra0[]) arrayList.toArray(new ra0[0]));
        }
        List listE = E(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i4) {
            if (xmlResourceParser.getEventType() == i2) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ik1.d);
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(i3);
                        String string9 = typedArrayObtainAttributes3.getString(1);
                        String string10 = typedArrayObtainAttributes3.getString(i2);
                        if (string8 == null) {
                            typedArray = typedArrayObtainAttributes3;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != i4) {
                            J(xmlResourceParser);
                        }
                        try {
                            typedArray = typedArrayObtainAttributes3;
                            try {
                                ia0 ia0Var = new ia0(string, string2, string8, listE, string9, string10);
                                typedArray.recycle();
                                arrayList2.add(ia0Var);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            typedArray = typedArrayObtainAttributes3;
                        }
                        th = th;
                    } catch (Throwable th3) {
                        th = th3;
                        typedArray = typedArrayObtainAttributes3;
                    }
                    typedArray.recycle();
                    throw th;
                }
                J(xmlResourceParser);
                i4 = i4;
                integer = integer;
                i2 = 2;
                i3 = 0;
            }
        }
        int i9 = integer;
        if (!arrayList2.isEmpty()) {
            return new sa0(arrayList2, i9, integer2, string5);
        }
        if (string3 == null) {
            dk.i("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new ia0(string, string2, string3, listE, null, null));
        if (string4 != null) {
            arrayList2.add(new ia0(string, string2, string4, listE, null, null));
        }
        return new sa0(arrayList2, i9, integer2, string5);
    }

    public static List E(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final fe0 F(he0 he0Var) {
        he0 he0Var2;
        he0Var.U(206, ks.e);
        if (he0Var.S) {
            sx1.y(he0Var.I);
        }
        Object objD = he0Var.D();
        le0 xn1Var = objD instanceof le0 ? (le0) objD : null;
        if (xn1Var == null) {
            he0Var2 = he0Var;
            xn1Var = new xn1(new ee0(new fe0(he0Var2, he0Var.T, he0Var.q, he0Var.C, he0Var.h.y)), -1);
            he0Var2.h0(xn1Var);
        } else {
            he0Var2 = he0Var;
        }
        fe0 fe0Var = ((ee0) xn1Var.a).f;
        fe0Var.f.setValue(he0Var2.l());
        he0Var2.p(false);
        return fe0Var;
    }

    public static final void G(iw iwVar, Object obj) {
        if (obj == l) {
            return;
        }
        if (!(obj instanceof z72)) {
            Object objY = iwVar.y(n, null);
            objY.getClass();
            ((u72) objY).a(obj);
            return;
        }
        z72 z72Var = (z72) obj;
        u72[] u72VarArr = z72Var.c;
        int length = u72VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            u72 u72Var = u72VarArr[length];
            u72Var.getClass();
            u72Var.a(z72Var.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    public static void H(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static final String I(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static void J(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final Object K(iw iwVar) {
        Object objY = iwVar.y(m, 0);
        objY.getClass();
        return objY;
    }

    public static void L(String str) {
        aq aqVar = new aq(hz1.m("lateinit property ", str, " has not been initialized"));
        H(aqVar, sm.class.getName());
        throw aqVar;
    }

    public static final Bitmap.Config M(int i2) {
        if (i2 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i2 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i2 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i2 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i2 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    public static final co N(xb xbVar) {
        List list = xbVar.h;
        t50 t50Var = t50.f;
        List list2 = list == null ? t50Var : list;
        CharSequence charSequence = xbVar.g;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            wx wxVar = new wx();
            wxVar.a = Parcel.obtain();
            if (list == null) {
                list = t50Var;
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                wb wbVar = (wb) list.get(i2);
                cz1 cz1Var = (cz1) wbVar.a;
                int i3 = wbVar.b;
                int i4 = wbVar.c;
                wxVar.a.recycle();
                wxVar.a = Parcel.obtain();
                k62 k62Var = cz1Var.a;
                long j2 = cz1Var.l;
                long j3 = cz1Var.h;
                int i5 = i2;
                long j4 = cz1Var.b;
                List list3 = list;
                int i6 = size;
                long jB = k62Var.b();
                long j5 = vo.g;
                if (!yb2.a(jB, j5)) {
                    wxVar.c((byte) 1);
                    wxVar.a.writeLong(cz1Var.a.b());
                }
                long j6 = n72.c;
                byte b2 = 2;
                if (!n72.a(j4, j6)) {
                    wxVar.c((byte) 2);
                    wxVar.e(j4);
                }
                ya0 ya0Var = cz1Var.c;
                if (ya0Var != null) {
                    wxVar.c((byte) 3);
                    wxVar.a.writeInt(ya0Var.f);
                }
                wa0 wa0Var = cz1Var.d;
                if (wa0Var != null) {
                    int i7 = wa0Var.a;
                    wxVar.c((byte) 4);
                    wxVar.c((i7 != 0 && i7 == 1) ? (byte) 1 : (byte) 0);
                }
                xa0 xa0Var = cz1Var.e;
                if (xa0Var != null) {
                    int i8 = xa0Var.a;
                    wxVar.c((byte) 5);
                    if (i8 == 0) {
                        b2 = 0;
                    } else if (i8 == 65535) {
                        b2 = 1;
                    } else if (i8 != 1) {
                        if (i8 == 2) {
                            b2 = 3;
                        } else {
                            b2 = 0;
                        }
                    }
                    wxVar.c(b2);
                }
                String str = cz1Var.g;
                if (str != null) {
                    wxVar.c((byte) 6);
                    wxVar.a.writeString(str);
                }
                if (!n72.a(j3, j6)) {
                    wxVar.c((byte) 7);
                    wxVar.e(j3);
                }
                yg ygVar = cz1Var.i;
                if (ygVar != null) {
                    float f2 = ygVar.a;
                    wxVar.c((byte) 8);
                    wxVar.d(f2);
                }
                l62 l62Var = cz1Var.j;
                if (l62Var != null) {
                    wxVar.c((byte) 9);
                    wxVar.d(l62Var.a);
                    wxVar.d(l62Var.b);
                }
                if (!yb2.a(j2, j5)) {
                    wxVar.c((byte) 10);
                    wxVar.a.writeLong(j2);
                }
                r42 r42Var = cz1Var.m;
                if (r42Var != null) {
                    wxVar.c((byte) 11);
                    wxVar.a.writeInt(r42Var.a);
                }
                gw1 gw1Var = cz1Var.n;
                if (gw1Var != null) {
                    wxVar.c((byte) 12);
                    wxVar.a.writeLong(gw1Var.a);
                    long j7 = gw1Var.b;
                    wxVar.d(Float.intBitsToFloat((int) (j7 >> 32)));
                    wxVar.d(Float.intBitsToFloat((int) (j7 & 4294967295L)));
                    wxVar.d(gw1Var.c);
                }
                SpannableString spannableString2 = spannableString;
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(wxVar.a.marshall(), 0)), i3, i4, 33);
                i2 = i5 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i6;
            }
            charSequence = spannableString;
        }
        return new co(ClipData.newPlainText("plain text", charSequence));
    }

    public static final long O(PointF pointF) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    public static final Object P(iw iwVar, Object obj) {
        if (obj == null) {
            obj = K(iwVar);
        }
        if (obj == 0) {
            return l;
        }
        if (!(obj instanceof Integer)) {
            return ((u72) obj).c();
        }
        return iwVar.y(o, new z72(((Number) obj).intValue(), iwVar));
    }

    public static final int Q(float f2, float[] fArr, int i2) {
        float f3 = f2 >= 0.0f ? f2 : 0.0f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (Math.abs(f3 - f2) > 1.05E-6f) {
            f3 = Float.NaN;
        }
        fArr[i2] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    public static final void a(r92 r92Var, p01 p01Var, kd0 kd0Var, p3 p3Var, kd0 kd0Var2, uq uqVar, he0 he0Var, int i2) {
        int i3;
        kd0 kd0Var3;
        he0 he0Var2;
        wr wrVar;
        db dbVar;
        m92 m92VarB;
        he0 he0Var3;
        kd0 kd0Var4 = kd0Var;
        he0Var.X(511725103);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(r92Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.f(p01Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(kd0Var4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= he0Var.f(p3Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= he0Var.h(kd0Var2) ? 16384 : 8192;
        }
        uq uqVar2 = uqVar;
        if ((196608 & i2) == 0) {
            i3 |= he0Var.h(uqVar2) ? 131072 : 65536;
        }
        if (he0Var.O(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (z || objL == wgVar) {
                objL = new db(r92Var, p3Var);
                he0Var.g0(objL);
            }
            db dbVar2 = (db) objL;
            boolean z2 = i4 == 4;
            Object objL2 = he0Var.L();
            Object obj = objL2;
            if (z2 || objL2 == wgVar) {
                Object[] objArr = {r92Var.a.f()};
                py1 py1Var = new py1();
                py1Var.addAll(kf.o0(objArr));
                he0Var.g0(py1Var);
                obj = py1Var;
            }
            py1 py1Var2 = (py1) obj;
            boolean z3 = i4 == 4;
            Object objL3 = he0Var.L();
            if (z3 || objL3 == wgVar) {
                long[] jArr = ir1.a;
                objL3 = new x21();
                he0Var.g0(objL3);
            }
            x21 x21Var = (x21) objL3;
            wr wrVar2 = r92Var.a;
            jd1 jd1Var = r92Var.d;
            if (!py1Var2.contains(wrVar2.f())) {
                py1Var2.clear();
                py1Var2.add(wrVar2.f());
            }
            if (d(wrVar2.f(), jd1Var.getValue())) {
                if (py1Var2.size() != 1 || !d(py1Var2.get(0), wrVar2.f())) {
                    py1Var2.clear();
                    py1Var2.add(wrVar2.f());
                }
                if (x21Var.e != 1 || x21Var.c(wrVar2.f())) {
                    x21Var.a();
                }
                dbVar2.b = p3Var;
            }
            if (d(wrVar2.f(), jd1Var.getValue()) || py1Var2.contains(jd1Var.getValue())) {
                wrVar = wrVar2;
            } else {
                ListIterator listIterator = py1Var2.listIterator();
                int i5 = 0;
                while (true) {
                    mg0 mg0Var = (mg0) listIterator;
                    wrVar = wrVar2;
                    if (!mg0Var.hasNext()) {
                        i5 = -1;
                        break;
                    } else {
                        if (d(kd0Var2.k(mg0Var.next()), kd0Var2.k(jd1Var.getValue()))) {
                            break;
                        }
                        i5++;
                        wrVar2 = wrVar;
                    }
                }
                if (i5 == -1) {
                    py1Var2.add(jd1Var.getValue());
                } else {
                    py1Var2.set(i5, jd1Var.getValue());
                }
            }
            if (x21Var.c(jd1Var.getValue()) && x21Var.c(wrVar.f())) {
                he0Var.W(1925931827);
                he0Var.p(false);
                kd0Var3 = kd0Var4;
            } else {
                he0Var.W(1966410449);
                x21Var.a();
                int size = py1Var2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = py1Var2.get(i6);
                    x21Var.n(obj2, tm0.R(-23915175, new sa(r92Var, obj2, kd0Var4, dbVar2, py1Var2, uqVar2), he0Var));
                    i6++;
                    kd0Var4 = kd0Var4;
                    uqVar2 = uqVar;
                }
                kd0Var3 = kd0Var4;
                he0Var.p(false);
            }
            boolean zF = he0Var.f(r92Var.f()) | he0Var.f(dbVar2);
            Object objL4 = he0Var.L();
            if (zF || objL4 == wgVar) {
                objL4 = (ru) kd0Var3.k(dbVar2);
                he0Var.g0(objL4);
            }
            ru ruVar = (ru) objL4;
            r92 r92Var2 = dbVar2.a;
            boolean zF2 = he0Var.f(dbVar2);
            Object objL5 = he0Var.L();
            if (zF2 || objL5 == wgVar) {
                objL5 = u71.m(Boolean.FALSE);
                he0Var.g0(objL5);
            }
            d31 d31Var = (d31) objL5;
            d31 d31VarQ = u71.q(ruVar.d, he0Var);
            if (d(r92Var2.a.f(), r92Var2.d.getValue())) {
                d31Var.setValue(Boolean.FALSE);
            } else if (d31VarQ.getValue() != null) {
                d31Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) d31Var.getValue()).booleanValue();
            p01 p01Var2 = m01.a;
            if (zBooleanValue) {
                he0Var.W(1353077497);
                dbVar = dbVar2;
                he0 he0Var4 = he0Var;
                m92VarB = w92.b(dbVar2.a, d91.z, null, he0Var4, 0, 2);
                boolean zF3 = he0Var4.f(m92VarB);
                Object objL6 = he0Var4.L();
                if (zF3 || objL6 == wgVar) {
                    objL6 = tm0.m(p01Var2);
                    he0Var4.g0(objL6);
                }
                p01Var2 = (p01) objL6;
                he0Var4.p(false);
                he0Var3 = he0Var4;
            } else {
                he0 he0Var5 = he0Var;
                dbVar = dbVar2;
                he0Var5.W(1353343539);
                he0Var5.p(false);
                m92VarB = null;
                he0Var3 = he0Var5;
            }
            p01 p01VarC = p01Var.c(p01Var2.c(new za(m92VarB, d31VarQ, dbVar)));
            Object objL7 = he0Var3.L();
            if (objL7 == wgVar) {
                objL7 = new wa(dbVar);
                he0Var3.g0(objL7);
            }
            wa waVar = (wa) objL7;
            int iHashCode = Long.hashCode(he0Var3.T);
            xe1 xe1VarL = he0Var3.l();
            p01 p01VarI = to1.I(he0Var3, p01VarC);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var3.Z();
            if (he0Var3.S) {
                he0Var3.k(wsVar);
            } else {
                he0Var3.j0();
            }
            dw1.z(yr.e, he0Var3, waVar);
            dw1.z(yr.d, he0Var3, xe1VarL);
            dw1.p(he0Var3, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var3, yr.g);
            dw1.z(yr.c, he0Var3, p01VarI);
            he0Var3.W(-860173498);
            int size2 = py1Var2.size();
            int i7 = 0;
            while (i7 < size2) {
                py1 py1Var3 = py1Var2;
                Object obj3 = py1Var3.get(i7);
                he0Var3.S(-2026002954, 0, kd0Var2.k(obj3), null);
                od0 od0Var = (od0) x21Var.g(obj3);
                if (od0Var == null) {
                    he0Var3.W(1618454323);
                } else {
                    he0Var3.W(-2026001778);
                    od0Var.g(he0Var3, 0);
                }
                he0Var3.p(false);
                he0Var3.p(false);
                i7++;
                py1Var2 = py1Var3;
            }
            he0Var3.p(false);
            he0Var3.p(true);
            he0Var2 = he0Var3;
        } else {
            kd0Var3 = kd0Var4;
            he0 he0Var6 = he0Var;
            he0Var6.R();
            he0Var2 = he0Var6;
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new ta(r92Var, p01Var, kd0Var3, p3Var, kd0Var2, uqVar, i2);
        }
    }

    public static final void b(a62 a62Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        he0Var.X(2080741862);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.h(a62Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(uqVar) ? 32 : 16;
        }
        byte b2 = 1;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            yi.b(a62Var, uqVar, he0Var, i3 & 126);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new qp(a62Var, uqVar, i2, b2);
        }
    }

    public static final gk0 c(String str, KSerializer kSerializer) {
        return new gk0(str, new hk0(kSerializer));
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static final Bitmap e(d7 d7Var) {
        if (d7Var instanceof d7) {
            return d7Var.a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final void f(ef2 ef2Var, c81 c81Var, su0 su0Var) {
        c81Var.getClass();
        su0Var.getClass();
        fq1 fq1Var = (fq1) ef2Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (fq1Var == null || fq1Var.h) {
            return;
        }
        fq1Var.q(c81Var, su0Var);
        iu0 iu0Var = su0Var.h;
        if (iu0Var == iu0.g || iu0Var.compareTo(iu0.i) >= 0) {
            c81Var.s();
        } else {
            su0Var.a(new ty((Object) su0Var, (Object) c81Var, (byte) 1));
        }
    }

    public static final int g(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int h(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static void i(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 <= i3) {
                return;
            }
            dk.i(hz1.i(i2, i3, "fromIndex: ", " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
    }

    public static int j(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static int k(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public static final boolean l(o20 o20Var, long j2) {
        if (!o20Var.f.s) {
            return false;
        }
        qk0 qk0Var = (qk0) to1.Q(o20Var).J.d;
        if (!qk0Var.W.s) {
            return false;
        }
        long jS = qk0Var.S(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jS >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jS & 4294967295L));
        long j3 = o20Var.v;
        float f2 = ((int) (j3 >> 32)) + fIntBitsToFloat;
        float f3 = ((int) (j3 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f2) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f3;
    }

    public static h01 n(h01 h01Var, mq0 mq0Var, k72 k72Var, yz yzVar, aa0 aa0Var) {
        if (h01Var != null && mq0Var == h01Var.a && ra1.p(k72Var, mq0Var).equals(h01Var.b) && yzVar.b() == h01Var.c.f && aa0Var == h01Var.d) {
            return h01Var;
        }
        h01 h01Var2 = h01.h;
        if (h01Var2 != null && mq0Var == h01Var2.a && ra1.p(k72Var, mq0Var).equals(h01Var2.b) && yzVar.b() == h01Var2.c.f && aa0Var == h01Var2.d) {
            return h01Var2;
        }
        h01 h01Var3 = new h01(mq0Var, ra1.p(k72Var, mq0Var), new b00(yzVar.b(), yzVar.l()), aa0Var);
        h01.h = h01Var3;
        return h01Var3;
    }

    public static final int o(he0 he0Var) {
        he0Var.getClass();
        return Long.hashCode(he0Var.T);
    }

    public static Set p() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final int q(p11 p11Var, long j2, ye2 ye2Var) {
        float f2 = ye2Var != null ? ye2Var.f() : 0.0f;
        int i2 = (int) (4294967295L & j2);
        int iE = p11Var.e(Float.intBitsToFloat(i2));
        if (Float.intBitsToFloat(i2) < p11Var.f(iE) - f2 || Float.intBitsToFloat(i2) > p11Var.b(iE) + f2) {
            return -1;
        }
        int i3 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i3) < (-f2) || Float.intBitsToFloat(i3) > p11Var.d + f2) {
            return -1;
        }
        return iE;
    }

    public static final int r(bu0 bu0Var, long j2, ye2 ye2Var) {
        long jA;
        int iQ;
        x62 x62VarD = bu0Var.d();
        if (x62VarD != null) {
            p11 p11Var = x62VarD.a.b;
            lq0 lq0VarC = bu0Var.c();
            if (lq0VarC != null && (iQ = q(p11Var, (jA = lq0VarC.A(j2)), ye2Var)) != -1) {
                return p11Var.g(x71.a(jA, (p11Var.b(iQ) + p11Var.f(iQ)) / 2.0f, 1));
            }
        }
        return -1;
    }

    public static final zl s(gv gvVar) {
        Unsafe unsafe;
        zl zlVar;
        zl zlVar2;
        if (!(gvVar instanceof g10)) {
            return new zl(1, gvVar);
        }
        g10 g10Var = (g10) gvVar;
        l50 l50Var = wa2.f;
        long j2 = g10.m;
        loop0: while (true) {
            unsafe = lf.a;
            Object objectVolatile = unsafe.getObjectVolatile(g10Var, j2);
            zlVar = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(g10Var, j2, l50Var);
                zlVar2 = null;
                break;
            }
            if (objectVolatile instanceof zl) {
                do {
                    unsafe = lf.a;
                    if (unsafe.compareAndSwapObject(g10Var, g10.m, objectVolatile, l50Var)) {
                        zlVar2 = (zl) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(g10Var, j2) == objectVolatile);
            } else if (objectVolatile != l50Var && !(objectVolatile instanceof Throwable)) {
                dk.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (zlVar2 != null) {
            long j3 = zl.m;
            Object objectVolatile2 = unsafe.getObjectVolatile(zlVar2, j3);
            if (!(objectVolatile2 instanceof xp) || ((xp) objectVolatile2).d == null) {
                unsafe.putIntVolatile(zlVar2, zl.k, 536870911);
                unsafe.putObjectVolatile(zlVar2, j3, p2.a);
                zlVar = zlVar2;
            } else {
                zlVar2.q();
            }
            if (zlVar != null) {
                return zlVar;
            }
        }
        return new zl(2, gvVar);
    }

    public static final long t(bu0 bu0Var, rl1 rl1Var, int i2) {
        h81 h81Var = v01.A;
        x62 x62VarD = bu0Var.d();
        p11 p11Var = x62VarD != null ? x62VarD.a.b : null;
        lq0 lq0VarC = bu0Var.c();
        return (p11Var == null || lq0VarC == null) ? d72.b : p11Var.h(rl1Var.i(lq0VarC.A(0L)), i2, h81Var);
    }

    public static final long u(bu0 bu0Var, rl1 rl1Var, rl1 rl1Var2, int i2) {
        long jT = t(bu0Var, rl1Var, i2);
        if (d72.c(jT)) {
            return d72.b;
        }
        long jT2 = t(bu0Var, rl1Var2, i2);
        if (d72.c(jT2)) {
            return d72.b;
        }
        int i3 = (int) (jT >> 32);
        int i4 = (int) (jT2 & 4294967295L);
        return qa1.c(Math.min(i3, i3), Math.max(i4, i4));
    }

    public static final boolean v(w62 w62Var, int i2) {
        p11 p11Var = w62Var.b;
        int iD = p11Var.d(i2);
        return i2 == w62Var.f(iD) || i2 == p11Var.c(iD, false) ? w62Var.g(i2) != w62Var.a(i2) : w62Var.a(i2) != w62Var.a(i2 - 1);
    }

    public static final boolean w(dr0 dr0Var) {
        if (dr0Var.m == null) {
            return false;
        }
        dr0 dr0VarU = dr0Var.u();
        return (dr0VarU != null ? dr0VarU.m : null) == null || dr0Var.K.b;
    }

    public static final boolean x(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean y(int i2) {
        return Character.isWhitespace(i2) || i2 == 160;
    }

    public static final boolean z(int i2) {
        int type;
        return (!y(i2) || (type = Character.getType(i2)) == 14 || type == 13 || i2 == 10) ? false : true;
    }

    public final void m(ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        this.a.r(neVar, sx1Var, im1Var, ma1Var);
    }
}
