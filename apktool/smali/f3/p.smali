.class public final Lf3/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Le3/h;Lf3/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lf3/p;->d:Ljava/lang/Object;

    .line 3
    iget-boolean p2, p1, Le3/h;->c:Z

    iput-boolean p2, p0, Lf3/p;->b:Z

    .line 4
    iget-boolean p1, p1, Le3/h;->n:Z

    iput-boolean p1, p0, Lf3/p;->c:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    const-string v0, "connectionSpecs"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lf3/p;->d:Ljava/lang/Object;

    return-void
.end method

.method public static final a(Lf3/p;Lq2/b;Lw2/a;)Ljava/lang/Object;
    .locals 11

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lf3/o;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lf3/o;

    iget v1, v0, Lf3/o;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lf3/o;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lf3/o;

    invoke-direct {v0, p0, p2}, Lf3/o;-><init>(Lf3/p;Lw2/a;)V

    :goto_0
    iget-object p2, v0, Lf3/o;->h:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lf3/o;->j:I

    const/4 v3, 0x0

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v6, 0x7

    const/4 v7, 0x4

    const/4 v8, 0x1

    if-eqz v2, :cond_4

    if-ne v2, v8, :cond_3

    iget-object p0, v0, Lf3/o;->g:Ljava/lang/String;

    iget-object p1, v0, Lf3/o;->f:Ljava/util/LinkedHashMap;

    iget-object v2, v0, Lf3/o;->e:Lf3/p;

    iget-object v9, v0, Lf3/o;->d:Lq2/b;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast p2, Lkotlinx/serialization/json/b;

    invoke-interface {p1, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p0, v2, Lf3/p;->d:Ljava/lang/Object;

    check-cast p0, Lf3/t;

    invoke-virtual {p0}, Lf3/t;->e()B

    move-result p0

    if-eq p0, v7, :cond_2

    if-ne p0, v6, :cond_1

    goto :goto_3

    :cond_1
    iget-object p0, v2, Lf3/p;->d:Ljava/lang/Object;

    check-cast p0, Lf3/t;

    const-string p1, "Expected end of the object or comma"

    invoke-static {p0, p1, v3, v5, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_2
    move-object p2, p1

    move-object p1, v9

    move-object v10, v2

    move v2, p0

    move-object p0, v10

    goto :goto_1

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast p2, Lf3/t;

    invoke-virtual {p2, v4}, Lf3/t;->f(B)B

    move-result v2

    invoke-virtual {p2}, Lf3/t;->r()B

    move-result v9

    if-eq v9, v7, :cond_a

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    :goto_1
    iget-object v3, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast v3, Lf3/t;

    invoke-virtual {v3}, Lf3/t;->b()Z

    move-result v9

    if-eqz v9, :cond_6

    iget-boolean v2, p0, Lf3/p;->b:Z

    if-eqz v2, :cond_5

    invoke-virtual {v3}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_5
    invoke-virtual {v3}, Lf3/t;->i()Ljava/lang/String;

    move-result-object v2

    :goto_2
    const/4 v4, 0x5

    invoke-virtual {v3, v4}, Lf3/t;->f(B)B

    iput-object p1, v0, Lf3/o;->d:Lq2/b;

    iput-object p0, v0, Lf3/o;->e:Lf3/p;

    iput-object p2, v0, Lf3/o;->f:Ljava/util/LinkedHashMap;

    iput-object v2, v0, Lf3/o;->g:Ljava/lang/String;

    iput v8, v0, Lf3/o;->j:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, p1, Lq2/b;->e:Lu2/d;

    goto :goto_5

    :cond_6
    move-object p1, p2

    move v10, v2

    move-object v2, p0

    move p0, v10

    :goto_3
    iget-object p2, v2, Lf3/p;->d:Ljava/lang/Object;

    check-cast p2, Lf3/t;

    if-ne p0, v4, :cond_7

    invoke-virtual {p2, v6}, Lf3/t;->f(B)B

    goto :goto_4

    :cond_7
    if-ne p0, v7, :cond_9

    iget-boolean p0, v2, Lf3/p;->c:Z

    if-eqz p0, :cond_8

    invoke-virtual {p2, v6}, Lf3/t;->f(B)B

    goto :goto_4

    :cond_8
    const-string p0, "object"

    invoke-static {p2, p0}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v5

    :cond_9
    :goto_4
    new-instance v1, Lkotlinx/serialization/json/c;

    invoke-direct {v1, p1}, Lkotlinx/serialization/json/c;-><init>(Ljava/util/Map;)V

    :goto_5
    return-object v1

    :cond_a
    const-string p0, "Unexpected leading comma"

    invoke-static {p2, p0, v3, v5, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5
.end method


# virtual methods
.method public b(Ljavax/net/ssl/SSLSocket;)Lh3/j;
    .locals 14

    const/4 v0, 0x1

    iget v1, p0, Lf3/p;->a:I

    iget-object v2, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    :goto_0
    if-ge v1, v3, :cond_1

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh3/j;

    invoke-virtual {v4, p1}, Lh3/j;->b(Ljavax/net/ssl/SSLSocket;)Z

    move-result v5

    if-eqz v5, :cond_0

    add-int/2addr v1, v0

    iput v1, p0, Lf3/p;->a:I

    goto :goto_1

    :cond_0
    add-int/2addr v1, v0

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_b

    iget v1, p0, Lf3/p;->a:I

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    :goto_2
    const/4 v5, 0x0

    if-ge v1, v3, :cond_3

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lh3/j;

    invoke-virtual {v6, p1}, Lh3/j;->b(Ljavax/net/ssl/SSLSocket;)Z

    move-result v6

    if-eqz v6, :cond_2

    move v1, v0

    goto :goto_3

    :cond_2
    add-int/2addr v1, v0

    goto :goto_2

    :cond_3
    move v1, v5

    :goto_3
    iput-boolean v1, p0, Lf3/p;->b:Z

    iget-boolean v1, p0, Lf3/p;->c:Z

    iget-object v2, v4, Lh3/j;->c:[Ljava/lang/String;

    if-eqz v2, :cond_4

    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getEnabledCipherSuites()[Ljava/lang/String;

    move-result-object v3

    const-string v6, "sslSocket.enabledCipherSuites"

    invoke-static {v6, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v6, Lh3/h;->c:Lh3/g;

    invoke-static {v3, v2, v6}, Li3/b;->p([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;

    move-result-object v3

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getEnabledCipherSuites()[Ljava/lang/String;

    move-result-object v3

    :goto_4
    iget-object v6, v4, Lh3/j;->d:[Ljava/lang/String;

    if-eqz v6, :cond_5

    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    move-result-object v7

    const-string v8, "sslSocket.enabledProtocols"

    invoke-static {v8, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v8, Lt2/b;->e:Lt2/b;

    invoke-static {v7, v6, v8}, Li3/b;->p([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;

    move-result-object v7

    goto :goto_5

    :cond_5
    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    move-result-object v7

    :goto_5
    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getSupportedCipherSuites()[Ljava/lang/String;

    move-result-object v8

    const-string v9, "supportedCipherSuites"

    invoke-static {v9, v8}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v9, Lh3/h;->c:Lh3/g;

    sget-object v10, Li3/b;->a:[B

    array-length v10, v8

    :goto_6
    const/4 v11, -0x1

    if-ge v5, v10, :cond_7

    aget-object v12, v8, v5

    const-string v13, "TLS_FALLBACK_SCSV"

    invoke-virtual {v9, v12, v13}, Lh3/g;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v12

    if-nez v12, :cond_6

    goto :goto_7

    :cond_6
    add-int/2addr v5, v0

    goto :goto_6

    :cond_7
    move v5, v11

    :goto_7
    const-string v9, "cipherSuitesIntersection"

    if-eqz v1, :cond_8

    if-eq v5, v11, :cond_8

    invoke-static {v9, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    aget-object v1, v8, v5

    const-string v5, "supportedCipherSuites[indexOfFallbackScsv]"

    invoke-static {v5, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v5, v3

    add-int/2addr v5, v0

    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    const-string v5, "copyOf(this, newSize)"

    invoke-static {v5, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, [Ljava/lang/String;

    array-length v5, v3

    sub-int/2addr v5, v0

    aput-object v1, v3, v5

    :cond_8
    new-instance v0, Lh3/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-boolean v1, v4, Lh3/j;->a:Z

    iput-boolean v1, v0, Lh3/i;->a:Z

    iput-object v2, v0, Lh3/i;->b:[Ljava/lang/String;

    iput-object v6, v0, Lh3/i;->c:[Ljava/lang/String;

    iget-boolean v1, v4, Lh3/j;->b:Z

    iput-boolean v1, v0, Lh3/i;->d:Z

    invoke-static {v9, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v1, v3

    invoke-static {v3, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh3/i;->c([Ljava/lang/String;)V

    const-string v1, "tlsVersionsIntersection"

    invoke-static {v1, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v1, v7

    invoke-static {v7, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh3/i;->e([Ljava/lang/String;)V

    invoke-virtual {v0}, Lh3/i;->a()Lh3/j;

    move-result-object v0

    invoke-virtual {v0}, Lh3/j;->c()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v1, v0, Lh3/j;->d:[Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljavax/net/ssl/SSLSocket;->setEnabledProtocols([Ljava/lang/String;)V

    :cond_9
    invoke-virtual {v0}, Lh3/j;->a()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_a

    iget-object v0, v0, Lh3/j;->c:[Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljavax/net/ssl/SSLSocket;->setEnabledCipherSuites([Ljava/lang/String;)V

    :cond_a
    return-object v4

    :cond_b
    new-instance v0, Ljava/net/UnknownServiceException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Unable to find acceptable protocols. isFallback="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v3, p0, Lf3/p;->c:Z

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", modes="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", supported protocols="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "toString(this)"

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public c()Lkotlinx/serialization/json/b;
    .locals 9

    iget-object v0, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast v0, Lf3/t;

    invoke-virtual {v0}, Lf3/t;->r()B

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    invoke-virtual {p0, v2}, Lf3/p;->e(Z)Lkotlinx/serialization/json/d;

    move-result-object v0

    goto/16 :goto_5

    :cond_0
    const/4 v3, 0x0

    if-nez v1, :cond_1

    invoke-virtual {p0, v3}, Lf3/p;->e(Z)Lkotlinx/serialization/json/d;

    move-result-object v0

    goto/16 :goto_5

    :cond_1
    const/4 v4, 0x6

    const/4 v5, 0x0

    if-ne v1, v4, :cond_e

    iget v1, p0, Lf3/p;->a:I

    add-int/2addr v1, v2

    iput v1, p0, Lf3/p;->a:I

    const/16 v2, 0xc8

    if-ne v1, v2, :cond_5

    new-instance v0, Lf3/n;

    invoke-direct {v0, p0, v5}, Lf3/n;-><init>(Lf3/p;Lu2/d;)V

    new-instance v1, Lq2/b;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v0, v1, Lq2/b;->d:Lf3/n;

    iput-object v1, v1, Lq2/b;->e:Lu2/d;

    sget-object v2, Lq2/a;->a:Lv2/a;

    iput-object v2, v1, Lq2/b;->f:Ljava/lang/Object;

    :cond_2
    :goto_0
    iget-object v0, v1, Lq2/b;->f:Ljava/lang/Object;

    iget-object v3, v1, Lq2/b;->e:Lu2/d;

    if-nez v3, :cond_3

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast v0, Lkotlinx/serialization/json/b;

    goto/16 :goto_4

    :cond_3
    invoke-static {v2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    :try_start_0
    iget-object v0, v1, Lq2/b;->d:Lf3/n;

    sget-object v4, Lq2/y;->a:Lq2/y;

    const/4 v5, 0x3

    invoke-static {v5, v0}, LE2/A;->d(ILjava/lang/Object;)V

    invoke-virtual {v0, v1, v4, v3}, Lf3/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v4, Lv2/a;->d:Lv2/a;

    if-eq v0, v4, :cond_2

    invoke-interface {v3, v0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    invoke-interface {v3, v0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    iput-object v2, v1, Lq2/b;->f:Ljava/lang/Object;

    invoke-interface {v3, v0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :cond_5
    invoke-virtual {v0, v4}, Lf3/t;->f(B)B

    move-result v1

    invoke-virtual {v0}, Lf3/t;->r()B

    move-result v2

    const/4 v6, 0x4

    if-eq v2, v6, :cond_d

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    :cond_6
    invoke-virtual {v0}, Lf3/t;->b()Z

    move-result v7

    const/4 v8, 0x7

    if-eqz v7, :cond_9

    iget-boolean v1, p0, Lf3/p;->b:Z

    if-eqz v1, :cond_7

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_7
    invoke-virtual {v0}, Lf3/t;->i()Ljava/lang/String;

    move-result-object v1

    :goto_1
    const/4 v7, 0x5

    invoke-virtual {v0, v7}, Lf3/t;->f(B)B

    invoke-virtual {p0}, Lf3/p;->c()Lkotlinx/serialization/json/b;

    move-result-object v7

    invoke-interface {v2, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/t;->e()B

    move-result v1

    if-eq v1, v6, :cond_6

    if-ne v1, v8, :cond_8

    goto :goto_2

    :cond_8
    const-string v1, "Expected end of the object or comma"

    invoke-static {v0, v1, v3, v5, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_9
    :goto_2
    if-ne v1, v4, :cond_a

    invoke-virtual {v0, v8}, Lf3/t;->f(B)B

    goto :goto_3

    :cond_a
    if-ne v1, v6, :cond_c

    iget-boolean v1, p0, Lf3/p;->c:Z

    if-eqz v1, :cond_b

    invoke-virtual {v0, v8}, Lf3/t;->f(B)B

    goto :goto_3

    :cond_b
    const-string v1, "object"

    invoke-static {v0, v1}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v5

    :cond_c
    :goto_3
    new-instance v0, Lkotlinx/serialization/json/c;

    invoke-direct {v0, v2}, Lkotlinx/serialization/json/c;-><init>(Ljava/util/Map;)V

    :goto_4
    iget v1, p0, Lf3/p;->a:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lf3/p;->a:I

    goto :goto_5

    :cond_d
    const-string v1, "Unexpected leading comma"

    invoke-static {v0, v1, v3, v5, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_e
    const/16 v2, 0x8

    if-ne v1, v2, :cond_f

    invoke-virtual {p0}, Lf3/p;->d()Lkotlinx/serialization/json/a;

    move-result-object v0

    :goto_5
    return-object v0

    :cond_f
    invoke-static {v1}, Lf3/l;->n(B)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Cannot read Json element because of unexpected "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v3, v5, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5
.end method

.method public d()Lkotlinx/serialization/json/a;
    .locals 8

    iget-object v0, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast v0, Lf3/t;

    invoke-virtual {v0}, Lf3/t;->e()B

    move-result v1

    invoke-virtual {v0}, Lf3/t;->r()B

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    if-eq v2, v5, :cond_7

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lf3/t;->b()Z

    move-result v6

    const/16 v7, 0x9

    if-eqz v6, :cond_3

    invoke-virtual {p0}, Lf3/p;->c()Lkotlinx/serialization/json/b;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lf3/t;->e()B

    move-result v1

    if-eq v1, v5, :cond_0

    if-ne v1, v7, :cond_1

    const/4 v6, 0x1

    goto :goto_1

    :cond_1
    move v6, v3

    :goto_1
    iget v7, v0, Lf3/t;->a:I

    if-eqz v6, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "Expected end of the array or comma"

    invoke-static {v0, v1, v7, v4, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4

    :cond_3
    const/16 v3, 0x8

    if-ne v1, v3, :cond_4

    invoke-virtual {v0, v7}, Lf3/t;->f(B)B

    goto :goto_2

    :cond_4
    if-ne v1, v5, :cond_6

    iget-boolean v1, p0, Lf3/p;->c:Z

    if-eqz v1, :cond_5

    invoke-virtual {v0, v7}, Lf3/t;->f(B)B

    goto :goto_2

    :cond_5
    const-string v1, "array"

    invoke-static {v0, v1}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v4

    :cond_6
    :goto_2
    new-instance v0, Lkotlinx/serialization/json/a;

    invoke-direct {v0, v2}, Lkotlinx/serialization/json/a;-><init>(Ljava/util/List;)V

    return-object v0

    :cond_7
    const-string v1, "Unexpected leading comma"

    const/4 v2, 0x6

    invoke-static {v0, v1, v3, v4, v2}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v4
.end method

.method public e(Z)Lkotlinx/serialization/json/d;
    .locals 2

    iget-object v0, p0, Lf3/p;->d:Ljava/lang/Object;

    check-cast v0, Lf3/t;

    iget-boolean v1, p0, Lf3/p;->b:Z

    if-nez v1, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lf3/t;->i()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v0

    :goto_1
    if-nez p1, :cond_2

    const-string v1, "null"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object p1, Lkotlinx/serialization/json/JsonNull;->INSTANCE:Lkotlinx/serialization/json/JsonNull;

    return-object p1

    :cond_2
    new-instance v1, Le3/m;

    invoke-direct {v1, v0, p1}, Le3/m;-><init>(Ljava/lang/String;Z)V

    return-object v1
.end method
