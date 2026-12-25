package com.ar.music.app.data;

import E2.g;
import E2.l;
import c3.b;
import d3.W;
import f3.r;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class ExportProfile {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final String plan;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ExportProfile$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ExportProfile.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public ExportProfile() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (g) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ ExportProfile copy$default(ExportProfile exportProfile, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = exportProfile.name;
        }
        if ((i4 & 2) != 0) {
            str2 = exportProfile.plan;
        }
        return exportProfile.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(ExportProfile exportProfile, b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || !l.a(exportProfile.name, "Alex Mercer")) {
            ((r) bVar).y(serialDescriptor, 0, exportProfile.name);
        }
        if (!bVar.o(serialDescriptor) && l.a(exportProfile.plan, "Glass Member")) {
            return;
        }
        ((r) bVar).y(serialDescriptor, 1, exportProfile.plan);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.plan;
    }

    public final ExportProfile copy(String str, String str2) {
        l.e("name", str);
        l.e("plan", str2);
        return new ExportProfile(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExportProfile)) {
            return false;
        }
        ExportProfile exportProfile = (ExportProfile) obj;
        return l.a(this.name, exportProfile.name) && l.a(this.plan, exportProfile.plan);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlan() {
        return this.plan;
    }

    public int hashCode() {
        return this.plan.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "ExportProfile(name=" + this.name + ", plan=" + this.plan + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ExportProfile(int i4, String str, String str2, W w3) {
        this.name = (i4 & 1) == 0 ? "Alex Mercer" : str;
        if ((i4 & 2) == 0) {
            this.plan = "Glass Member";
        } else {
            this.plan = str2;
        }
    }

    public ExportProfile(String str, String str2) {
        l.e("name", str);
        l.e("plan", str2);
        this.name = str;
        this.plan = str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r3v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? ("Alex Mercer") : (r1v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0006: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("Glass Member") : (r2v0 java.lang.String))
     A[MD:(java.lang.String, java.lang.String):void (m)] (LINE:8) call: com.ar.music.app.data.ExportProfile.<init>(java.lang.String, java.lang.String):void type: THIS */
    public /* synthetic */ ExportProfile(String str, String str2, int i4, g gVar) {
        this((i4 & 1) != 0 ? "Alex Mercer" : str, (i4 & 2) != 0 ? "Glass Member" : str2);
    }
}
