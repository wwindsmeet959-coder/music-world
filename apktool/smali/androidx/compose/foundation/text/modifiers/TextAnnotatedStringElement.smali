.class public final Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:LD0/g;

.field public final b:LD0/J;

.field public final c:LI0/k;

.field public final d:LD2/c;

.field public final e:I

.field public final f:Z

.field public final g:I

.field public final h:I

.field public final i:Ljava/util/List;

.field public final j:LD2/c;

.field public final k:LA/G;

.field public final l:LD2/c;


# direct methods
.method public constructor <init>(LD0/g;LD0/J;LI0/k;LD2/c;IZIILjava/util/List;LD2/c;LA/G;LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    iput-object p4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    iput p5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iput-boolean p6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iput p7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iput p8, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iput-object p9, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iput-object p10, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    iput-object p11, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    iput-object p12, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    if-eq v1, v3, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iget v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    invoke-static {v1, v3}, LG2/a;->r(II)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-boolean v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iget-boolean v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    if-eq v1, v3, :cond_a

    return v2

    :cond_a
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iget v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iget v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    if-eq v1, v3, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    iget-object p1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    if-eq v1, p1, :cond_d

    return v2

    :cond_d
    const/4 p1, 0x0

    invoke-static {p1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_e

    return v2

    :cond_e
    return v0
.end method

.method public final f()LV/p;
    .locals 13

    new-instance v0, LB/i;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    iget-object v6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    iget v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iget-boolean v8, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iget v9, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iget v10, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iget-object v11, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iget-object v12, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    invoke-direct {v0}, LV/p;-><init>()V

    iput-object v3, v0, LB/i;->q:LD0/g;

    iput-object v4, v0, LB/i;->r:LD0/J;

    iput-object v5, v0, LB/i;->s:LI0/k;

    iput-object v6, v0, LB/i;->t:LD2/c;

    iput v7, v0, LB/i;->u:I

    iput-boolean v8, v0, LB/i;->v:Z

    iput v9, v0, LB/i;->w:I

    iput v10, v0, LB/i;->x:I

    iput-object v11, v0, LB/i;->y:Ljava/util/List;

    iput-object v1, v0, LB/i;->z:LD2/c;

    iput-object v12, v0, LB/i;->A:LA/G;

    iput-object v2, v0, LB/i;->B:LD2/c;

    return-object v0
.end method

.method public final g(LV/p;)V
    .locals 13

    check-cast p1, LB/i;

    iget-object v0, p1, LB/i;->A:LA/G;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iput-object v1, p1, LB/i;->A:LA/G;

    if-eqz v0, :cond_1

    iget-object v0, p1, LB/i;->r:LD0/J;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    if-eq v1, v0, :cond_0

    iget-object v1, v1, LD0/J;->a:LD0/B;

    iget-object v0, v0, LD0/J;->a:LD0/B;

    invoke-virtual {v1, v0}, LD0/B;->b(LD0/B;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    iget-object v2, p1, LB/i;->q:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    iget-object v3, v1, LD0/g;->a:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p1, LB/i;->q:LD0/g;

    invoke-virtual {v3}, LD0/g;->b()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v1}, LD0/g;->b()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, p1, LB/i;->q:LD0/g;

    iget-object v4, v4, LD0/g;->c:Ljava/util/List;

    sget-object v5, Lr2/t;->d:Lr2/t;

    if-nez v4, :cond_2

    move-object v4, v5

    :cond_2
    iget-object v6, v1, LD0/g;->c:Ljava/util/List;

    if-nez v6, :cond_3

    goto :goto_2

    :cond_3
    move-object v5, v6

    :goto_2
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    iget-object v5, p1, LB/i;->q:LD0/g;

    iget-object v5, v5, LD0/g;->d:Ljava/util/List;

    iget-object v6, v1, LD0/g;->d:Ljava/util/List;

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v2, :cond_5

    if-eqz v3, :cond_5

    if-eqz v4, :cond_5

    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    const/4 v3, 0x0

    goto :goto_4

    :cond_5
    :goto_3
    const/4 v3, 0x1

    :goto_4
    if-eqz v3, :cond_6

    iput-object v1, p1, LB/i;->q:LD0/g;

    :cond_6
    if-nez v2, :cond_7

    const/4 v1, 0x0

    iput-object v1, p1, LB/i;->F:LB/f;

    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    iget v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iget v6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iget v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iget-boolean v8, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iget-object v9, p1, LB/i;->r:LD0/J;

    invoke-virtual {v9, v4}, LD0/J;->d(LD0/J;)Z

    move-result v9

    const/4 v10, 0x1

    xor-int/2addr v9, v10

    iput-object v4, p1, LB/i;->r:LD0/J;

    iget-object v4, p1, LB/i;->y:Ljava/util/List;

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    iput-object v5, p1, LB/i;->y:Ljava/util/List;

    move v9, v10

    :cond_8
    iget v4, p1, LB/i;->x:I

    if-eq v4, v6, :cond_9

    iput v6, p1, LB/i;->x:I

    move v9, v10

    :cond_9
    iget v4, p1, LB/i;->w:I

    if-eq v4, v7, :cond_a

    iput v7, p1, LB/i;->w:I

    move v9, v10

    :cond_a
    iget-boolean v4, p1, LB/i;->v:Z

    if-eq v4, v8, :cond_b

    iput-boolean v8, p1, LB/i;->v:Z

    move v9, v10

    :cond_b
    iget-object v4, p1, LB/i;->s:LI0/k;

    invoke-static {v4, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_c

    iput-object v1, p1, LB/i;->s:LI0/k;

    move v9, v10

    :cond_c
    iget v1, p1, LB/i;->u:I

    invoke-static {v1, v2}, LG2/a;->r(II)Z

    move-result v1

    if-nez v1, :cond_d

    iput v2, p1, LB/i;->u:I

    goto :goto_5

    :cond_d
    move v10, v9

    :goto_5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    iget-object v5, p1, LB/i;->t:LD2/c;

    const/4 v6, 0x1

    if-eq v5, v4, :cond_e

    iput-object v4, p1, LB/i;->t:LD2/c;

    move v4, v6

    goto :goto_6

    :cond_e
    const/4 v4, 0x0

    :goto_6
    iget-object v5, p1, LB/i;->z:LD2/c;

    if-eq v5, v1, :cond_f

    iput-object v1, p1, LB/i;->z:LD2/c;

    move v4, v6

    :cond_f
    const/4 v1, 0x0

    invoke-static {v1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    move v4, v6

    :cond_10
    iget-object v1, p1, LB/i;->B:LD2/c;

    if-eq v1, v2, :cond_11

    iput-object v2, p1, LB/i;->B:LD2/c;

    goto :goto_7

    :cond_11
    move v6, v4

    :goto_7
    if-nez v3, :cond_12

    if-nez v10, :cond_12

    if-eqz v6, :cond_13

    :cond_12
    invoke-virtual {p1}, LB/i;->I0()LB/d;

    move-result-object v1

    iget-object v2, p1, LB/i;->q:LD0/g;

    iget-object v4, p1, LB/i;->r:LD0/J;

    iget-object v5, p1, LB/i;->s:LI0/k;

    iget v7, p1, LB/i;->u:I

    iget-boolean v8, p1, LB/i;->v:Z

    iget v9, p1, LB/i;->w:I

    iget v11, p1, LB/i;->x:I

    iget-object v12, p1, LB/i;->y:Ljava/util/List;

    iput-object v2, v1, LB/d;->a:LD0/g;

    iput-object v4, v1, LB/d;->b:LD0/J;

    iput-object v5, v1, LB/d;->c:LI0/k;

    iput v7, v1, LB/d;->d:I

    iput-boolean v8, v1, LB/d;->e:Z

    iput v9, v1, LB/d;->f:I

    iput v11, v1, LB/d;->g:I

    iput-object v12, v1, LB/d;->h:Ljava/util/List;

    const/4 v2, 0x0

    iput-object v2, v1, LB/d;->l:LD0/p;

    iput-object v2, v1, LB/d;->n:LD0/G;

    const/4 v2, -0x1

    iput v2, v1, LB/d;->p:I

    iput v2, v1, LB/d;->o:I

    :cond_13
    iget-boolean v1, p1, LV/p;->p:Z

    if-nez v1, :cond_14

    goto :goto_8

    :cond_14
    if-nez v3, :cond_15

    if-eqz v0, :cond_16

    iget-object v1, p1, LB/i;->E:LB/g;

    if-eqz v1, :cond_16

    :cond_15
    invoke-static {p1}, Lu0/f;->p(Lu0/m0;)V

    :cond_16
    if-nez v3, :cond_17

    if-nez v10, :cond_17

    if-eqz v6, :cond_18

    :cond_17
    invoke-static {p1}, Lu0/f;->o(Lu0/w;)V

    invoke-static {p1}, Lu0/f;->n(Lu0/o;)V

    :cond_18
    if-eqz v0, :cond_19

    invoke-static {p1}, Lu0/f;->n(Lu0/o;)V

    :cond_19
    :goto_8
    return-void
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:LD0/g;

    invoke-virtual {v0}, LD0/g;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LD0/J;

    invoke-virtual {v2}, LD0/J;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LI0/k;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:LD2/c;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    invoke-static {v3, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-boolean v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    invoke-static {v0, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v0

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:LD2/c;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_2
    move v3, v2

    :goto_2
    add-int/2addr v0, v3

    mul-int/lit16 v0, v0, 0x3c1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LA/G;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_3

    :cond_3
    move v3, v2

    :goto_3
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:LD2/c;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_4
    add-int/2addr v0, v2

    return v0
.end method
