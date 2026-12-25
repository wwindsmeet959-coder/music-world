package Q2;

import com.ar.music.app.data.LyricCue;

/* JADX INFO: renamed from: Q2.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0173q implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2985d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Q2.y.h(u2.i, u2.i, boolean):u2.i, Q2.y.y(u2.i, D2.e, u2.d):java.lang.Object, V2.a.<clinit>():void] */
    public /* synthetic */ C0173q(int i4) {
        this.f2985d = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2985d) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((p079u2.i) obj).z((p079u2.g) obj2);
            case 2:
                return ((p079u2.i) obj).z((p079u2.g) obj2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                LyricCue lyricCue = (LyricCue) obj2;
                E2.l.e("line", lyricCue);
                return lyricCue.getStartMs() + "-" + iIntValue;
            case 5:
                p079u2.g gVar = (p079u2.g) obj2;
                if (!(gVar instanceof n0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue2 = num != null ? num.intValue() : 1;
                return iIntValue2 == 0 ? gVar : Integer.valueOf(iIntValue2 + 1);
            case 6:
                n0 n0Var = (n0) obj;
                p079u2.g gVar2 = (p079u2.g) obj2;
                if (n0Var != null) {
                    return n0Var;
                }
                if (gVar2 instanceof n0) {
                    return (n0) gVar2;
                }
                return null;
            default:
                return (V2.x) obj;
        }
    }
}
