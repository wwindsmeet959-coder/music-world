package p085w1;

import E2.l;
import android.database.Cursor;
import android.support.v4.media.session.b;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p013d1.S;
import p067r2.u;
import p071s2.g;
import p092y1.a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractSet f12224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractSet f12225d;

    public e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        l.e("foreignKeys", abstractSet);
        this.f12222a = str;
        this.f12223b = map;
        this.f12224c = abstractSet;
        this.f12225d = abstractSet2;
    }

    public static final e a(a aVar, String str) {
        Map mapB;
        g gVarE;
        g gVar;
        l.e("database", aVar);
        Cursor cursorN = aVar.N("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorN.getColumnCount() <= 0) {
                mapB = u.f10571d;
                b.C(cursorN, null);
            } else {
                int columnIndex = cursorN.getColumnIndex("name");
                int columnIndex2 = cursorN.getColumnIndex("type");
                int columnIndex3 = cursorN.getColumnIndex("notnull");
                int columnIndex4 = cursorN.getColumnIndex("pk");
                int columnIndex5 = cursorN.getColumnIndex("dflt_value");
                p071s2.e eVar = new p071s2.e();
                while (cursorN.moveToNext()) {
                    String string = cursorN.getString(columnIndex);
                    String string2 = cursorN.getString(columnIndex2);
                    boolean z3 = cursorN.getInt(columnIndex3) != 0;
                    int i4 = cursorN.getInt(columnIndex4);
                    String string3 = cursorN.getString(columnIndex5);
                    l.d("name", string);
                    l.d("type", string2);
                    eVar.put(string, new a(i4, string, string2, string3, z3, 2));
                }
                mapB = eVar.b();
                b.C(cursorN, null);
            }
            Cursor cursorN2 = aVar.N("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorN2.getColumnIndex(TtmlNode.ATTR_ID);
                int columnIndex7 = cursorN2.getColumnIndex("seq");
                int columnIndex8 = cursorN2.getColumnIndex("table");
                int columnIndex9 = cursorN2.getColumnIndex("on_delete");
                int columnIndex10 = cursorN2.getColumnIndex("on_update");
                List listO = S.o(cursorN2);
                cursorN2.moveToPosition(-1);
                g gVar2 = new g();
                while (cursorN2.moveToNext()) {
                    if (cursorN2.getInt(columnIndex7) == 0) {
                        int i5 = cursorN2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i6 = columnIndex6;
                        ArrayList<c> arrayList3 = new ArrayList();
                        for (Object obj : listO) {
                            int i7 = columnIndex7;
                            List list = listO;
                            if (((c) obj).f12214d == i5) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i7;
                            listO = list;
                        }
                        int i8 = columnIndex7;
                        List list2 = listO;
                        for (c cVar : arrayList3) {
                            arrayList.add(cVar.f12216f);
                            arrayList2.add(cVar.f12217g);
                        }
                        String string4 = cursorN2.getString(columnIndex8);
                        l.d("cursor.getString(tableColumnIndex)", string4);
                        String string5 = cursorN2.getString(columnIndex9);
                        l.d("cursor.getString(onDeleteColumnIndex)", string5);
                        String string6 = cursorN2.getString(columnIndex10);
                        l.d("cursor.getString(onUpdateColumnIndex)", string6);
                        gVar2.add(new b(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i6;
                        columnIndex7 = i8;
                        listO = list2;
                        columnIndex8 = columnIndex8;
                    }
                }
                g gVarE2 = p018f.b.e(gVar2);
                b.C(cursorN2, null);
                Cursor cursorN3 = aVar.N("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorN3.getColumnIndex("name");
                    int columnIndex12 = cursorN3.getColumnIndex(TtmlNode.ATTR_TTS_ORIGIN);
                    int columnIndex13 = cursorN3.getColumnIndex("unique");
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        gVarE = null;
                        b.C(cursorN3, null);
                    } else {
                        g gVar3 = new g();
                        while (cursorN3.moveToNext()) {
                            if ("c".equals(cursorN3.getString(columnIndex12))) {
                                String string7 = cursorN3.getString(columnIndex11);
                                boolean z4 = cursorN3.getInt(columnIndex13) == 1;
                                l.d("name", string7);
                                d dVarP = S.p(aVar, string7, z4);
                                if (dVarP == null) {
                                    b.C(cursorN3, null);
                                    gVar = null;
                                    return new e(str, mapB, gVarE2, gVar);
                                }
                                gVar3.add(dVarP);
                            }
                        }
                        gVarE = p018f.b.e(gVar3);
                        b.C(cursorN3, null);
                    }
                    gVar = gVarE;
                    return new e(str, mapB, gVarE2, gVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b.C(cursorN3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    b.C(cursorN2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                b.C(cursorN, th5);
                throw th6;
            }
        }
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f12222a.equals(eVar.f12222a) || !this.f12223b.equals(eVar.f12223b) || !l.a(this.f12224c, eVar.f12224c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f12225d;
        if (abstractSet2 == null || (abstractSet = eVar.f12225d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.f12224c.hashCode() + ((this.f12223b.hashCode() + (this.f12222a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f12222a + "', columns=" + this.f12223b + ", foreignKeys=" + this.f12224c + ", indices=" + this.f12225d + '}';
    }
}
