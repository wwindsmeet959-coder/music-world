.class public final Ld3/k;
.super Ld3/P;
.source "SourceFile"


# instance fields
.field public a:[C

.field public b:I


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Ld3/k;->a:[C

    iget v1, p0, Ld3/k;->b:I

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([CI)[C

    move-result-object v0

    const-string v1, "copyOf(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final b(I)V
    .locals 2

    iget-object v0, p0, Ld3/k;->a:[C

    array-length v1, v0

    if-ge v1, p1, :cond_1

    array-length v1, v0

    mul-int/lit8 v1, v1, 0x2

    if-ge p1, v1, :cond_0

    move p1, v1

    :cond_0
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([CI)[C

    move-result-object p1

    const-string v0, "copyOf(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Ld3/k;->a:[C

    :cond_1
    return-void
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Ld3/k;->b:I

    return v0
.end method
