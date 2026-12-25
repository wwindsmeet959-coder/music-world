.class public abstract LR/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LR/e;

    const/4 v1, 0x0

    new-array v2, v1, [J

    new-array v3, v1, [Ljava/lang/Object;

    invoke-direct {v0, v1, v2, v3}, LR/e;-><init>(I[J[Ljava/lang/Object;)V

    sput-object v0, LR/f;->a:LR/e;

    return-void
.end method

.method public static final a(II)I
    .locals 0

    rem-int/lit8 p1, p1, 0xa

    mul-int/lit8 p1, p1, 0x3

    add-int/lit8 p1, p1, 0x1

    shl-int/2addr p0, p1

    return p0
.end method

.method public static final b(ILq2/e;LJ/p;)LR/a;
    .locals 4

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v0, v1, :cond_0

    new-instance v0, LR/a;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1, p1}, LR/a;-><init>(IZLq2/e;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LR/a;

    iget-object p0, v0, LR/a;->f:Lq2/e;

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    iput-object p1, v0, LR/a;->f:Lq2/e;

    iget-boolean p0, v0, LR/a;->e:Z

    if-eqz p0, :cond_5

    iget-object p0, v0, LR/a;->g:LJ/s0;

    const/4 p1, 0x0

    if-eqz p0, :cond_2

    iget-object p2, p0, LJ/s0;->b:LJ/u;

    if-eqz p2, :cond_1

    invoke-virtual {p2, p0, p1}, LJ/u;->p(LJ/s0;Ljava/lang/Object;)I

    :cond_1
    iput-object p1, v0, LR/a;->g:LJ/s0;

    :cond_2
    iget-object p0, v0, LR/a;->h:Ljava/util/ArrayList;

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p2

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_4

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJ/s0;

    iget-object v3, v2, LJ/s0;->b:LJ/u;

    if-eqz v3, :cond_3

    invoke-virtual {v3, v2, p1}, LJ/u;->p(LJ/s0;Ljava/lang/Object;)I

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    :cond_5
    return-object v0
.end method

.method public static final c(LJ/s0;LJ/s0;)Z
    .locals 1

    if-eqz p0, :cond_1

    instance-of v0, p0, LJ/s0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJ/s0;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, LJ/s0;->c:LJ/c;

    iget-object p1, p1, LJ/s0;->c:LJ/c;

    invoke-static {p0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method
