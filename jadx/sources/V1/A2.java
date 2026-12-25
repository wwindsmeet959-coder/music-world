package V1;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.remote.ArApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class A2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f3726j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(S2 s3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f3722f = s3;
        this.f3723g = arrayList;
        this.f3724h = arrayList2;
        this.f3725i = arrayList3;
        this.f3726j = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        ArrayList arrayList = this.f3725i;
        return new A2(this.f3722f, this.f3723g, this.f3724h, arrayList, this.f3726j, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa A[Catch: Exception -> 0x001f, CancellationException -> 0x0022, TryCatch #2 {CancellationException -> 0x0022, Exception -> 0x001f, blocks: (B:8:0x001a, B:32:0x00f1, B:35:0x00fa, B:36:0x00fc, B:37:0x0114, B:39:0x011a, B:40:0x0128, B:16:0x002d, B:28:0x00e3, B:25:0x00ca), top: B:53:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x011a A[Catch: Exception -> 0x001f, CancellationException -> 0x0022, LOOP:1: B:37:0x0114->B:39:0x011a, LOOP_END, TryCatch #2 {CancellationException -> 0x0022, Exception -> 0x001f, blocks: (B:8:0x001a, B:32:0x00f1, B:35:0x00fa, B:36:0x00fc, B:37:0x0114, B:39:0x011a, B:40:0x0128, B:16:0x002d, B:28:0x00e3, B:25:0x00ca), top: B:53:0x0010 }] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        T2.Q q4;
        Object value;
        j4 j4Var;
        p067r2.t tVar;
        String message;
        Object value2;
        j4 j4Var2;
        List list;
        Object objRecommendations;
        List list2;
        List list3;
        T2.Q q5;
        Object value3;
        j4 j4Var3;
        ArrayList arrayList;
        Iterator it;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3721e;
        p064q2.y yVar = p064q2.y.f10150a;
        String str = this.f3726j;
        S2 s3 = this.f3722f;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    p064q2.a.e(obj);
                } else if (i4 == 2) {
                    p064q2.a.e(obj);
                    objRecommendations = obj;
                    list2 = (List) objRecommendations;
                    this.f3720d = list2;
                    this.f3721e = 3;
                    if (S2.g(s3, list2, this) == aVar) {
                        return aVar;
                    }
                    list3 = list2;
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = this.f3720d;
                    p064q2.a.e(obj);
                }
                if (!E2.l.a(s3.f4208I, str)) {
                    return yVar;
                }
                q5 = s3.f4227m;
                do {
                    value3 = q5.getValue();
                    j4Var3 = (j4) value3;
                    arrayList = new ArrayList(p067r2.n.y(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Track) it.next()).getId());
                    }
                } while (!q5.h(value3, j4.a(j4Var3, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, new Q3("ready", null, arrayList), null, null, false, null, -1, 63487)));
                return yVar;
            }
            p064q2.a.e(obj);
            this.f3721e = 1;
            if (AbstractC0180y.f(240L, this) == aVar) {
                return aVar;
            }
            T2.Q q6 = s3.f4227m;
            do {
                value2 = q6.getValue();
                j4Var2 = (j4) value2;
                list = j4Var2.f4691R.f4151b;
                E2.l.e("ids", list);
            } while (!q6.h(value2, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, new Q3("loading", null, list), null, null, false, null, -1, 63487)));
            ArApi arApi = s3.f4217c;
            ArrayList arrayList2 = this.f3723g;
            ArrayList arrayList3 = this.f3724h;
            ArrayList arrayList4 = this.f3725i;
            this.f3721e = 2;
            objRecommendations = arApi.recommendations(arrayList2, arrayList3, arrayList4, 14, this);
            if (objRecommendations == aVar) {
                return aVar;
            }
            list2 = (List) objRecommendations;
            this.f3720d = list2;
            this.f3721e = 3;
            if (S2.g(s3, list2, this) == aVar) {
                return aVar;
            }
            list3 = list2;
            if (!E2.l.a(s3.f4208I, str)) {
                return yVar;
            }
            q5 = s3.f4227m;
            do {
                value3 = q5.getValue();
                j4Var3 = (j4) value3;
                arrayList = new ArrayList(p067r2.n.y(list3, 10));
                it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Track) it.next()).getId());
                }
            } while (!q5.h(value3, j4.a(j4Var3, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, new Q3("ready", null, arrayList), null, null, false, null, -1, 63487)));
            return yVar;
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            if (!E2.l.a(s3.f4208I, str)) {
                return yVar;
            }
            do {
                q4 = s3.f4227m;
                value = q4.getValue();
                j4Var = (j4) value;
                tVar = p067r2.t.f10570d;
                message = e5.getMessage();
                if (message == null) {
                    message = "Could not load recommendations right now.";
                }
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, new Q3("error", message, tVar), null, null, false, null, -1, 63487)));
        }
    }
}
