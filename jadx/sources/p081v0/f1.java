package p081v0;

import A.G;
import J.r;
import Q2.AbstractC0157a;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.EnumC0179x;
import Q2.F;
import Q2.g0;
import Q2.m0;
import S2.e;
import S2.l;
import T2.A;
import T2.I;
import T2.InterfaceC0192f;
import T2.J;
import T2.N;
import T2.O;
import T2.Q;
import T2.w;
import V2.n;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.media.session.b;
import android.view.View;
import com.ar.music.app.R;
import java.util.LinkedHashMap;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f11921a = new LinkedHashMap();

    public static final O a(Context context) {
        O o4;
        LinkedHashMap linkedHashMap = f11921a;
        synchronized (linkedHashMap) {
            try {
                Object a3 = linkedHashMap.get(context);
                if (a3 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    e eVarA = l.a(-1, 6, null);
                    G g4 = new G(new d1(contentResolver, uriFor, new e1(eVarA, b.D(Looper.getMainLooper())), eVarA, context, null));
                    m0 m0VarB = AbstractC0180y.b();
                    X2.e eVar = F.f2914a;
                    i iVarN = p018f.b.n(m0VarB, n.f5124a);
                    N n4 = new N(0L, Long.MAX_VALUE);
                    Float fValueOf = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    I iF = T2.F.f(g4, 1);
                    Q qB = T2.F.b(fValueOf);
                    i iVar = (i) iF.f3432d;
                    InterfaceC0192f interfaceC0192f = (InterfaceC0192f) iF.f3430b;
                    EnumC0179x enumC0179x = n4.equals(J.f3433a) ? EnumC0179x.f2996d : EnumC0179x.f2999g;
                    w wVar = new w(n4, interfaceC0192f, qB, fValueOf, null);
                    i iVarH = AbstractC0180y.h(iVarN, iVar, true);
                    X2.e eVar2 = F.f2914a;
                    if (iVarH != eVar2 && iVarH.f(p079u2.e.f11433d) == null) {
                        iVarH = iVarH.z(eVar2);
                    }
                    AbstractC0157a g0Var = enumC0179x == EnumC0179x.f2997e ? new g0(iVarH, wVar) : new B(iVarH, true, 1);
                    g0Var.e0(enumC0179x, g0Var, wVar);
                    a3 = new A(qB);
                    linkedHashMap.put(context, a3);
                }
                o4 = (O) a3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o4;
    }

    public static final r b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof r) {
            return (r) tag;
        }
        return null;
    }
}
