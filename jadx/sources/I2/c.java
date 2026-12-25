package I2;

import E2.l;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f1828f = new b(0);

    @Override // I2.a
    public final Random c() {
        Object obj = this.f1828f.get();
        l.d("get(...)", obj);
        return (Random) obj;
    }
}
