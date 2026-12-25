package l3;

import h3.o;
import h3.y;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import o3.B;
import o3.C0668a;
import p067r2.r;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h3.a f8868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f8869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N1.h f8870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f8871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y f8875i;

    public d(k kVar, h3.a aVar, h hVar) {
        E2.l.e("connectionPool", kVar);
        E2.l.e("call", hVar);
        this.f8867a = kVar;
        this.f8868b = aVar;
        this.f8869c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0281  */
    /* JADX WARN: Code duplicated, block: B:122:0x029d  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x0302  */
    /* JADX WARN: Code duplicated, block: B:137:0x031d  */
    /* JADX WARN: Code duplicated, block: B:176:0x031e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object, java.util.List] */
    public final j a(int i4, int i5, int i6, boolean z3, boolean z4) throws IOException {
        y yVar;
        N1.h hVar;
        m mVar;
        ArrayList arrayList;
        N1.h hVar2;
        boolean z5;
        h3.a aVar;
        Proxy proxy;
        String hostAddress;
        int port;
        List listL;
        boolean zContains;
        k3.d dVar;
        Socket socketJ;
        while (!this.f8869c.f8893p) {
            j jVar = this.f8869c.f8888k;
            if (jVar != null) {
                synchronized (jVar) {
                    try {
                        socketJ = (jVar.f8905j || !b(jVar.f8897b.f8367a.f8177h)) ? this.f8869c.j() : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f8869c.f8888k == null) {
                    if (socketJ != null) {
                        i3.b.e(socketJ);
                    }
                    E2.l.e("call", this.f8869c);
                    this.f8872f = 0;
                    this.f8873g = 0;
                    this.f8874h = 0;
                    if (this.f8867a.a(this.f8868b, this.f8869c, null, false)) {
                        jVar = this.f8869c.f8888k;
                        E2.l.b(jVar);
                        E2.l.e("call", this.f8869c);
                    } else {
                        yVar = this.f8875i;
                        try {
                            if (yVar != null) {
                                this.f8875i = null;
                            } else {
                                hVar = this.f8870d;
                                if (hVar == null && hVar.i()) {
                                    N1.h hVar3 = this.f8870d;
                                    E2.l.b(hVar3);
                                    if (!hVar3.i()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i7 = hVar3.f2611e;
                                    hVar3.f2611e = i7 + 1;
                                    yVar = (y) ((ArrayList) hVar3.f2612f).get(i7);
                                } else {
                                    mVar = this.f8871e;
                                    if (mVar == null) {
                                        h3.a aVar2 = this.f8868b;
                                        h hVar4 = this.f8869c;
                                        mVar = new m(aVar2, hVar4.f8881d.f8298C, hVar4);
                                        this.f8871e = mVar;
                                    }
                                    if (mVar.i()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (mVar.f8919a < ((List) mVar.f8923e).size()) {
                                        if (mVar.f8919a < ((List) mVar.f8923e).size()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        aVar = (h3.a) mVar.f8920b;
                                        if (z5) {
                                            throw new SocketException("No route to " + aVar.f8177h.f8265d + "; exhausted proxy configurations: " + ((List) mVar.f8923e));
                                        }
                                        List list = (List) mVar.f8923e;
                                        int i8 = mVar.f8919a;
                                        mVar.f8919a = i8 + 1;
                                        proxy = (Proxy) list.get(i8);
                                        ArrayList arrayList2 = new ArrayList();
                                        mVar.f8924f = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            o oVar = aVar.f8177h;
                                            hostAddress = oVar.f8265d;
                                            port = oVar.f8266e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            E2.l.d("proxyAddress", socketAddressAddress);
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            E2.l.e("<this>", inetSocketAddress);
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                E2.l.d("hostName", hostAddress);
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                E2.l.d("address.hostAddress", hostAddress);
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = i3.b.f8574a;
                                            E2.l.e("<this>", hostAddress);
                                            if (i3.b.f8579f.d(hostAddress)) {
                                                listL = p016e1.f.l(InetAddress.getByName(hostAddress));
                                            } else {
                                                E2.l.e("call", (h) mVar.f8922d);
                                                aVar.f8170a.getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                    E2.l.d("getAllByName(hostname)", allByName);
                                                    List listK = p067r2.k.K(allByName);
                                                    if (listK.isEmpty()) {
                                                        throw new UnknownHostException(aVar.f8170a + " returned no addresses for " + hostAddress);
                                                    }
                                                    listL = listK;
                                                } catch (NullPointerException e4) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                    unknownHostException.initCause(e4);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listL.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = mVar.f8924f.iterator();
                                        while (it2.hasNext()) {
                                            y yVar2 = new y((h3.a) mVar.f8920b, proxy, (InetSocketAddress) it2.next());
                                            k3.d dVar2 = (k3.d) mVar.f8921c;
                                            synchronized (dVar2) {
                                                zContains = ((LinkedHashSet) dVar2.f8683e).contains(yVar2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) mVar.f8925g).add(yVar2);
                                            } else {
                                                arrayList.add(yVar2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        r.B((ArrayList) mVar.f8925g, arrayList);
                                        ((ArrayList) mVar.f8925g).clear();
                                    }
                                    hVar2 = new N1.h(5, arrayList);
                                    this.f8870d = hVar2;
                                    if (!this.f8869c.f8893p) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, false)) {
                                        jVar = this.f8869c.f8888k;
                                        E2.l.b(jVar);
                                        E2.l.e("call", this.f8869c);
                                    } else {
                                        if (hVar2.i()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i9 = hVar2.f2611e;
                                        hVar2.f2611e = i9 + 1;
                                        yVar = (y) arrayList.get(i9);
                                        jVar = new j(this.f8867a, yVar);
                                        this.f8869c.f8895r = jVar;
                                        jVar.c(i4, i5, i6, z3, this.f8869c);
                                        this.f8869c.f8895r = null;
                                        dVar = this.f8869c.f8881d.f8298C;
                                        synchronized (dVar) {
                                            ((LinkedHashSet) dVar.f8683e).remove(yVar);
                                        }
                                        if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, true)) {
                                            j jVar2 = this.f8869c.f8888k;
                                            E2.l.b(jVar2);
                                            this.f8875i = yVar;
                                            Socket socket = jVar.f8899d;
                                            E2.l.b(socket);
                                            i3.b.e(socket);
                                            E2.l.e("call", this.f8869c);
                                            jVar = jVar2;
                                        } else {
                                            synchronized (jVar) {
                                                k kVar = this.f8867a;
                                                kVar.getClass();
                                                byte[] bArr2 = i3.b.f8574a;
                                                kVar.f8916d.add(jVar);
                                                kVar.f8914b.c(kVar.f8915c, 0L);
                                                this.f8869c.b(jVar);
                                            }
                                            E2.l.e("call", this.f8869c);
                                        }
                                    }
                                }
                            }
                            jVar.c(i4, i5, i6, z3, this.f8869c);
                            this.f8869c.f8895r = null;
                            dVar = this.f8869c.f8881d.f8298C;
                            synchronized (dVar) {
                                ((LinkedHashSet) dVar.f8683e).remove(yVar);
                                if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, true)) {
                                    j jVar3 = this.f8869c.f8888k;
                                    E2.l.b(jVar3);
                                    this.f8875i = yVar;
                                    Socket socket2 = jVar.f8899d;
                                    E2.l.b(socket2);
                                    i3.b.e(socket2);
                                    E2.l.e("call", this.f8869c);
                                    jVar = jVar3;
                                } else {
                                    synchronized (jVar) {
                                        k kVar2 = this.f8867a;
                                        kVar2.getClass();
                                        byte[] bArr3 = i3.b.f8574a;
                                        kVar2.f8916d.add(jVar);
                                        kVar2.f8914b.c(kVar2.f8915c, 0L);
                                        this.f8869c.b(jVar);
                                        E2.l.e("call", this.f8869c);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.f8869c.f8895r = null;
                            throw th2;
                        }
                        arrayList = null;
                        jVar = new j(this.f8867a, yVar);
                        this.f8869c.f8895r = jVar;
                    }
                } else if (socketJ != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f8872f = 0;
                this.f8873g = 0;
                this.f8874h = 0;
                if (this.f8867a.a(this.f8868b, this.f8869c, null, false)) {
                    jVar = this.f8869c.f8888k;
                    E2.l.b(jVar);
                    E2.l.e("call", this.f8869c);
                } else {
                    yVar = this.f8875i;
                    if (yVar != null) {
                        this.f8875i = null;
                    } else {
                        hVar = this.f8870d;
                        if (hVar == null) {
                        }
                        mVar = this.f8871e;
                        if (mVar == null) {
                            h3.a aVar3 = this.f8868b;
                            h hVar5 = this.f8869c;
                            mVar = new m(aVar3, hVar5.f8881d.f8298C, hVar5);
                            this.f8871e = mVar;
                        }
                        if (mVar.i()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (mVar.f8919a < ((List) mVar.f8923e).size()) {
                            if (mVar.f8919a < ((List) mVar.f8923e).size()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            aVar = (h3.a) mVar.f8920b;
                            if (z5) {
                                throw new SocketException("No route to " + aVar.f8177h.f8265d + "; exhausted proxy configurations: " + ((List) mVar.f8923e));
                            }
                            List list2 = (List) mVar.f8923e;
                            int i10 = mVar.f8919a;
                            mVar.f8919a = i10 + 1;
                            proxy = (Proxy) list2.get(i10);
                            ArrayList arrayList3 = new ArrayList();
                            mVar.f8924f = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                o oVar2 = aVar.f8177h;
                                hostAddress = oVar2.f8265d;
                                port = oVar2.f8266e;
                            } else {
                                o oVar3 = aVar.f8177h;
                                hostAddress = oVar3.f8265d;
                                port = oVar3.f8266e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            r.B((ArrayList) mVar.f8925g, arrayList);
                            ((ArrayList) mVar.f8925g).clear();
                        }
                        hVar2 = new N1.h(5, arrayList);
                        this.f8870d = hVar2;
                        if (!this.f8869c.f8893p) {
                            throw new IOException("Canceled");
                        }
                        if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, false)) {
                            jVar = this.f8869c.f8888k;
                            E2.l.b(jVar);
                            E2.l.e("call", this.f8869c);
                        } else {
                            if (hVar2.i()) {
                                throw new NoSuchElementException();
                            }
                            int i11 = hVar2.f2611e;
                            hVar2.f2611e = i11 + 1;
                            yVar = (y) arrayList.get(i11);
                            jVar = new j(this.f8867a, yVar);
                            this.f8869c.f8895r = jVar;
                            jVar.c(i4, i5, i6, z3, this.f8869c);
                            this.f8869c.f8895r = null;
                            dVar = this.f8869c.f8881d.f8298C;
                            synchronized (dVar) {
                                ((LinkedHashSet) dVar.f8683e).remove(yVar);
                                if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, true)) {
                                    j jVar4 = this.f8869c.f8888k;
                                    E2.l.b(jVar4);
                                    this.f8875i = yVar;
                                    Socket socket3 = jVar.f8899d;
                                    E2.l.b(socket3);
                                    i3.b.e(socket3);
                                    E2.l.e("call", this.f8869c);
                                    jVar = jVar4;
                                } else {
                                    synchronized (jVar) {
                                        k kVar3 = this.f8867a;
                                        kVar3.getClass();
                                        byte[] bArr4 = i3.b.f8574a;
                                        kVar3.f8916d.add(jVar);
                                        kVar3.f8914b.c(kVar3.f8915c, 0L);
                                        this.f8869c.b(jVar);
                                        E2.l.e("call", this.f8869c);
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    jVar = new j(this.f8867a, yVar);
                    this.f8869c.f8895r = jVar;
                    jVar.c(i4, i5, i6, z3, this.f8869c);
                    this.f8869c.f8895r = null;
                    dVar = this.f8869c.f8881d.f8298C;
                    synchronized (dVar) {
                        ((LinkedHashSet) dVar.f8683e).remove(yVar);
                        if (this.f8867a.a(this.f8868b, this.f8869c, arrayList, true)) {
                            j jVar5 = this.f8869c.f8888k;
                            E2.l.b(jVar5);
                            this.f8875i = yVar;
                            Socket socket4 = jVar.f8899d;
                            E2.l.b(socket4);
                            i3.b.e(socket4);
                            E2.l.e("call", this.f8869c);
                            jVar = jVar5;
                        } else {
                            synchronized (jVar) {
                                k kVar4 = this.f8867a;
                                kVar4.getClass();
                                byte[] bArr5 = i3.b.f8574a;
                                kVar4.f8916d.add(jVar);
                                kVar4.f8914b.c(kVar4.f8915c, 0L);
                                this.f8869c.b(jVar);
                                E2.l.e("call", this.f8869c);
                            }
                        }
                    }
                }
            }
            if (jVar.i(z4)) {
                return jVar;
            }
            jVar.k();
            if (this.f8875i == null) {
                N1.h hVar6 = this.f8870d;
                if (hVar6 != null ? hVar6.i() : true) {
                    continue;
                } else {
                    m mVar2 = this.f8871e;
                    if (!(mVar2 != null ? mVar2.i() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(o oVar) {
        E2.l.e("url", oVar);
        o oVar2 = this.f8868b.f8177h;
        return oVar.f8266e == oVar2.f8266e && E2.l.a(oVar.f8265d, oVar2.f8265d);
    }

    public final void c(IOException iOException) {
        E2.l.e("e", iOException);
        this.f8875i = null;
        if ((iOException instanceof B) && ((B) iOException).f9588d == 8) {
            this.f8872f++;
        } else if (iOException instanceof C0668a) {
            this.f8873g++;
        } else {
            this.f8874h++;
        }
    }
}
