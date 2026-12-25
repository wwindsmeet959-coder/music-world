.class final Landroidx/compose/foundation/gestures/ScrollableElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:Lr/o0;

.field public final b:Lr/T;

.field public final c:Lp/q0;

.field public final d:Z

.field public final e:Z

.field public final f:Lr/m;

.field public final g:Ls/i;

.field public final h:Lr/d;


# direct methods
.method public constructor <init>(Lp/q0;Lr/d;Lr/m;Lr/T;Lr/o0;Ls/i;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    iput-object p4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    iput-object p1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    iput-boolean p7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    iput-boolean p8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    iput-object p3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    iput-object p6, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    iput-object p2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Landroidx/compose/foundation/gestures/ScrollableElement;

    iget-object v1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    iget-object p1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final f()LV/p;
    .locals 10

    new-instance v9, Lr/n0;

    iget-object v6, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    iget-object v2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    iget-object v5, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    iget-boolean v7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    iget-boolean v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lr/n0;-><init>(Lp/q0;Lr/d;Lr/m;Lr/T;Lr/o0;Ls/i;ZZ)V

    return-object v9
.end method

.method public final g(LV/p;)V
    .locals 11

    check-cast p1, Lr/n0;

    iget-boolean v0, p1, Lr/n0;->u:Z

    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_0

    iget-object v0, p1, Lr/n0;->G:Lf3/d;

    iput-boolean v1, v0, Lf3/d;->a:Z

    iget-object v0, p1, Lr/n0;->D:Lr/Y;

    iput-boolean v1, v0, Lr/Y;->q:Z

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    if-nez v4, :cond_1

    iget-object v5, p1, Lr/n0;->E:Lr/m;

    goto :goto_1

    :cond_1
    move-object v5, v4

    :goto_1
    iget-object v6, p1, Lr/n0;->F:Lr/w0;

    iget-object v7, v6, Lr/w0;->a:Lr/o0;

    iget-object v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    iput-object v8, v6, Lr/w0;->a:Lr/o0;

    move v3, v2

    :cond_2
    iget-object v7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    iput-object v7, v6, Lr/w0;->b:Lp/q0;

    iget-object v8, v6, Lr/w0;->d:Lr/T;

    iget-object v9, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    if-eq v8, v9, :cond_3

    iput-object v9, v6, Lr/w0;->d:Lr/T;

    move v3, v2

    :cond_3
    iget-boolean v8, v6, Lr/w0;->e:Z

    iget-boolean v10, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    if-eq v8, v10, :cond_4

    iput-boolean v10, v6, Lr/w0;->e:Z

    move v3, v2

    :cond_4
    iput-object v5, v6, Lr/w0;->c:Lr/m;

    iget-object v5, p1, Lr/n0;->C:LI0/h;

    iput-object v5, v6, Lr/w0;->f:LI0/h;

    iget-object v5, p1, Lr/n0;->H:Lr/k;

    iput-object v9, v5, Lr/k;->q:Lr/T;

    iput-boolean v10, v5, Lr/k;->s:Z

    iget-object v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    iput-object v8, v5, Lr/k;->t:Lr/d;

    iput-object v7, p1, Lr/n0;->A:Lp/q0;

    iput-object v4, p1, Lr/n0;->B:Lr/m;

    sget-object v4, Lr/e;->h:Lr/e;

    iget-object v5, v6, Lr/w0;->d:Lr/T;

    sget-object v6, Lr/T;->d:Lr/T;

    if-ne v5, v6, :cond_5

    goto :goto_2

    :cond_5
    sget-object v6, Lr/T;->e:Lr/T;

    :goto_2
    iput-object v4, p1, Lr/n0;->t:Lr/e;

    iget-boolean v4, p1, Lr/n0;->u:Z

    const/4 v5, 0x0

    if-eq v4, v1, :cond_8

    iput-boolean v1, p1, Lr/n0;->u:Z

    if-nez v1, :cond_7

    invoke-virtual {p1}, Lr/n0;->O0()V

    iget-object v1, p1, Lr/n0;->z:Lo0/C;

    if-eqz v1, :cond_6

    invoke-virtual {p1, v1}, Lu0/n;->J0(Lu0/m;)V

    :cond_6
    iput-object v5, p1, Lr/n0;->z:Lo0/C;

    :cond_7
    move v3, v2

    :cond_8
    iget-object v1, p1, Lr/n0;->v:Ls/i;

    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    invoke-virtual {p1}, Lr/n0;->O0()V

    iput-object v4, p1, Lr/n0;->v:Ls/i;

    :cond_9
    iget-object v1, p1, Lr/n0;->s:Lr/T;

    if-eq v1, v6, :cond_a

    iput-object v6, p1, Lr/n0;->s:Lr/T;

    goto :goto_3

    :cond_a
    move v2, v3

    :goto_3
    if-eqz v2, :cond_b

    iget-object v1, p1, Lr/n0;->z:Lo0/C;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Lo0/C;->K0()V

    :cond_b
    if-eqz v0, :cond_c

    iput-object v5, p1, Lr/n0;->J:LD0/a;

    iput-object v5, p1, Lr/n0;->K:Lr/m0;

    invoke-static {p1}, Lu0/f;->p(Lu0/m0;)V

    :cond_c
    return-void
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lr/o0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lr/T;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    const/4 v0, 0x0

    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Lp/q0;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v0

    :goto_0
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    invoke-static {v2, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v2

    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    invoke-static {v2, v1, v3}, Lm0/a;->b(IIZ)I

    move-result v2

    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lr/m;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v0

    :goto_1
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Ls/i;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_2
    move v3, v0

    :goto_2
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lr/d;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_3
    add-int/2addr v2, v0

    return v2
.end method
