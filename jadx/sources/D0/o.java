package D0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i4) {
        super(0);
        this.f685e = i4;
        this.f686f = pVar;
    }

    @Override // D2.a
    public final Object a() {
        Object obj;
        Object obj2;
        switch (this.f685e) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f686f.f687d;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fB = ((r) obj3).f699a.f2501l.b();
                    int iT = p067r2.m.t(arrayList);
                    int i4 = 1;
                    if (1 <= iT) {
                        while (true) {
                            Object obj4 = arrayList.get(i4);
                            float fB2 = ((r) obj4).f699a.f2501l.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj3 = obj4;
                                fB = fB2;
                            }
                            if (i4 != iT) {
                                i4++;
                            }
                        }
                    }
                    obj = obj3;
                }
                r rVar = (r) obj;
                return Float.valueOf(rVar != null ? rVar.f699a.f2501l.b() : 0.0f);
            default:
                ArrayList arrayList2 = (ArrayList) this.f686f.f687d;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((r) obj5).f699a.a();
                    int iT2 = p067r2.m.t(arrayList2);
                    int i5 = 1;
                    if (1 <= iT2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i5);
                            float fA2 = ((r) obj6).f699a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i5 != iT2) {
                                i5++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                r rVar2 = (r) obj2;
                return Float.valueOf(rVar2 != null ? rVar2.f699a.a() : 0.0f);
        }
    }
}
