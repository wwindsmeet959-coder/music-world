package p053o;

/* JADX INFO: loaded from: classes.dex */
public interface p0 {
    boolean a();

    r e(long j4, r rVar, r rVar2, r rVar3);

    r f(long j4, r rVar, r rVar2, r rVar3);

    long g(r rVar, r rVar2, r rVar3);

    default r h(r rVar, r rVar2, r rVar3) {
        return e(g(rVar, rVar2, rVar3), rVar, rVar2, rVar3);
    }
}
