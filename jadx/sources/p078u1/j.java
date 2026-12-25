package p078u1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11420d;

    public j(long j4, int i4, int i5, long j5) {
        this.f11417a = i4;
        this.f11418b = i5;
        this.f11419c = j4;
        this.f11420d = j5;
    }

    public static j a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            j jVar = new j(dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
            dataInputStream.close();
            return jVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f11417a);
            dataOutputStream.writeInt(this.f11418b);
            dataOutputStream.writeLong(this.f11419c);
            dataOutputStream.writeLong(this.f11420d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f11418b == jVar.f11418b && this.f11419c == jVar.f11419c && this.f11417a == jVar.f11417a && this.f11420d == jVar.f11420d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f11418b), Long.valueOf(this.f11419c), Integer.valueOf(this.f11417a), Long.valueOf(this.f11420d));
    }
}
