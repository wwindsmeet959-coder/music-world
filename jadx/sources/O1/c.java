package O1;

import D0.p;
import E2.l;
import E2.z;
import N2.v;
import android.graphics.Bitmap;
import androidx.media3.common.util.Log;
import h3.m;
import h3.o;
import h3.u;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f2722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f2724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Date f2726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f2728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2732k;

    public c(u uVar, b bVar) {
        int i4;
        this.f2722a = uVar;
        this.f2723b = bVar;
        this.f2732k = -1;
        if (bVar != null) {
            this.f2729h = bVar.f2718c;
            this.f2730i = bVar.f2719d;
            m mVar = bVar.f2721f;
            int size = mVar.size();
            for (int i5 = 0; i5 < size; i5++) {
                String strG = mVar.g(i5);
                Date date = null;
                if (v.m0(strG, "Date")) {
                    String strA = mVar.a("Date");
                    if (strA != null) {
                        I2.b bVar2 = m3.c.f9008a;
                        if (strA.length() != 0) {
                            ParsePosition parsePosition = new ParsePosition(0);
                            Date date2 = ((DateFormat) m3.c.f9008a.get()).parse(strA, parsePosition);
                            if (parsePosition.getIndex() == strA.length()) {
                                date = date2;
                            } else {
                                String[] strArr = m3.c.f9009b;
                                synchronized (strArr) {
                                    try {
                                        int length = strArr.length;
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= length) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr = m3.c.f9010c;
                                            DateFormat simpleDateFormat = dateFormatArr[i6];
                                            if (simpleDateFormat == null) {
                                                simpleDateFormat = new SimpleDateFormat(m3.c.f9009b[i6], Locale.US);
                                                simpleDateFormat.setTimeZone(i3.b.f8578e);
                                                dateFormatArr[i6] = simpleDateFormat;
                                            }
                                            parsePosition.setIndex(0);
                                            Date date3 = simpleDateFormat.parse(strA, parsePosition);
                                            if (parsePosition.getIndex() != 0) {
                                                date = date3;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                    this.f2724c = date;
                    this.f2725d = mVar.i(i5);
                } else if (v.m0(strG, "Expires")) {
                    String strA2 = mVar.a("Expires");
                    if (strA2 != null) {
                        I2.b bVar3 = m3.c.f9008a;
                        if (strA2.length() != 0) {
                            ParsePosition parsePosition2 = new ParsePosition(0);
                            Date date4 = ((DateFormat) m3.c.f9008a.get()).parse(strA2, parsePosition2);
                            if (parsePosition2.getIndex() == strA2.length()) {
                                date = date4;
                            } else {
                                String[] strArr2 = m3.c.f9009b;
                                synchronized (strArr2) {
                                    try {
                                        int length2 = strArr2.length;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= length2) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr2 = m3.c.f9010c;
                                            DateFormat simpleDateFormat2 = dateFormatArr2[i7];
                                            if (simpleDateFormat2 == null) {
                                                simpleDateFormat2 = new SimpleDateFormat(m3.c.f9009b[i7], Locale.US);
                                                simpleDateFormat2.setTimeZone(i3.b.f8578e);
                                                dateFormatArr2[i7] = simpleDateFormat2;
                                            }
                                            parsePosition2.setIndex(0);
                                            Date date5 = simpleDateFormat2.parse(strA2, parsePosition2);
                                            if (parsePosition2.getIndex() != 0) {
                                                date = date5;
                                                break;
                                            }
                                            i7++;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    }
                    this.f2728g = date;
                } else if (v.m0(strG, "Last-Modified")) {
                    String strA3 = mVar.a("Last-Modified");
                    if (strA3 != null) {
                        I2.b bVar4 = m3.c.f9008a;
                        if (strA3.length() != 0) {
                            ParsePosition parsePosition3 = new ParsePosition(0);
                            Date date6 = ((DateFormat) m3.c.f9008a.get()).parse(strA3, parsePosition3);
                            if (parsePosition3.getIndex() == strA3.length()) {
                                date = date6;
                            } else {
                                String[] strArr3 = m3.c.f9009b;
                                synchronized (strArr3) {
                                    try {
                                        int length3 = strArr3.length;
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= length3) {
                                                break;
                                            }
                                            DateFormat[] dateFormatArr3 = m3.c.f9010c;
                                            DateFormat simpleDateFormat3 = dateFormatArr3[i8];
                                            if (simpleDateFormat3 == null) {
                                                simpleDateFormat3 = new SimpleDateFormat(m3.c.f9009b[i8], Locale.US);
                                                simpleDateFormat3.setTimeZone(i3.b.f8578e);
                                                dateFormatArr3[i8] = simpleDateFormat3;
                                            }
                                            parsePosition3.setIndex(0);
                                            Date date7 = simpleDateFormat3.parse(strA3, parsePosition3);
                                            if (parsePosition3.getIndex() != 0) {
                                                date = date7;
                                                break;
                                            }
                                            i8++;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                        }
                    }
                    this.f2726e = date;
                    this.f2727f = mVar.i(i5);
                } else if (v.m0(strG, "ETag")) {
                    this.f2731j = mVar.i(i5);
                } else if (v.m0(strG, "Age")) {
                    String strI = mVar.i(i5);
                    Bitmap.Config config = S1.e.f3160a;
                    Long lU0 = v.u0(strI);
                    if (lU0 != null) {
                        long jLongValue = lU0.longValue();
                        i4 = jLongValue > 2147483647L ? Log.LOG_LEVEL_OFF : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i4 = -1;
                    }
                    this.f2732k = i4;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x015a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:87:0x0188  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, q2.f] */
    public final d a() {
        long j4;
        long jMin;
        String string;
        long time;
        int i4;
        int i5;
        long millis;
        long millis2;
        String str;
        String str2;
        int i6;
        u uVar = this.f2722a;
        b bVar = this.f2723b;
        if (bVar == null) {
            return new d(uVar, null);
        }
        o oVar = uVar.f8330a;
        if (oVar.f8270i && !bVar.f2720e) {
            return new d(uVar, null);
        }
        ?? r5 = bVar.f2716a;
        h3.c cVar = (h3.c) r5.getValue();
        if (uVar.a().f8186b || ((h3.c) r5.getValue()).f8186b || l.a(bVar.f2721f.a("Vary"), "*")) {
            return new d(uVar, null);
        }
        h3.c cVarA = uVar.a();
        if (!cVarA.f8185a) {
            m mVar = uVar.f8332c;
            if (mVar.a("If-Modified-Since") == null && mVar.a("If-None-Match") == null) {
                long time2 = this.f2730i;
                Date date = this.f2724c;
                long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                int i7 = this.f2732k;
                if (i7 != -1) {
                    jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i7));
                }
                long time3 = this.f2729h;
                long jLongValue = jMax + (time2 - time3) + (((Number) S1.m.f3182a.a()).longValue() - time2);
                int i8 = ((h3.c) r5.getValue()).f8187c;
                Date date2 = this.f2726e;
                if (i8 == -1) {
                    Date date3 = this.f2728g;
                    if (date3 != null) {
                        if (date != null) {
                            time2 = date.getTime();
                        }
                        time = date3.getTime() - time2;
                        if (time <= 0) {
                            time = 0;
                        }
                    } else if (date2 == null) {
                        j4 = 0;
                        jMin = j4;
                    } else {
                        ArrayList arrayList = oVar.f8267f;
                        if (arrayList == null) {
                            string = null;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            h3.b.g(arrayList, sb);
                            string = sb.toString();
                        }
                        if (string == null) {
                            if (date != null) {
                                time3 = date.getTime();
                            }
                            long time4 = time3 - date2.getTime();
                            j4 = 0;
                            if (time4 > 0) {
                                jMin = time4 / ((long) 10);
                            }
                        } else {
                            j4 = 0;
                        }
                        jMin = j4;
                    }
                    i4 = cVarA.f8187c;
                    if (i4 != -1) {
                        jMin = Math.min(jMin, TimeUnit.SECONDS.toMillis(i4));
                    }
                    i5 = cVarA.f8193i;
                    if (i5 != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i5);
                    } else {
                        millis = 0;
                    }
                    if (!cVar.f8191g || (i6 = cVarA.f8192h) == -1) {
                        millis2 = 0;
                    } else {
                        millis2 = TimeUnit.SECONDS.toMillis(i6);
                    }
                    if (cVar.f8185a && jLongValue + millis < jMin + millis2) {
                        return new d(null, bVar);
                    }
                    str = this.f2731j;
                    if (str != null) {
                        str2 = "If-None-Match";
                    } else {
                        if (date2 != null) {
                            str = this.f2727f;
                            l.b(str);
                        } else {
                            if (date != null) {
                                return new d(uVar, null);
                            }
                            str = this.f2725d;
                            l.b(str);
                        }
                        str2 = "If-Modified-Since";
                    }
                    p pVarB = uVar.b();
                    z zVar = (z) pVarB.f690g;
                    zVar.getClass();
                    p016e1.f.g(str2);
                    p016e1.f.h(str, str2);
                    zVar.a(str2, str);
                    return new d(pVarB.h(), bVar);
                }
                time = TimeUnit.SECONDS.toMillis(i8);
                jMin = time;
                i4 = cVarA.f8187c;
                if (i4 != -1) {
                    jMin = Math.min(jMin, TimeUnit.SECONDS.toMillis(i4));
                }
                i5 = cVarA.f8193i;
                if (i5 != -1) {
                    millis = TimeUnit.SECONDS.toMillis(i5);
                } else {
                    millis = 0;
                }
                if (cVar.f8191g) {
                    millis2 = 0;
                } else {
                    millis2 = 0;
                }
                if (cVar.f8185a) {
                }
                str = this.f2731j;
                if (str != null) {
                    str2 = "If-None-Match";
                } else {
                    if (date2 != null) {
                        str = this.f2727f;
                        l.b(str);
                    } else {
                        if (date != null) {
                            return new d(uVar, null);
                        }
                        str = this.f2725d;
                        l.b(str);
                    }
                    str2 = "If-Modified-Since";
                }
                p pVarB2 = uVar.b();
                z zVar2 = (z) pVarB2.f690g;
                zVar2.getClass();
                p016e1.f.g(str2);
                p016e1.f.h(str, str2);
                zVar2.a(str2, str);
                return new d(pVarB2.h(), bVar);
            }
        }
        return new d(uVar, null);
    }
}
