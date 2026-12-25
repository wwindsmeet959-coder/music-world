.class public abstract Lo/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lq2/g;->e:Lq2/g;

    sget-object v1, Lo/i0;->e:Lo/i0;

    invoke-static {v0, v1}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    return-void
.end method

.method public static final a(Lo/h0;Lo/n0;Ljava/lang/String;LJ/p;I)Lo/b0;
    .locals 7

    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x4

    if-le v0, v3, :cond_0

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    :cond_0
    and-int/lit8 v4, p4, 0x6

    if-ne v4, v3, :cond_2

    :cond_1
    move v4, v1

    goto :goto_0

    :cond_2
    move v4, v2

    :goto_0
    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, LJ/l;->a:LJ/W;

    if-nez v4, :cond_3

    if-ne v5, v6, :cond_4

    :cond_3
    new-instance v5, Lo/b0;

    invoke-direct {v5, p0, p1, p2}, Lo/b0;-><init>(Lo/h0;Lo/n0;Ljava/lang/String;)V

    invoke-virtual {p3, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v5, Lo/b0;

    if-le v0, v3, :cond_5

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    :cond_5
    and-int/lit8 p1, p4, 0x6

    if-ne p1, v3, :cond_6

    goto :goto_1

    :cond_6
    move v1, v2

    :cond_7
    :goto_1
    invoke-virtual {p3, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p1, v1

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_8

    if-ne p2, v6, :cond_9

    :cond_8
    new-instance p2, LA/w;

    const/16 p1, 0x14

    invoke-direct {p2, p0, v5, p1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p3, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    check-cast p2, LD2/c;

    invoke-static {v5, p2, p3}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual {p0}, Lo/h0;->g()Z

    move-result p0

    if-eqz p0, :cond_a

    iget-object p0, v5, Lo/b0;->b:LJ/j0;

    invoke-virtual {p0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lo/a0;

    if-eqz p0, :cond_a

    iget-object p1, p0, Lo/a0;->f:LE2/m;

    iget-object p2, v5, Lo/b0;->c:Lo/h0;

    invoke-virtual {p2}, Lo/h0;->f()Lo/c0;

    move-result-object p3

    iget-object p3, p3, Lo/c0;->a:Ljava/lang/Object;

    invoke-interface {p1, p3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iget-object p3, p0, Lo/a0;->f:LE2/m;

    invoke-virtual {p2}, Lo/h0;->f()Lo/c0;

    move-result-object p4

    iget-object p4, p4, Lo/c0;->b:Ljava/lang/Object;

    invoke-interface {p3, p4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    iget-object p4, p0, Lo/a0;->e:LE2/m;

    invoke-virtual {p2}, Lo/h0;->f()Lo/c0;

    move-result-object p2

    invoke-interface {p4, p2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lo/z;

    iget-object p0, p0, Lo/a0;->d:Lo/d0;

    invoke-virtual {p0, p1, p3, p2}, Lo/d0;->g(Ljava/lang/Object;Ljava/lang/Object;Lo/z;)V

    :cond_a
    return-object v5
.end method

.method public static final b(Lo/h0;Ljava/lang/Float;Ljava/lang/Float;Lo/m0;LJ/p;)Lo/d0;
    .locals 4

    sget-object v0, Lo/o0;->a:Lo/n0;

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LJ/l;->a:LJ/W;

    if-nez v1, :cond_0

    if-ne v2, v3, :cond_1

    :cond_0
    new-instance v2, Lo/d0;

    sget-object v1, Lo/Y;->l:Lo/Y;

    invoke-virtual {v1, p2}, Lo/Y;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo/r;

    invoke-virtual {v1}, Lo/r;->d()V

    invoke-direct {v2, p0, p1, v1, v0}, Lo/d0;-><init>(Lo/h0;Ljava/lang/Object;Lo/r;Lo/n0;)V

    invoke-virtual {p4, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, Lo/d0;

    invoke-virtual {p0}, Lo/h0;->g()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v2, p1, p2, p3}, Lo/d0;->g(Ljava/lang/Object;Ljava/lang/Object;Lo/z;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v2, p2, p3}, Lo/d0;->h(Ljava/lang/Object;Lo/z;)V

    :goto_0
    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p4, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p1, p2

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_3

    if-ne p2, v3, :cond_4

    :cond_3
    new-instance p2, LA/w;

    const/16 p1, 0x15

    invoke-direct {p2, p0, v2, p1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p4, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast p2, LD2/c;

    invoke-static {v2, p2, p4}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    return-object v2
.end method
