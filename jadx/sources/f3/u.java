package f3;

/* JADX INFO: loaded from: classes.dex */
public final class u extends t {
    @Override // f3.t
    public final boolean b() {
        char cCharAt;
        int iU = u();
        String str = this.f7956e;
        return (iU >= str.length() || iU == -1 || (cCharAt = str.charAt(iU)) == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
    }

    @Override // f3.t
    public final byte e() {
        int iU = u();
        String str = this.f7956e;
        if (iU >= str.length() || iU == -1) {
            return (byte) 10;
        }
        this.f7952a = iU + 1;
        return l.e(str.charAt(iU));
    }

    @Override // f3.t
    public final void g(char c4) {
        int iU = u();
        String str = this.f7956e;
        if (iU >= str.length() || iU == -1) {
            this.f7952a = -1;
            x(c4);
            throw null;
        }
        char cCharAt = str.charAt(iU);
        this.f7952a = iU + 1;
        if (cCharAt == c4) {
            return;
        }
        x(c4);
        throw null;
    }

    @Override // f3.t
    public final byte r() {
        int iU = u();
        String str = this.f7956e;
        if (iU >= str.length() || iU == -1) {
            return (byte) 10;
        }
        this.f7952a = iU;
        return l.e(str.charAt(iU));
    }

    @Override // f3.t
    public final int u() {
        int i4;
        int iD0 = this.f7952a;
        if (iD0 == -1) {
            return iD0;
        }
        while (true) {
            String str = this.f7956e;
            if (iD0 >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(iD0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i4 = iD0 + 1) >= str.length()) {
                    break;
                }
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '*') {
                    int iE0 = N2.o.E0(str, "*/", iD0 + 2, false, 4);
                    if (iE0 == -1) {
                        this.f7952a = str.length();
                        t.n(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    iD0 = iE0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iD0 = N2.o.D0(str, '\n', iD0 + 2, false, 4);
                    if (iD0 == -1) {
                        iD0 = str.length();
                    }
                }
            }
            iD0++;
        }
        this.f7952a = iD0;
        return iD0;
    }
}
