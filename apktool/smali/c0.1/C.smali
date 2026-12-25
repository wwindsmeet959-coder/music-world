.class public final Lc0/C;
.super Lc0/N;
.source "SourceFile"


# instance fields
.field public final g:Ljava/util/List;

.field public final h:Ljava/util/ArrayList;

.field public final i:J

.field public final j:J

.field public final k:I


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V
    .locals 0

    invoke-direct {p0}, Lc0/N;-><init>()V

    iput-object p1, p0, Lc0/C;->g:Ljava/util/List;

    iput-object p2, p0, Lc0/C;->h:Ljava/util/ArrayList;

    iput-wide p3, p0, Lc0/C;->i:J

    iput-wide p5, p0, Lc0/C;->j:J

    iput p7, p0, Lc0/C;->k:I

    return-void
.end method


# virtual methods
.method public final M(J)Landroid/graphics/Shader;
    .locals 13

    iget-wide v0, p0, Lc0/C;->i:J

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v2

    const/high16 v3, 0x7f800000    # Float.POSITIVE_INFINITY

    cmpg-float v2, v2, v3

    if-nez v2, :cond_0

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v2

    goto :goto_0

    :cond_0
    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v2

    :goto_0
    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_1

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result v0

    goto :goto_1

    :cond_1
    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    :goto_1
    iget-wide v4, p0, Lc0/C;->j:J

    invoke-static {v4, v5}, Lb0/c;->d(J)F

    move-result v1

    cmpg-float v1, v1, v3

    if-nez v1, :cond_2

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v1

    goto :goto_2

    :cond_2
    invoke-static {v4, v5}, Lb0/c;->d(J)F

    move-result v1

    :goto_2
    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result v6

    cmpg-float v3, v6, v3

    if-nez v3, :cond_3

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result p1

    goto :goto_3

    :cond_3
    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result p1

    :goto_3
    invoke-static {v2, v0}, La/a;->P(FF)J

    move-result-wide v2

    invoke-static {v1, p1}, La/a;->P(FF)J

    move-result-wide p1

    iget-object v0, p0, Lc0/C;->h:Ljava/util/ArrayList;

    iget-object v1, p0, Lc0/C;->g:Ljava/util/List;

    invoke-static {v1, v0}, Lc0/p;->K(Ljava/util/List;Ljava/util/ArrayList;)V

    new-instance v12, Landroid/graphics/LinearGradient;

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v5

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v6

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v7

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result v8

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result p1

    new-array v9, p1, [I

    const/4 p2, 0x0

    :goto_4
    if-ge p2, p1, :cond_4

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v2, v2, Lc0/u;->a:J

    invoke-static {v2, v3}, Lc0/p;->F(J)I

    move-result v2

    aput v2, v9, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_4

    :cond_4
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array p1, p1, [F

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v0, 0x0

    :goto_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    add-int/lit8 v2, v0, 0x1

    aput v1, p1, v0

    move v0, v2

    goto :goto_5

    :cond_5
    :goto_6
    move-object v10, p1

    goto :goto_7

    :cond_6
    const/4 p1, 0x0

    goto :goto_6

    :goto_7
    iget p1, p0, Lc0/C;->k:I

    invoke-static {p1}, Lc0/p;->E(I)Landroid/graphics/Shader$TileMode;

    move-result-object v11

    move-object v4, v12

    invoke-direct/range {v4 .. v11}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v12
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lc0/C;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lc0/C;

    iget-object v1, p1, Lc0/C;->g:Ljava/util/List;

    iget-object v3, p0, Lc0/C;->g:Ljava/util/List;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lc0/C;->h:Ljava/util/ArrayList;

    iget-object v3, p1, Lc0/C;->h:Ljava/util/ArrayList;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lc0/C;->i:J

    iget-wide v5, p1, Lc0/C;->i:J

    invoke-static {v3, v4, v5, v6}, Lb0/c;->b(JJ)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lc0/C;->j:J

    iget-wide v5, p1, Lc0/C;->j:J

    invoke-static {v3, v4, v5, v6}, Lb0/c;->b(JJ)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lc0/C;->k:I

    iget p1, p1, Lc0/C;->k:I

    invoke-static {v1, p1}, Lc0/p;->t(II)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lc0/C;->g:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lc0/C;->h:Ljava/util/ArrayList;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-wide v2, p0, Lc0/C;->i:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, Lc0/C;->j:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget v1, p0, Lc0/C;->k:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    iget-wide v0, p0, Lc0/C;->i:J

    invoke-static {v0, v1}, La/a;->s0(J)Z

    move-result v2

    const-string v3, ""

    const-string v4, ", "

    if-eqz v2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "start="

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lb0/c;->j(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    iget-wide v1, p0, Lc0/C;->j:J

    invoke-static {v1, v2}, La/a;->s0(J)Z

    move-result v5

    if-eqz v5, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "end="

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Lb0/c;->j(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LinearGradient(colors="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lc0/C;->g:Ljava/util/List;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", stops="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc0/C;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "tileMode="

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lc0/C;->k:I

    invoke-static {v0}, Lc0/p;->J(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x29

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
