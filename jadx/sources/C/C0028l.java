package C;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p080v.C0847h;
import p081v0.N0;

/* JADX INFO: renamed from: C.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028l implements p080v.x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f509g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [T.p.<clinit>():void, f3.t.<init>(java.lang.String):void] */
    public /* synthetic */ C0028l(int i4, byte b4) {
        this.f506d = i4;
    }

    public static void c(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i4 = 0;
        boolean z3 = false;
        while (i4 <= length) {
            boolean z4 = E2.l.f(str.charAt(!z3 ? i4 : length), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                } else {
                    length--;
                }
            } else if (z4) {
                i4++;
            } else {
                z3 = true;
            }
        }
        if (str.subSequence(i4, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e4) {
            Log.w("SupportSQLite", "delete failed: ", e4);
        }
    }

    public void a(int i4) {
        if (i4 < 0 || i4 >= this.f507e) {
            StringBuilder sbP = B.j.p("Index ", ", size ", i4);
            sbP.append(this.f507e);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
    }

    @Override // p080v.x
    public int b(Object obj) {
        p041l.x xVar = (p041l.x) this.f508f;
        int iC = xVar.c(obj);
        if (iC >= 0) {
            return xVar.f8808c[iC];
        }
        return -1;
    }

    public C0847h d(int i4) {
        a(i4);
        C0847h c0847h = (C0847h) this.f509g;
        if (c0847h != null) {
            int i5 = c0847h.f11607b;
            int i6 = c0847h.f11606a;
            if (i4 < i5 + i6 && i6 <= i4) {
                return c0847h;
            }
        }
        L.d dVar = (L.d) this.f508f;
        C0847h c0847h2 = (C0847h) dVar.f2476d[p013d1.S.c(i4, dVar)];
        this.f509g = c0847h2;
        return c0847h2;
    }

    public String e() {
        StringBuilder sb = new StringBuilder("$");
        int i4 = this.f507e + 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = ((Object[]) this.f508f)[i5];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!E2.l.a(serialDescriptor.c(), b3.h.f7112k)) {
                    int i6 = ((int[]) this.f509g)[i5];
                    if (i6 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.f(i6));
                    }
                } else if (((int[]) this.f509g)[i5] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f509g)[i5]);
                    sb.append("]");
                }
            } else if (obj != f3.m.f7920a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }

    public void f(p092y1.a aVar) {
        p096z1.b bVar = (p096z1.b) aVar;
        Cursor cursorN = bVar.N("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z3 = false;
            if (cursorN.moveToFirst() && cursorN.getInt(0) == 0) {
                z3 = true;
            }
            android.support.v4.media.session.b.C(cursorN, null);
            androidx.room.w wVar = (androidx.room.w) this.f509g;
            wVar.createAllTables(aVar);
            if (!z3) {
                androidx.room.x xVarOnValidateSchema = wVar.onValidateSchema(aVar);
                if (!xVarOnValidateSchema.f7039a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + xVarOnValidateSchema.f7040b);
                }
            }
            bVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '66c6fe135a212413b7c2aa3b0425baa8')");
            wVar.onCreate(aVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                android.support.v4.media.session.b.C(cursorN, th);
                throw th2;
            }
        }
    }

    public void g(p092y1.a aVar) {
        p096z1.b bVar = (p096z1.b) aVar;
        Cursor cursorN = bVar.N("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z3 = cursorN.moveToFirst() && cursorN.getInt(0) != 0;
            android.support.v4.media.session.b.C(cursorN, null);
            androidx.room.w wVar = (androidx.room.w) this.f509g;
            if (z3) {
                Cursor cursorQ = bVar.q(new A.A("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorQ.moveToFirst() ? cursorQ.getString(0) : null;
                    android.support.v4.media.session.b.C(cursorQ, null);
                    if (!"66c6fe135a212413b7c2aa3b0425baa8".equals(string) && !"dee0a91870660facf324479282601f57".equals(string)) {
                        throw new IllegalStateException(B.j.y("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 66c6fe135a212413b7c2aa3b0425baa8, found: ", string));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        android.support.v4.media.session.b.C(cursorQ, th);
                        throw th2;
                    }
                }
            } else {
                androidx.room.x xVarOnValidateSchema = wVar.onValidateSchema(aVar);
                if (!xVarOnValidateSchema.f7039a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + xVarOnValidateSchema.f7040b);
                }
                wVar.onPostMigrate(aVar);
                bVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '66c6fe135a212413b7c2aa3b0425baa8')");
            }
            wVar.onOpen(aVar);
            this.f508f = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                android.support.v4.media.session.b.C(cursorN, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:56:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:1: B:12:0x0029->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0060 A[SYNTHETIC] */
    public void h(p092y1.a aVar, int i4, int i5) {
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z3;
        Integer num;
        int i6;
        int iIntValue;
        int iIntValue2;
        androidx.room.i iVar = (androidx.room.i) this.f508f;
        androidx.room.w wVar = (androidx.room.w) this.f509g;
        if (iVar != null) {
            P1.n nVar = iVar.f7007b;
            nVar.getClass();
            if (i4 == i5) {
                iterable = p067r2.t.f10570d;
            } else {
                boolean z4 = i5 > i4;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i4;
                while (true) {
                    if (z4) {
                        if (iIntValue3 < i5) {
                            treeMap = (TreeMap) nVar.f2874a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z4) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (!z4) {
                                        E2.l.d("targetVersion", num);
                                        iIntValue2 = num.intValue();
                                        if (i5 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj = treeMap.get(num);
                                            E2.l.b(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z3 = true;
                                            break;
                                            break;
                                        }
                                    } else {
                                        i6 = iIntValue3 + 1;
                                        E2.l.d("targetVersion", num);
                                        iIntValue = num.intValue();
                                        if (i6 <= iIntValue && iIntValue <= i5) {
                                            Object obj2 = treeMap.get(num);
                                            E2.l.b(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z3 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z3) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i5) {
                        treeMap = (TreeMap) nVar.f2874a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z4) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z3 = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (!z4) {
                                    i6 = iIntValue3 + 1;
                                    E2.l.d("targetVersion", num);
                                    iIntValue = num.intValue();
                                    if (i6 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    E2.l.d("targetVersion", num);
                                    iIntValue2 = num.intValue();
                                    if (i5 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z3) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                wVar.onPreMigrate(aVar);
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((p082v1.a) it2.next()).migrate(aVar);
                }
                androidx.room.x xVarOnValidateSchema = wVar.onValidateSchema(aVar);
                if (!xVarOnValidateSchema.f7039a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + xVarOnValidateSchema.f7040b);
                }
                wVar.onPostMigrate(aVar);
                p096z1.b bVar = (p096z1.b) aVar;
                bVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '66c6fe135a212413b7c2aa3b0425baa8')");
                return;
            }
        }
        if (((androidx.room.i) this.f508f) != null) {
            wVar.dropAllTables(aVar);
            wVar.createAllTables(aVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i4 + " to " + i5 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public String toString() {
        switch (this.f506d) {
            case 3:
                return e();
            case 4:
                StringBuilder sb = new StringBuilder();
                if (((h3.t) this.f508f) == h3.t.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f507e);
                sb.append(' ');
                sb.append((String) this.f509g);
                String string = sb.toString();
                E2.l.d("StringBuilder().apply(builderAction).toString()", string);
                return string;
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0028l(h3.t tVar, int i4, String str) {
        this.f506d = 4;
        this.f508f = tVar;
        this.f507e = i4;
        this.f509g = str;
    }

    public C0028l(androidx.room.i iVar, androidx.room.w wVar) {
        this.f506d = 2;
        E2.l.e("configuration", iVar);
        int i4 = wVar.version;
        this.f506d = 2;
        this.f507e = i4;
        this.f508f = iVar;
        this.f509g = wVar;
    }

    public C0028l(K2.d dVar, p076u.g gVar) {
        this.f506d = 6;
        C0028l c0028l = gVar.f10978a;
        int i4 = dVar.f2462d;
        if (i4 >= 0) {
            int iMin = Math.min(dVar.f2463e, c0028l.f507e - 1);
            if (iMin < i4) {
                p041l.x xVar = p041l.E.f8720a;
                E2.l.c("null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>", xVar);
                this.f508f = xVar;
                this.f509g = new Object[0];
                this.f507e = 0;
                return;
            }
            int i5 = (iMin - i4) + 1;
            this.f509g = new Object[i5];
            this.f507e = i4;
            p041l.x xVar2 = new p041l.x(i5);
            p080v.O o4 = new p080v.O(i4, iMin, xVar2, this);
            c0028l.a(i4);
            c0028l.a(iMin);
            if (iMin >= i4) {
                L.d dVar2 = (L.d) c0028l.f508f;
                int iC = p013d1.S.c(i4, dVar2);
                int i6 = ((C0847h) dVar2.f2476d[iC]).f11606a;
                while (i6 <= iMin) {
                    C0847h c0847h = (C0847h) dVar2.f2476d[iC];
                    o4.invoke(c0847h);
                    i6 += c0847h.f11607b;
                    iC++;
                }
                this.f508f = xVar2;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i4 + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first");
    }

    public C0028l() {
        this.f506d = 5;
        this.f508f = new L.d(new C0847h[16]);
    }

    public C0028l(N0 n4) {
        this.f506d = 0;
        this.f508f = n4;
    }
}
