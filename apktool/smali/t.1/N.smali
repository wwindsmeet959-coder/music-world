.class public final Lt/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt/b0;


# instance fields
.field public final a:Lt/e;

.field public final b:Lt/g;

.field public final c:F

.field public final d:Lt/z;

.field public final e:F

.field public final f:I

.field public final g:I

.field public final h:Lt/K;

.field public final i:LE2/m;

.field public final j:LE2/m;

.field public final k:LE2/m;


# direct methods
.method public constructor <init>(Lt/e;Lt/g;FLt/z;FIILt/K;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt/N;->a:Lt/e;

    iput-object p2, p0, Lt/N;->b:Lt/g;

    iput p3, p0, Lt/N;->c:F

    iput-object p4, p0, Lt/N;->d:Lt/z;

    iput p5, p0, Lt/N;->e:F

    iput p6, p0, Lt/N;->f:I

    iput p7, p0, Lt/N;->g:I

    iput-object p8, p0, Lt/N;->h:Lt/K;

    sget-object p1, Lt/M;->f:Lt/M;

    iput-object p1, p0, Lt/N;->i:LE2/m;

    sget-object p1, Lt/M;->g:Lt/M;

    iput-object p1, p0, Lt/N;->j:LE2/m;

    sget-object p1, Lt/M;->h:Lt/M;

    iput-object p1, p0, Lt/N;->k:LE2/m;

    return-void
.end method


# virtual methods
.method public final c(ZIII)J
    .locals 0

    invoke-static {p1, p2, p3, p4}, Lt/d0;->a(ZIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public final d(Ls0/Q;)I
    .locals 0

    invoke-virtual {p1}, Ls0/Q;->m0()I

    move-result p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lt/N;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lt/N;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Lt/N;->a:Lt/e;

    iget-object v3, p1, Lt/N;->a:Lt/e;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lt/N;->b:Lt/g;

    iget-object v3, p1, Lt/N;->b:Lt/g;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lt/N;->c:F

    iget v3, p1, Lt/N;->c:F

    invoke-static {v1, v3}, LP0/e;->a(FF)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lt/N;->d:Lt/z;

    iget-object v3, p1, Lt/N;->d:Lt/z;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lt/N;->e:F

    iget v3, p1, Lt/N;->e:F

    invoke-static {v1, v3}, LP0/e;->a(FF)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget v1, p0, Lt/N;->f:I

    iget v3, p1, Lt/N;->f:I

    if-eq v1, v3, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lt/N;->g:I

    iget v3, p1, Lt/N;->g:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lt/N;->h:Lt/K;

    iget-object p1, p1, Lt/N;->h:Lt/K;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final g(ILs0/J;[I[I)V
    .locals 6

    invoke-interface {p2}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v4

    iget-object v0, p0, Lt/N;->a:Lt/e;

    move-object v1, p2

    move v2, p1

    move-object v3, p3

    move-object v5, p4

    invoke-interface/range {v0 .. v5}, Lt/e;->b(Ls0/J;I[ILP0/k;[I)V

    return-void
.end method

.method public final h([Ls0/Q;Ls0/J;[III[IIII)Ls0/I;
    .locals 11

    new-instance v10, Lt/L;

    move-object v0, v10

    move-object/from16 v1, p6

    move/from16 v2, p7

    move/from16 v3, p8

    move/from16 v4, p9

    move-object v5, p1

    move-object v6, p0

    move/from16 v7, p5

    move-object v8, p2

    move-object v9, p3

    invoke-direct/range {v0 .. v9}, Lt/L;-><init>([IIII[Ls0/Q;Lt/N;ILs0/J;[I)V

    sget-object v0, Lr2/u;->d:Lr2/u;

    move-object v1, p2

    move v2, p4

    move/from16 v3, p5

    invoke-interface {p2, p4, v3, v0, v10}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lt/N;->a:Lt/e;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lt/N;->b:Lt/g;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lt/N;->c:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget-object v2, p0, Lt/N;->d:Lt/z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v2, -0x40800000    # -1.0f

    invoke-static {v2}, Ljava/lang/Float;->hashCode(F)I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, Lt/N;->e:F

    invoke-static {v0, v2, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget v2, p0, Lt/N;->f:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget v2, p0, Lt/N;->g:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v1, p0, Lt/N;->h:Lt/K;

    invoke-virtual {v1}, Lt/K;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final i(Ls0/Q;)I
    .locals 0

    invoke-virtual {p1}, Ls0/Q;->n0()I

    move-result p1

    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lt/N;->a:Lt/e;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", verticalArrangement="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lt/N;->b:Lt/g;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", mainAxisSpacing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/N;->c:F

    invoke-static {v1}, LP0/e;->b(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", crossAxisAlignment="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lt/N;->d:Lt/z;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", crossAxisArrangementSpacing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/N;->e:F

    invoke-static {v1}, LP0/e;->b(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", maxItemsInMainAxis="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/N;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", maxLines="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lt/N;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", overflow="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lt/N;->h:Lt/K;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
