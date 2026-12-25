.class public final Ls0/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/a0;
.implements Ls0/J;


# instance fields
.field public final synthetic d:Ls0/x;

.field public final synthetic e:Ls0/D;


# direct methods
.method public constructor <init>(Ls0/D;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls0/v;->e:Ls0/D;

    iget-object p1, p1, Ls0/D;->k:Ls0/x;

    iput-object p1, p0, Ls0/v;->d:Ls0/x;

    return-void
.end method


# virtual methods
.method public final A(F)J
    .locals 2

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1}, LP0/b;->A(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final D(J)J
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1, p2}, LP0/b;->D(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final E(F)F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-virtual {v0}, Ls0/x;->a()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final L(J)F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1, p2}, LP0/b;->L(J)F

    move-result p1

    return p1
.end method

.method public final R(IILjava/util/Map;LD2/c;)Ls0/I;
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-virtual {v0, p1, p2, p3, p4}, Ls0/x;->o(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final S(F)I
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1}, LP0/b;->S(F)I

    move-result p1

    return p1
.end method

.method public final Z(J)J
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1, p2}, LP0/b;->Z(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    iget v0, v0, Ls0/x;->e:F

    return v0
.end method

.method public final c0(J)F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    return p1
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    iget-object v0, v0, Ls0/x;->d:LP0/k;

    return-object v0
.end method

.method public final l0(F)J
    .locals 2

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1}, LP0/b;->l0(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final m(Ljava/lang/Object;LD2/e;)Ljava/util/List;
    .locals 4

    iget-object v0, p0, Ls0/v;->e:Ls0/D;

    iget-object v1, v0, Ls0/D;->j:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu0/D;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lu0/D;->m()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    iget-object v1, v0, Ls0/D;->p:LL/d;

    iget v2, v1, LL/d;->f:I

    iget v3, v0, Ls0/D;->h:I

    if-lt v2, v3, :cond_7

    if-ne v2, v3, :cond_2

    invoke-virtual {v1, p1}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    aget-object v2, v1, v3

    aput-object p1, v1, v3

    :goto_1
    iget v1, v0, Ls0/D;->h:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Ls0/D;->h:I

    iget-object v1, v0, Ls0/D;->m:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {v0, p1, p2}, Ls0/D;->g(Ljava/lang/Object;LD2/e;)Ls0/X;

    move-result-object p2

    iget-object v3, v0, Ls0/D;->o:Ljava/util/LinkedHashMap;

    invoke-interface {v3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, v0, Ls0/D;->d:Lu0/D;

    iget-object v0, p2, Lu0/D;->z:Lu0/K;

    iget v0, v0, Lu0/K;->c:I

    const/4 v3, 0x3

    if-ne v0, v3, :cond_3

    invoke-virtual {p2, v2}, Lu0/D;->O(Z)V

    goto :goto_2

    :cond_3
    const/4 v0, 0x6

    invoke-static {p2, v2, v0}, Lu0/D;->P(Lu0/D;ZI)V

    :cond_4
    :goto_2
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu0/D;

    if-eqz p1, :cond_5

    iget-object p1, p1, Lu0/D;->z:Lu0/K;

    iget-object p1, p1, Lu0/K;->r:Lu0/J;

    invoke-virtual {p1}, Lu0/J;->x0()Ljava/util/List;

    move-result-object p1

    move-object p2, p1

    check-cast p2, LL/a;

    iget-object v0, p2, LL/a;->d:LL/d;

    iget v0, v0, LL/d;->f:I

    const/4 v1, 0x0

    :goto_3
    if-ge v1, v0, :cond_6

    invoke-virtual {p2, v1}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu0/J;

    iget-object v3, v3, Lu0/J;->H:Lu0/K;

    iput-boolean v2, v3, Lu0/K;->b:Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_5
    sget-object p1, Lr2/t;->d:Lr2/t;

    :cond_6
    return-object p1

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final o(IILjava/util/Map;LD2/c;)Ls0/I;
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-virtual {v0, p1, p2, p3, p4}, Ls0/x;->o(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    iget v0, v0, Ls0/x;->f:F

    return v0
.end method

.method public final r0(I)F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-interface {v0, p1}, LP0/b;->r0(I)F

    move-result p1

    return p1
.end method

.method public final s0(F)F
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-virtual {v0}, Ls0/x;->a()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public final w()Z
    .locals 1

    iget-object v0, p0, Ls0/v;->d:Ls0/x;

    invoke-virtual {v0}, Ls0/x;->w()Z

    move-result v0

    return v0
.end method
