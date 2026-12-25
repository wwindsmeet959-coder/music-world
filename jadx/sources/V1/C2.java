package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.remote.ArApi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f3765f = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C2 c4 = new C2(this.f3765f, dVar);
        c4.f3764e = obj;
        return c4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0171  */
    /* JADX WARN: Code duplicated, block: B:106:0x0180  */
    /* JADX WARN: Code duplicated, block: B:107:0x0182  */
    /* JADX WARN: Code duplicated, block: B:120:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d A[LOOP:1: B:83:0x0107->B:85:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0121  */
    /* JADX WARN: Code duplicated, block: B:98:0x0159  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Object obj2;
        Object obj3;
        Object objTrending;
        Object objB2;
        Object obj4;
        List list;
        List list2;
        Object obj5;
        p064q2.i iVar;
        HashSet hashSet;
        ArrayList arrayList;
        Throwable thA;
        Throwable thA2;
        String message;
        String str;
        ArrayList arrayList2;
        Iterator it;
        boolean zIsEmpty;
        List list3;
        List list4;
        String str2;
        String str3;
        R0 r0;
        T2.Q q4;
        Object value;
        List list5;
        List list6;
        List list7;
        Object objLatest;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3763d;
        boolean z3 = true;
        S2 s3 = this.f3765f;
        try {
            try {
                if (i4 == 0) {
                    p064q2.a.e(obj);
                    InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f3764e;
                    ArApi arApi = s3.f4217c;
                    this.f3764e = interfaceC0178w;
                    this.f3763d = 1;
                    objLatest = arApi.latest(12, this);
                    if (objLatest == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj3 = this.f3764e;
                        try {
                            p064q2.a.e(obj);
                            objTrending = obj;
                            objB2 = (p064q2.i) objTrending;
                        } catch (Throwable th) {
                            th = th;
                            objB2 = p064q2.a.b(th);
                        }
                        if (obj3 instanceof p064q2.k) {
                            obj4 = null;
                        } else {
                            obj4 = obj3;
                        }
                        list = (List) obj4;
                        list2 = p067r2.t.f10570d;
                        if (list == null) {
                            list = list2;
                        }
                        if (objB2 instanceof p064q2.k) {
                            obj5 = null;
                        } else {
                            obj5 = objB2;
                        }
                        iVar = (p064q2.i) obj5;
                        if (iVar != null && (list7 = (List) iVar.f10128d) != null) {
                            list2 = list7;
                        }
                        ArrayList arrayListQ = p067r2.l.Q(list, list2);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj6 : arrayListQ) {
                            if (hashSet.add(((Track) obj6).getId())) {
                                arrayList.add(obj6);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            S2.f(s3, arrayList);
                        }
                        if (list.isEmpty()) {
                            if (iVar != null) {
                                list6 = (List) iVar.f10128d;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null || list6.isEmpty()) {
                                z3 = false;
                            }
                        }
                        thA = p064q2.l.a(obj3);
                        if (thA != null || (message = thA.getMessage()) == null) {
                            thA2 = p064q2.l.a(objB2);
                            if (thA2 != null) {
                                message = thA2.getMessage();
                            } else {
                                message = null;
                            }
                            if (message == null) {
                                message = "Could not load fresh music right now.";
                            }
                        }
                        if (z3) {
                            str = "ready";
                        } else {
                            str = "error";
                        }
                        String str4 = str;
                        arrayList2 = new ArrayList(p067r2.n.y(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Track) it.next()).getId());
                        }
                        zIsEmpty = arrayList2.isEmpty();
                        list3 = arrayList2;
                        if (zIsEmpty) {
                            list3 = ((j4) s3.f4227m.getValue()).f4690Q.f4154b;
                        }
                        List list8 = list3;
                        if (iVar != null || (list5 = (List) iVar.f10128d) == null) {
                            list4 = ((j4) s3.f4227m.getValue()).f4690Q.f4155c;
                        } else {
                            ArrayList arrayList3 = new ArrayList(p067r2.n.y(list5, 10));
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((Track) it2.next()).getId());
                            }
                            list4 = arrayList3;
                        }
                        if (iVar != null || (str2 = (String) iVar.f10129e) == null) {
                            str2 = ((j4) s3.f4227m.getValue()).f4690Q.f4156d;
                        }
                        String str5 = str2;
                        if (z3) {
                            str3 = null;
                        } else {
                            str3 = message;
                        }
                        r0 = new R0(str4, list8, list4, str5, str3);
                        q4 = s3.f4227m;
                        do {
                            value = q4.getValue();
                        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, r0, null, null, null, false, null, -1, 64511)));
                        return p064q2.y.f10150a;
                    }
                    p064q2.a.e(obj);
                    objLatest = obj;
                }
                objB = (List) objLatest;
            } catch (Throwable th2) {
                objB = p064q2.a.b(th2);
            }
            ArApi arApi2 = s3.f4217c;
            this.f3764e = obj2;
            this.f3763d = 2;
            objTrending = arApi2.trending(12, this);
            if (objTrending == aVar) {
                return aVar;
            }
            obj3 = obj2;
            objB2 = (p064q2.i) objTrending;
            if (obj3 instanceof p064q2.k) {
                obj4 = null;
            } else {
                obj4 = obj3;
            }
            list = (List) obj4;
            list2 = p067r2.t.f10570d;
            if (list == null) {
                list = list2;
            }
            if (objB2 instanceof p064q2.k) {
                obj5 = null;
            } else {
                obj5 = objB2;
            }
            iVar = (p064q2.i) obj5;
            if (iVar != null) {
                list2 = list7;
            }
            ArrayList arrayListQ2 = p067r2.l.Q(list, list2);
            hashSet = new HashSet();
            arrayList = new ArrayList();
            while (r7.hasNext()) {
                if (hashSet.add(((Track) obj6).getId())) {
                    arrayList.add(obj6);
                }
            }
            if (!arrayList.isEmpty()) {
                S2.f(s3, arrayList);
            }
            if (list.isEmpty()) {
                if (iVar != null) {
                    list6 = (List) iVar.f10128d;
                } else {
                    list6 = null;
                }
                if (list6 != null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
            }
            thA = p064q2.l.a(obj3);
            if (thA != null) {
                thA2 = p064q2.l.a(objB2);
                if (thA2 != null) {
                    message = thA2.getMessage();
                } else {
                    message = null;
                }
                if (message == null) {
                    message = "Could not load fresh music right now.";
                }
            } else {
                thA2 = p064q2.l.a(objB2);
                if (thA2 != null) {
                    message = thA2.getMessage();
                } else {
                    message = null;
                }
                if (message == null) {
                    message = "Could not load fresh music right now.";
                }
            }
            if (z3) {
                str = "ready";
            } else {
                str = "error";
            }
            String str6 = str;
            arrayList2 = new ArrayList(p067r2.n.y(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Track) it.next()).getId());
            }
            zIsEmpty = arrayList2.isEmpty();
            list3 = arrayList2;
            if (zIsEmpty) {
                list3 = ((j4) s3.f4227m.getValue()).f4690Q.f4154b;
            }
            List list9 = list3;
            if (iVar != null) {
                list4 = ((j4) s3.f4227m.getValue()).f4690Q.f4155c;
            } else {
                list4 = ((j4) s3.f4227m.getValue()).f4690Q.f4155c;
            }
            if (iVar != null) {
                str2 = ((j4) s3.f4227m.getValue()).f4690Q.f4156d;
            } else {
                str2 = ((j4) s3.f4227m.getValue()).f4690Q.f4156d;
            }
            String str7 = str2;
            if (z3) {
                str3 = null;
            } else {
                str3 = message;
            }
            r0 = new R0(str6, list9, list4, str7, str3);
            q4 = s3.f4227m;
            do {
                value = q4.getValue();
            } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, r0, null, null, null, false, null, -1, 64511)));
            return p064q2.y.f10150a;
        } catch (Throwable th3) {
            th = th3;
            obj3 = obj2;
            objB2 = p064q2.a.b(th);
        }
        obj2 = objB;
    }
}
