.class public final La0/t;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements Lu0/b0;
.implements Lt0/d;


# instance fields
.field public q:Z

.field public r:Z

.field public s:La0/s;


# direct methods
.method public static final K0(La0/t;)Z
    .locals 11

    iget-object p0, p0, LV/p;->d:LV/p;

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    new-instance v0, LL/d;

    const/16 v2, 0x10

    new-array v3, v2, [LV/p;

    invoke-direct {v0, v3}, LL/d;-><init>([Ljava/lang/Object;)V

    iget-object v3, p0, LV/p;->i:LV/p;

    if-nez v3, :cond_0

    invoke-static {v0, p0}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v3}, LL/d;->c(Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v0}, LL/d;->m()Z

    move-result p0

    const/4 v3, 0x0

    if-eqz p0, :cond_c

    iget p0, v0, LL/d;->f:I

    const/4 v4, 0x1

    sub-int/2addr p0, v4

    invoke-virtual {v0, p0}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LV/p;

    iget v5, p0, LV/p;->g:I

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_b

    move-object v5, p0

    :goto_1
    if-eqz v5, :cond_b

    iget v6, v5, LV/p;->f:I

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_a

    move-object v7, v1

    move-object v6, v5

    :goto_2
    if-eqz v6, :cond_a

    instance-of v8, v6, La0/t;

    if-eqz v8, :cond_3

    check-cast v6, La0/t;

    iget-object v8, v6, La0/t;->s:La0/s;

    if-eqz v8, :cond_9

    invoke-virtual {v6}, La0/t;->J0()La0/s;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    if-eq p0, v4, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-ne p0, v0, :cond_1

    goto :goto_3

    :cond_1
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_2
    move v3, v4

    :goto_3
    return v3

    :cond_3
    iget v8, v6, LV/p;->f:I

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_9

    instance-of v8, v6, Lu0/n;

    if-eqz v8, :cond_9

    move-object v8, v6

    check-cast v8, Lu0/n;

    iget-object v8, v8, Lu0/n;->r:LV/p;

    move v9, v3

    :goto_4
    if-eqz v8, :cond_8

    iget v10, v8, LV/p;->f:I

    and-int/lit16 v10, v10, 0x400

    if-eqz v10, :cond_7

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v4, :cond_4

    move-object v6, v8

    goto :goto_5

    :cond_4
    if-nez v7, :cond_5

    new-instance v7, LL/d;

    new-array v10, v2, [LV/p;

    invoke-direct {v7, v10}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v6, :cond_6

    invoke-virtual {v7, v6}, LL/d;->c(Ljava/lang/Object;)V

    move-object v6, v1

    :cond_6
    invoke-virtual {v7, v8}, LL/d;->c(Ljava/lang/Object;)V

    :cond_7
    :goto_5
    iget-object v8, v8, LV/p;->i:LV/p;

    goto :goto_4

    :cond_8
    if-ne v9, v4, :cond_9

    goto :goto_2

    :cond_9
    invoke-static {v7}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v6

    goto :goto_2

    :cond_a
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_1

    :cond_b
    invoke-static {v0, p0}, Lu0/f;->b(LL/d;LV/p;)V

    goto/16 :goto_0

    :cond_c
    return v3

    :cond_d
    const-string p0, "visitSubtreeIf called on an unattached node"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public static final L0(La0/t;)Z
    .locals 9

    iget-object v0, p0, LV/p;->d:LV/p;

    iget-boolean v1, v0, LV/p;->p:Z

    if-eqz v1, :cond_e

    iget-object v0, v0, LV/p;->h:LV/p;

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p0

    :goto_0
    const/4 v1, 0x0

    if-eqz p0, :cond_d

    iget-object v2, p0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->f:Ljava/lang/Object;

    check-cast v2, LV/p;

    iget v2, v2, LV/p;->g:I

    and-int/lit16 v2, v2, 0x400

    const/4 v3, 0x0

    if-eqz v2, :cond_b

    :goto_1
    if-eqz v0, :cond_b

    iget v2, v0, LV/p;->f:I

    and-int/lit16 v2, v2, 0x400

    if-eqz v2, :cond_a

    move-object v2, v0

    move-object v4, v3

    :goto_2
    if-eqz v2, :cond_a

    instance-of v5, v2, La0/t;

    const/4 v6, 0x1

    if-eqz v5, :cond_3

    check-cast v2, La0/t;

    iget-object v5, v2, La0/t;->s:La0/s;

    if-eqz v5, :cond_9

    invoke-virtual {v2}, La0/t;->J0()La0/s;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    if-eq p0, v6, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-ne p0, v0, :cond_0

    goto :goto_3

    :cond_0
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_1
    move v1, v6

    :cond_2
    :goto_3
    return v1

    :cond_3
    iget v5, v2, LV/p;->f:I

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_9

    instance-of v5, v2, Lu0/n;

    if-eqz v5, :cond_9

    move-object v5, v2

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    move v7, v1

    :goto_4
    if-eqz v5, :cond_8

    iget v8, v5, LV/p;->f:I

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_7

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v6, :cond_4

    move-object v2, v5

    goto :goto_5

    :cond_4
    if-nez v4, :cond_5

    new-instance v4, LL/d;

    const/16 v8, 0x10

    new-array v8, v8, [LV/p;

    invoke-direct {v4, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v2, :cond_6

    invoke-virtual {v4, v2}, LL/d;->c(Ljava/lang/Object;)V

    move-object v2, v3

    :cond_6
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_7
    :goto_5
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_4

    :cond_8
    if-ne v7, v6, :cond_9

    goto :goto_2

    :cond_9
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v2

    goto :goto_2

    :cond_a
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_1

    :cond_b
    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object p0

    if-eqz p0, :cond_c

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    if-eqz v0, :cond_c

    iget-object v0, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    goto/16 :goto_0

    :cond_c
    move-object v0, v3

    goto/16 :goto_0

    :cond_d
    return v1

    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "visitAncestors called on an unattached node"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final B0()V
    .locals 4

    invoke-virtual {p0}, La0/t;->J0()La0/s;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v1, :cond_0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2

    goto :goto_2

    :cond_0
    invoke-static {p0}, La0/d;->F(La0/t;)LC/S;

    move-result-object v0

    :try_start_0
    iget-boolean v2, v0, LC/S;->b:Z

    if-eqz v2, :cond_1

    invoke-static {v0}, LC/S;->a(LC/S;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    iput-boolean v1, v0, LC/S;->b:Z

    sget-object v1, La0/s;->f:La0/s;

    invoke-virtual {p0, v1}, La0/t;->N0(La0/s;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LC/S;->b(LC/S;)V

    goto :goto_2

    :goto_1
    invoke-static {v0}, LC/S;->b(LC/S;)V

    throw v1

    :cond_2
    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getFocusOwner()La0/h;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/focus/b;

    const/4 v2, 0x0

    const/16 v3, 0x8

    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/ui/focus/b;->a(ZIZ)Z

    invoke-static {p0}, La0/d;->q(La0/t;)V

    :goto_2
    const/4 v0, 0x0

    iput-object v0, p0, La0/t;->s:La0/s;

    return-void
.end method

.method public final I0()La0/l;
    .locals 11

    new-instance v0, La0/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, La0/l;->a:Z

    sget-object v2, La0/p;->b:La0/p;

    iput-object v2, v0, La0/l;->b:La0/p;

    iput-object v2, v0, La0/l;->c:La0/p;

    iput-object v2, v0, La0/l;->d:La0/p;

    iput-object v2, v0, La0/l;->e:La0/p;

    iput-object v2, v0, La0/l;->f:La0/p;

    iput-object v2, v0, La0/l;->g:La0/p;

    iput-object v2, v0, La0/l;->h:La0/p;

    iput-object v2, v0, La0/l;->i:La0/p;

    sget-object v2, La0/i;->g:La0/i;

    iput-object v2, v0, La0/l;->j:La0/i;

    sget-object v2, La0/i;->h:La0/i;

    iput-object v2, v0, La0/l;->k:La0/i;

    iget-object v2, p0, LV/p;->d:LV/p;

    iget-boolean v3, v2, LV/p;->p:Z

    if-eqz v3, :cond_c

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v3

    move-object v4, v2

    :goto_0
    if-eqz v3, :cond_b

    iget-object v5, v3, Lu0/D;->y:LJ/t;

    iget-object v5, v5, LJ/t;->f:Ljava/lang/Object;

    check-cast v5, LV/p;

    iget v5, v5, LV/p;->g:I

    and-int/lit16 v5, v5, 0xc00

    const/4 v6, 0x0

    if-eqz v5, :cond_9

    :goto_1
    if-eqz v4, :cond_9

    iget v5, v4, LV/p;->f:I

    and-int/lit16 v7, v5, 0xc00

    if-eqz v7, :cond_8

    if-eq v4, v2, :cond_0

    and-int/lit16 v7, v5, 0x400

    if-eqz v7, :cond_0

    goto/16 :goto_6

    :cond_0
    and-int/lit16 v5, v5, 0x800

    if-eqz v5, :cond_8

    move-object v5, v4

    move-object v7, v6

    :goto_2
    if-eqz v5, :cond_8

    instance-of v8, v5, La0/n;

    if-eqz v8, :cond_1

    check-cast v5, La0/n;

    invoke-interface {v5, v0}, La0/n;->z(La0/k;)V

    goto :goto_5

    :cond_1
    iget v8, v5, LV/p;->f:I

    and-int/lit16 v8, v8, 0x800

    if-eqz v8, :cond_7

    instance-of v8, v5, Lu0/n;

    if-eqz v8, :cond_7

    move-object v8, v5

    check-cast v8, Lu0/n;

    iget-object v8, v8, Lu0/n;->r:LV/p;

    const/4 v9, 0x0

    :goto_3
    if-eqz v8, :cond_6

    iget v10, v8, LV/p;->f:I

    and-int/lit16 v10, v10, 0x800

    if-eqz v10, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v1, :cond_2

    move-object v5, v8

    goto :goto_4

    :cond_2
    if-nez v7, :cond_3

    new-instance v7, LL/d;

    const/16 v10, 0x10

    new-array v10, v10, [LV/p;

    invoke-direct {v7, v10}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {v7, v5}, LL/d;->c(Ljava/lang/Object;)V

    move-object v5, v6

    :cond_4
    invoke-virtual {v7, v8}, LL/d;->c(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    iget-object v8, v8, LV/p;->i:LV/p;

    goto :goto_3

    :cond_6
    if-ne v9, v1, :cond_7

    goto :goto_2

    :cond_7
    :goto_5
    invoke-static {v7}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v5

    goto :goto_2

    :cond_8
    iget-object v4, v4, LV/p;->h:LV/p;

    goto :goto_1

    :cond_9
    invoke-virtual {v3}, Lu0/D;->s()Lu0/D;

    move-result-object v3

    if-eqz v3, :cond_a

    iget-object v4, v3, Lu0/D;->y:LJ/t;

    if-eqz v4, :cond_a

    iget-object v4, v4, LJ/t;->e:Ljava/lang/Object;

    check-cast v4, Lu0/n0;

    goto :goto_0

    :cond_a
    move-object v4, v6

    goto/16 :goto_0

    :cond_b
    :goto_6
    return-object v0

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "visitAncestors called on an unattached node"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final J0()La0/s;
    .locals 1

    iget-object v0, p0, LV/p;->d:LV/p;

    iget-object v0, v0, LV/p;->k:Lu0/Z;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lv0/t;->getFocusOwner()La0/h;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Landroidx/compose/ui/focus/b;

    iget-object v0, v0, Landroidx/compose/ui/focus/b;->h:LC/S;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LC/S;->c:Ljava/lang/Object;

    check-cast v0, Ll/A;

    invoke-virtual {v0, p0}, Ll/A;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La0/s;

    if-nez v0, :cond_2

    :cond_1
    iget-object v0, p0, La0/t;->s:La0/s;

    if-nez v0, :cond_2

    sget-object v0, La0/s;->f:La0/s;

    :cond_2
    return-object v0
.end method

.method public final M()V
    .locals 2

    invoke-virtual {p0}, La0/t;->J0()La0/s;

    move-result-object v0

    invoke-virtual {p0}, La0/t;->M0()V

    invoke-virtual {p0}, La0/t;->J0()La0/s;

    move-result-object v1

    if-eq v0, v1, :cond_0

    invoke-static {p0}, La0/d;->A(La0/t;)V

    :cond_0
    return-void
.end method

.method public final M0()V
    .locals 4

    iget-object v0, p0, La0/t;->s:La0/s;

    const/4 v1, 0x1

    if-nez v0, :cond_3

    if-nez v0, :cond_2

    invoke-static {p0}, La0/d;->F(La0/t;)LC/S;

    move-result-object v0

    :try_start_0
    iget-boolean v2, v0, LC/S;->b:Z

    if-eqz v2, :cond_0

    invoke-static {v0}, LC/S;->a(LC/S;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_0
    :goto_0
    iput-boolean v1, v0, LC/S;->b:Z

    invoke-static {p0}, La0/t;->L0(La0/t;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {p0}, La0/t;->K0(La0/t;)Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, La0/s;->e:La0/s;

    goto :goto_1

    :cond_1
    sget-object v2, La0/s;->f:La0/s;

    :goto_1
    invoke-virtual {p0, v2}, La0/t;->N0(La0/s;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LC/S;->b(LC/S;)V

    goto :goto_3

    :goto_2
    invoke-static {v0}, LC/S;->b(LC/S;)V

    throw v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Re-initializing focus target node."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_3
    invoke-virtual {p0}, La0/t;->J0()La0/s;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v2, 0x2

    if-eq v0, v2, :cond_4

    goto :goto_4

    :cond_4
    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v2, LC/c0;

    const/4 v3, 0x3

    invoke-direct {v2, v0, p0, v3}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p0, v2}, Lu0/f;->s(LV/p;LD2/a;)V

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    if-eqz v0, :cond_6

    check-cast v0, La0/k;

    invoke-interface {v0}, La0/k;->a()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getFocusOwner()La0/h;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/focus/b;

    const/16 v2, 0x8

    invoke-virtual {v0, v1, v2, v1}, Landroidx/compose/ui/focus/b;->a(ZIZ)Z

    :cond_5
    :goto_4
    return-void

    :cond_6
    const-string v0, "focusProperties"

    invoke-static {v0}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final N0(La0/s;)V
    .locals 1

    invoke-static {p0}, La0/d;->F(La0/t;)LC/S;

    move-result-object v0

    iget-object v0, v0, LC/S;->c:Ljava/lang/Object;

    check-cast v0, Ll/A;

    invoke-virtual {v0, p0, p1}, Ll/A;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
