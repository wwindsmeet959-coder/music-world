package V1;

import Q2.InterfaceC0178w;
import androidx.media3.common.util.Log;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.remote.ArApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: V1.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0329y2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f5056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f5057g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329y2(int i4, S2 s3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f5055e = i4;
        this.f5056f = s3;
        this.f5057g = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0329y2(this.f5055e, this.f5056f, this.f5057g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0329y2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        T2.Q q4;
        Object value;
        j4 j4Var;
        T2.Q q5;
        Object value2;
        Object objRadio;
        Object value3;
        j4 j4Var2;
        Object value4;
        Object value5;
        Object value6;
        j4 j4Var3;
        Track track;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f5054d;
        p064q2.y yVar = p064q2.y.f10150a;
        int i5 = this.f5055e;
        S2 s3 = this.f5056f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                if (i5 != s3.D) {
                    return yVar;
                }
                do {
                    q5 = s3.f4227m;
                    value2 = q5.getValue();
                } while (!q5.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, true, null, null, null, null, null, null, false, null, -1, 65151)));
                j4 j4Var4 = (j4) q5.getValue();
                List<String> listE = p067r2.l.E(p067r2.l.Q(j4Var4.f4681H, p067r2.l.U(j4Var4.f4699d.getRecentlyPlayedIds(), 12)));
                ArApi arApi = s3.f4217c;
                String str = this.f5057g;
                this.f5054d = 1;
                objRadio = arApi.radio(str, 16, listE, this);
                if (objRadio == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
                objRadio = obj;
            }
            List list = (List) objRadio;
            int i6 = s3.D;
            T2.Q q6 = s3.f4227m;
            if (i5 != i6) {
                return yVar;
            }
            S2.f(s3, list);
            if (i5 != s3.D) {
                return yVar;
            }
            j4 j4Var5 = (j4) q6.getValue();
            MediaController mediaController = s3.f4235u;
            Set setB0 = p067r2.l.b0(j4Var5.f4681H);
            ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Track) it.next()).getId());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                String str2 = (String) obj2;
                if (!setB0.contains(str2) && j4Var5.f4700e.containsKey(str2)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty() && mediaController != null) {
                List list2 = j4Var5.f4681H;
                int i7 = j4Var5.f4682I;
                ArrayList arrayList3 = new ArrayList(p067r2.n.y(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(s3.j((Track) p067r2.x.l((String) it2.next(), ((j4) q6.getValue()).f4700e)));
                }
                mediaController.addMediaItems(arrayList3);
                ArrayList arrayListQ = p067r2.l.Q(list2, arrayList2);
                if (s3.f4205F) {
                    s3.f4205F = false;
                    int iMin = Math.min(i7 + 1, p067r2.m.t(arrayListQ));
                    if (iMin > i7) {
                        String str3 = (String) arrayListQ.get(iMin);
                        do {
                            value6 = q6.getValue();
                            j4Var3 = (j4) value6;
                            track = (Track) j4Var3.f4700e.get(str3);
                        } while (!q6.h(value6, j4.a(j4Var3, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str3, true, track != null ? track.getDurationSec() : 0, arrayListQ, iMin, false, null, false, null, false, null, null, null, null, null, null, false, null, 1073741823, 64632)));
                        T2.Q q7 = s3.f4229o;
                        X2 x3 = new X2();
                        q7.getClass();
                        q7.i(null, x3);
                        if (!N2.o.G0(str3)) {
                            s3.k0(new G1.C(str3, 2));
                        }
                        mediaController.seekTo(iMin, 0L);
                        mediaController.setPlayWhenReady(true);
                        mediaController.play();
                        s3.b0();
                    } else {
                        do {
                            value5 = q6.getValue();
                        } while (!q6.h(value5, j4.a((j4) value5, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayListQ, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65149)));
                    }
                } else {
                    do {
                        value4 = q6.getValue();
                    } while (!q6.h(value4, j4.a((j4) value4, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayListQ, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65149)));
                }
                s3.G();
                return yVar;
            }
            boolean z3 = s3.f4205F;
            s3.f4205F = false;
            do {
                value3 = q6.getValue();
                j4Var2 = (j4) value3;
            } while (!q6.h(value3, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, z3 ? false : j4Var2.f4679F, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65407)));
            s3.Z("No more songs found for this mood.", "warning");
            return yVar;
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            if (i5 != s3.D) {
                return yVar;
            }
            String message = e5.getMessage();
            if (message == null) {
                message = "Radio is unavailable right now.";
            }
            boolean z4 = s3.f4205F;
            s3.f4205F = false;
            do {
                q4 = s3.f4227m;
                value = q4.getValue();
                j4Var = (j4) value;
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, z4 ? false : j4Var.f4679F, 0.0d, null, 0, false, null, false, null, false, message, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 64639)));
            s3.Z(message, "warning");
        }
    }
}
