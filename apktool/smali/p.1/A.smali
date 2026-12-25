.class public final Lp/A;
.super Lp/j;
.source "SourceFile"


# instance fields
.field public K:Ljava/lang/String;

.field public L:LD2/a;

.field public M:LD2/a;


# virtual methods
.method public final L0(LB0/i;)V
    .locals 4

    iget-object v0, p0, Lp/A;->L:LD2/a;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lp/A;->K:Ljava/lang/String;

    new-instance v1, LA/z;

    const/16 v2, 0x1d

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    sget-object v2, LB0/s;->a:[LL2/e;

    sget-object v2, LB0/h;->c:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v0, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v2, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final M0(Lo0/C;Lp/i;)Ljava/lang/Object;
    .locals 12

    const/4 v0, 0x1

    iget-boolean v1, p0, Lp/j;->w:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v3, p0, Lp/A;->M:LD2/a;

    if-eqz v3, :cond_0

    new-instance v3, Lp/z;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, Lp/z;-><init>(Lp/A;I)V

    move-object v9, v3

    goto :goto_0

    :cond_0
    move-object v9, v2

    :goto_0
    if-eqz v1, :cond_1

    iget-object v1, p0, Lp/A;->L:LD2/a;

    if-eqz v1, :cond_1

    new-instance v1, Lp/z;

    invoke-direct {v1, p0, v0}, Lp/z;-><init>(Lp/A;I)V

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object v8, v2

    :goto_1
    new-instance v7, Lp/v;

    invoke-direct {v7, p0, v2, v0}, Lp/v;-><init>(Lp/j;Lu2/d;I)V

    new-instance v10, Lp/z;

    const/4 v0, 0x2

    invoke-direct {v10, p0, v0}, Lp/z;-><init>(Lp/A;I)V

    sget-object v0, Lr/V0;->a:Lr/O;

    new-instance v0, Lr/T0;

    const/4 v11, 0x0

    move-object v5, v0

    move-object v6, p1

    invoke-direct/range {v5 .. v11}, Lr/T0;-><init>(Lo0/C;LD2/f;LD2/c;LD2/c;LD2/c;Lu2/d;)V

    invoke-static {v0, p2}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-ne p1, p2, :cond_2

    goto :goto_2

    :cond_2
    move-object p1, v0

    :goto_2
    if-ne p1, p2, :cond_3

    return-object p1

    :cond_3
    return-object v0
.end method
