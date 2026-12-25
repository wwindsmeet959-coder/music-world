package p090y;

import android.view.KeyEvent;
import p013d1.AbstractC0551d;
import p046m0.b;
import p046m0.d;

/* JADX INFO: loaded from: classes.dex */
public final class U implements T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12365d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [y.X.<clinit>():void] */
    public /* synthetic */ U(int i4) {
        this.f12365d = i4;
    }

    @Override // p090y.T
    public final int i(KeyEvent keyEvent) {
        int i4 = 0;
        switch (this.f12365d) {
            case 0:
                int i5 = V.f12366k;
                if (!keyEvent.isCtrlPressed() || !keyEvent.isShiftPressed()) {
                    if (keyEvent.isCtrlPressed()) {
                        long jP = d.P(keyEvent);
                        if (!(b.a(jP, AbstractC0930j0.f12484b) ? true : b.a(jP, AbstractC0930j0.f12499q))) {
                            if (!b.a(jP, AbstractC0930j0.f12486d)) {
                                if (!b.a(jP, AbstractC0930j0.f12488f)) {
                                    if (b.a(jP, AbstractC0930j0.f12483a)) {
                                        return 26;
                                    }
                                    if (!b.a(jP, AbstractC0930j0.f12487e)) {
                                        return b.a(jP, AbstractC0930j0.f12489g) ? 46 : 0;
                                    }
                                }
                                return 19;
                            }
                            return 18;
                        }
                        return 17;
                    }
                    if (keyEvent.isCtrlPressed()) {
                        return 0;
                    }
                    if (keyEvent.isShiftPressed()) {
                        long jA = AbstractC0551d.a(keyEvent.getKeyCode());
                        if (b.a(jA, AbstractC0930j0.f12491i)) {
                            return 27;
                        }
                        if (b.a(jA, AbstractC0930j0.f12492j)) {
                            return 28;
                        }
                        if (b.a(jA, AbstractC0930j0.f12493k)) {
                            return 29;
                        }
                        if (b.a(jA, AbstractC0930j0.f12494l)) {
                            return 30;
                        }
                        if (b.a(jA, AbstractC0930j0.f12495m)) {
                            return 31;
                        }
                        if (b.a(jA, AbstractC0930j0.f12496n)) {
                            return 32;
                        }
                        if (b.a(jA, AbstractC0930j0.f12497o)) {
                            return 39;
                        }
                        if (b.a(jA, AbstractC0930j0.f12498p)) {
                            return 40;
                        }
                        if (!b.a(jA, AbstractC0930j0.f12499q)) {
                            return 0;
                        }
                    } else {
                        long jA2 = AbstractC0551d.a(keyEvent.getKeyCode());
                        if (b.a(jA2, AbstractC0930j0.f12491i)) {
                            return 1;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12492j)) {
                            return 2;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12493k)) {
                            return 11;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12494l)) {
                            return 12;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12495m)) {
                            return 13;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12496n)) {
                            return 14;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12497o)) {
                            return 7;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12498p)) {
                            return 8;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12500r)) {
                            return 44;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12501s)) {
                            return 20;
                        }
                        if (b.a(jA2, AbstractC0930j0.f12502t)) {
                            return 21;
                        }
                        if (!b.a(jA2, AbstractC0930j0.f12503u)) {
                            if (!b.a(jA2, AbstractC0930j0.f12504v)) {
                                if (!b.a(jA2, AbstractC0930j0.f12505w)) {
                                    return b.a(jA2, AbstractC0930j0.f12506x) ? 45 : 0;
                                }
                                return 17;
                            }
                            return 19;
                        }
                    }
                    return 18;
                }
                if (!b.a(AbstractC0551d.a(keyEvent.getKeyCode()), AbstractC0930j0.f12489g)) {
                    return 0;
                }
                return 47;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long jA3 = AbstractC0551d.a(keyEvent.getKeyCode());
                    if (b.a(jA3, AbstractC0930j0.f12491i)) {
                        i4 = 41;
                    } else if (b.a(jA3, AbstractC0930j0.f12492j)) {
                        i4 = 42;
                    } else if (b.a(jA3, AbstractC0930j0.f12493k)) {
                        i4 = 33;
                    } else if (b.a(jA3, AbstractC0930j0.f12494l)) {
                        i4 = 34;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jA4 = AbstractC0551d.a(keyEvent.getKeyCode());
                    if (b.a(jA4, AbstractC0930j0.f12491i)) {
                        i4 = 9;
                    } else if (b.a(jA4, AbstractC0930j0.f12492j)) {
                        i4 = 10;
                    } else if (b.a(jA4, AbstractC0930j0.f12493k)) {
                        i4 = 15;
                    } else if (b.a(jA4, AbstractC0930j0.f12494l)) {
                        i4 = 16;
                    }
                }
                return i4 == 0 ? W.f12367a.i(keyEvent) : i4;
        }
    }
}
