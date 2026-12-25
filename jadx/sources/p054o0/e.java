package p054o0;

import A.A;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p000a.a;
import p005b0.c;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f9455b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f9456c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9457d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9458e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9459f = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x01af  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x013e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:85:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x016e  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    public final A a(MotionEvent motionEvent, C0897t c0897t) {
        int i4;
        int i5;
        long jValueAt;
        long j4;
        long jS;
        long jA;
        long jF;
        int toolType;
        int i6;
        int historySize;
        int i7;
        char c4;
        long jP;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f9455b;
        SparseBooleanArray sparseBooleanArray = this.f9456c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f9458e || source != this.f9459f) {
                this.f9458e = toolType2;
                this.f9459f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j5 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j6 = this.f9454a;
                this.f9454a = j6 + 1;
                sparseLongArray.put(pointerId, j6);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j7 = this.f9454a;
                this.f9454a = j7 + 1;
                sparseLongArray.put(pointerId2, j7);
            }
        }
        boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z4 = actionMasked == 8;
        if (z3) {
            i4 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i4 = 1;
        }
        int actionIndex2 = actionMasked != i4 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f9457d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i8 = 0;
        while (i8 < pointerCount) {
            boolean z5 = (z3 || i8 == actionIndex2 || (z4 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i8);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j8 = this.f9454a;
                this.f9454a = j8 + j5;
                sparseLongArray.put(pointerId3, j8);
                jValueAt = j8;
            }
            float pressure = motionEvent.getPressure(i8);
            long jP2 = a.P(motionEvent.getX(i8), motionEvent.getY(i8));
            long jA2 = c.a(3, jP2, 0.0f);
            if (i8 == 0) {
                jA = a.P(motionEvent.getRawX(), motionEvent.getRawY());
                jF = c0897t.F(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = f.f9460a.a(motionEvent, i8);
                    jF = c0897t.F(jA);
                } else {
                    j4 = jP2;
                    jS = c0897t.s(jP2);
                }
                toolType = motionEvent.getToolType(i8);
                if (toolType == 0) {
                    if (toolType != 1) {
                        i6 = 1;
                    } else if (toolType != 2) {
                        i6 = 3;
                    } else if (toolType != 3) {
                        i6 = 2;
                    } else if (toolType != 4) {
                        i6 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    for (i7 = 0; i7 < historySize; i7++) {
                        historicalX = motionEvent.getHistoricalX(i8, i7);
                        float historicalY = motionEvent.getHistoricalY(i8, i7);
                        if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            long jP3 = a.P(historicalX, historicalY);
                            arrayList2.add(new d(motionEvent.getHistoricalEventTime(i7), jP3, jP3));
                        }
                    }
                    if (motionEvent.getActionMasked() == 8) {
                        c4 = '\t';
                        jP = a.P(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                    } else {
                        c4 = '\t';
                        jP = 0;
                    }
                    arrayList.add(new u(jValueAt, motionEvent.getEventTime(), jS, j4, z5, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i8), false), arrayList2, jP, jA2));
                    i8++;
                    z4 = z4;
                    z3 = z3;
                    j5 = 1;
                }
                i6 = 0;
                ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i7 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i8, i7);
                    float historicalY2 = motionEvent.getHistoricalY(i8, i7);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c4 = '\t';
                    jP = a.P(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c4 = '\t';
                    jP = 0;
                }
                arrayList.add(new u(jValueAt, motionEvent.getEventTime(), jS, j4, z5, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i8), false), arrayList3, jP, jA2));
                i8++;
                z4 = z4;
                z3 = z3;
                j5 = 1;
            }
            jS = jA;
            j4 = jF;
            toolType = motionEvent.getToolType(i8);
            if (toolType == 0) {
                if (toolType != 1) {
                    i6 = 1;
                } else if (toolType != 2) {
                    i6 = 3;
                } else if (toolType != 3) {
                    i6 = 2;
                } else if (toolType != 4) {
                    i6 = 4;
                }
                ArrayList arrayList4 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i7 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i8, i7);
                    float historicalY3 = motionEvent.getHistoricalY(i8, i7);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c4 = '\t';
                    jP = a.P(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c4 = '\t';
                    jP = 0;
                }
                arrayList.add(new u(jValueAt, motionEvent.getEventTime(), jS, j4, z5, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i8), false), arrayList4, jP, jA2));
                i8++;
                z4 = z4;
                z3 = z3;
                j5 = 1;
            }
            i6 = 0;
            ArrayList arrayList5 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i7 < historySize) {
                historicalX = motionEvent.getHistoricalX(i8, i7);
                float historicalY4 = motionEvent.getHistoricalY(i8, i7);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c4 = '\t';
                jP = a.P(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c4 = '\t';
                jP = 0;
            }
            arrayList.add(new u(jValueAt, motionEvent.getEventTime(), jS, j4, z5, pressure, i6, sparseBooleanArray.get(motionEvent.getPointerId(i8), false), arrayList5, jP, jA2));
            i8++;
            z4 = z4;
            z3 = z3;
            j5 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i5 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i5 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i9 = i5;
                while (true) {
                    if (i9 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i9) == iKeyAt) {
                        break;
                    }
                    i9++;
                }
            }
        }
        motionEvent.getEventTime();
        return new A(arrayList, motionEvent, 19);
    }
}
