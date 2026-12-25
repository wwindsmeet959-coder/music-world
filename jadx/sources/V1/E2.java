package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.TrackDao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f3813g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(S2 s3, List list, p079u2.d dVar) {
        super(2, dVar);
        this.f3812f = s3;
        this.f3813g = list;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        E2 e4 = new E2(this.f3812f, this.f3813g, dVar);
        e4.f3811e = obj;
        return e4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3810d;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                S2 s3 = this.f3812f;
                List list = this.f3813g;
                TrackDao trackDao = s3.f4219e;
                ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(DbKt.toEntity((Track) it.next()));
                }
                this.f3810d = 1;
                if (trackDao.upsertAll(arrayList, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            objB = p064q2.y.f10150a;
        } catch (Throwable th) {
            objB = p064q2.a.b(th);
        }
        return new p064q2.l(objB);
    }
}
