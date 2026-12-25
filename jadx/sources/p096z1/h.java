package p096z1;

import E2.l;
import android.database.sqlite.SQLiteProgram;
import p092y1.c;

/* JADX INFO: loaded from: classes.dex */
public class h implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SQLiteProgram f12742d;

    public h(SQLiteProgram sQLiteProgram) {
        l.e("delegate", sQLiteProgram);
        this.f12742d = sQLiteProgram;
    }

    @Override // p092y1.c
    public final void E(int i4, long j4) {
        this.f12742d.bindLong(i4, j4);
    }

    @Override // p092y1.c
    public final void J(int i4, byte[] bArr) {
        this.f12742d.bindBlob(i4, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12742d.close();
    }

    @Override // p092y1.c
    public final void h(int i4, String str) {
        l.e("value", str);
        this.f12742d.bindString(i4, str);
    }

    @Override // p092y1.c
    public final void s(int i4) {
        this.f12742d.bindNull(i4);
    }

    @Override // p092y1.c
    public final void t(int i4, double d4) {
        this.f12742d.bindDouble(i4, d4);
    }
}
