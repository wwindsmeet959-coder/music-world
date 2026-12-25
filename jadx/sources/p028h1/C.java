package p028h1;

import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f7992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f7994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P f7995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7996h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(P p4, int i4, d dVar) {
        super(2, dVar);
        this.f7995g = p4;
        this.f7996h = i4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C c4 = new C(this.f7995g, this.f7996h, dVar);
        c4.f7994f = ((Boolean) obj).booleanValue();
        return c4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C) create(bool, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0008 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int iIntValue;
        ?? r0;
        ?? r4;
        a0 a0Var;
        ?? r5;
        a aVar = a.f12117d;
        ?? r6 = this.f7993e;
        P p4 = this.f7995g;
        try {
            if (r6 == 0) {
                p064q2.a.e(obj);
                boolean z3 = this.f7994f;
                this.f7994f = z3;
                this.f7993e = 1;
                obj = P.e(p4, z3, this);
                r6 = z3;
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (r6 != 1) {
                    if (r6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z4 = this.f7994f;
                    th = this.f7992d;
                    p064q2.a.e(obj);
                    r4 = z4;
                    iIntValue = ((Number) obj).intValue();
                    r0 = r4;
                    T t4 = new T(th, iIntValue);
                    r5 = r0;
                    a0Var = t4;
                    return new p064q2.i(a0Var, Boolean.valueOf((boolean) r5));
                }
                boolean z5 = this.f7994f;
                p064q2.a.e(obj);
                r6 = z5;
            }
            a0Var = (a0) obj;
            r5 = r6;
        } catch (Throwable th2) {
            if (r6 != 0) {
                Z zF = p4.f();
                this.f7992d = th2;
                this.f7994f = r6;
                this.f7993e = 2;
                Integer numA = zF.a();
                if (numA == aVar) {
                    return aVar;
                }
                r4 = r6;
                th = th2;
                obj = numA;
            } else {
                ?? r7 = r6;
                th = th2;
                iIntValue = this.f7996h;
                r0 = r7 == true ? 1 : 0;
            }
            T t5 = new T(th, iIntValue);
            r5 = r0;
            a0Var = t5;
            return new p064q2.i(a0Var, Boolean.valueOf((boolean) r5));
        }
        return new p064q2.i(a0Var, Boolean.valueOf((boolean) r5));
    }
}
