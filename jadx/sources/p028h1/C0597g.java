package p028h1;

import D2.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0597g extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f8102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f8105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f8106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8107i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0597g(List list, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.f8106h = list;
        this.f8107i = arrayList;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0597g c0597g = new C0597g(this.f8106h, this.f8107i, dVar);
        c0597g.f8105g = obj;
        return c0597g;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0597g) create(obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        int i4 = this.f8104f;
        if (i4 == 0) {
            a.e(obj);
            obj = this.f8105g;
            it = this.f8106h.iterator();
            list = this.f8107i;
        } else if (i4 == 1) {
            Object obj2 = this.f8103e;
            Iterator it2 = this.f8102d;
            List list2 = (List) this.f8105g;
            a.e(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C0596f(1, null));
                this.f8105g = list2;
                this.f8102d = it2;
                this.f8103e = null;
                this.f8104f = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f8102d;
            list = (List) this.f8105g;
            a.e(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f8105g = list;
        this.f8102d = it;
        this.f8103e = obj;
        this.f8104f = 1;
        throw null;
    }
}
