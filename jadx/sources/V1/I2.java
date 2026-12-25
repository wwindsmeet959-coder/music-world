package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.remote.ArApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class I2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f3927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3929i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I2(S2 s3, String str, int i4, String str2, p079u2.d dVar) {
        super(2, dVar);
        this.f3926f = s3;
        this.f3927g = str;
        this.f3928h = i4;
        this.f3929i = str2;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new I2(this.f3926f, this.f3927g, this.f3928h, this.f3929i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a A[Catch: Exception -> 0x001c, CancellationException -> 0x001f, TryCatch #2 {CancellationException -> 0x001f, Exception -> 0x001c, blocks: (B:7:0x0018, B:28:0x0055, B:31:0x005a, B:32:0x005c, B:33:0x0074, B:35:0x007a, B:36:0x0088, B:15:0x002a, B:21:0x0042, B:24:0x0049, B:18:0x0033), top: B:49:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007a A[Catch: Exception -> 0x001c, CancellationException -> 0x001f, LOOP:1: B:33:0x0074->B:35:0x007a, LOOP_END, TryCatch #2 {CancellationException -> 0x001f, Exception -> 0x001c, blocks: (B:7:0x0018, B:28:0x0055, B:31:0x005a, B:32:0x005c, B:33:0x0074, B:35:0x007a, B:36:0x0088, B:15:0x002a, B:21:0x0042, B:24:0x0049, B:18:0x0033), top: B:49:0x0010 }] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        T2.Q q4;
        Object value;
        j4 j4Var;
        p067r2.t tVar;
        String message;
        Object objSearch;
        List list;
        T2.Q q5;
        Object value2;
        j4 j4Var2;
        ArrayList arrayList;
        Iterator it;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3925e;
        p064q2.y yVar = p064q2.y.f10150a;
        String str = this.f3929i;
        int i5 = this.f3928h;
        S2 s3 = this.f3926f;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    p064q2.a.e(obj);
                    objSearch = obj;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = this.f3924d;
                    p064q2.a.e(obj);
                }
                if (i5 != s3.f4210K) {
                    return yVar;
                }
                q5 = s3.f4227m;
                do {
                    value2 = q5.getValue();
                    j4Var2 = (j4) value2;
                    arrayList = new ArrayList(p067r2.n.y(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Track) it.next()).getId());
                    }
                } while (!q5.h(value2, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, new W3(str, "ready", null, p067r2.l.E(arrayList)), null, false, null, -1, 61439)));
                return yVar;
            }
            p064q2.a.e(obj);
            ArApi arApi = s3.f4217c;
            String str2 = this.f3927g;
            this.f3925e = 1;
            objSearch = arApi.search(str2, 24, this);
            if (objSearch == aVar) {
                return aVar;
            }
            List list2 = (List) objSearch;
            if (i5 != s3.f4210K) {
                return yVar;
            }
            this.f3924d = list2;
            this.f3925e = 2;
            if (S2.g(s3, list2, this) == aVar) {
                return aVar;
            }
            list = list2;
            if (i5 != s3.f4210K) {
                return yVar;
            }
            q5 = s3.f4227m;
            do {
                value2 = q5.getValue();
                j4Var2 = (j4) value2;
                arrayList = new ArrayList(p067r2.n.y(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Track) it.next()).getId());
                }
            } while (!q5.h(value2, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, new W3(str, "ready", null, p067r2.l.E(arrayList)), null, false, null, -1, 61439)));
            return yVar;
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            if (i5 != s3.f4210K) {
                return yVar;
            }
            do {
                q4 = s3.f4227m;
                value = q4.getValue();
                j4Var = (j4) value;
                tVar = p067r2.t.f10570d;
                message = e5.getMessage();
                if (message == null) {
                    message = "AR Stream could not be reached right now.";
                }
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, new W3(str, "error", message, tVar), null, false, null, -1, 61439)));
        }
    }
}
