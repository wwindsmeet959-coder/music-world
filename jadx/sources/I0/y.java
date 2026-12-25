package I0;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f1769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f1770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f1771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f1772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f1773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f1774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y f1775k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1776d;

    static {
        y yVar = new y(100);
        y yVar2 = new y(200);
        y yVar3 = new y(300);
        y yVar4 = new y(400);
        f1769e = yVar4;
        y yVar5 = new y(500);
        f1770f = yVar5;
        y yVar6 = new y(600);
        f1771g = yVar6;
        y yVar7 = new y(700);
        y yVar8 = new y(800);
        y yVar9 = new y(900);
        f1772h = yVar4;
        f1773i = yVar5;
        f1774j = yVar6;
        f1775k = yVar7;
        p067r2.m.u(yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9);
    }

    public y(int i4) {
        this.f1776d = i4;
        if (1 > i4 || i4 >= 1001) {
            throw new IllegalArgumentException(B.j.g(i4, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(y yVar) {
        return E2.l.f(this.f1776d, yVar.f1776d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.f1776d == ((y) obj).f1776d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1776d;
    }

    public final String toString() {
        return B.j.l(new StringBuilder("FontWeight(weight="), this.f1776d, ')');
    }
}
