.class final Landroidx/compose/foundation/CombinedClickableElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:Ls/i;

.field public final b:Z

.field public final c:Ljava/lang/String;

.field public final d:LB0/f;

.field public final e:LD2/a;

.field public final f:Ljava/lang/String;

.field public final g:LD2/a;

.field public final h:LD2/a;


# direct methods
.method public constructor <init>(Ls/i;ZLjava/lang/String;LB0/f;LD2/a;Ljava/lang/String;LD2/a;LD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    iput-boolean p2, p0, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    iput-object p3, p0, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    iput-object p4, p0, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    iput-object p5, p0, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    iput-object p6, p0, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    iput-object p7, p0, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    iput-object p8, p0, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-nez p1, :cond_1

    return v1

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Landroidx/compose/foundation/CombinedClickableElement;

    if-eq v3, v2, :cond_2

    return v1

    :cond_2
    check-cast p1, Landroidx/compose/foundation/CombinedClickableElement;

    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    return v1

    :cond_3
    const/4 v2, 0x0

    invoke-static {v2, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    return v1

    :cond_4
    iget-boolean v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    iget-boolean v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    if-eq v2, v3, :cond_5

    return v1

    :cond_5
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    return v1

    :cond_6
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    return v1

    :cond_7
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    if-eq v2, v3, :cond_8

    return v1

    :cond_8
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    return v1

    :cond_9
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    iget-object v3, p1, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    if-eq v2, v3, :cond_a

    return v1

    :cond_a
    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    iget-object p1, p1, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    if-eq v2, p1, :cond_b

    return v1

    :cond_b
    return v0
.end method

.method public final f()LV/p;
    .locals 8

    new-instance v7, Lp/A;

    iget-boolean v3, p0, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    iget-object v4, p0, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    const/4 v2, 0x0

    iget-object v5, p0, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    iget-object v6, p0, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lp/j;-><init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    iget-object v0, p0, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    iput-object v0, v7, Lp/A;->K:Ljava/lang/String;

    iget-object v0, p0, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    iput-object v0, v7, Lp/A;->L:LD2/a;

    iget-object v0, p0, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    iput-object v0, v7, Lp/A;->M:LD2/a;

    return-object v7
.end method

.method public final g(LV/p;)V
    .locals 8

    check-cast p1, Lp/A;

    iget-object v0, p1, Lp/A;->K:Ljava/lang/String;

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object v1, p1, Lp/A;->K:Ljava/lang/String;

    invoke-static {p1}, Lu0/f;->p(Lu0/m0;)V

    :cond_0
    iget-object v0, p1, Lp/A;->L:LD2/a;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    iget-object v3, p0, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    if-nez v3, :cond_2

    move v4, v1

    goto :goto_1

    :cond_2
    move v4, v2

    :goto_1
    if-eq v0, v4, :cond_3

    invoke-virtual {p1}, Lp/j;->N0()V

    invoke-static {p1}, Lu0/f;->p(Lu0/m0;)V

    move v0, v1

    goto :goto_2

    :cond_3
    move v0, v2

    :goto_2
    iput-object v3, p1, Lp/A;->L:LD2/a;

    iget-object v3, p1, Lp/A;->M:LD2/a;

    if-nez v3, :cond_4

    move v3, v1

    goto :goto_3

    :cond_4
    move v3, v2

    :goto_3
    iget-object v4, p0, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    if-nez v4, :cond_5

    move v2, v1

    :cond_5
    if-eq v3, v2, :cond_6

    move v0, v1

    :cond_6
    iput-object v4, p1, Lp/A;->M:LD2/a;

    iget-boolean v2, p1, Lp/j;->w:Z

    iget-boolean v3, p0, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    if-eq v2, v3, :cond_7

    move v7, v1

    goto :goto_4

    :cond_7
    move v7, v0

    :goto_4
    const/4 v2, 0x0

    iget-object v4, p0, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    iget-object v5, p0, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    iget-object v6, p0, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    move-object v0, p1

    invoke-virtual/range {v0 .. v6}, Lp/j;->P0(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    if-eqz v7, :cond_8

    iget-object p1, p1, Lp/j;->A:Lo0/C;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lo0/C;->K0()V

    :cond_8
    return-void
.end method

.method public final hashCode()I
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->a:Ls/i;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    mul-int/lit16 v1, v1, 0x3c1

    iget-boolean v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->b:Z

    const/16 v3, 0x1f

    invoke-static {v1, v3, v2}, Lm0/a;->b(IIZ)I

    move-result v1

    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->c:Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    add-int/2addr v1, v2

    mul-int/2addr v1, v3

    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->d:LB0/f;

    if-eqz v2, :cond_2

    iget v2, v2, LB0/f;->a:I

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v2

    goto :goto_2

    :cond_2
    move v2, v0

    :goto_2
    add-int/2addr v1, v2

    mul-int/2addr v1, v3

    iget-object v2, p0, Landroidx/compose/foundation/CombinedClickableElement;->e:LD2/a;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v1

    mul-int/2addr v2, v3

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->f:Ljava/lang/String;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    goto :goto_3

    :cond_3
    move v1, v0

    :goto_3
    add-int/2addr v2, v1

    mul-int/2addr v2, v3

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->g:LD2/a;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_4

    :cond_4
    move v1, v0

    :goto_4
    add-int/2addr v2, v1

    mul-int/2addr v2, v3

    iget-object v1, p0, Landroidx/compose/foundation/CombinedClickableElement;->h:LD2/a;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_5
    add-int/2addr v2, v0

    return v2
.end method
