package S0;

import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class e extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f3093f = new e(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f3094g = new e(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f3095h = new e(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f3096i = new e(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f3097j = new e(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i5) {
        super(i4);
        this.f3098e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        y yVar = y.f10150a;
        switch (this.f3098e) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            case 2:
                L2.e[] eVarArr = B0.s.f344a;
                ((B0.i) obj).g(B0.q.f333q, yVar);
                break;
            case 3:
                break;
            default:
                t tVar = (t) obj;
                if (tVar.isAttachedToWindow()) {
                    tVar.l();
                }
                break;
        }
        return yVar;
    }
}
