package p081v0;

import D2.a;
import E2.m;
import Q2.AbstractC0180y;
import Q2.F;
import V2.n;
import X2.e;
import android.os.Looper;
import android.support.v4.media.session.b;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public final class L extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final L f11764f = new L(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L f11765g = new L(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L f11766h = new L(0, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final L f11767i = new L(0, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final L f11768j = new L(0, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final L f11769k = new L(0, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final L f11770l = new L(0, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final L f11771m = new L(0, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final L f11772n = new L(0, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final L f11773o = new L(0, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final L f11774p = new L(0, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final L f11775q = new L(0, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final L f11776r = new L(0, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final L f11777s = new L(0, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final L f11778t = new L(0, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final L f11779u = new L(0, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final L f11780v = new L(0, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final L f11781w = new L(0, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final L f11782x = new L(0, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final L f11783y = new L(0, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final L f11784z = new L(0, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final L f11758A = new L(0, 21);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final L f11759B = new L(0, 22);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final L f11760C = new L(0, 23);
    public static final L D = new L(0, 24);
    public static final L E = new L(0, 25);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final L f11761F = new L(0, 26);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final L f11762G = new L(0, 27);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final L f11763H = new L(0, 28);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(int i4, int i5) {
        super(i4);
        this.f11785e = i5;
    }

    @Override // D2.a
    public final Object a() {
        Choreographer choreographer;
        switch (this.f11785e) {
            case 0:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    e eVar = F.f2914a;
                    choreographer = (Choreographer) AbstractC0180y.u(n.f5124a, new T(2, null));
                }
                V v4 = new V(choreographer, b.D(Looper.getMainLooper()));
                return p018f.b.n(v4, v4.f11840o);
            case 7:
            case 8:
                return null;
            case 9:
                AbstractC0871f0.b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC0871f0.b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC0871f0.b("LocalDensity");
                throw null;
            case 12:
                AbstractC0871f0.b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC0871f0.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC0871f0.b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC0871f0.b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC0871f0.b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC0871f0.b("LocalInputManager");
                throw null;
            case 18:
                AbstractC0871f0.b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC0871f0.b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC0871f0.b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC0871f0.b("LocalViewConfiguration");
                throw null;
            case 26:
                AbstractC0871f0.b("LocalWindowInfo");
                throw null;
            case 27:
                return Boolean.FALSE;
            default:
                return null;
        }
    }
}
