.class public final Ll3/j;
.super Lo3/i;
.source "SourceFile"


# instance fields
.field public final b:Lh3/y;

.field public c:Ljava/net/Socket;

.field public d:Ljava/net/Socket;

.field public e:Lh3/l;

.field public f:Lh3/t;

.field public g:Lo3/o;

.field public h:Lu3/D;

.field public i:Lu3/C;

.field public j:Z

.field public k:Z

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public final p:Ljava/util/ArrayList;

.field public q:J


# direct methods
.method public constructor <init>(Ll3/k;Lh3/y;)V
    .locals 1

    const-string v0, "connectionPool"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "route"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ll3/j;->b:Lh3/y;

    const/4 p1, 0x1

    iput p1, p0, Ll3/j;->o:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ll3/j;->p:Ljava/util/ArrayList;

    const-wide p1, 0x7fffffffffffffffL

    iput-wide p1, p0, Ll3/j;->q:J

    return-void
.end method

.method public static d(Lh3/s;Lh3/y;Ljava/io/IOException;)V
    .locals 3

    const-string v0, "client"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "failedRoute"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "failure"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v0

    sget-object v1, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-eq v0, v1, :cond_0

    iget-object v0, p1, Lh3/y;->a:Lh3/a;

    iget-object v1, v0, Lh3/a;->g:Ljava/net/ProxySelector;

    iget-object v0, v0, Lh3/a;->h:Lh3/o;

    invoke-virtual {v0}, Lh3/o;->h()Ljava/net/URI;

    move-result-object v0

    iget-object v2, p1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v2}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    move-result-object v2

    invoke-virtual {v1, v0, v2, p2}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    :cond_0
    iget-object p0, p0, Lh3/s;->C:Lk3/d;

    monitor-enter p0

    :try_start_0
    iget-object p2, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashSet;

    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final declared-synchronized a(Lo3/o;Lo3/A;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "connection"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "settings"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget p1, p2, Lo3/A;->a:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_0

    iget-object p1, p2, Lo3/A;->b:[I

    const/4 p2, 0x4

    aget p1, p1, p2

    goto :goto_0

    :cond_0
    const p1, 0x7fffffff

    :goto_0
    iput p1, p0, Ll3/j;->o:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b(Lo3/w;)V
    .locals 2

    const/16 v0, 0x8

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Lo3/w;->c(Ljava/io/IOException;I)V

    return-void
.end method

.method public final c(IIIZLl3/h;)V
    .locals 7

    const-string v0, "inetSocketAddress"

    const-string v1, "call"

    invoke-static {v1, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Ll3/j;->f:Lh3/t;

    if-nez v1, :cond_e

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v1, v1, Lh3/y;->a:Lh3/a;

    iget-object v1, v1, Lh3/a;->j:Ljava/util/List;

    new-instance v2, Lf3/p;

    invoke-direct {v2, v1}, Lf3/p;-><init>(Ljava/util/List;)V

    iget-object v3, p0, Ll3/j;->b:Lh3/y;

    iget-object v3, v3, Lh3/y;->a:Lh3/a;

    iget-object v4, v3, Lh3/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v4, :cond_2

    sget-object v3, Lh3/j;->f:Lh3/j;

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v1, v1, Lh3/y;->a:Lh3/a;

    iget-object v1, v1, Lh3/a;->h:Lh3/o;

    iget-object v1, v1, Lh3/o;->d:Ljava/lang/String;

    sget-object v3, Lp3/n;->a:Lp3/n;

    sget-object v3, Lp3/n;->a:Lp3/n;

    invoke-virtual {v3, v1}, Lp3/n;->h(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ll3/l;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "CLEARTEXT communication to "

    const-string p4, " not permitted by network security policy"

    invoke-static {p3, v1, p4}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ll3/l;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_1
    new-instance p1, Ll3/l;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "CLEARTEXT communication not enabled for client"

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ll3/l;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_2
    iget-object v1, v3, Lh3/a;->i:Ljava/util/List;

    sget-object v3, Lh3/t;->i:Lh3/t;

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :goto_0
    const/4 v1, 0x0

    move-object v3, v1

    :goto_1
    const/4 v4, 0x1

    :try_start_0
    iget-object v5, p0, Ll3/j;->b:Lh3/y;

    iget-object v6, v5, Lh3/y;->a:Lh3/a;

    iget-object v6, v6, Lh3/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v6, :cond_3

    iget-object v5, v5, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v5}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v5

    sget-object v6, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne v5, v6, :cond_3

    move v5, v4

    goto :goto_2

    :cond_3
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_4

    invoke-virtual {p0, p1, p2, p3, p5}, Ll3/j;->f(IIILl3/h;)V

    iget-object v5, p0, Ll3/j;->c:Ljava/net/Socket;

    if-nez v5, :cond_5

    goto :goto_3

    :catch_0
    move-exception v5

    goto :goto_5

    :cond_4
    invoke-virtual {p0, p1, p2, p5}, Ll3/j;->e(IILl3/h;)V

    :cond_5
    invoke-virtual {p0, v2, p5}, Ll3/j;->g(Lf3/p;Ll3/h;)V

    iget-object v5, p0, Ll3/j;->b:Lh3/y;

    iget-object v5, v5, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_3
    iget-object p1, p0, Ll3/j;->b:Lh3/y;

    iget-object p2, p1, Lh3/y;->a:Lh3/a;

    iget-object p2, p2, Lh3/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz p2, :cond_7

    iget-object p1, p1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object p1

    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne p1, p2, :cond_7

    iget-object p1, p0, Ll3/j;->c:Ljava/net/Socket;

    if-eqz p1, :cond_6

    goto :goto_4

    :cond_6
    new-instance p1, Ll3/l;

    new-instance p2, Ljava/net/ProtocolException;

    const-string p3, "Too many tunnel connections attempted: 21"

    invoke-direct {p2, p3}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ll3/l;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_7
    :goto_4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p1

    iput-wide p1, p0, Ll3/j;->q:J

    return-void

    :goto_5
    iget-object v6, p0, Ll3/j;->d:Ljava/net/Socket;

    if-eqz v6, :cond_8

    invoke-static {v6}, Li3/b;->e(Ljava/net/Socket;)V

    :cond_8
    iget-object v6, p0, Ll3/j;->c:Ljava/net/Socket;

    if-eqz v6, :cond_9

    invoke-static {v6}, Li3/b;->e(Ljava/net/Socket;)V

    :cond_9
    iput-object v1, p0, Ll3/j;->d:Ljava/net/Socket;

    iput-object v1, p0, Ll3/j;->c:Ljava/net/Socket;

    iput-object v1, p0, Ll3/j;->h:Lu3/D;

    iput-object v1, p0, Ll3/j;->i:Lu3/C;

    iput-object v1, p0, Ll3/j;->e:Lh3/l;

    iput-object v1, p0, Ll3/j;->f:Lh3/t;

    iput-object v1, p0, Ll3/j;->g:Lo3/o;

    iput v4, p0, Ll3/j;->o:I

    iget-object v6, p0, Ll3/j;->b:Lh3/y;

    iget-object v6, v6, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez v3, :cond_a

    new-instance v3, Ll3/l;

    invoke-direct {v3, v5}, Ll3/l;-><init>(Ljava/io/IOException;)V

    goto :goto_6

    :cond_a
    iget-object v6, v3, Ll3/l;->d:Ljava/io/IOException;

    invoke-static {v6, v5}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    iput-object v5, v3, Ll3/l;->e:Ljava/io/IOException;

    :goto_6
    if-eqz p4, :cond_c

    iput-boolean v4, v2, Lf3/p;->c:Z

    iget-boolean v4, v2, Lf3/p;->b:Z

    if-eqz v4, :cond_c

    instance-of v4, v5, Ljava/net/ProtocolException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljava/io/InterruptedIOException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz v4, :cond_b

    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    instance-of v4, v4, Ljava/security/cert/CertificateException;

    if-nez v4, :cond_c

    :cond_b
    instance-of v4, v5, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljavax/net/ssl/SSLException;

    if-eqz v4, :cond_c

    goto/16 :goto_1

    :cond_c
    throw v3

    :cond_d
    new-instance p1, Ll3/l;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ll3/l;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "already connected"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e(IILl3/h;)V
    .locals 4

    iget-object v0, p0, Ll3/j;->b:Lh3/y;

    iget-object v1, v0, Lh3/y;->b:Ljava/net/Proxy;

    iget-object v0, v0, Lh3/y;->a:Lh3/a;

    invoke-virtual {v1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 v2, -0x1

    goto :goto_0

    :cond_0
    sget-object v3, Ll3/i;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    :goto_0
    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    new-instance v0, Ljava/net/Socket;

    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    goto :goto_1

    :cond_1
    iget-object v0, v0, Lh3/a;->b:Ljavax/net/SocketFactory;

    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_1
    iput-object v0, p0, Ll3/j;->c:Ljava/net/Socket;

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v1, v1, Lh3/y;->c:Ljava/net/InetSocketAddress;

    const-string v2, "call"

    invoke-static {v2, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p3, "inetSocketAddress"

    invoke-static {p3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, p2}, Ljava/net/Socket;->setSoTimeout(I)V

    :try_start_0
    sget-object p2, Lp3/n;->a:Lp3/n;

    sget-object p2, Lp3/n;->a:Lp3/n;

    iget-object p3, p0, Ll3/j;->b:Lh3/y;

    iget-object p3, p3, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {p2, v0, p3, p1}, Lp3/n;->e(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {v0}, Ld1/r;->p(Ljava/net/Socket;)Lu3/d;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object p1

    iput-object p1, p0, Ll3/j;->h:Lu3/D;

    invoke-static {v0}, Ld1/r;->n(Ljava/net/Socket;)Lu3/c;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object p1

    iput-object p1, p0, Ll3/j;->i:Lu3/C;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    const-string p3, "throw with null exception"

    invoke-static {p2, p3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    :goto_2
    return-void

    :cond_2
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Ljava/net/ConnectException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Failed to connect to "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Ll3/j;->b:Lh3/y;

    iget-object v0, v0, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw p2
.end method

.method public final f(IIILl3/h;)V
    .locals 9

    new-instance v0, LD0/p;

    invoke-direct {v0}, LD0/p;-><init>()V

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v2, v1, Lh3/y;->a:Lh3/a;

    const-string v3, "url"

    iget-object v2, v2, Lh3/a;->h:Lh3/o;

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v2, v0, LD0/p;->e:Ljava/lang/Object;

    const-string v2, "CONNECT"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    iget-object v1, v1, Lh3/y;->a:Lh3/a;

    iget-object v2, v1, Lh3/a;->h:Lh3/o;

    const/4 v4, 0x1

    invoke-static {v2, v4}, Li3/b;->w(Lh3/o;Z)Ljava/lang/String;

    move-result-object v2

    const-string v5, "Host"

    invoke-virtual {v0, v5, v2}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "Proxy-Connection"

    const-string v5, "Keep-Alive"

    invoke-virtual {v0, v2, v5}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "User-Agent"

    const-string v5, "okhttp/4.12.0"

    invoke-virtual {v0, v2, v5}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, LD0/p;->h()Lh3/u;

    move-result-object v0

    new-instance v2, LE2/z;

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-direct {v2, v5, v6}, LE2/z;-><init>(IZ)V

    const-string v5, "Proxy-Authenticate"

    invoke-static {v5}, Le1/f;->g(Ljava/lang/String;)V

    const-string v6, "OkHttp-Preemptive"

    invoke-static {v6, v5}, Le1/f;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v5}, LE2/z;->p(Ljava/lang/String;)V

    invoke-virtual {v2, v5, v6}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, LE2/z;->e()Lh3/m;

    iget-object v2, v1, Lh3/a;->f:Lh3/b;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1, p2, p4}, Ll3/j;->e(IILl3/h;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p4, "CONNECT "

    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p4, v0, Lh3/u;->a:Lh3/o;

    invoke-static {p4, v4}, Li3/b;->w(Lh3/o;Z)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " HTTP/1.1"

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p4, p0, Ll3/j;->h:Lu3/D;

    invoke-static {p4}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, p0, Ll3/j;->i:Lu3/C;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    new-instance v4, Ll3/m;

    invoke-direct {v4, v3, p0, p4, v2}, Ll3/m;-><init>(Lh3/s;Ll3/j;Lu3/D;Lu3/C;)V

    iget-object v3, p4, Lu3/D;->d:Lu3/J;

    invoke-interface {v3}, Lu3/J;->a()Lu3/L;

    move-result-object v3

    int-to-long v5, p2

    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v5, v6, p2}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    iget-object v3, v2, Lu3/C;->d:Lu3/H;

    invoke-interface {v3}, Lu3/H;->a()Lu3/L;

    move-result-object v3

    int-to-long v5, p3

    invoke-virtual {v3, v5, v6, p2}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    iget-object p3, v0, Lh3/u;->c:Lh3/m;

    invoke-virtual {v4, p3, p1}, Ll3/m;->k(Lh3/m;Ljava/lang/String;)V

    invoke-virtual {v4}, Ll3/m;->b()V

    const/4 p1, 0x0

    invoke-virtual {v4, p1}, Ll3/m;->g(Z)Lh3/v;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    iput-object v0, p1, Lh3/v;->a:Lh3/u;

    invoke-virtual {p1}, Lh3/v;->a()Lh3/w;

    move-result-object p1

    invoke-static {p1}, Li3/b;->k(Lh3/w;)J

    move-result-wide v5

    const-wide/16 v7, -0x1

    cmp-long p3, v5, v7

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4, v5, v6}, Ll3/m;->j(J)Ln3/e;

    move-result-object p3

    const v0, 0x7fffffff

    invoke-static {p3, v0, p2}, Li3/b;->u(Lu3/J;ILjava/util/concurrent/TimeUnit;)Z

    invoke-virtual {p3}, Ln3/e;->close()V

    :goto_0
    const/16 p2, 0xc8

    iget p1, p1, Lh3/w;->g:I

    if-eq p1, p2, :cond_2

    const/16 p2, 0x197

    if-ne p1, p2, :cond_1

    iget-object p1, v1, Lh3/a;->f:Lh3/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/io/IOException;

    const-string p2, "Failed to authenticate with proxy"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p2, Ljava/io/IOException;

    const-string p3, "Unexpected response code for CONNECT: "

    invoke-static {p1, p3}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    iget-object p1, p4, Lu3/D;->e:Lu3/h;

    invoke-virtual {p1}, Lu3/h;->f()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v2, Lu3/C;->e:Lu3/h;

    invoke-virtual {p1}, Lu3/h;->f()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    new-instance p1, Ljava/io/IOException;

    const-string p2, "TLS tunnel buffered too many bytes!"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final g(Lf3/p;Ll3/h;)V
    .locals 11

    const/4 v0, 0x1

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v1, v1, Lh3/y;->a:Lh3/a;

    iget-object v2, v1, Lh3/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    sget-object v3, Lh3/t;->f:Lh3/t;

    if-nez v2, :cond_1

    iget-object p1, v1, Lh3/a;->i:Ljava/util/List;

    sget-object p2, Lh3/t;->i:Lh3/t;

    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ll3/j;->c:Ljava/net/Socket;

    iput-object p1, p0, Ll3/j;->d:Ljava/net/Socket;

    iput-object p2, p0, Ll3/j;->f:Lh3/t;

    invoke-virtual {p0}, Ll3/j;->l()V

    return-void

    :cond_0
    iget-object p1, p0, Ll3/j;->c:Ljava/net/Socket;

    iput-object p1, p0, Ll3/j;->d:Ljava/net/Socket;

    iput-object v3, p0, Ll3/j;->f:Lh3/t;

    return-void

    :cond_1
    const-string v1, "call"

    invoke-static {v1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p2, "Hostname "

    const-string v1, "\n              |Hostname "

    iget-object v2, p0, Ll3/j;->b:Lh3/y;

    iget-object v2, v2, Lh3/y;->a:Lh3/a;

    iget-object v4, v2, Lh3/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    const/4 v5, 0x0

    :try_start_0
    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v6, p0, Ll3/j;->c:Ljava/net/Socket;

    iget-object v7, v2, Lh3/a;->h:Lh3/o;

    iget-object v8, v7, Lh3/o;->d:Ljava/lang/String;

    iget v7, v7, Lh3/o;->e:I

    invoke-virtual {v4, v6, v8, v7, v0}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    move-result-object v4

    const-string v6, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    invoke-static {v6, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, Ljavax/net/ssl/SSLSocket;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p1, v4}, Lf3/p;->b(Ljavax/net/ssl/SSLSocket;)Lh3/j;

    move-result-object p1

    iget-boolean v6, p1, Lh3/j;->b:Z

    if-eqz v6, :cond_2

    sget-object v6, Lp3/n;->a:Lp3/n;

    sget-object v6, Lp3/n;->a:Lp3/n;

    iget-object v7, v2, Lh3/a;->h:Lh3/o;

    iget-object v7, v7, Lh3/o;->d:Ljava/lang/String;

    iget-object v8, v2, Lh3/a;->i:Ljava/util/List;

    invoke-virtual {v6, v4, v7, v8}, Lp3/n;->d(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    move-object v5, v4

    goto/16 :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v4}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    invoke-virtual {v4}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    move-result-object v6

    const-string v7, "sslSocketSession"

    invoke-static {v7, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6}, Ld1/S;->j(Ljavax/net/ssl/SSLSession;)Lh3/l;

    move-result-object v7

    iget-object v8, v2, Lh3/a;->d:Ljavax/net/ssl/HostnameVerifier;

    invoke-static {v8}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v9, v2, Lh3/a;->h:Lh3/o;

    iget-object v9, v9, Lh3/o;->d:Ljava/lang/String;

    invoke-interface {v8, v9, v6}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result v6

    if-nez v6, :cond_4

    invoke-virtual {v7}, Lh3/l;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    const/4 p2, 0x0

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {p2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Ljava/security/cert/X509Certificate;

    new-instance p2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v2, Lh3/a;->h:Lh3/o;

    iget-object v1, v1, Lh3/o;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " not verified:\n              |    certificate: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lh3/f;->c:Lh3/f;

    invoke-static {p1}, Ld1/r;->k(Ljava/security/cert/X509Certificate;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n              |    DN: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object v1

    invoke-interface {v1}, Ljava/security/Principal;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n              |    subjectAltNames: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x7

    invoke-static {p1, v1}, Lt3/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {p1, v2}, Lt3/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object p1

    invoke-static {v1, p1}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\n              "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/p;->j0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    new-instance p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, v2, Lh3/a;->h:Lh3/o;

    iget-object p2, p2, Lh3/o;->d:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " not verified (no certificates)"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-object p2, v2, Lh3/a;->e:Lh3/f;

    invoke-static {p2}, LE2/l;->b(Ljava/lang/Object;)V

    new-instance v1, Lh3/l;

    iget-object v6, v7, Lh3/l;->a:Lh3/z;

    iget-object v8, v7, Lh3/l;->b:Lh3/h;

    iget-object v9, v7, Lh3/l;->c:Ljava/util/List;

    new-instance v10, Lh3/e;

    invoke-direct {v10, p2, v7, v2, v0}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-direct {v1, v6, v8, v9, v10}, Lh3/l;-><init>(Lh3/z;Lh3/h;Ljava/util/List;LD2/a;)V

    iput-object v1, p0, Ll3/j;->e:Lh3/l;

    iget-object v0, v2, Lh3/a;->h:Lh3/o;

    iget-object v0, v0, Lh3/o;->d:Ljava/lang/String;

    new-instance v1, LA/z;

    const/16 v2, 0x18

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p2, v0, v1}, Lh3/f;->a(Ljava/lang/String;LD2/a;)V

    iget-boolean p1, p1, Lh3/j;->b:Z

    if-eqz p1, :cond_5

    sget-object p1, Lp3/n;->a:Lp3/n;

    sget-object p1, Lp3/n;->a:Lp3/n;

    invoke-virtual {p1, v4}, Lp3/n;->f(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    move-result-object v5

    :cond_5
    iput-object v4, p0, Ll3/j;->d:Ljava/net/Socket;

    invoke-static {v4}, Ld1/r;->p(Ljava/net/Socket;)Lu3/d;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object p1

    iput-object p1, p0, Ll3/j;->h:Lu3/D;

    invoke-static {v4}, Ld1/r;->n(Ljava/net/Socket;)Lu3/c;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object p1

    iput-object p1, p0, Ll3/j;->i:Lu3/C;

    if-eqz v5, :cond_6

    invoke-static {v5}, Lf/b;->h(Ljava/lang/String;)Lh3/t;

    move-result-object v3

    :cond_6
    iput-object v3, p0, Ll3/j;->f:Lh3/t;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object p1, Lp3/n;->a:Lp3/n;

    sget-object p1, Lp3/n;->a:Lp3/n;

    invoke-virtual {p1, v4}, Lp3/n;->a(Ljavax/net/ssl/SSLSocket;)V

    iget-object p1, p0, Ll3/j;->f:Lh3/t;

    sget-object p2, Lh3/t;->h:Lh3/t;

    if-ne p1, p2, :cond_7

    invoke-virtual {p0}, Ll3/j;->l()V

    :cond_7
    return-void

    :catchall_1
    move-exception p1

    :goto_1
    if-eqz v5, :cond_8

    sget-object p2, Lp3/n;->a:Lp3/n;

    sget-object p2, Lp3/n;->a:Lp3/n;

    invoke-virtual {p2, v5}, Lp3/n;->a(Ljavax/net/ssl/SSLSocket;)V

    :cond_8
    if-eqz v5, :cond_9

    invoke-static {v5}, Li3/b;->e(Ljava/net/Socket;)V

    :cond_9
    throw p1
.end method

.method public final h(Lh3/a;Ljava/util/ArrayList;)Z
    .locals 8

    const/4 v0, 0x0

    sget-object v1, Li3/b;->a:[B

    iget-object v1, p0, Ll3/j;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget v2, p0, Ll3/j;->o:I

    if-ge v1, v2, :cond_9

    iget-boolean v1, p0, Ll3/j;->j:Z

    if-eqz v1, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v2, v1, Lh3/y;->a:Lh3/a;

    invoke-virtual {v2, p1}, Lh3/a;->a(Lh3/a;)Z

    move-result v2

    if-nez v2, :cond_1

    return v0

    :cond_1
    iget-object v2, p1, Lh3/a;->h:Lh3/o;

    iget-object v3, v2, Lh3/o;->d:Ljava/lang/String;

    iget-object v4, v1, Lh3/y;->a:Lh3/a;

    iget-object v5, v4, Lh3/a;->h:Lh3/o;

    iget-object v5, v5, Lh3/o;->d:Ljava/lang/String;

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    return v5

    :cond_2
    iget-object v3, p0, Ll3/j;->g:Lo3/o;

    if-nez v3, :cond_3

    return v0

    :cond_3
    if-eqz p2, :cond_9

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_4

    goto/16 :goto_1

    :cond_4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh3/y;

    iget-object v6, v3, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v6

    sget-object v7, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-ne v6, v7, :cond_5

    iget-object v6, v1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v6

    if-ne v6, v7, :cond_5

    iget-object v3, v3, Lh3/y;->c:Ljava/net/InetSocketAddress;

    iget-object v6, v1, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v6, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    sget-object p2, Lt3/c;->a:Lt3/c;

    iget-object v1, p1, Lh3/a;->d:Ljavax/net/ssl/HostnameVerifier;

    if-eq v1, p2, :cond_6

    return v0

    :cond_6
    sget-object p2, Li3/b;->a:[B

    iget-object p2, v4, Lh3/a;->h:Lh3/o;

    iget v1, p2, Lh3/o;->e:I

    iget v3, v2, Lh3/o;->e:I

    if-eq v3, v1, :cond_7

    goto :goto_1

    :cond_7
    iget-object p2, p2, Lh3/o;->d:Ljava/lang/String;

    iget-object v1, v2, Lh3/o;->d:Ljava/lang/String;

    invoke-static {v1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_8

    goto :goto_0

    :cond_8
    iget-boolean p2, p0, Ll3/j;->k:Z

    if-nez p2, :cond_9

    iget-object p2, p0, Ll3/j;->e:Lh3/l;

    if-eqz p2, :cond_9

    invoke-virtual {p2}, Lh3/l;->a()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_9

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    const-string v2, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v2, p2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p2, Ljava/security/cert/X509Certificate;

    invoke-static {v1, p2}, Lt3/c;->c(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z

    move-result p2

    if-eqz p2, :cond_9

    :goto_0
    :try_start_0
    iget-object p1, p1, Lh3/a;->e:Lh3/f;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p2, p0, Ll3/j;->e:Lh3/l;

    invoke-static {p2}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p2}, Lh3/l;->a()Ljava/util/List;

    move-result-object p2

    const-string v2, "hostname"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "peerCertificates"

    invoke-static {v2, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Lh3/e;

    invoke-direct {v2, p1, p2, v1, v0}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v1, v2}, Lh3/f;->a(Ljava/lang/String;LD2/a;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    return v5

    :catch_0
    :cond_9
    :goto_1
    return v0
.end method

.method public final i(Z)Z
    .locals 9

    sget-object v0, Li3/b;->a:[B

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-object v2, p0, Ll3/j;->c:Ljava/net/Socket;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v3, p0, Ll3/j;->d:Ljava/net/Socket;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v4, p0, Ll3/j;->h:Lu3/D;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    const/4 v5, 0x0

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isInputShutdown()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isOutputShutdown()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_3

    :cond_0
    iget-object v2, p0, Ll3/j;->g:Lo3/o;

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    monitor-enter v2

    :try_start_0
    iget-boolean p1, v2, Lo3/o;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_1

    monitor-exit v2

    goto :goto_0

    :cond_1
    :try_start_1
    iget-wide v3, v2, Lo3/o;->q:J

    iget-wide v7, v2, Lo3/o;->p:J

    cmp-long p1, v3, v7

    if-gez p1, :cond_2

    iget-wide v3, v2, Lo3/o;->r:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    cmp-long p1, v0, v3

    if-ltz p1, :cond_2

    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    monitor-exit v2

    move v5, v6

    :goto_0
    return v5

    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_3
    monitor-enter p0

    :try_start_3
    iget-wide v7, p0, Ll3/j;->q:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    sub-long/2addr v0, v7

    monitor-exit p0

    const-wide v7, 0x2540be400L

    cmp-long v0, v0, v7

    if-ltz v0, :cond_4

    if-eqz p1, :cond_4

    :try_start_4
    invoke-virtual {v3}, Ljava/net/Socket;->getSoTimeout()I

    move-result p1
    :try_end_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    :try_start_5
    invoke-virtual {v3, v6}, Ljava/net/Socket;->setSoTimeout(I)V

    invoke-virtual {v4}, Lu3/D;->b()Z

    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    xor-int/2addr v0, v6

    :try_start_6
    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    move v5, v0

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    throw v0
    :try_end_6
    .catch Ljava/net/SocketTimeoutException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    :catch_0
    move v5, v6

    :catch_1
    :goto_2
    return v5

    :cond_4
    return v6

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_5
    :goto_3
    return v5
.end method

.method public final j(Lh3/s;Lm3/f;)Lm3/d;
    .locals 6

    const-string v0, "client"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ll3/j;->d:Ljava/net/Socket;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v1, p0, Ll3/j;->h:Lu3/D;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, p0, Ll3/j;->i:Lu3/C;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v3, p0, Ll3/j;->g:Lo3/o;

    if-eqz v3, :cond_0

    new-instance v0, Lo3/p;

    invoke-direct {v0, p1, p0, p2, v3}, Lo3/p;-><init>(Lh3/s;Ll3/j;Lm3/f;Lo3/o;)V

    goto :goto_0

    :cond_0
    iget v3, p2, Lm3/f;->g:I

    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    iget-object v0, v1, Lu3/D;->d:Lu3/J;

    invoke-interface {v0}, Lu3/J;->a()Lu3/L;

    move-result-object v0

    int-to-long v3, v3

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v3, v4, v5}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    iget-object v0, v2, Lu3/C;->d:Lu3/H;

    invoke-interface {v0}, Lu3/H;->a()Lu3/L;

    move-result-object v0

    iget p2, p2, Lm3/f;->h:I

    int-to-long v3, p2

    invoke-virtual {v0, v3, v4, v5}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    new-instance v0, Ll3/m;

    invoke-direct {v0, p1, p0, v1, v2}, Ll3/m;-><init>(Lh3/s;Ll3/j;Lu3/D;Lu3/C;)V

    :goto_0
    return-object v0
.end method

.method public final declared-synchronized k()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Ll3/j;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final l()V
    .locals 16

    move-object/from16 v1, p0

    iget-object v0, v1, Ll3/j;->d:Ljava/net/Socket;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, v1, Ll3/j;->h:Lu3/D;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v3, v1, Ll3/j;->i:Lu3/C;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Ljava/net/Socket;->setSoTimeout(I)V

    new-instance v5, Lo3/g;

    sget-object v6, Lk3/e;->h:Lk3/e;

    invoke-direct {v5, v6}, Lo3/g;-><init>(Lk3/e;)V

    iget-object v7, v1, Ll3/j;->b:Lh3/y;

    iget-object v7, v7, Lh3/y;->a:Lh3/a;

    iget-object v7, v7, Lh3/a;->h:Lh3/o;

    iget-object v7, v7, Lh3/o;->d:Ljava/lang/String;

    const-string v8, "peerName"

    invoke-static {v8, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v5, Lo3/g;->b:Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v8, Li3/b;->g:Ljava/lang/String;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x20

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v7, "<set-?>"

    invoke-static {v7, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v5, Lo3/g;->c:Ljava/lang/Object;

    iput-object v2, v5, Lo3/g;->d:Ljava/lang/Object;

    iput-object v3, v5, Lo3/g;->e:Ljava/lang/Object;

    iput-object v1, v5, Lo3/g;->f:Ljava/lang/Object;

    new-instance v0, Lo3/o;

    invoke-direct {v0, v5}, Lo3/o;-><init>(Lo3/g;)V

    iput-object v0, v1, Ll3/j;->g:Lo3/o;

    sget-object v2, Lo3/o;->C:Lo3/A;

    iget v3, v2, Lo3/A;->a:I

    and-int/lit8 v3, v3, 0x10

    const/4 v5, 0x4

    if-eqz v3, :cond_0

    iget-object v2, v2, Lo3/A;->b:[I

    aget v2, v2, v5

    goto :goto_0

    :cond_0
    const v2, 0x7fffffff

    :goto_0
    iput v2, v1, Ll3/j;->o:I

    iget-object v2, v0, Lo3/o;->z:Lo3/x;

    const-string v3, ">> CONNECTION "

    monitor-enter v2

    :try_start_0
    iget-boolean v7, v2, Lo3/x;->g:Z

    if-nez v7, :cond_b

    sget-object v7, Lo3/x;->i:Ljava/util/logging/Logger;

    sget-object v8, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v7, v8}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v8

    if-eqz v8, :cond_1

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lo3/f;->a:Lu3/k;

    invoke-virtual {v3}, Lu3/k;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-array v8, v4, [Ljava/lang/Object;

    invoke-static {v3, v8}, Li3/b;->i(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    :goto_1
    iget-object v3, v2, Lo3/x;->d:Lu3/C;

    sget-object v7, Lo3/f;->a:Lu3/k;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "byteString"

    invoke-static {v8, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v8, v3, Lu3/C;->f:Z

    if-nez v8, :cond_a

    iget-object v8, v3, Lu3/C;->e:Lu3/h;

    invoke-virtual {v8, v7}, Lu3/h;->V(Lu3/k;)V

    invoke-virtual {v3}, Lu3/C;->b()Lu3/i;

    iget-object v3, v2, Lo3/x;->d:Lu3/C;

    invoke-virtual {v3}, Lu3/C;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object v3, v0, Lo3/o;->z:Lo3/x;

    iget-object v2, v0, Lo3/o;->s:Lo3/A;

    monitor-enter v3

    :try_start_1
    const-string v7, "settings"

    invoke-static {v7, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v7, v3, Lo3/x;->g:Z

    if-nez v7, :cond_9

    iget v7, v2, Lo3/A;->a:I

    invoke-static {v7}, Ljava/lang/Integer;->bitCount(I)I

    move-result v7

    mul-int/lit8 v7, v7, 0x6

    invoke-virtual {v3, v4, v7, v5, v4}, Lo3/x;->f(IIII)V

    move v7, v4

    :goto_2
    const/16 v8, 0xa

    if-ge v7, v8, :cond_7

    const/4 v8, 0x1

    shl-int v9, v8, v7

    iget v10, v2, Lo3/A;->a:I

    and-int/2addr v9, v10

    if-eqz v9, :cond_2

    goto :goto_3

    :cond_2
    move v8, v4

    :goto_3
    if-eqz v8, :cond_6

    if-eq v7, v5, :cond_4

    const/4 v8, 0x7

    if-eq v7, v8, :cond_3

    move v8, v7

    goto :goto_4

    :cond_3
    move v8, v5

    goto :goto_4

    :cond_4
    const/4 v8, 0x3

    :goto_4
    iget-object v9, v3, Lo3/x;->d:Lu3/C;

    iget-boolean v10, v9, Lu3/C;->f:Z

    if-nez v10, :cond_5

    iget-object v10, v9, Lu3/C;->e:Lu3/h;

    const/4 v11, 0x2

    invoke-virtual {v10, v11}, Lu3/h;->U(I)Lu3/E;

    move-result-object v12

    iget v13, v12, Lu3/E;->c:I

    add-int/lit8 v14, v13, 0x1

    ushr-int/lit8 v15, v8, 0x8

    and-int/lit16 v15, v15, 0xff

    int-to-byte v15, v15

    iget-object v5, v12, Lu3/E;->a:[B

    aput-byte v15, v5, v13

    add-int/2addr v13, v11

    and-int/lit16 v8, v8, 0xff

    int-to-byte v8, v8

    aput-byte v8, v5, v14

    iput v13, v12, Lu3/E;->c:I

    iget-wide v11, v10, Lu3/h;->e:J

    const-wide/16 v13, 0x2

    add-long/2addr v11, v13

    iput-wide v11, v10, Lu3/h;->e:J

    invoke-virtual {v9}, Lu3/C;->b()Lu3/i;

    iget-object v5, v3, Lo3/x;->d:Lu3/C;

    iget-object v8, v2, Lo3/A;->b:[I

    aget v8, v8, v7

    invoke-virtual {v5, v8}, Lu3/C;->f(I)Lu3/i;

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_6

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "closed"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    :goto_5
    add-int/lit8 v7, v7, 0x1

    const/4 v5, 0x4

    goto :goto_2

    :cond_7
    iget-object v2, v3, Lo3/x;->d:Lu3/C;

    invoke-virtual {v2}, Lu3/C;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v3

    iget-object v2, v0, Lo3/o;->s:Lo3/A;

    invoke-virtual {v2}, Lo3/A;->a()I

    move-result v2

    const v3, 0xffff

    if-eq v2, v3, :cond_8

    iget-object v5, v0, Lo3/o;->z:Lo3/x;

    sub-int/2addr v2, v3

    int-to-long v2, v2

    invoke-virtual {v5, v4, v2, v3}, Lo3/x;->u(IJ)V

    :cond_8
    invoke-virtual {v6}, Lk3/e;->e()Lk3/c;

    move-result-object v2

    iget-object v3, v0, Lo3/o;->f:Ljava/lang/String;

    iget-object v0, v0, Lo3/o;->A:LV1/Y1;

    new-instance v4, Lk3/b;

    const/4 v5, 0x0

    invoke-direct {v4, v3, v0, v5}, Lk3/b;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    const-wide/16 v5, 0x0

    invoke-virtual {v2, v4, v5, v6}, Lk3/c;->c(Lk3/a;J)V

    return-void

    :cond_9
    :try_start_2
    new-instance v0, Ljava/io/IOException;

    const-string v2, "closed"

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_6
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :cond_a
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "closed"

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_b
    new-instance v0, Ljava/io/IOException;

    const-string v3, "closed"

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_7
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Connection{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ll3/j;->b:Lh3/y;

    iget-object v2, v1, Lh3/y;->a:Lh3/a;

    iget-object v2, v2, Lh3/a;->h:Lh3/o;

    iget-object v2, v2, Lh3/o;->d:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3a

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lh3/y;->a:Lh3/a;

    iget-object v2, v2, Lh3/a;->h:Lh3/o;

    iget v2, v2, Lh3/o;->e:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", proxy="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " hostAddress="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lh3/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " cipherSuite="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ll3/j;->e:Lh3/l;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lh3/l;->b:Lh3/h;

    if-nez v1, :cond_1

    :cond_0
    const-string v1, "none"

    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " protocol="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ll3/j;->f:Lh3/t;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
