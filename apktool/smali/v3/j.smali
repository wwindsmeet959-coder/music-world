.class public final Lv3/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LE2/s;

.field public final synthetic f:J

.field public final synthetic g:LE2/v;

.field public final synthetic h:Lu3/D;

.field public final synthetic i:LE2/v;

.field public final synthetic j:LE2/v;

.field public final synthetic k:LE2/w;

.field public final synthetic l:LE2/w;

.field public final synthetic m:LE2/w;


# direct methods
.method public constructor <init>(LE2/s;JLE2/v;Lu3/D;LE2/v;LE2/v;LE2/w;LE2/w;LE2/w;)V
    .locals 0

    iput-object p1, p0, Lv3/j;->e:LE2/s;

    iput-wide p2, p0, Lv3/j;->f:J

    iput-object p4, p0, Lv3/j;->g:LE2/v;

    iput-object p5, p0, Lv3/j;->h:Lu3/D;

    iput-object p6, p0, Lv3/j;->i:LE2/v;

    iput-object p7, p0, Lv3/j;->j:LE2/v;

    iput-object p8, p0, Lv3/j;->k:LE2/w;

    iput-object p9, p0, Lv3/j;->l:LE2/w;

    iput-object p10, p0, Lv3/j;->m:LE2/w;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p2, p0, Lv3/j;->h:Lu3/D;

    const/4 v2, 0x1

    if-eq p1, v2, :cond_2

    const/16 v2, 0xa

    if-eq p1, v2, :cond_0

    goto :goto_1

    :cond_0
    const-wide/16 v2, 0x4

    cmp-long p1, v0, v2

    if-ltz p1, :cond_1

    invoke-virtual {p2, v2, v3}, Lu3/D;->G(J)V

    sub-long/2addr v0, v2

    long-to-int p1, v0

    new-instance v0, Lv3/i;

    iget-object v1, p0, Lv3/j;->m:LE2/w;

    iget-object v2, p0, Lv3/j;->k:LE2/w;

    iget-object v3, p0, Lv3/j;->l:LE2/w;

    invoke-direct {v0, v2, p2, v3, v1}, Lv3/i;-><init>(LE2/w;Lu3/D;LE2/w;LE2/w;)V

    invoke-static {p2, p1, v0}, Lv3/b;->e(Lu3/D;ILD2/e;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/io/IOException;

    const-string p2, "bad zip: NTFS extra too short"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, p0, Lv3/j;->e:LE2/s;

    iget-boolean v3, p1, LE2/s;->d:Z

    if-nez v3, :cond_7

    iput-boolean v2, p1, LE2/s;->d:Z

    iget-wide v2, p0, Lv3/j;->f:J

    cmp-long p1, v0, v2

    if-ltz p1, :cond_6

    iget-object p1, p0, Lv3/j;->g:LE2/v;

    iget-wide v0, p1, LE2/v;->d:J

    const-wide v2, 0xffffffffL

    cmp-long v4, v0, v2

    if-nez v4, :cond_3

    invoke-virtual {p2}, Lu3/D;->n()J

    move-result-wide v0

    :cond_3
    iput-wide v0, p1, LE2/v;->d:J

    iget-object p1, p0, Lv3/j;->i:LE2/v;

    iget-wide v0, p1, LE2/v;->d:J

    cmp-long v0, v0, v2

    const-wide/16 v4, 0x0

    if-nez v0, :cond_4

    invoke-virtual {p2}, Lu3/D;->n()J

    move-result-wide v0

    goto :goto_0

    :cond_4
    move-wide v0, v4

    :goto_0
    iput-wide v0, p1, LE2/v;->d:J

    iget-object p1, p0, Lv3/j;->j:LE2/v;

    iget-wide v0, p1, LE2/v;->d:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_5

    invoke-virtual {p2}, Lu3/D;->n()J

    move-result-wide v4

    :cond_5
    iput-wide v4, p1, LE2/v;->d:J

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_6
    new-instance p1, Ljava/io/IOException;

    const-string p2, "bad zip: zip64 extra too short"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, Ljava/io/IOException;

    const-string p2, "bad zip: zip64 extra repeated"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
