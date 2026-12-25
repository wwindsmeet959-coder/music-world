.class public interface abstract Lt0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt0/f;
.implements Lu0/m;


# virtual methods
.method public c(Lt0/g;)Ljava/lang/Object;
    .locals 9

    move-object v0, p0

    check-cast v0, LV/p;

    iget-object v0, v0, LV/p;->d:LV/p;

    iget-boolean v1, v0, LV/p;->p:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_c

    if-eqz v1, :cond_b

    iget-object v0, v0, LV/p;->h:LV/p;

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_a

    iget-object v3, v1, Lu0/D;->y:LJ/t;

    iget-object v3, v3, LJ/t;->f:Ljava/lang/Object;

    check-cast v3, LV/p;

    iget v3, v3, LV/p;->g:I

    and-int/lit8 v3, v3, 0x20

    if-eqz v3, :cond_8

    :goto_1
    if-eqz v0, :cond_8

    iget v3, v0, LV/p;->f:I

    and-int/lit8 v3, v3, 0x20

    if-eqz v3, :cond_7

    move-object v3, v0

    move-object v4, v2

    :goto_2
    if-eqz v3, :cond_7

    instance-of v5, v3, Lt0/d;

    if-eqz v5, :cond_0

    check-cast v3, Lt0/d;

    invoke-interface {v3}, Lt0/d;->i()Ld1/r;

    move-result-object v5

    invoke-virtual {v5, p1}, Ld1/r;->e(Lt0/g;)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v3}, Lt0/d;->i()Ld1/r;

    move-result-object v0

    invoke-virtual {v0, p1}, Ld1/r;->i(Lt0/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    iget v5, v3, LV/p;->f:I

    and-int/lit8 v5, v5, 0x20

    if-eqz v5, :cond_6

    instance-of v5, v3, Lu0/n;

    if-eqz v5, :cond_6

    move-object v5, v3

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    const/4 v6, 0x0

    :goto_3
    const/4 v7, 0x1

    if-eqz v5, :cond_5

    iget v8, v5, LV/p;->f:I

    and-int/lit8 v8, v8, 0x20

    if-eqz v8, :cond_4

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v7, :cond_1

    move-object v3, v5

    goto :goto_4

    :cond_1
    if-nez v4, :cond_2

    new-instance v4, LL/d;

    const/16 v7, 0x10

    new-array v7, v7, [LV/p;

    invoke-direct {v4, v7}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v3, :cond_3

    invoke-virtual {v4, v3}, LL/d;->c(Ljava/lang/Object;)V

    move-object v3, v2

    :cond_3
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_4
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_3

    :cond_5
    if-ne v6, v7, :cond_6

    goto :goto_2

    :cond_6
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v3

    goto :goto_2

    :cond_7
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_1

    :cond_8
    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v0, v1, Lu0/D;->y:LJ/t;

    if-eqz v0, :cond_9

    iget-object v0, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    goto/16 :goto_0

    :cond_9
    move-object v0, v2

    goto/16 :goto_0

    :cond_a
    iget-object p1, p1, Lt0/g;->a:LE2/m;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "visitAncestors called on an unattached node"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    const-string p1, "ModifierLocal accessed from an unattached node"

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    throw v2
.end method

.method public i()Ld1/r;
    .locals 1

    sget-object v0, Lt0/b;->a:Lt0/b;

    return-object v0
.end method
