package p080v;

import D2.e;
import E2.l;
import G.C0079o;
import R.a;
import S.c;
import java.util.LinkedHashMap;
import p076u.i;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f11659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.v f11660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11661c = new LinkedHashMap();

    public v(c cVar, F.v vVar) {
        this.f11659a = cVar;
        this.f11660b = vVar;
    }

    public final e a(Object obj, int i4, Object obj2) {
        a aVar;
        LinkedHashMap linkedHashMap = this.f11661c;
        C0859u c0859u = (C0859u) linkedHashMap.get(obj);
        if (c0859u != null && c0859u.f11656c == i4 && l.a(c0859u.f11655b, obj2)) {
            a aVar2 = c0859u.f11657d;
            if (aVar2 != null) {
                return aVar2;
            }
            aVar = new a(1403994769, true, new C0079o(c0859u.f11658e, c0859u, 6));
            c0859u.f11657d = aVar;
        } else {
            C0859u c0859u2 = new C0859u(this, i4, obj, obj2);
            linkedHashMap.put(obj, c0859u2);
            a aVar3 = c0859u2.f11657d;
            if (aVar3 != null) {
                return aVar3;
            }
            aVar = new a(1403994769, true, new C0079o(this, c0859u2, 6));
            c0859u2.f11657d = aVar;
        }
        return aVar;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        C0859u c0859u = (C0859u) this.f11661c.get(obj);
        if (c0859u != null) {
            return c0859u.f11655b;
        }
        i iVar = (i) this.f11660b.a();
        int iB = iVar.f10986d.b(obj);
        if (iB != -1) {
            return iVar.b(iB);
        }
        return null;
    }
}
