package B0;

import java.util.ArrayList;
import java.util.List;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class p extends E2.m implements D2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f301f = new p(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f302g = new p(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p f303h = new p(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p f304i = new p(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p f305j = new p(2, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f306k = new p(2, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f307l = new p(2, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f308m = new p(2, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f309n = new p(2, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f310o = new p(2, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f311p = new p(2, 10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i4, int i5) {
        super(i4);
        this.f312e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        p064q2.e eVar;
        switch (this.f312e) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListZ = p067r2.l.Z(list);
                arrayListZ.addAll(list2);
                return arrayListZ;
            case 1:
                return (y) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 4:
                f fVar = (f) obj;
                int i4 = ((f) obj2).f253a;
                return fVar;
            case 5:
                return (String) obj;
            case 6:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListZ2 = p067r2.l.Z(list3);
                arrayListZ2.addAll(list4);
                return arrayListZ2;
            case 7:
                Float f4 = (Float) obj;
                ((Number) obj2).floatValue();
                return f4;
            case 8:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 9:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f244a) == null) {
                    str = aVar2.f244a;
                }
                if (aVar == null || (eVar = aVar.f245b) == null) {
                    eVar = aVar2.f245b;
                }
                return new a(str, eVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
