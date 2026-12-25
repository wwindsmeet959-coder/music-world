package androidx.room;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.ar.music.app.data.db.ArDatabase_Impl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f7023n = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArDatabase_Impl f7024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f7025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f7027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f7028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f7029f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f7030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile p092y1.e f7031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I1.c f7032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p037k.f f7033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f7034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f7035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f7036m;

    public r(ArDatabase_Impl arDatabase_Impl, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.f7024a = arDatabase_Impl;
        this.f7025b = map;
        this.f7026c = map2;
        this.f7032i = new I1.c(strArr.length);
        E2.l.d("newSetFromMap(IdentityHashMap())", Collections.newSetFromMap(new IdentityHashMap()));
        this.f7033j = new p037k.f();
        this.f7034k = new Object();
        this.f7035l = new Object();
        this.f7027d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i4 = 0; i4 < length; i4++) {
            String str = strArr[i4];
            Locale locale = Locale.US;
            E2.l.d("US", locale);
            String lowerCase2 = str.toLowerCase(locale);
            E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase2);
            this.f7027d.put(lowerCase2, Integer.valueOf(i4));
            String str2 = (String) this.f7025b.get(strArr[i4]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i4] = lowerCase2;
        }
        this.f7028e = strArr2;
        for (Map.Entry entry : this.f7025b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            E2.l.d("US", locale2);
            String lowerCase3 = str3.toLowerCase(locale2);
            E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase3);
            if (this.f7027d.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase4);
                LinkedHashMap linkedHashMap = this.f7027d;
                linkedHashMap.put(lowerCase4, p067r2.x.l(lowerCase3, linkedHashMap));
            }
        }
        this.f7036m = new q(0, this);
    }

    public final boolean a() {
        if (!this.f7024a.isOpenInternal()) {
            return false;
        }
        if (!this.f7030g) {
            ((p096z1.g) this.f7024a.getOpenHelper()).b();
        }
        if (this.f7030g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(A.A a3) {
        p pVar;
        boolean z3;
        synchronized (this.f7033j) {
            pVar = (p) this.f7033j.g(a3);
        }
        if (pVar != null) {
            I1.c cVar = this.f7032i;
            int[] iArr = pVar.f7018b;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            cVar.getClass();
            E2.l.e("tableIds", iArrCopyOf);
            synchronized (cVar) {
                z3 = false;
                for (int i4 : iArrCopyOf) {
                    long[] jArr = (long[]) cVar.f1788b;
                    long j4 = jArr[i4];
                    jArr[i4] = j4 - 1;
                    if (j4 == 1) {
                        z3 = true;
                        cVar.f1787a = true;
                    }
                }
            }
            if (z3) {
                ArDatabase_Impl arDatabase_Impl = this.f7024a;
                if (arDatabase_Impl.isOpenInternal()) {
                    d(((p096z1.g) arDatabase_Impl.getOpenHelper()).b());
                }
            }
        }
    }

    public final void c(p092y1.a aVar, int i4) {
        aVar.g("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i4 + ", 0)");
        String str = this.f7028e[i4];
        String[] strArr = f7023n;
        for (int i5 = 0; i5 < 3; i5++) {
            String str2 = strArr[i5];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + h.d(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i4 + " AND invalidated = 0; END";
            E2.l.d("StringBuilder().apply(builderAction).toString()", str3);
            aVar.g(str3);
        }
    }

    public final void d(p092y1.a aVar) {
        E2.l.e("database", aVar);
        if (aVar.y()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.f7024a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.f7034k) {
                    int[] iArrC = this.f7032i.c();
                    if (iArrC == null) {
                        closeLock$room_runtime_release.unlock();
                        return;
                    }
                    if (aVar.D()) {
                        aVar.H();
                    } else {
                        aVar.e();
                    }
                    try {
                        int length = iArrC.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            int i6 = iArrC[i4];
                            int i7 = i5 + 1;
                            if (i6 == 1) {
                                c(aVar, i5);
                            } else if (i6 == 2) {
                                String str = this.f7028e[i5];
                                String[] strArr = f7023n;
                                for (int i8 = 0; i8 < 3; i8++) {
                                    String str2 = "DROP TRIGGER IF EXISTS " + h.d(str, strArr[i8]);
                                    E2.l.d("StringBuilder().apply(builderAction).toString()", str2);
                                    aVar.g(str2);
                                }
                            }
                            i4++;
                            i5 = i7;
                        }
                        aVar.F();
                        aVar.d();
                        closeLock$room_runtime_release.unlock();
                    } catch (Throwable th) {
                        aVar.d();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                closeLock$room_runtime_release.unlock();
                throw th2;
            }
        } catch (SQLiteException e4) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
        } catch (IllegalStateException e5) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
        }
    }
}
