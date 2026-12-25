.class public final Ln3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lr/T;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/a;->b:Ljava/lang/Object;

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Ln3/a;->a:J

    return-void
.end method

.method public constructor <init>(Lu3/D;)V
    .locals 2

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/a;->b:Ljava/lang/Object;

    const-wide/32 v0, 0x40000

    .line 2
    iput-wide v0, p0, Ln3/a;->a:J

    return-void
.end method


# virtual methods
.method public a(Lo0/s;F)Lb0/c;
    .locals 8

    iget-wide v0, p1, Lo0/s;->g:J

    iget-wide v2, p1, Lo0/s;->c:J

    invoke-static {v2, v3, v0, v1}, Lb0/c;->g(JJ)J

    move-result-wide v0

    iget-wide v2, p0, Ln3/a;->a:J

    invoke-static {v2, v3, v0, v1}, Lb0/c;->h(JJ)J

    move-result-wide v0

    iput-wide v0, p0, Ln3/a;->a:J

    sget-object p1, Lr/T;->e:Lr/T;

    iget-object v2, p0, Ln3/a;->b:Ljava/lang/Object;

    check-cast v2, Lr/T;

    if-nez v2, :cond_0

    invoke-static {v0, v1}, Lb0/c;->c(J)F

    move-result v0

    goto :goto_1

    :cond_0
    if-ne v2, p1, :cond_1

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v0

    goto :goto_0

    :cond_1
    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    :goto_0
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    :goto_1
    cmpl-float v0, v0, p2

    if-ltz v0, :cond_7

    if-nez v2, :cond_2

    iget-wide v0, p0, Ln3/a;->a:J

    invoke-static {v0, v1}, Lb0/c;->c(J)F

    move-result p1

    const/16 v2, 0x20

    shr-long v3, v0, v2

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    div-float/2addr v3, p1

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    div-float/2addr v0, p1

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v6, p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v0, p1

    shl-long v2, v6, v2

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    invoke-static {p2, v0, v1}, Lb0/c;->i(FJ)J

    move-result-wide p1

    iget-wide v0, p0, Ln3/a;->a:J

    invoke-static {v0, v1, p1, p2}, Lb0/c;->g(JJ)J

    move-result-wide p1

    goto :goto_5

    :cond_2
    iget-wide v0, p0, Ln3/a;->a:J

    if-ne v2, p1, :cond_3

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v0

    goto :goto_2

    :cond_3
    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    :goto_2
    iget-wide v3, p0, Ln3/a;->a:J

    if-ne v2, p1, :cond_4

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result v1

    goto :goto_3

    :cond_4
    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v1

    :goto_3
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    move-result v1

    mul-float/2addr v1, p2

    sub-float/2addr v0, v1

    iget-wide v3, p0, Ln3/a;->a:J

    if-ne v2, p1, :cond_5

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result p2

    goto :goto_4

    :cond_5
    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result p2

    :goto_4
    if-ne v2, p1, :cond_6

    invoke-static {v0, p2}, La/a;->P(FF)J

    move-result-wide p1

    goto :goto_5

    :cond_6
    invoke-static {p2, v0}, La/a;->P(FF)J

    move-result-wide p1

    :goto_5
    new-instance v0, Lb0/c;

    invoke-direct {v0, p1, p2}, Lb0/c;-><init>(J)V

    goto :goto_6

    :cond_7
    const/4 v0, 0x0

    :goto_6
    return-object v0
.end method

.method public b()Lh3/m;
    .locals 8

    new-instance v0, LE2/z;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LE2/z;-><init>(IZ)V

    :goto_0
    iget-object v1, p0, Ln3/a;->b:Ljava/lang/Object;

    check-cast v1, Lu3/D;

    iget-wide v2, p0, Ln3/a;->a:J

    invoke-virtual {v1, v2, v3}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v1

    iget-wide v2, p0, Ln3/a;->a:J

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    int-to-long v4, v4

    sub-long/2addr v2, v4

    iput-wide v2, p0, Ln3/a;->a:J

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v0}, LE2/z;->e()Lh3/m;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v2, 0x4

    const/16 v3, 0x3a

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-static {v1, v3, v4, v5, v2}, LN2/o;->D0(Ljava/lang/CharSequence;CIZI)I

    move-result v2

    const/4 v6, -0x1

    const-string v7, "this as java.lang.String).substring(startIndex)"

    if-eq v2, v6, :cond_1

    invoke-virtual {v1, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    const-string v4, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v4, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v3, v1}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const-string v5, ""

    if-ne v2, v3, :cond_2

    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v5, v1}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v5, v1}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0
.end method
