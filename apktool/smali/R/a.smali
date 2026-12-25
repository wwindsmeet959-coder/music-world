.class public final LR/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;
.implements LD2/f;
.implements LD2/g;
.implements Lq2/e;


# instance fields
.field public final d:I

.field public final e:Z

.field public f:Lq2/e;

.field public g:LJ/s0;

.field public h:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(IZLq2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR/a;->d:I

    iput-boolean p2, p0, LR/a;->e:Z

    iput-object p3, p0, LR/a;->f:Lq2/e;

    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, LR/a;->d(Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final d(Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LR/a;->d:I

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    invoke-virtual {p0, p2}, LR/a;->g(LJ/p;)V

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0, v1}, LR/f;->a(II)I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-static {v1, v1}, LR/f;->a(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p3

    iget-object v1, p0, LR/a;->f:Lq2/e;

    const/4 v2, 0x3

    invoke-static {v2, v1}, LE2/A;->d(ILjava/lang/Object;)V

    check-cast v1, LD2/f;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, p1, p2, v0}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_1

    new-instance v1, LC/Q;

    invoke-direct {v1, p0, p1, p3}, LC/Q;-><init>(LR/a;Ljava/lang/Object;I)V

    iput-object v1, p2, LJ/s0;->d:LD2/e;

    :cond_1
    return-object v0
.end method

.method public final e(Ljava/lang/Object;Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LR/a;->d:I

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    invoke-virtual {p0, p3}, LR/a;->g(LJ/p;)V

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    invoke-static {v1, v1}, LR/f;->a(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v1}, LR/f;->a(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p4

    iget-object v1, p0, LR/a;->f:Lq2/e;

    const/4 v2, 0x4

    invoke-static {v2, v1}, LE2/A;->d(ILjava/lang/Object;)V

    check-cast v1, LD2/g;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, p1, p2, p3, v0}, LD2/g;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_1

    new-instance v1, LC/a;

    invoke-direct {v1, p0, p1, p2, p4}, LC/a;-><init>(LR/a;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v1, p3, LJ/s0;->d:LD2/e;

    :cond_1
    return-object v0
.end method

.method public final bridge synthetic f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p3, LJ/p;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, LR/a;->e(Ljava/lang/Object;Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g(LJ/p;)V
    .locals 4

    iget-boolean v0, p0, LR/a;->e:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, LJ/p;->z()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, v0, LJ/s0;->a:I

    or-int/lit8 p1, p1, 0x1

    iput p1, v0, LJ/s0;->a:I

    iget-object p1, p0, LR/a;->g:LJ/s0;

    invoke-static {p1, v0}, LR/f;->c(LJ/s0;LJ/s0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iput-object v0, p0, LR/a;->g:LJ/s0;

    goto :goto_1

    :cond_0
    iget-object p1, p0, LR/a;->h:Ljava/util/ArrayList;

    if-nez p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LR/a;->h:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_3

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ/s0;

    invoke-static {v3, v0}, LR/f;->c(LJ/s0;LJ/s0;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p1, v2, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    :goto_1
    return-void
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    iget v0, p0, LR/a;->d:I

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    invoke-virtual {p0, p1}, LR/a;->g(LJ/p;)V

    invoke-virtual {p1, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eqz v0, :cond_0

    invoke-static {v2, v1}, LR/f;->a(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v1}, LR/f;->a(II)I

    move-result v0

    :goto_0
    or-int/2addr p2, v0

    iget-object v0, p0, LR/a;->f:Lq2/e;

    invoke-static {v2, v0}, LE2/A;->d(ILjava/lang/Object;)V

    check-cast v0, LD2/e;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {v2, p0}, LE2/A;->d(ILjava/lang/Object;)V

    iput-object p0, p1, LJ/s0;->d:LD2/e;

    :cond_1
    return-object p2
.end method
