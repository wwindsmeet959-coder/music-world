.class public final Lf3/h;
.super La/a;
.source "SourceFile"


# instance fields
.field public final l:Lf3/t;

.field public final m:LI0/E;


# direct methods
.method public constructor <init>(Lf3/t;Le3/c;)V
    .locals 1

    const-string v0, "json"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/h;->l:Lf3/t;

    iget-object p1, p2, Le3/c;->b:LI0/E;

    iput-object p1, p0, Lf3/h;->m:LI0/E;

    return-void
.end method


# virtual methods
.method public final c()LI0/E;
    .locals 1

    iget-object v0, p0, Lf3/h;->m:LI0/E;

    return-object v0
.end method

.method public final d()J
    .locals 5

    iget-object v0, p0, Lf3/h;->l:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LG2/a;->P(Ljava/lang/String;)Lq2/t;

    move-result-object v3

    if-eqz v3, :cond_0

    iget-wide v0, v3, Lq2/t;->d:J

    return-wide v0

    :cond_0
    invoke-static {v1}, LN2/v;->n0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'ULong\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "unsupported"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final u()I
    .locals 5

    iget-object v0, p0, Lf3/h;->l:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LG2/a;->O(Ljava/lang/String;)Lq2/r;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v0, v3, Lq2/r;->d:I

    return v0

    :cond_0
    invoke-static {v1}, LN2/v;->n0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'UInt\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final w()B
    .locals 5

    iget-object v0, p0, Lf3/h;->l:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LG2/a;->O(Ljava/lang/String;)Lq2/r;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v3, v3, Lq2/r;->d:I

    const/16 v4, 0xff

    invoke-static {v3, v4}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v4

    if-lez v4, :cond_1

    :cond_0
    move-object v4, v2

    goto :goto_0

    :cond_1
    int-to-byte v3, v3

    new-instance v4, Lq2/p;

    invoke-direct {v4, v3}, Lq2/p;-><init>(B)V

    :goto_0
    if-eqz v4, :cond_2

    iget-byte v0, v4, Lq2/p;->d:B

    return v0

    :cond_2
    invoke-static {v1}, LN2/v;->n0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'UByte\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final y()S
    .locals 5

    iget-object v0, p0, Lf3/h;->l:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "<this>"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LG2/a;->O(Ljava/lang/String;)Lq2/r;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v3, v3, Lq2/r;->d:I

    const v4, 0xffff

    invoke-static {v3, v4}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v4

    if-lez v4, :cond_1

    :cond_0
    move-object v4, v2

    goto :goto_0

    :cond_1
    int-to-short v3, v3

    new-instance v4, Lq2/w;

    invoke-direct {v4, v3}, Lq2/w;-><init>(S)V

    :goto_0
    if-eqz v4, :cond_2

    iget-short v0, v4, Lq2/w;->d:S

    return v0

    :cond_2
    invoke-static {v1}, LN2/v;->n0(Ljava/lang/String;)V

    throw v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'UShort\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method
