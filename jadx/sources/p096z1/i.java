package p096z1;

import android.database.sqlite.SQLiteStatement;
import p092y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f12743e;

    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f12743e = sQLiteStatement;
    }

    @Override // p092y1.e
    public final long M() {
        return this.f12743e.executeInsert();
    }

    @Override // p092y1.e
    public final int o() {
        return this.f12743e.executeUpdateDelete();
    }
}
