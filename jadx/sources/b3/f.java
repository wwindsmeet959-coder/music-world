package b3;

import E2.l;
import G1.j;
import d3.InterfaceC0575j;
import d3.M;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p057p.K;
import p064q2.n;
import p067r2.t;
import p067r2.w;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class f implements SerialDescriptor, InterfaceC0575j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p3.d f7099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f7101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f7102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SerialDescriptor[] f7103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List[] f7104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f7105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f7106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SerialDescriptor[] f7107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f7108k;

    public f(String str, p3.d dVar, int i4, List list, a aVar) {
        l.e("serialName", str);
        this.f7098a = str;
        this.f7099b = dVar;
        this.f7100c = i4;
        ArrayList arrayList = aVar.f7083b;
        l.e("<this>", arrayList);
        HashSet hashSet = new HashSet(x.n(p067r2.n.y(arrayList, 12)));
        p067r2.l.W(arrayList, hashSet);
        this.f7101d = hashSet;
        int i5 = 0;
        this.f7102e = (String[]) arrayList.toArray(new String[0]);
        this.f7103f = M.c(aVar.f7085d);
        this.f7104g = (List[]) aVar.f7086e.toArray(new List[0]);
        ArrayList arrayList2 = aVar.f7087f;
        l.e("<this>", arrayList2);
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i5] = ((Boolean) it.next()).booleanValue();
            i5++;
        }
        this.f7105h = zArr;
        String[] strArr = this.f7102e;
        l.e("<this>", strArr);
        M2.n nVar = new M2.n(1, new K(1, strArr));
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(nVar, 10));
        Iterator it2 = nVar.iterator();
        while (true) {
            M2.b bVar = (M2.b) it2;
            if (!bVar.f2531e.hasNext()) {
                this.f7106i = x.r(arrayList3);
                this.f7107j = M.c(list);
                this.f7108k = p064q2.a.d(new j(3, this));
                return;
            }
            w wVar = (w) bVar.next();
            arrayList3.add(new p064q2.i(wVar.f10574b, Integer.valueOf(wVar.f10573a)));
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        l.e("name", str);
        Integer num = (Integer) this.f7106i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.f7098a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        return this.f7099b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        return t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f7100c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (l.a(this.f7098a, serialDescriptor.b()) && Arrays.equals(this.f7107j, ((f) obj).f7107j)) {
                int iE = serialDescriptor.e();
                int i4 = this.f7100c;
                if (i4 == iE) {
                    for (int i5 = 0; i5 < i4; i5++) {
                        SerialDescriptor[] serialDescriptorArr = this.f7103f;
                        if (l.a(serialDescriptorArr[i5].b(), serialDescriptor.k(i5).b()) && l.a(serialDescriptorArr[i5].c(), serialDescriptor.k(i5).c())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        return this.f7102e[i4];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        return false;
    }

    @Override // d3.InterfaceC0575j
    public final Set h() {
        return this.f7101d;
    }

    public final int hashCode() {
        return ((Number) this.f7108k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        return this.f7104g[i4];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        return this.f7103f[i4];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        return this.f7105h[i4];
    }

    public final String toString() {
        return p067r2.l.M(E1.b.h0(0, this.f7100c), ", ", B.j.m(new StringBuilder(), this.f7098a, '('), ")", new I1.b(9, this), 24);
    }
}
