package U1;

import T2.F;
import T2.Q;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.PowerManager;
import android.view.Display;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager f3581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DisplayManager f3582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f3583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f3584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f3585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f3586g;

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: U1.h */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: U1.h */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: U1.h */
    /* JADX WARN: Multi-variable type inference failed */
    public l(Context context) {
        E2.l.e("context", context);
        this.f3580a = context;
        this.f3581b = (PowerManager) context.getSystemService(PowerManager.class);
        this.f3582c = (DisplayManager) context.getSystemService(DisplayManager.class);
        Q qB = F.b(a());
        this.f3583d = qB;
        this.f3584e = qB;
        k kVar = new k(this);
        this.f3585f = new j(this);
        this.f3586g = Build.VERSION.SDK_INT >= 29 ? new PowerManager.OnThermalStatusChangedListener() { // from class: U1.h
            @Override // android.os.PowerManager.OnThermalStatusChangedListener
            public final void onThermalStatusChanged(int i4) {
                l lVar = this.f3577a;
                a aVarA = lVar.a();
                Q q4 = lVar.f3583d;
                q4.getClass();
                q4.i(null, aVarA);
            }
        } : 0;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            context.registerReceiver(kVar, intentFilter);
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        try {
            DisplayManager displayManager = this.f3582c;
            if (displayManager != null) {
                displayManager.registerDisplayListener(this.f3585f, null);
            }
        } catch (Throwable th2) {
            p064q2.a.b(th2);
        }
        h hVar = this.f3586g;
        if (Build.VERSION.SDK_INT < 29 || hVar == null) {
            return;
        }
        try {
            PowerManager powerManager = this.f3581b;
            if (powerManager != null) {
                powerManager.addThermalStatusListener(hVar);
            }
        } catch (Throwable th3) {
            p064q2.a.b(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0109  */
    /* JADX WARN: Code duplicated, block: B:103:0x010e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0113  */
    /* JADX WARN: Code duplicated, block: B:110:0x0124  */
    /* JADX WARN: Code duplicated, block: B:118:0x0144  */
    /* JADX WARN: Code duplicated, block: B:124:0x0152  */
    /* JADX WARN: Code duplicated, block: B:128:0x0168 A[LOOP:1: B:126:0x0162->B:128:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x018d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x0205  */
    /* JADX WARN: Code duplicated, block: B:159:0x0217  */
    /* JADX WARN: Code duplicated, block: B:162:0x0221  */
    /* JADX WARN: Code duplicated, block: B:164:0x0234  */
    /* JADX WARN: Code duplicated, block: B:165:0x0236  */
    /* JADX WARN: Code duplicated, block: B:168:0x023b A[LOOP:6: B:160:0x021b->B:168:0x023b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0243 A[LOOP:5: B:154:0x01ff->B:172:0x0243, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x024a  */
    /* JADX WARN: Code duplicated, block: B:176:0x024f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0257  */
    /* JADX WARN: Code duplicated, block: B:179:0x025c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0263  */
    /* JADX WARN: Code duplicated, block: B:183:0x026c  */
    /* JADX WARN: Code duplicated, block: B:186:0x027b  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:198:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:204:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:56:0x0097, B:58:0x009d, B:61:0x00a4, B:63:0x00a8), top: B:202:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:56:0x0097, B:58:0x009d, B:61:0x00a4, B:63:0x00a8), top: B:202:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:56:0x0097, B:58:0x009d, B:61:0x00a4, B:63:0x00a8), top: B:202:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fe A[Catch: all -> 0x0103, TRY_LEAVE, TryCatch #1 {all -> 0x0103, blocks: (B:94:0x00f8, B:96:0x00fe), top: B:204:0x00f8 }] */
    public final a a() {
        boolean z3;
        Object objB;
        int iIntValue;
        Object objB2;
        Object obj;
        Object objB3;
        Display display;
        float refreshRate;
        Object objB4;
        Object objValueOf;
        Object objB5;
        Display.Mode mode;
        Object objB6;
        Display.Mode[] supportedModes;
        Iterable iterable;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        List listS;
        int i4;
        int i5;
        List listU;
        ListIterator listIterator;
        Object objPrevious;
        Integer num;
        ListIterator listIterator2;
        Integer num2;
        Integer num3;
        int iIntValue2;
        Object objPrevious2;
        int iIntValue3;
        Iterator it2;
        boolean z4;
        ArrayList arrayList4;
        List listE;
        int iIntValue4;
        boolean z5;
        boolean z6;
        int iIntValue5;
        boolean z7;
        boolean z8;
        DisplayManager displayManager;
        boolean z9;
        int currentThermalStatus;
        Object objB7;
        Context context = this.f3580a;
        boolean z10 = false;
        PowerManager powerManager = this.f3581b;
        if (powerManager != null) {
            try {
                if (powerManager.isPowerSaveMode()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objB = Boolean.valueOf(z3);
            } catch (Throwable th) {
                objB = p064q2.a.b(th);
            }
        } else {
            z3 = false;
            objB = Boolean.valueOf(z3);
        }
        Object obj2 = Boolean.FALSE;
        if (objB instanceof p064q2.k) {
            objB = obj2;
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (Build.VERSION.SDK_INT >= 29) {
            if (powerManager != null) {
                try {
                    currentThermalStatus = powerManager.getCurrentThermalStatus();
                } catch (Throwable th2) {
                    objB7 = p064q2.a.b(th2);
                }
            } else {
                currentThermalStatus = 0;
            }
            objB7 = Integer.valueOf(currentThermalStatus);
            if (objB7 instanceof p064q2.k) {
                objB7 = 0;
            }
            iIntValue = ((Number) objB7).intValue();
        } else {
            iIntValue = 0;
        }
        Object obj3 = null;
        try {
            try {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager == null || !activityManager.isLowRamDevice()) {
                    if ((activityManager != null ? activityManager.getMemoryClass() : 512) >= 192) {
                        z9 = false;
                    }
                    objB2 = Boolean.valueOf(z9);
                    obj = Boolean.FALSE;
                    if (objB2 instanceof p064q2.k) {
                        objB2 = obj;
                    }
                    boolean zBooleanValue2 = ((Boolean) objB2).booleanValue();
                    if (Build.VERSION.SDK_INT >= 30) {
                        objB3 = context.getDisplay();
                    } else {
                        displayManager = this.f3582c;
                        if (displayManager != null) {
                            objB3 = displayManager.getDisplay(0);
                        } else {
                            objB3 = null;
                        }
                    }
                    if (objB3 instanceof p064q2.k) {
                        objB3 = null;
                    }
                    display = (Display) objB3;
                    if (display != null) {
                        try {
                            refreshRate = display.getRefreshRate();
                        } catch (Throwable th3) {
                            objB4 = p064q2.a.b(th3);
                        }
                    } else {
                        refreshRate = 60.0f;
                    }
                    objB4 = Float.valueOf(refreshRate);
                    objValueOf = Float.valueOf(60.0f);
                    if (objB4 instanceof p064q2.k) {
                        objB4 = objValueOf;
                    }
                    float fFloatValue = ((Number) objB4).floatValue();
                    if (display != null) {
                        try {
                            objB5 = display.getMode();
                        } catch (Throwable th4) {
                            objB5 = p064q2.a.b(th4);
                        }
                    } else {
                        objB5 = null;
                    }
                    if (objB5 instanceof p064q2.k) {
                        objB5 = null;
                    }
                    mode = (Display.Mode) objB5;
                    if (display != null) {
                        try {
                            supportedModes = display.getSupportedModes();
                            if (supportedModes != null) {
                                objB6 = p067r2.k.K(supportedModes);
                            } else {
                                objB6 = null;
                            }
                        } catch (Throwable th5) {
                            objB6 = p064q2.a.b(th5);
                        }
                    } else {
                        objB6 = null;
                    }
                    if (objB6 instanceof p064q2.k) {
                        objB6 = null;
                    }
                    iterable = (List) objB6;
                    if (iterable == null) {
                        iterable = t.f10570d;
                    }
                    arrayList = new ArrayList();
                    for (Object obj4 : iterable) {
                        Display.Mode mode2 = (Display.Mode) obj4;
                        if (mode != null || (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight())) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            arrayList.add(obj4);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        iterable = arrayList;
                    }
                    arrayList2 = new ArrayList(p067r2.n.y(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Integer.valueOf(Math.round(((Display.Mode) it.next()).getRefreshRate())));
                    }
                    arrayList3 = new ArrayList();
                    for (Object obj5 : arrayList2) {
                        iIntValue5 = ((Number) obj5).intValue();
                        if (24 <= iIntValue5 || iIntValue5 >= 241) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z7) {
                            arrayList3.add(obj5);
                        }
                    }
                    listS = p067r2.l.S(p067r2.l.E(arrayList3));
                    i4 = 60;
                    i5 = 90;
                    listU = p067r2.m.u(60, 90, 120);
                    listIterator = listS.listIterator(listS.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        if (((Number) objPrevious).intValue() <= 120) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } while (!z6);
                    num = (Integer) objPrevious;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        listIterator2 = listU.listIterator(listU.size());
                        while (listIterator2.hasPrevious()) {
                            objPrevious2 = listIterator2.previous();
                            iIntValue3 = ((Number) objPrevious2).intValue();
                            if (!listS.isEmpty()) {
                                it2 = listS.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        z10 = false;
                                        break;
                                    }
                                    if (Math.abs(((Number) it2.next()).intValue() - iIntValue3) <= 2) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z10 = true;
                                        break;
                                    }
                                }
                            }
                            if (z10) {
                                obj3 = objPrevious2;
                                break;
                            }
                            z10 = false;
                        }
                        num2 = (Integer) obj3;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            num3 = (Integer) p067r2.l.O(listS);
                            if (num3 != null) {
                                iIntValue2 = num3.intValue();
                            } else {
                                iIntValue2 = 60;
                            }
                        }
                    }
                    if (listS.isEmpty()) {
                        listE = p016e1.f.l(60);
                    } else {
                        arrayList4 = new ArrayList();
                        for (Object obj6 : listS) {
                            iIntValue4 = ((Number) obj6).intValue();
                            if (!p067r2.m.u(48, Integer.valueOf(i4), Integer.valueOf(i5), 120, 144).contains(Integer.valueOf(iIntValue4)) || iIntValue4 <= 120) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                arrayList4.add(obj6);
                            }
                            i4 = 60;
                            i5 = 90;
                        }
                        listE = p067r2.l.E(arrayList4);
                    }
                    float f4 = iIntValue2;
                    if (listE.isEmpty()) {
                        listE = p016e1.f.l(60);
                    }
                    return new a(fFloatValue, f4, listE, iIntValue, zBooleanValue, zBooleanValue2);
                }
                z9 = true;
                objB2 = Boolean.valueOf(z9);
            } catch (Throwable th6) {
                objB2 = p064q2.a.b(th6);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                objB3 = context.getDisplay();
            } else {
                displayManager = this.f3582c;
                if (displayManager != null) {
                    objB3 = displayManager.getDisplay(0);
                } else {
                    objB3 = null;
                }
            }
        } catch (Throwable th7) {
            objB3 = p064q2.a.b(th7);
        }
        obj = Boolean.FALSE;
        if (objB2 instanceof p064q2.k) {
            objB2 = obj;
        }
        boolean zBooleanValue3 = ((Boolean) objB2).booleanValue();
        if (objB3 instanceof p064q2.k) {
            objB3 = null;
        }
        display = (Display) objB3;
        if (display != null) {
            refreshRate = display.getRefreshRate();
        } else {
            refreshRate = 60.0f;
        }
        objB4 = Float.valueOf(refreshRate);
        objValueOf = Float.valueOf(60.0f);
        if (objB4 instanceof p064q2.k) {
            objB4 = objValueOf;
        }
        float fFloatValue2 = ((Number) objB4).floatValue();
        if (display != null) {
            objB5 = display.getMode();
        } else {
            objB5 = null;
        }
        if (objB5 instanceof p064q2.k) {
            objB5 = null;
        }
        mode = (Display.Mode) objB5;
        if (display != null) {
            supportedModes = display.getSupportedModes();
            if (supportedModes != null) {
                objB6 = p067r2.k.K(supportedModes);
            } else {
                objB6 = null;
            }
        } else {
            objB6 = null;
        }
        if (objB6 instanceof p064q2.k) {
            objB6 = null;
        }
        iterable = (List) objB6;
        if (iterable == null) {
            iterable = t.f10570d;
        }
        arrayList = new ArrayList();
        while (r8.hasNext()) {
            Display.Mode mode3 = (Display.Mode) obj4;
            if (mode != null) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (z8) {
                arrayList.add(obj4);
            }
        }
        if (!arrayList.isEmpty()) {
            iterable = arrayList;
        }
        arrayList2 = new ArrayList(p067r2.n.y(iterable, 10));
        it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(Math.round(((Display.Mode) it.next()).getRefreshRate())));
        }
        arrayList3 = new ArrayList();
        while (r2.hasNext()) {
            iIntValue5 = ((Number) obj5).intValue();
            if (24 <= iIntValue5) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z7) {
                arrayList3.add(obj5);
            }
        }
        listS = p067r2.l.S(p067r2.l.E(arrayList3));
        i4 = 60;
        i5 = 90;
        listU = p067r2.m.u(60, 90, 120);
        listIterator = listS.listIterator(listS.size());
        do {
            if (listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((Number) objPrevious).intValue() <= 120) {
                z6 = true;
            } else {
                z6 = false;
            }
        } while (!z6);
        num = (Integer) objPrevious;
        if (num != null) {
            iIntValue2 = num.intValue();
        } else {
            listIterator2 = listU.listIterator(listU.size());
            while (listIterator2.hasPrevious()) {
                objPrevious2 = listIterator2.previous();
                iIntValue3 = ((Number) objPrevious2).intValue();
                if (!listS.isEmpty()) {
                    it2 = listS.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        if (Math.abs(((Number) it2.next()).intValue() - iIntValue3) <= 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z10 = true;
                            break;
                        }
                    }
                }
                if (z10) {
                    obj3 = objPrevious2;
                    break;
                }
                z10 = false;
            }
            num2 = (Integer) obj3;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                num3 = (Integer) p067r2.l.O(listS);
                if (num3 != null) {
                    iIntValue2 = num3.intValue();
                } else {
                    iIntValue2 = 60;
                }
            }
        }
        if (listS.isEmpty()) {
            listE = p016e1.f.l(60);
        } else {
            arrayList4 = new ArrayList();
            while (r0.hasNext()) {
                iIntValue4 = ((Number) obj6).intValue();
                if (p067r2.m.u(48, Integer.valueOf(i4), Integer.valueOf(i5), 120, 144).contains(Integer.valueOf(iIntValue4))) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (z5) {
                    arrayList4.add(obj6);
                }
                i4 = 60;
                i5 = 90;
            }
            listE = p067r2.l.E(arrayList4);
        }
        float f5 = iIntValue2;
        if (listE.isEmpty()) {
            listE = p016e1.f.l(60);
        }
        return new a(fFloatValue2, f5, listE, iIntValue, zBooleanValue, zBooleanValue3);
    }
}
