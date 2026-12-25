package W1;

import E2.l;
import F1.e;
import G.AbstractC0072h;
import G.C0070f;
import I0.C0084a;
import I0.E;
import I0.o;
import I0.y;
import J.C0103d;
import J.C0127p;
import J.C0130q0;
import J.C0133s0;
import J.Y0;
import R.f;
import V1.C0227e;
import V1.H;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.ar.music.app.data.Settings;
import p009c0.AbstractC0514p;
import p009c0.C;
import p009c0.C0518u;
import p064q2.i;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5206a = new a(false, AbstractC0514p.d(4279703059L), AbstractC0514p.d(4283452485L), AbstractC0514p.d(4286939254L), AbstractC0514p.d(4289965732L), AbstractC0514p.c(387388947), AbstractC0514p.c(689378835), AbstractC0514p.d(4291253036L), AbstractC0514p.d(4289019676L), AbstractC0514p.c(449270572), AbstractC0514p.d(4281301588L), AbstractC0514p.d(4289227290L), AbstractC0514p.d(4294506484L), AbstractC0514p.d(4293716966L), AbstractC0514p.d(2364982440L), AbstractC0514p.d(2160383720L), AbstractC0514p.d(3875536895L), AbstractC0514p.d(2583296245L), AbstractC0514p.d(3103784959L), AbstractC0514p.d(3439329279L), AbstractC0514p.d(2364863213L), AbstractC0514p.d(2365587455L));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5207b = new a(true, AbstractC0514p.d(4294177260L), AbstractC0514p.d(4290952885L), AbstractC0514p.d(4287531649L), AbstractC0514p.d(4284571224L), AbstractC0514p.c(486539263), AbstractC0514p.c(872415231), AbstractC0514p.d(4294940009L), AbstractC0514p.d(4294946957L), AbstractC0514p.c(620729705), AbstractC0514p.d(4286567331L), AbstractC0514p.d(4293308766L), AbstractC0514p.d(4279506200L), AbstractC0514p.d(4278848269L), AbstractC0514p.d(2153793594L), AbstractC0514p.c(1934770258), AbstractC0514p.d(3006608699L), AbstractC0514p.d(2149194269L), AbstractC0514p.c(704643071), AbstractC0514p.c(587202559), AbstractC0514p.d(2349336843L), AbstractC0514p.c(1713512998));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f5208c = new Y0(new e(7));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y0 f5209d = new Y0(new e(8));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f5210e = new Y0(new e(9));

    public static final void a(Settings settings, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        C0070f c0070fB;
        R.a aVar2;
        l.e("settings", settings);
        c0127p.X(-779638373);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(settings) : c0127p.i(settings) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            aVar2 = aVar;
        } else {
            boolean z3 = (((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).uiMode & 48) == 32;
            String theme = settings.getTheme();
            l.e("theme", theme);
            c0127p.V(1902106133);
            if (theme.equals("dark")) {
                z3 = true;
            } else if (theme.equals("light")) {
                z3 = false;
            }
            c0127p.q(false);
            a aVar3 = z3 ? f5207b : f5206a;
            c0127p.V(-1945857220);
            c0127p.V(-1486228909);
            Y0 y3 = AndroidCompositionLocals_androidKt.f5871b;
            AssetManager assets = ((Context) c0127p.l(y3)).getAssets();
            l.b(assets);
            y yVar = y.f1772h;
            o oVar = new o(k.u(new C0084a[]{E1.b.d("fonts/InstrumentSerif-Regular.ttf", assets, yVar, 0, 16), E1.b.d("fonts/InstrumentSerif-Italic.ttf", assets, yVar, 1, 16)}));
            c0127p.q(false);
            c0127p.V(254432021);
            AssetManager assets2 = ((Context) c0127p.l(y3)).getAssets();
            l.b(assets2);
            C0084a c0084aD = E1.b.d("fonts/Inter.ttf", assets2, yVar, 0, 24);
            y yVar2 = y.f1773i;
            C0084a c0084aD2 = E1.b.d("fonts/Inter.ttf", assets2, yVar2, 0, 24);
            y yVar3 = y.f1774j;
            o oVar2 = new o(k.u(new C0084a[]{c0084aD, c0084aD2, E1.b.d("fonts/Inter.ttf", assets2, yVar3, 0, 24), E1.b.d("fonts/Inter.ttf", assets2, y.f1775k, 0, 24)}));
            c0127p.q(false);
            c0127p.V(-393013643);
            AssetManager assets3 = ((Context) c0127p.l(y3)).getAssets();
            l.b(assets3);
            o oVar3 = new o(k.u(new C0084a[]{E1.b.d("fonts/JetBrainsMono.ttf", assets3, yVar, 0, 24), E1.b.d("fonts/JetBrainsMono.ttf", assets3, yVar2, 0, 24), E1.b.d("fonts/JetBrainsMono.ttf", assets3, yVar3, 0, 24)}));
            c0127p.q(false);
            b bVar = new b(oVar, oVar2, oVar3);
            c0127p.q(false);
            if (z3) {
                long j4 = aVar3.f5179h;
                long j5 = C0518u.f7295d;
                long jD = AbstractC0514p.d(4279769115L);
                long jD2 = AbstractC0514p.d(4280492839L);
                Y0 y4 = AbstractC0072h.f1214a;
                long j6 = I.a.f1503n;
                long j7 = I.a.f1497h;
                long j8 = I.a.f1493d;
                long j9 = I.a.f1505p;
                long j10 = I.a.f1498i;
                long j11 = I.a.f1506q;
                long j12 = I.a.f1499j;
                long j13 = I.a.f1514y;
                long j14 = I.a.f1500k;
                long j15 = I.a.f1515z;
                long j16 = I.a.f1501l;
                long j17 = I.a.f1494e;
                long j18 = I.a.f1492c;
                long j19 = I.a.f1490a;
                long j20 = I.a.f1495f;
                long j21 = I.a.f1491b;
                long j22 = I.a.f1496g;
                long j23 = I.a.f1502m;
                long j24 = I.a.f1504o;
                long j25 = I.a.f1507r;
                long j26 = I.a.f1508s;
                long j27 = I.a.f1509t;
                long j28 = I.a.f1510u;
                long j29 = I.a.f1511v;
                long j30 = I.a.f1512w;
                long j31 = I.a.f1513x;
                long j32 = aVar3.f5174c;
                long j33 = aVar3.f5178g;
                long j34 = aVar3.f5185n;
                long j35 = aVar3.f5173b;
                c0070fB = new C0070f(j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j34, j35, jD, j35, jD2, j32, j4, j17, j18, j19, j20, j21, j22, j33, j23, j24, j25, j31, j26, j27, j28, j29, j30);
            } else {
                long j36 = aVar3.f5179h;
                long j37 = C0518u.f7295d;
                long jD3 = AbstractC0514p.d(4294572277L);
                long jD4 = AbstractC0514p.d(4293979881L);
                long j38 = aVar3.f5178g;
                long j39 = aVar3.f5185n;
                long j40 = aVar3.f5173b;
                c0070fB = AbstractC0072h.b(j36, j37, j39, j40, jD3, j40, jD4, aVar3.f5174c, j38, -67624964);
            }
            aVar2 = aVar;
            C0103d.b(new C0130q0[]{f5208c.a(aVar3), f5209d.a(bVar), f5210e.a(Boolean.valueOf(z3))}, f.b(-145838885, new H(c0070fB, aVar2, 2), c0127p), c0127p, 56);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0227e(i4, 3, settings, aVar2);
        }
    }

    public static final Activity b(Context context, C0127p c0127p) {
        l.e("context", context);
        c0127p.V(-1884640034);
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                c0127p.q(false);
                return activity;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        c0127p.q(false);
        return null;
    }

    public static final Y0 c() {
        return f5208c;
    }

    public static final Y0 d() {
        return f5209d;
    }

    public static final C e(C0127p c0127p) {
        C cP;
        c0127p.V(-902719570);
        if (((a) c0127p.l(f5208c)).f5172a) {
            Float fValueOf = Float.valueOf(0.0f);
            long j4 = C0518u.f7295d;
            cP = E.p(new i[]{new i(fValueOf, new C0518u(C0518u.c(0.3f, j4))), new i(Float.valueOf(0.35f), new C0518u(C0518u.c(0.06f, j4))), new i(Float.valueOf(0.7f), new C0518u(C0518u.c(0.02f, j4))), new i(Float.valueOf(1.0f), new C0518u(C0518u.c(0.16f, j4)))}, 0L, 0L, 14);
        } else {
            Float fValueOf2 = Float.valueOf(0.0f);
            long j5 = C0518u.f7295d;
            cP = E.p(new i[]{new i(fValueOf2, new C0518u(C0518u.c(0.95f, j5))), new i(Float.valueOf(0.4f), new C0518u(C0518u.c(0.3f, j5))), new i(Float.valueOf(0.75f), new C0518u(C0518u.c(0.16f, j5))), new i(Float.valueOf(1.0f), new C0518u(C0518u.c(0.7f, j5)))}, 0L, 0L, 14);
        }
        c0127p.q(false);
        return cP;
    }
}
