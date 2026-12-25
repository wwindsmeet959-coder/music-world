package I2;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e {
    @Override // I2.e
    public final int a(int i4) {
        return ((-i4) >> 31) & (c().nextInt() >>> (32 - i4));
    }

    public abstract Random c();
}
