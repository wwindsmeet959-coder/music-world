.class public final Lu3/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu3/J;


# instance fields
.field public final d:Lu3/j;

.field public final e:Lu3/h;

.field public f:Lu3/E;

.field public g:I

.field public h:Z

.field public i:J


# direct methods
.method public constructor <init>(Lu3/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu3/A;->d:Lu3/j;

    invoke-interface {p1}, Lu3/j;->v()Lu3/h;

    move-result-object p1

    iput-object p1, p0, Lu3/A;->e:Lu3/h;

    iget-object p1, p1, Lu3/h;->d:Lu3/E;

    iput-object p1, p0, Lu3/A;->f:Lu3/E;

    if-eqz p1, :cond_0

    iget p1, p1, Lu3/E;->b:I

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    iput p1, p0, Lu3/A;->g:I

    return-void
.end method


# virtual methods
.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Lu3/A;->d:Lu3/j;

    invoke-interface {v0}, Lu3/J;->a()Lu3/L;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lu3/A;->h:Z

    return-void
.end method

.method public final m(Lu3/h;J)J
    .locals 8

    const-string v0, "sink"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-ltz v2, :cond_6

    iget-boolean v3, p0, Lu3/A;->h:Z

    if-nez v3, :cond_5

    iget-object v3, p0, Lu3/A;->f:Lu3/E;

    iget-object v4, p0, Lu3/A;->e:Lu3/h;

    if-eqz v3, :cond_1

    iget-object v5, v4, Lu3/h;->d:Lu3/E;

    if-ne v3, v5, :cond_0

    iget v3, p0, Lu3/A;->g:I

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget v5, v5, Lu3/E;->b:I

    if-ne v3, v5, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Peek source is invalid because upstream source was used"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-nez v2, :cond_2

    return-wide v0

    :cond_2
    iget-wide v0, p0, Lu3/A;->i:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iget-object v2, p0, Lu3/A;->d:Lu3/j;

    invoke-interface {v2, v0, v1}, Lu3/j;->l(J)Z

    move-result v0

    if-nez v0, :cond_3

    const-wide/16 p1, -0x1

    return-wide p1

    :cond_3
    iget-object v0, p0, Lu3/A;->f:Lu3/E;

    if-nez v0, :cond_4

    iget-object v0, v4, Lu3/h;->d:Lu3/E;

    if-eqz v0, :cond_4

    iput-object v0, p0, Lu3/A;->f:Lu3/E;

    iget v0, v0, Lu3/E;->b:I

    iput v0, p0, Lu3/A;->g:I

    :cond_4
    iget-wide v0, v4, Lu3/h;->e:J

    iget-wide v2, p0, Lu3/A;->i:J

    sub-long/2addr v0, v2

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    iget-object v2, p0, Lu3/A;->e:Lu3/h;

    iget-wide v4, p0, Lu3/A;->i:J

    move-object v3, p1

    move-wide v6, p2

    invoke-virtual/range {v2 .. v7}, Lu3/h;->c(Lu3/h;JJ)V

    iget-wide v0, p0, Lu3/A;->i:J

    add-long/2addr v0, p2

    iput-wide v0, p0, Lu3/A;->i:J

    return-wide p2

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    const-string p1, "byteCount < 0: "

    invoke-static {p1, p2, p3}, Lm0/a;->e(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
